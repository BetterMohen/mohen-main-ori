package com.mohen.edu.main.core;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Handler;
import android.os.Message;
import com.mohen.edu.main.MyInforActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class OldDeviceInit {
    private Context mContext;
    private List<String> packageList = new ArrayList();
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.core.OldDeviceInit.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                try {
                    String str = (String) message.obj;
                    ContentValues contentValues = new ContentValues();
                    Cursor cursorQuery = OldDeviceInit.this.mContext.getContentResolver().query(MyInforActivity.URI_WHITE, null, "name=?", new String[]{str}, null);
                    if (cursorQuery == null || cursorQuery.getCount() == 0) {
                        contentValues.put("name", str);
                        contentValues.put("start_time", (Integer) 0);
                        OldDeviceInit.this.mContext.getContentResolver().insert(MyInforActivity.URI_WHITE, contentValues);
                    } else {
                        cursorQuery.close();
                    }
                    Intent intent = new Intent("android.intent.action.customer.Access_net_control");
                    intent.putExtra("customer.Install.appName", str);
                    OldDeviceInit.this.mContext.sendBroadcast(intent);
                    OldDeviceInit.this.packageList.remove(str);
                    if (OldDeviceInit.this.packageList.size() != 0) {
                        Message message2 = new Message();
                        message2.what = 0;
                        message2.obj = OldDeviceInit.this.packageList.get(0);
                        sendMessageDelayed(message2, 200L);
                        return;
                    }
                    Configure.setHasInitWhiteData(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    };

    public OldDeviceInit(Context context) {
        this.mContext = context;
        addDefaultWhitePackage();
    }

    public void init() {
        if (Configure.isHasInitWhiteData()) {
            return;
        }
        initWhiteData();
    }

    private void addDefaultWhitePackage() {
        this.packageList.add("com.mohen.edu.main");
        this.packageList.add("com.mohen.broadcast");
        this.packageList.add("com.wuhen.everyday.test");
        this.packageList.add("com.mohen.edu.store");
        this.packageList.add("com.mohen.edu.books");
        this.packageList.add("com.mohen.edu.apps2");
        this.packageList.add("com.mohen.edu.smicrovideo");
        this.packageList.add("com.mohen.edu.videoplayer");
        this.packageList.add("com.mohen.edu.learningcircle");
        this.packageList.add("com.mohen.thinkmap");
        this.packageList.add("com.mohen.collect.exercise");
        this.packageList.add("com.devil.remotecontroll");
        this.packageList.add("com.mohen.ClassAssistant");
    }

    private void initWhiteData() {
        if (DevicesModel.isControlSystem() || this.packageList.size() == 0) {
            return;
        }
        Message message = new Message();
        message.obj = this.packageList.get(0);
        message.what = 0;
        this.mHandler.sendMessageDelayed(message, 200L);
    }
}
