package com.lcy.spatiallearning;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.app.Instrumentation;
import android.app.UiAutomation;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.util.Xml;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import org.xmlpull.v1.XmlSerializer;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;

/** Test APK only. Public accessibility reads/actions, no product state hooks or Kotlin runtime dependency. */
public final class P07HierarchyProbe extends Instrumentation {
    private int count;
    private Bundle arguments;
    @Override public void onCreate(Bundle arguments) { super.onCreate(arguments); this.arguments = arguments == null ? new Bundle() : arguments; start(); }
    @Override public void onStart() {
        Bundle result = new Bundle();
        try {
            UiAutomation automation = getUiAutomation();
            AccessibilityServiceInfo info = automation.getServiceInfo();
            info.flags |= AccessibilityServiceInfo.FLAG_RETRIEVE_INTERACTIVE_WINDOWS;
            automation.setServiceInfo(info);
            Thread.sleep(350);
            String action = arguments.getString("action", "read");
            if (!"read".equals(action)) {
                int width = Integer.parseInt(arguments.getString("width", "-1"));
                int height = Integer.parseInt(arguments.getString("height", "-1"));
                String label = new String(Base64.decode(arguments.getString("label64", ""), Base64.DEFAULT), StandardCharsets.UTF_8);
                AccessibilityNodeInfo selected = null;
                // Each instrumentation connection asynchronously receives the native window list.
                // Wait only for acquisition; never repeat an action that might already have executed.
                long deadline = System.nanoTime() + 5_000_000_000L;
                while (selected == null && System.nanoTime() < deadline) {
                    for (AccessibilityWindowInfo window : automation.getWindows()) {
                        AccessibilityNodeInfo root = window.getRoot();
                        if (root != null && "com.lcy.spatiallearning".contentEquals(root.getPackageName())) {
                            Rect bounds = new Rect(); root.getBoundsInScreen(bounds);
                            if (bounds.width() == width && bounds.height() == height) {
                                if (selected != null) throw new IllegalStateException("Ambiguous native root size");
                                selected = root;
                            }
                        }
                    }
                    if (selected == null) Thread.sleep(100);
                }
                if (selected == null) throw new IllegalStateException("Observed native root not found");
                boolean acted = act(selected, action, label);
                if (!acted && "click".equals(action)) throw new IllegalStateException("Native accessibility action was not accepted: " + action + " / " + label);
                result.putString("action", action + ":" + acted);
                Thread.sleep(300);
            }
            StringWriter writer = new StringWriter();
            XmlSerializer xml = Xml.newSerializer();
            xml.setOutput(writer); xml.startDocument("UTF-8", true); xml.startTag(null, "hierarchy");
            int roots = 0;
            for (AccessibilityWindowInfo window : automation.getWindows()) {
                AccessibilityNodeInfo root = window.getRoot();
                if (root != null && "com.lcy.spatiallearning".contentEquals(root.getPackageName())) {
                    Rect bounds = new Rect(); root.getBoundsInScreen(bounds);
                    node(xml, root, 0, window.getId(), bounds.width(), bounds.height()); roots++;
                }
            }
            if (roots == 0) throw new IllegalStateException("No product accessibility roots found");
            xml.endTag(null, "hierarchy"); xml.endDocument();
            result.putString("hierarchy", Base64.encodeToString(writer.toString().getBytes(StandardCharsets.UTF_8), Base64.NO_WRAP));
            result.putString("result", "PASS:" + roots + " roots / " + count + " nodes");
            finish(Activity.RESULT_OK, result);
        } catch (Throwable error) {
            result.putString("result", "FAIL:" + Log.getStackTraceString(error));
            finish(Activity.RESULT_CANCELED, result);
        }
    }
    private boolean act(AccessibilityNodeInfo node, String action, String label) {
        if ("click".equals(action) && (label.contentEquals(node.getText() == null ? "" : node.getText()) || label.contentEquals(node.getContentDescription() == null ? "" : node.getContentDescription()))) {
            AccessibilityNodeInfo target = node;
            while (target != null && !target.isClickable()) target = target.getParent();
            return target != null && target.isEnabled() && target.performAction(AccessibilityNodeInfo.ACTION_CLICK);
        }
        if (("forward".equals(action) || "backward".equals(action)) && node.isScrollable()) {
            return node.performAction("forward".equals(action) ? AccessibilityNodeInfo.ACTION_SCROLL_FORWARD : AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD);
        }
        for (int index = 0; index < node.getChildCount(); index++) {
            AccessibilityNodeInfo child = node.getChild(index);
            if (child != null && act(child, action, label)) return true;
        }
        return false;
    }
    private void node(XmlSerializer xml, AccessibilityNodeInfo node, int depth, int windowId, int rootWidth, int rootHeight) throws Exception {
        if (depth >= 64 || ++count >= 10000) throw new IllegalStateException("Native hierarchy exceeds bounded probe limits");
        Rect bounds = new Rect(); node.getBoundsInScreen(bounds);
        xml.startTag(null, "node");
        attr(xml, "accessibility-window-id", Integer.toString(windowId));
        attr(xml, "root-width", Integer.toString(rootWidth)); attr(xml, "root-height", Integer.toString(rootHeight));
        attr(xml, "package", node.getPackageName()); attr(xml, "class", node.getClassName());
        attr(xml, "text", node.getText()); attr(xml, "content-desc", node.getContentDescription());
        attr(xml, "bounds", "[" + bounds.left + "," + bounds.top + "][" + bounds.right + "," + bounds.bottom + "]");
        attr(xml, "clickable", Boolean.toString(node.isClickable())); attr(xml, "enabled", Boolean.toString(node.isEnabled()));
        attr(xml, "checkable", Boolean.toString(node.isCheckable())); attr(xml, "checked", Boolean.toString(node.isChecked()));
        attr(xml, "scrollable", Boolean.toString(node.isScrollable()));
        for (int index = 0; index < node.getChildCount(); index++) {
            AccessibilityNodeInfo child = node.getChild(index);
            if (child != null) node(xml, child, depth + 1, windowId, rootWidth, rootHeight);
        }
        xml.endTag(null, "node");
    }
    private void attr(XmlSerializer xml, String name, CharSequence value) throws Exception {
        xml.attribute(null, name, value == null ? "" : value.toString());
    }
}
