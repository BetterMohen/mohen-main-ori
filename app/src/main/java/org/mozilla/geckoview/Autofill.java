package org.mozilla.geckoview;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillValue;
import androidx.collection.ArrayMap;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.decoding.Intents;
import com.itextpdf.text.html.HtmlTags;
import com.mohen.edu.main.core.Configure;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import org.mozilla.gecko.util.BundleEventListener;
import org.mozilla.gecko.util.EventCallback;
import org.mozilla.gecko.util.GeckoBundle;
import org.mozilla.gecko.util.ThreadUtils;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes3.dex */
public class Autofill {
    private static final boolean DEBUG = false;

    public interface Delegate {
        default void onAutofill(GeckoSession geckoSession, int i, Node node) {
        }
    }

    public static final class Notify {
        public static final int NODE_ADDED = 3;
        public static final int NODE_BLURRED = 7;
        public static final int NODE_FOCUSED = 6;
        public static final int NODE_REMOVED = 4;
        public static final int NODE_UPDATED = 5;
        public static final int SESSION_CANCELED = 2;
        public static final int SESSION_COMMITTED = 1;
        public static final int SESSION_STARTED = 0;

        private Notify() {
        }

        public static String toString(int i) {
            String[] strArr = {"SESSION_STARTED", "SESSION_COMMITTED", "SESSION_CANCELED", "NODE_ADDED", "NODE_REMOVED", "NODE_UPDATED", "NODE_FOCUSED", "NODE_BLURRED"};
            if (i < 0 || i >= 8) {
                return null;
            }
            return strArr[i];
        }
    }

    public static final class Hint {
        public static final int EMAIL_ADDRESS = 0;
        public static final int NONE = -1;
        public static final int PASSWORD = 1;
        public static final int URI = 2;
        public static final int USERNAME = 3;

        private Hint() {
        }

        public static String toString(int i) {
            int i2 = i + 1;
            String[] strArr = {"NONE", "EMAIL", Intents.WifiConnect.PASSWORD, "URI", "USERNAME"};
            if (i2 < 0 || i2 >= 5) {
                return null;
            }
            return strArr[i2];
        }
    }

    public static final class InputType {
        public static final int NONE = -1;
        public static final int NUMBER = 1;
        public static final int PHONE = 2;
        public static final int TEXT = 0;

        private InputType() {
        }

        public static String toString(int i) {
            int i2 = i + 1;
            String[] strArr = {"NONE", "TEXT", "NUMBER", "PHONE"};
            if (i2 < 0 || i2 >= 4) {
                return null;
            }
            return strArr[i2];
        }
    }

    public static final class Session {
        private static final String LOGTAG = "AutofillSession";
        private int mCurrentIndex;
        private final GeckoSession mGeckoSession;
        private SparseArray<Node> mNodes;
        private Node mRoot;
        private HashMap<String, Integer> mUuidToId;
        private int mId = -1;
        private int mFocusedId = -1;
        private int mFocusedRootId = -1;

        Session(GeckoSession geckoSession) {
            this.mGeckoSession = geckoSession;
            clear();
        }

        public Rect getDefaultDimensions() {
            return Support.getDummyAutofillRect(this.mGeckoSession, false, null);
        }

        void clear() {
            this.mId = -1;
            this.mFocusedId = -1;
            this.mFocusedRootId = -1;
            this.mRoot = new Node.Builder(this).dimensions(getDefaultDimensions()).build();
            this.mNodes = new SparseArray<>();
            this.mUuidToId = new HashMap<>();
            this.mCurrentIndex = 0;
        }

        boolean isEmpty() {
            return this.mNodes.size() == 0;
        }

        void addNode(Node node) {
            node.setAutofillSession(this);
            this.mNodes.put(node.getId(), node);
            if (node.getParentId() == -1) {
                this.mRoot.addChild(node);
            }
        }

        void setFocus(int i, int i2) {
            this.mFocusedId = i;
            this.mFocusedRootId = i2;
        }

