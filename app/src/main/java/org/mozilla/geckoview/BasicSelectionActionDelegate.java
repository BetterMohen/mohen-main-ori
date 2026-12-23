package org.mozilla.geckoview;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import org.apache.http.protocol.HTTP;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BasicSelectionActionDelegate implements ActionMode.Callback, GeckoSession.SelectionActionDelegate {
    private static final String LOGTAG = "BasicSelectionAction";
    protected ActionMode mActionMode;
    protected final Activity mActivity;
    private boolean mExternalActionsEnabled;
    protected boolean mRepopulatedMenu;
    protected GeckoSession.SelectionActionDelegate.Selection mSelection;
    protected GeckoSession mSession;
    protected final Matrix mTempMatrix;
    protected final RectF mTempRect;
    protected final boolean mUseFloatingToolbar;
    protected static final String ACTION_PROCESS_TEXT = "android.intent.action.PROCESS_TEXT";
    private static final String[] FLOATING_TOOLBAR_ACTIONS = {GeckoSession.SelectionActionDelegate.ACTION_CUT, GeckoSession.SelectionActionDelegate.ACTION_COPY, GeckoSession.SelectionActionDelegate.ACTION_PASTE, GeckoSession.SelectionActionDelegate.ACTION_SELECT_ALL, ACTION_PROCESS_TEXT};
    private static final String[] FIXED_TOOLBAR_ACTIONS = {GeckoSession.SelectionActionDelegate.ACTION_SELECT_ALL, GeckoSession.SelectionActionDelegate.ACTION_CUT, GeckoSession.SelectionActionDelegate.ACTION_COPY, GeckoSession.SelectionActionDelegate.ACTION_PASTE};

    private class Callback2Wrapper extends ActionMode.Callback2 {
        private Callback2Wrapper() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return BasicSelectionActionDelegate.this.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return BasicSelectionActionDelegate.this.onPrepareActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return BasicSelectionActionDelegate.this.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            BasicSelectionActionDelegate.this.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback2
        public void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
            super.onGetContentRect(actionMode, view, rect);
            BasicSelectionActionDelegate.this.onGetContentRect(actionMode, view, rect);
        }
    }

    public BasicSelectionActionDelegate(Activity activity) {
        this(activity, Build.VERSION.SDK_INT >= 23);
    }

    public BasicSelectionActionDelegate(Activity activity, boolean z) {
        this.mTempMatrix = new Matrix();
        this.mTempRect = new RectF();
        this.mActivity = activity;
        this.mUseFloatingToolbar = z;
        this.mExternalActionsEnabled = true;
    }

    public void enableExternalActions(boolean z) {
        ThreadUtils.assertOnUiThread();
        this.mExternalActionsEnabled = z;
        ActionMode actionMode = this.mActionMode;
        if (actionMode != null) {
            actionMode.invalidate();
        }
    }

    public boolean areExternalActionsEnabled() {
        return this.mExternalActionsEnabled;
    }

    protected String[] getAllActions() {
        return this.mUseFloatingToolbar ? FLOATING_TOOLBAR_ACTIONS : FIXED_TOOLBAR_ACTIONS;
    }

    protected boolean isActionAvailable(String str) {
        GeckoSession.SelectionActionDelegate.Selection selection = this.mSelection;
        if (selection == null) {
            return false;
        }
        if (this.mExternalActionsEnabled && !selection.text.isEmpty() && ACTION_PROCESS_TEXT.equals(str)) {
            return this.mActivity.getPackageManager().resolveActivity(getProcessTextIntent(), 65536) != null;
        }
        return this.mSelection.isActionAvailable(str);
    }

    public boolean isActionAvailable() {
        if (this.mSelection == null) {
            return false;
        }
        return isActionAvailable(ACTION_PROCESS_TEXT) || !this.mSelection.availableActions.isEmpty();
    }

    protected void prepareAction(String str, MenuItem menuItem) {
        str.hashCode();
        switch (str) {
            case "org.mozilla.geckoview.CUT":
                menuItem.setTitle(R.string.cut);
                return;
            case "org.mozilla.geckoview.COPY":
                menuItem.setTitle(R.string.copy);
                return;
            case "android.intent.action.PROCESS_TEXT":
                throw new IllegalStateException("Unexpected action");
            case "org.mozilla.geckoview.PASTE":
                menuItem.setTitle(R.string.paste);
                return;
            case "org.mozilla.geckoview.SELECT_ALL":
                menuItem.setTitle(R.string.selectAll);
                return;
            default:
                return;
        }
    }

    protected boolean performAction(String str, MenuItem menuItem) {
        if (ACTION_PROCESS_TEXT.equals(str)) {
            try {
                this.mActivity.startActivity(menuItem.getIntent());
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e(LOGTAG, "Cannot perform action", e);
                return false;
            }
        }
        GeckoSession.SelectionActionDelegate.Selection selection = this.mSelection;
        if (selection == null) {
            return false;
        }
        selection.execute(str);
        if (GeckoSession.SelectionActionDelegate.ACTION_COPY.equals(str)) {
            if (this.mUseFloatingToolbar) {
                clearSelection();
            } else {
                this.mActionMode.finish();
            }
        }
        return true;
    }

    public GeckoSession.SelectionActionDelegate.Selection getSelection() {
        return this.mSelection;
    }

    public void clearSelection() {
        if (this.mSelection == null) {
            return;
        }
        if (isActionAvailable(GeckoSession.SelectionActionDelegate.ACTION_COLLAPSE_TO_END)) {
            this.mSelection.collapseToEnd();
        } else if (isActionAvailable(GeckoSession.SelectionActionDelegate.ACTION_UNSELECT)) {
            this.mSelection.unselect();
        } else {
            this.mSelection.hide();
        }
    }

    private Intent getProcessTextIntent() {
        Intent intent = new Intent(ACTION_PROCESS_TEXT);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setType(HTTP.PLAIN_TEXT_TYPE);
        intent.putExtra("android.intent.extra.PROCESS_TEXT", this.mSelection.text);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", true);
        return intent;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        ThreadUtils.assertOnUiThread();
        for (String str : getAllActions()) {
            if (isActionAvailable(str)) {
                if (this.mUseFloatingToolbar) {
                    return true;
                }
                if (Build.VERSION.SDK_INT != 22 && Build.VERSION.SDK_INT != 23) {
                    return true;
                }
                onPrepareActionMode(actionMode, menu);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        ThreadUtils.assertOnUiThread();
        String[] allActions = getAllActions();
        this.mRepopulatedMenu = menu.size() != 0;
        int i = 0;
        boolean z = false;
        while (i < allActions.length) {
            String str = allActions[i];
            int i2 = i + 1;
            if (ACTION_PROCESS_TEXT.equals(str)) {
                if (this.mExternalActionsEnabled && !this.mSelection.text.isEmpty()) {
                    menu.addIntentOptions(i2, i2, i2, this.mActivity.getComponentName(), null, getProcessTextIntent(), 0, null);
                } else if (menu.findItem(i2) != null) {
                    menu.removeGroup(i2);
                }
                z = true;
            } else if (isActionAvailable(str)) {
                if (menu.findItem(i2) == null) {
                    prepareAction(str, menu.add(0, i2, i2, ""));
                    z = true;
                }
            } else if (menu.findItem(i2) != null) {
                menu.removeItem(i2);
                z = true;
            }
            i = i2;
        }
        return z;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        ThreadUtils.assertOnUiThread();
        if (this.mRepopulatedMenu) {
            Menu menu = actionMode.getMenu();
            int size = menu.size();
            for (int i = 0; i < size; i++) {
                MenuItem item = menu.getItem(i);
                if (item == menuItem || (item.getItemId() == menuItem.getItemId() && item.getTitle().equals(menuItem.getTitle()))) {
                    menuItem = item;
                }
            }
            menuItem = null;
        }
        if (menuItem == null) {
            return false;
        }
        return performAction(getAllActions()[menuItem.getItemId() - 1], menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        ThreadUtils.assertOnUiThread();
        if (!this.mUseFloatingToolbar) {
            clearSelection();
        }
        this.mSession = null;
        this.mSelection = null;
        this.mActionMode = null;
    }

    public void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        ThreadUtils.assertOnUiThread();
        GeckoSession.SelectionActionDelegate.Selection selection = this.mSelection;
        if (selection == null || selection.clientRect == null) {
            return;
        }
        this.mSession.getClientToScreenMatrix(this.mTempMatrix);
        this.mTempMatrix.mapRect(this.mTempRect, this.mSelection.clientRect);
        this.mTempRect.roundOut(rect);
    }

    @Override // org.mozilla.geckoview.GeckoSession.SelectionActionDelegate
    public void onShowActionRequest(GeckoSession geckoSession, GeckoSession.SelectionActionDelegate.Selection selection) {
        ThreadUtils.assertOnUiThread();
        this.mSession = geckoSession;
        this.mSelection = selection;
        if (this.mActionMode != null) {
            if (isActionAvailable()) {
                this.mActionMode.invalidate();
                return;
            } else {
                this.mActionMode.finish();
                return;
            }
        }
        if (this.mUseFloatingToolbar) {
            this.mActionMode = this.mActivity.startActionMode(new Callback2Wrapper(), 1);
        } else {
            this.mActionMode = this.mActivity.startActionMode(this);
        }
    }

    @Override // org.mozilla.geckoview.GeckoSession.SelectionActionDelegate
    public void onHideAction(GeckoSession geckoSession, int i) {
        ThreadUtils.assertOnUiThread();
        ActionMode actionMode = this.mActionMode;
        if (actionMode == null) {
            return;
        }
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3) && this.mUseFloatingToolbar) {
                actionMode.finish();
                return;
            }
            return;
        }
        actionMode.finish();
    }
}
