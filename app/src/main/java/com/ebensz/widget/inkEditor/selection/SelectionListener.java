package com.ebensz.widget.inkEditor.selection;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class SelectionListener implements View.OnTouchListener {
    static final boolean TIMING_DRAW = false;
    static final boolean TIMING_MOUSE = false;
    static final boolean TRACE_MOUSE = false;
    private InkCanvas mCanvas;
    private Selection selection;
    private SelectionInfoManager selectionManager;
    long startTime;
    private String stylus;
    private boolean mShiftDown = false;
    private boolean mAltDown = false;

    public SelectionListener(Selection selection) {
        BufferedReader bufferedReader;
        String line = null;
        this.stylus = null;
        this.selection = selection;
        InkCanvas inkCanvas = selection.svgCanvas;
        this.mCanvas = inkCanvas;
        this.selectionManager = inkCanvas.mSvgEditor.getInkContext().getSelectionManager();
        File file = new File("/system/etc/stylus.prop");
        if (file.exists() && file.isFile()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                bufferedReader = null;
            }
            if (bufferedReader != null) {
                try {
                    line = bufferedReader.readLine();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                if (line != null && line.length() > 5) {
                    this.stylus = line.substring(5).trim();
                }
                try {
                    bufferedReader.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        String str;
        if (InkContext.getInstance().listener != null) {
            InkContext.getInstance().listener.beforenWrite();
        }
        if (this.mCanvas.getSvgBrowser() == null) {
            return false;
        }
        if (!InkContext.getInstance().isHw() && !InkContext.getInstance().isSw() && (str = this.stylus) != null && !str.equals(motionEvent.getDevice().getName())) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            return mousePressed(motionEvent);
        }
        if (action == 1) {
            return mouseReleased(motionEvent);
        }
        if (action != 2) {
            return false;
        }
        return mouseDragged(motionEvent);
    }

    public boolean mousePressed(MotionEvent motionEvent) {
        if (this.selectionManager.getSelectionMode() != 0) {
            int i = this.selection.mSelectionSubMode;
            int metaState = motionEvent.getMetaState();
            this.mShiftDown = (metaState & 1) != 0;
            boolean z = (metaState & 2) != 0;
            this.mAltDown = z;
            if (z || InkContext.getInstance().isSw()) {
                Log.d("JASON", String.valueOf(InkContext.getInstance().isSw()));
                if (i == 0) {
                    this.selection.erasingAction(motionEvent, 0);
                }
            } else if (this.mShiftDown) {
                this.selection.handleSelectionZone(motionEvent.getX(), motionEvent.getY(), 0, true);
            } else if (i == 0) {
                this.selection.drawingAction(motionEvent, 0);
            } else {
                this.selection.doAction(motionEvent.getX(), motionEvent.getY());
            }
        }
        return true;
    }

    public boolean mouseDragged(MotionEvent motionEvent) {
        if (this.selectionManager.getSelectionMode() != 0) {
            int i = this.selection.mSelectionSubMode;
            if (this.mAltDown || InkContext.getInstance().isSw()) {
                Log.d("JASON", String.valueOf(InkContext.getInstance().isSw()));
                if (i == 0) {
                    this.selection.erasingAction(motionEvent, 2);
                }
            } else if (this.mShiftDown) {
                this.selection.handleSelectionZone(motionEvent.getX(), motionEvent.getY(), 2, true);
            } else if (i == 0) {
                this.selection.drawingAction(motionEvent, 2);
            } else {
                this.selection.doAction(motionEvent.getX(), motionEvent.getY());
            }
        }
        return true;
    }

    public boolean mouseReleased(MotionEvent motionEvent) {
        SelectionItem selectionItem;
        if (this.selectionManager.getSelectionMode() == 0) {
            return true;
        }
        int i = this.selection.mSelectionSubMode;
        if (this.mAltDown || InkContext.getInstance().isSw()) {
            Log.d("JASON", String.valueOf(InkContext.getInstance().isSw()));
            if (i != 0) {
                return true;
            }
            this.selection.erasingAction(motionEvent, 1);
            return true;
        }
        if (this.mShiftDown) {
            this.selection.handleSelectionZone(motionEvent.getX(), motionEvent.getY(), 1, true);
            return true;
        }
        if (i == 0) {
            return this.selection.drawingAction(motionEvent, 1);
        }
        if (i == 1) {
            this.selection.resetMutiSelection();
            this.selection.setSelection(motionEvent.getX(), motionEvent.getY(), false);
            return true;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        SelectionItem currentSelectionItem = this.selection.getCurrentSelectionItem();
        if (!this.selection.validateAction(x, y)) {
            this.selection.setSelection(x, y, false);
        }
        if (currentSelectionItem == null || currentSelectionItem.mPosition != 7 || (selectionItem = this.selection.getSelectionItem(motionEvent.getX(), motionEvent.getY())) == null || selectionItem.mPosition != 7) {
            return true;
        }
        this.selection.erasingSelections();
        return true;
    }
}