        int getFocusedId() {
            return this.mFocusedId;
        }

        int getFocusedRootId() {
            return this.mFocusedRootId;
        }

        Node getNode(int i) {
            return this.mNodes.get(i);
        }

        public Node getRoot() {
            return this.mRoot;
        }

        String getUuid(int i) {
            return this.mNodes.get(i).getUuid();
        }

        int getIdFromUuid(String str) {
            Integer num = this.mUuidToId.get(str);
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }

        int mapUuidtoId(String str) {
            int i = this.mCurrentIndex + 1;
            this.mCurrentIndex = i;
            this.mUuidToId.put(str, Integer.valueOf(i));
            return i;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Session {");
            sb.append("id=").append(this.mId).append(", focusedId=").append(this.mFocusedId).append(", focusedRootId=").append(this.mFocusedRootId).append(", root=").append(getRoot()).append("}");
            return sb.toString();
        }

        public void fillViewStructure(View view, ViewStructure viewStructure, int i) {
            ThreadUtils.assertOnUiThread();
            getRoot().fillViewStructure(view, viewStructure, i);
        }
    }

    public static final class Node {
        private static final String LOGTAG = "AutofillNode";
        private Session mAutofillSession;
        private EventCallback mCallback;
        private int mParentId;
        private int mRootId;
        private String mUuid;
        private int mId = -1;
        private Rect mDimens = new Rect(0, 0, 0, 0);
        private Map<String, String> mAttributes = new ArrayMap();
        private boolean mEnabled = false;
        private boolean mFocusable = false;
        private int mHint = -1;
        private int mInputType = -1;
        private String mTag = "";
        private String mDomain = "";
        private String mValue = "";
        private Collection<Node> mChildren = new LinkedList();

        public int getId() {
            return this.mId;
        }

        Node setId(int i) {
            this.mId = i;
            return this;
        }

        Node setUuid(String str) {
            this.mUuid = str;
            return this;
        }

        String getUuid() {
            return this.mUuid;
        }

        Node getRoot() {
            return getAutofillSession().getNode(this.mRootId);
        }

        Node setRootId(int i) {
            this.mRootId = i;
            return this;
        }

        Node getParent() {
            return getAutofillSession().getNode(this.mParentId);
        }

        int getParentId() {
            return this.mParentId;
        }

        Node setParentId(int i) {
            this.mParentId = i;
            return this;
        }

        Session getAutofillSession() {
            return this.mAutofillSession;
        }

        Node setAutofillSession(Session session) {
            this.mAutofillSession = session;
            return this;
        }

        public boolean getVisible() {
            int focusedId = getAutofillSession().getFocusedId();
            int focusedRootId = getAutofillSession().getFocusedRootId();
            if (focusedId == -1) {
                return false;
            }
            return this.mId == -1 || this.mParentId == getAutofillSession().getNode(focusedId).getParentId() || this.mRootId == focusedRootId;
        }

        public Rect getDimensions() {
            return this.mDimens;
        }

        Node setDimensions(Rect rect) {
            this.mDimens = rect;
            return this;
        }

        public Collection<Node> getChildren() {
            return this.mChildren;
        }

        Node addChild(Node node) {
            this.mChildren.add(node);
            return this;
        }

        public Map<String, String> getAttributes() {
            return this.mAttributes;
        }

        public String getAttribute(String str) {
            return this.mAttributes.get(str);
        }

        Node setAttributes(Map<String, String> map) {
            this.mAttributes = map;
            return this;
        }

        Node setAttribute(String str, String str2) {
            this.mAttributes.put(str, str2);
            return this;
        }

        public boolean getEnabled() {
            return this.mEnabled;
        }

        Node setEnabled(boolean z) {
            this.mEnabled = z;
            return this;
        }

        public boolean getFocusable() {
            return this.mFocusable;
        }

        Node setFocusable(boolean z) {
            this.mFocusable = z;
            return this;
        }

