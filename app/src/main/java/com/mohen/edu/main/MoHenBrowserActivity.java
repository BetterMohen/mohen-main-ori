package com.mohen.edu.main;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.mohen.edu.control.service.IMyAidlInterface;
import com.mohen.edu.main.adapter.MoHenBrowserAdapter;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.bean.MoHenBrowserEntity;
import java.util.ArrayList;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class MoHenBrowserActivity extends BaseActivity {
    private IMyAidlInterface iMyAidlInterface;
    private ListView lvList;
    private MoHenBrowserAdapter mAdapter;
    private ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.mohen.edu.main.MoHenBrowserActivity.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                MoHenBrowserActivity.this.mContext.unbindService(MoHenBrowserActivity.this.serviceConnection);
            }
            MoHenBrowserActivity.this.iMyAidlInterface = IMyAidlInterface.Stub.asInterface(iBinder);
            Log.d("johnson", "aidl sync bind service success");
            try {
                if (MoHenBrowserActivity.this.iMyAidlInterface != null) {
                    Log.d("johnson", "aidl sync will call syncCloudData");
                    MoHenBrowserActivity.this.iMyAidlInterface.syncCloudData();
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d("johnson", "aidl sync unbind service success");
            if (MoHenBrowserActivity.this.iMyAidlInterface != null) {
                MoHenBrowserActivity.this.iMyAidlInterface = null;
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_mohen_browser);
        this.lvList = (ListView) findViewById(R.id.lvList);
        init();
        bindControlService();
    }

    private void init() {
        try {
            ArrayList<MoHenBrowserEntity> arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(MoHenApplication.moHenSelf.getFunctionBrowser());
            int i = 0;
            while (i < jSONArray.length()) {
                MoHenBrowserEntity moHenBrowserEntity = new MoHenBrowserEntity();
                String string = jSONArray.getJSONObject(i).getString("name");
                String string2 = jSONArray.getJSONObject(i).getString("url");
                Log.d("johnson", "define name is " + string + ", url is " + string2);
                int i2 = i + 1;
                moHenBrowserEntity.setOrder(i2);
                moHenBrowserEntity.setName(string);
                moHenBrowserEntity.setUrl(string2);
                if (!jSONArray.getJSONObject(i).isNull("clsIds")) {
                    JSONArray jSONArray2 = jSONArray.getJSONObject(i).getJSONArray("clsIds");
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                        Log.d("johnson", "cls id is " + jSONArray2.getString(i3));
                        arrayList2.add(jSONArray2.getString(i3));
                    }
                    moHenBrowserEntity.setClsIds(arrayList2);
                }
                arrayList.add(moHenBrowserEntity);
                i = i2;
            }
            ArrayList arrayList3 = new ArrayList();
            for (MoHenBrowserEntity moHenBrowserEntity2 : arrayList) {
                if (moHenBrowserEntity2.getClsIds() == null || moHenBrowserEntity2.getClsIds().size() == 0) {
                    arrayList3.add(moHenBrowserEntity2);
                } else {
                    Log.d("johnson", "entity clsIds is " + moHenBrowserEntity2.getClsIds().toString() + ", my clsId is " + MoHenApplication.moHenSelf.getMyInfo().getUserClassId());
                    if (moHenBrowserEntity2.getClsIds().contains(MoHenApplication.moHenSelf.getMyInfo().getUserClassId())) {
                        arrayList3.add(moHenBrowserEntity2);
                    } else {
                        Log.d("johnson", "remove entity~");
                    }
                }
            }
            Log.d("johnson", "entity size is " + arrayList3.size());
            MoHenBrowserAdapter moHenBrowserAdapter = this.mAdapter;
            if (moHenBrowserAdapter == null) {
                MoHenBrowserAdapter moHenBrowserAdapter2 = new MoHenBrowserAdapter(this, arrayList3);
                this.mAdapter = moHenBrowserAdapter2;
                this.lvList.setAdapter((ListAdapter) moHenBrowserAdapter2);
                return;
            }
            moHenBrowserAdapter.updateData(arrayList3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void bindControlService() {
        Log.d("johnson", "aidl sync bind service");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.mohen.edu.control", "com.mohen.edu.control.service.RegisterReceiverService"));
        this.mContext.bindService(intent, this.serviceConnection, 1);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }
}
