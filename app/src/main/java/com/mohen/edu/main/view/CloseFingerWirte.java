package com.mohen.edu.main.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.ebensz.widget.inkEditor.InkContext;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;

/* JADX INFO: loaded from: classes2.dex */
public class CloseFingerWirte extends FrameLayout {
    private boolean isSolidWiser;

    public CloseFingerWirte(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isSolidWiser = false;
    }

    public CloseFingerWirte(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isSolidWiser = false;
    }

    public CloseFingerWirte(Context context) {
        super(context);
        this.isSolidWiser = false;
    }

    public void setWiserSolid(boolean z) {
        this.isSolidWiser = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Log.d("johnson", "event is " + motionEvent);
        if (motionEvent == null || motionEvent.getDevice() == null) {
            return false;
        }
        String name = motionEvent.getDevice().getName();
        Log.d("johnson", "device name is " + name + ", event tool type is " + motionEvent.getToolType(0));
        if (DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 37) {
            if (motionEvent.getToolType(0) == 1) {
                if (name.equalsIgnoreCase("gslX680")) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            }
        } else if (DevicesModel.getDeviceStyle() == 34) {
            if (motionEvent.getToolType(0) == 1) {
                name.equalsIgnoreCase("gslX680");
                return false;
            }
        } else {
            if (DevicesModel.getDeviceStyle() == -1) {
                return super.dispatchTouchEvent(motionEvent);
            }
            Log.d("johnson", "contain devices is " + DevicesModel.containDeviceName(name));
            if (!DevicesModel.containDeviceName(name)) {
                return false;
            }
            if (DevicesModel.getDeviceStyle() == 28 && motionEvent.getToolType(0) == 1) {
                return false;
            }
            if (DevicesModel.getDeviceStyle() == 8 && motionEvent.getToolType(0) == 1) {
                return false;
            }
            if (DevicesModel.getDeviceStyle() == 11 && motionEvent.getToolType(0) == 1) {
                return false;
            }
            if (DevicesModel.getDeviceStyle() == 23 && motionEvent.getToolType(0) == 1) {
                return false;
            }
        }
        if (MoHenApplication.moHenSelf.getFunctionSupportCapClean() && !this.isSolidWiser) {
            if (DevicesModel.isSupportInitLocus()) {
                if (motionEvent.getToolType(0) == 4 && !InkContext.getInstance().sw) {
                    InkContext.getInstance().setSw(true);
                } else if (motionEvent.getToolType(0) != 4 && InkContext.getInstance().sw) {
                    InkContext.getInstance().setSw(false);
                }
            }
            if (motionEvent.getToolType(0) == 4 && InkView.getMode() == InkInputMode.INKING) {
                InkView.setMode(InkInputMode.ERASING);
            } else if (motionEvent.getToolType(0) != 4 && InkView.getMode() == InkInputMode.ERASING) {
                InkView.setMode(InkInputMode.INKING);
            }
        }
        Log.d("johnson", "write here");
        return super.dispatchTouchEvent(motionEvent);
    }
}