        public boolean getFocused() {
            return getId() != -1 && getAutofillSession().getFocusedId() == getId();
        }

        public int getHint() {
            return this.mHint;
        }

        Node setHint(int i) {
            this.mHint = i;
            return this;
        }

        public int getInputType() {
            return this.mInputType;
        }

        Node setInputType(int i) {
            this.mInputType = i;
            return this;
        }

        public String getTag() {
            return this.mTag;
        }

        Node setTag(String str) {
            this.mTag = str;
            return this;
        }

        public String getDomain() {
            return this.mDomain;
        }

        Node setDomain(String str) {
            this.mDomain = str;
            return this;
        }

        public String getValue() {
            return this.mValue;
        }

        Node setValue(String str) {
            this.mValue = str;
            return this;
        }

        EventCallback getCallback() {
            return this.mCallback;
        }

        Node setCallback(EventCallback eventCallback) {
            this.mCallback = eventCallback;
            return this;
        }

        Node(Session session) {
            this.mAutofillSession = session;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Node {");
            sb.append("id=").append(this.mId).append(", parent=").append(this.mParentId).append(", root=").append(this.mRootId).append(", dims=").append(getDimensions().toShortString()).append(", children=[");
            Iterator<Node> it = this.mChildren.iterator();
            while (it.hasNext()) {
                sb.append(it.next().getId()).append(", ");
            }
            sb.append(LatexConstant.Bracket_Right).append(", attrs=").append(this.mAttributes).append(", enabled=").append(this.mEnabled).append(", focusable=").append(this.mFocusable).append(", focused=").append(getFocused()).append(", visible=").append(getVisible()).append(", hint=").append(Hint.toString(this.mHint)).append(", type=").append(InputType.toString(this.mInputType)).append(", tag=").append(this.mTag).append(", domain=").append(this.mDomain).append(", value=").append(this.mValue).append(", callback=").append(this.mCallback != null).append("}");
            return sb.toString();
        }

        public void fillViewStructure(View view, ViewStructure viewStructure, int i) {
            ThreadUtils.assertOnUiThread();
            Log.d(LOGTAG, "fillViewStructure");
            if (Build.VERSION.SDK_INT >= 26) {
                viewStructure.setAutofillId(view.getAutofillId(), getId());
                viewStructure.setWebDomain(getDomain());
                viewStructure.setAutofillValue(AutofillValue.forText(getValue()));
            }
            viewStructure.setId(getId(), null, null, null);
            viewStructure.setDimens(0, 0, 0, 0, getDimensions().width(), getDimensions().height());
            if (Build.VERSION.SDK_INT >= 26) {
                ViewStructure.HtmlInfo.Builder builderNewHtmlInfoBuilder = viewStructure.newHtmlInfoBuilder(getTag());
                for (String str : getAttributes().keySet()) {
                    builderNewHtmlInfoBuilder.addAttribute(str, String.valueOf(getAttribute(str)));
                }
                viewStructure.setHtmlInfo(builderNewHtmlInfoBuilder.build());
            }
            viewStructure.setChildCount(getChildren().size());
            Iterator<Node> it = getChildren().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                it.next().fillViewStructure(view, viewStructure.newChild(i2), i);
                i2++;
            }
            String tag = getTag();
            tag.hashCode();
            if (tag.equals("textarea") || tag.equals("input")) {
                viewStructure.setClassName("android.widget.EditText");
                viewStructure.setEnabled(getEnabled());
                viewStructure.setFocusable(getFocusable());
                viewStructure.setFocused(getFocused());
                viewStructure.setVisibility(getVisible() ? 0 : 4);
                if (Build.VERSION.SDK_INT >= 26) {
                    viewStructure.setAutofillType(1);
                }
            } else if (i2 > 0) {
                viewStructure.setClassName("android.view.ViewGroup");
            } else {
                viewStructure.setClassName("android.view.View");
            }
            if (Build.VERSION.SDK_INT < 26 || !"input".equals(getTag())) {
                return;
            }
            int hint = getHint();
            if (hint == 0) {
                viewStructure.setAutofillHints(new String[]{"emailAddress"});
                viewStructure.setInputType(33);
            } else if (hint == 1) {
                viewStructure.setAutofillHints(new String[]{Configure.SharedPreferencesKeys.PASSWORD});
                viewStructure.setInputType(225);
            } else if (hint == 2) {
                viewStructure.setInputType(17);
            } else if (hint == 3) {
                viewStructure.setAutofillHints(new String[]{"username"});
                viewStructure.setInputType(Opcodes.IF_ICMPLT);
            }
            int inputType = getInputType();
            if (inputType == 1) {
                viewStructure.setInputType(2);
            } else {
                if (inputType != 2) {
                    return;
                }
                viewStructure.setAutofillHints(new String[]{"phone"});
                viewStructure.setInputType(3);
            }
        }

