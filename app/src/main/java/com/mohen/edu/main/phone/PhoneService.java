package com.mohen.edu.main.phone;

import android.telecom.Call;
import android.telecom.InCallService;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class PhoneService extends InCallService {
    private Call.Callback callback = new Call.Callback() { // from class: com.mohen.edu.main.phone.PhoneService.1
        @Override // android.telecom.Call.Callback
        public void onStateChanged(Call call, int i) {
            super.onStateChanged(call, i);
            if (i == 4) {
                Log.e("wjjj", "通话中");
            } else {
                if (i != 7) {
                    return;
                }
                Log.e("wjjj", "通话结束");
            }
        }
    };

    @Override // android.telecom.InCallService
    public void onCallAdded(Call call) {
        byte b;
        super.onCallAdded(call);
        Log.d("johnson", "phone come in");
        call.registerCallback(this.callback);
        if (call.getState() == 2) {
            b = 0;
        } else {
            b = call.getState() == 9 ? (byte) 1 : (byte) -1;
        }
        if (b != -1) {
            call.getDetails().getHandle().getSchemeSpecificPart();
        }
    }

    @Override // android.telecom.InCallService
    public void onCallRemoved(Call call) {
        super.onCallRemoved(call);
        Log.d("johnson", "phone remove");
        call.unregisterCallback(this.callback);
    }
}