        static class Builder {
            private Node mNode;

            Builder(Session session) {
                this.mNode = new Node(session);
            }

            public Builder(Session session, GeckoBundle geckoBundle) {
                this(session);
                GeckoBundle bundle = geckoBundle.getBundle("bounds");
                String string = geckoBundle.getString("uuid");
                this.mNode.setAutofillSession(session).setId(session.mapUuidtoId(string)).setUuid(string).setDomain(geckoBundle.getString(TtmlNode.ATTR_TTS_ORIGIN, "")).setValue(geckoBundle.getString("value", "")).setDimensions(new Rect(bundle.getInt("left"), bundle.getInt("top"), bundle.getInt("right"), bundle.getInt(HtmlTags.ALIGN_BOTTOM)));
                String string2 = geckoBundle.getString("parentUuid");
                if (string2 != null) {
                    this.mNode.setParentId(session.getIdFromUuid(string2));
                } else {
                    this.mNode.setParentId(-1);
                }
                String string3 = geckoBundle.getString("rootUuid");
                if (string3 != null) {
                    this.mNode.setRootId(session.getIdFromUuid(string3));
                } else {
                    this.mNode.setRootId(-1);
                }
                if (this.mNode.getDimensions().isEmpty()) {
                    this.mNode.setDimensions(session.getDefaultDimensions());
                }
                GeckoBundle[] bundleArray = geckoBundle.getBundleArray("children");
                if (bundleArray != null) {
                    for (GeckoBundle geckoBundle2 : bundleArray) {
                        Node nodeBuild = new Builder(session, geckoBundle2).build();
                        this.mNode.addChild(nodeBuild);
                        session.addNode(nodeBuild);
                    }
                }
                String lowerCase = geckoBundle.getString("tag", "").toLowerCase(Locale.ROOT);
                this.mNode.setTag(lowerCase);
                GeckoBundle bundle2 = geckoBundle.getBundle("attributes");
                for (String str : bundle2.keys()) {
                    this.mNode.setAttribute(str, String.valueOf(bundle2.get(str)));
                }
                if ("input".equals(lowerCase) && !geckoBundle.getBoolean("editable", false)) {
                    lowerCase = "";
                }
                lowerCase.hashCode();
                if (lowerCase.equals("textarea") || lowerCase.equals("input")) {
                    boolean z = geckoBundle.getBoolean("disabled");
                    this.mNode.setEnabled(!z).setFocusable(!z);
                }
                String lowerCase2 = geckoBundle.getString("type", "text").toLowerCase(Locale.ROOT);
                lowerCase2.hashCode();
                switch (lowerCase2) {
                    case "number":
                        this.mNode.setInputType(1);
                        break;
                    case "tel":
                        this.mNode.setInputType(2);
                        break;
                    case "url":
                        this.mNode.setHint(2).setInputType(0);
                        break;
                    case "text":
                        if (geckoBundle.getString("autofillhint", "").toLowerCase(Locale.ROOT).equals("username")) {
                            this.mNode.setHint(3).setInputType(0);
                            break;
                        }
                        break;
                    case "email":
                        this.mNode.setHint(0).setInputType(0);
                        break;
                    case "password":
                        this.mNode.setHint(1).setInputType(0);
                        break;
                }
            }

            public Builder dimensions(Rect rect) {
                this.mNode.setDimensions(rect);
                return this;
            }

            public Node build() {
                return this.mNode;
            }

            /* JADX INFO: renamed from: id */
            public Builder m317id(int i) {
                this.mNode.setId(i);
                return this;
            }

            public Builder child(Node node) {
                this.mNode.addChild(node);
                return this;
            }

            public Builder attribute(String str, String str2) {
                this.mNode.setAttribute(str, str2);
                return this;
            }

            public Builder enabled(boolean z) {
                this.mNode.setEnabled(z);
                return this;
            }

            public Builder focusable(boolean z) {
                this.mNode.setFocusable(z);
                return this;
            }

            public Builder hint(int i) {
                this.mNode.setHint(i);
                return this;
            }

            public Builder inputType(int i) {
                this.mNode.setInputType(i);
                return this;
            }

            public Builder tag(String str) {
                this.mNode.setTag(str);
                return this;
            }

            public Builder domain(String str) {
                this.mNode.setDomain(str);
                return this;
            }

            public Builder value(String str) {
                this.mNode.setValue(str);
                return this;
            }
        }
    }

    static final class Support implements BundleEventListener {
        private static final String LOGTAG = "AutofillSupport";
        private final Session mAutofillSession;
        private Delegate mDelegate;
        private final GeckoSession mGeckoSession;

        public Support(GeckoSession geckoSession) {
            this.mGeckoSession = geckoSession;
            this.mAutofillSession = new Session(geckoSession);
        }

        public void registerListeners() {
            this.mGeckoSession.getEventDispatcher().registerUiThreadListener(this, "GeckoView:AddAutofill", "GeckoView:ClearAutofill", "GeckoView:CommitAutofill", "GeckoView:OnAutofillFocus", "GeckoView:UpdateAutofill");
        }

        @Override // org.mozilla.gecko.util.BundleEventListener
        public void handleMessage(String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
            if ("GeckoView:AddAutofill".equals(str)) {
                addNode(geckoBundle, eventCallback);
                return;
            }
            if ("GeckoView:ClearAutofill".equals(str)) {
                clear();
                return;
            }
            if ("GeckoView:OnAutofillFocus".equals(str)) {
                onFocusChanged(geckoBundle);
            } else if ("GeckoView:CommitAutofill".equals(str)) {
                commit(geckoBundle);
            } else if ("GeckoView:UpdateAutofill".equals(str)) {
                update(geckoBundle);
            }
        }

        public void autofill(SparseArray<CharSequence> sparseArray) {
            ThreadUtils.assertOnUiThread();
            if (getAutofillSession().isEmpty()) {
                return;
            }
            EventCallback eventCallback = null;
            GeckoBundle geckoBundle = null;
            for (int i = 0; i < sparseArray.size(); i++) {
                int iKeyAt = sparseArray.keyAt(i);
                CharSequence charSequenceValueAt = sparseArray.valueAt(i);
                int i2 = iKeyAt;
                int i3 = i2;
                while (i2 != -1) {
                    Node node = getAutofillSession().getNode(i2);
                    if (node == null) {
                        return;
                    }
                    int parentId = node.getParentId();
                    i3 = i2;
                    i2 = parentId;
                }
                Node node2 = getAutofillSession().getNode(i3);
                EventCallback callback = node2 != null ? node2.getCallback() : null;
                if (eventCallback == null || callback != eventCallback) {
                    if (eventCallback != null) {
                        eventCallback.sendSuccess(geckoBundle);
                    }
                    geckoBundle = new GeckoBundle(sparseArray.size() - i);
                    eventCallback = callback;
                }
                geckoBundle.putString(getAutofillSession().getUuid(iKeyAt), String.valueOf(charSequenceValueAt));
            }
            if (eventCallback != null) {
                eventCallback.sendSuccess(geckoBundle);
            }
        }

        public void setDelegate(Delegate delegate) {
            ThreadUtils.assertOnUiThread();
            this.mDelegate = delegate;
        }

        public Delegate getDelegate() {
            ThreadUtils.assertOnUiThread();
            return this.mDelegate;
        }

        public Session getAutofillSession() {
            ThreadUtils.assertOnUiThread();
            return this.mAutofillSession;
        }

        void addNode(GeckoBundle geckoBundle, EventCallback eventCallback) {
            boolean zIsEmpty = getAutofillSession().isEmpty();
            if (zIsEmpty) {
                getAutofillSession().clear();
            }
            Node nodeBuild = new Node.Builder(getAutofillSession(), geckoBundle).build();
            nodeBuild.setCallback(eventCallback);
            getAutofillSession().addNode(nodeBuild);
            maybeDispatch(zIsEmpty ? 0 : 3, nodeBuild);
        }

        private void maybeDispatch(int i, Node node) {
            Delegate delegate = this.mDelegate;
            if (delegate == null) {
                return;
            }
            delegate.onAutofill(this.mGeckoSession, i, node);
        }

        void commit(GeckoBundle geckoBundle) {
            if (getAutofillSession().isEmpty() || geckoBundle == null) {
                return;
            }
            maybeDispatch(1, getAutofillSession().getNode(getAutofillSession().getIdFromUuid(geckoBundle.getString("uuid"))));
        }

        void update(GeckoBundle geckoBundle) {
            if (getAutofillSession().isEmpty() || geckoBundle == null) {
                return;
            }
            int idFromUuid = getAutofillSession().getIdFromUuid(geckoBundle.getString("uuid"));
            Node node = getAutofillSession().getNode(idFromUuid);
            String string = geckoBundle.getString("value", "");
            if (node == null) {
                Log.d(LOGTAG, "could not find node " + idFromUuid);
            } else {
                node.setValue(string);
                maybeDispatch(5, node);
            }
        }

        void clear() {
            if (getAutofillSession().isEmpty()) {
                return;
            }
            getAutofillSession().clear();
            maybeDispatch(2, null);
        }

        void onFocusChanged(GeckoBundle geckoBundle) {
            int idFromUuid;
            int idFromUuid2;
            if (getAutofillSession().isEmpty()) {
                return;
            }
            int focusedId = getAutofillSession().getFocusedId();
            if (geckoBundle != null) {
                idFromUuid2 = getAutofillSession().getIdFromUuid(geckoBundle.getString("uuid"));
                idFromUuid = getAutofillSession().getIdFromUuid(geckoBundle.getString("rootUuid"));
            } else {
                idFromUuid = -1;
                idFromUuid2 = -1;
            }
            if (focusedId == idFromUuid2) {
                return;
            }
            getAutofillSession().setFocus(idFromUuid2, idFromUuid);
            if (focusedId != -1) {
                maybeDispatch(7, getAutofillSession().getNode(focusedId));
            }
            if (idFromUuid2 != -1) {
                maybeDispatch(6, getAutofillSession().getNode(idFromUuid2));
            }
        }

        static Rect getDummyAutofillRect(GeckoSession geckoSession, boolean z, View view) {
            Rect rect = new Rect();
            geckoSession.getSurfaceBounds(rect);
            if (z) {
                if (view == null) {
                    throw new IllegalArgumentException();
                }
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                rect.offset(iArr[0], iArr[1]);
            }
            return rect;
        }

        public void onActiveChanged(boolean z) {
            ThreadUtils.assertOnUiThread();
            int focusedId = getAutofillSession().getFocusedId();
            if (focusedId == -1) {
                return;
            }
            maybeDispatch(z ? 6 : 7, getAutofillSession().getNode(focusedId));
        }
    }
}
