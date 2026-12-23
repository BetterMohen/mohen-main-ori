package com.mohen.edu.main.wifisettings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.android.internal.widget.LinearLayoutManager;
import com.android.internal.widget.RecyclerView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.wifisettings.adapter.WifiListAdapter;
import com.mohen.edu.main.wifisettings.app.AppContants;
import com.mohen.edu.main.wifisettings.bean.WifiBean;
import com.mohen.edu.main.wifisettings.dialog.WifiLinkDialog;
import com.mohen.edu.main.wifisettings.utils.CollectionUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WifiDefineActivity extends AppCompatActivity {
    private static final String[] NEEDED_PERMISSIONS = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.CHANGE_NETWORK_STATE"};
    private static final int PERMISSION_REQUEST_CODE = 0;
    private static final String TAG = "MainActivity";
    private WifiListAdapter adapter;
    private boolean mHasPermission;
    ProgressBar pbWifiLoading;
    private RecyclerView recyclerWifiList;
    private WifiBroadcastReceiver wifiReceiver;
    List<WifiBean> realWifiList = new ArrayList();
    private int connectType = 0;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_wifi_define_layout);
        this.pbWifiLoading = (ProgressBar) findViewById(R.id.pb_wifi_loading);
        hidingProgressBar();
        boolean zCheckPermission = checkPermission();
        this.mHasPermission = zCheckPermission;
        if (!zCheckPermission) {
            requestPermission();
        }
        if (!WifiSupport.isOpenWifi(this) && !WifiSupport.openWifi(this)) {
            Toast.makeText(this, "WIFI处于关闭状态 打开wifi 获取wifi信息", 0).show();
        }
        initRecycler();
    }

    private void initRecycler() {
        this.recyclerWifiList = findViewById(R.id.recy_list_wifi);
        this.adapter = new WifiListAdapter(this, this.realWifiList);
        this.recyclerWifiList.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerWifiList.setAdapter(this.adapter);
        if (WifiSupport.isOpenWifi(this) && this.mHasPermission) {
            sortScaResult();
        } else {
            Toast.makeText(this, "WIFI处于关闭状态或权限获取失败", 0).show();
        }
        this.adapter.setOnItemClickListener(new WifiListAdapter.onItemClickListener() { // from class: com.mohen.edu.main.wifisettings.WifiDefineActivity.1
            @Override // com.mohen.edu.main.wifisettings.adapter.WifiListAdapter.onItemClickListener
            public void onItemClick(View view, int i, Object obj) {
                WifiBean wifiBean = WifiDefineActivity.this.realWifiList.get(i);
                if (wifiBean.getState().equals(AppContants.WIFI_STATE_UNCONNECT) || wifiBean.getState().equals(AppContants.WIFI_STATE_CONNECT)) {
                    if (WifiSupport.getWifiCipher(WifiDefineActivity.this.realWifiList.get(i).getCapabilities()) != WifiSupport.WifiCipherType.WIFICIPHER_NOPASS) {
                        WifiDefineActivity.this.noConfigurationWifi(i);
                        return;
                    }
                    WifiConfiguration wifiConfigurationIsExsits = WifiSupport.isExsits(wifiBean.getWifiName(), WifiDefineActivity.this);
                    if (wifiConfigurationIsExsits == null) {
                        WifiSupport.addNetWork(WifiSupport.createWifiConfig(wifiBean.getWifiName(), null, WifiSupport.WifiCipherType.WIFICIPHER_NOPASS), WifiDefineActivity.this);
                    } else {
                        WifiSupport.addNetWork(wifiConfigurationIsExsits, WifiDefineActivity.this);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void noConfigurationWifi(int i) {
        WifiLinkDialog wifiLinkDialog = new WifiLinkDialog(this, R.style.dialog_download, this.realWifiList.get(i).getWifiName(), this.realWifiList.get(i).getCapabilities());
        if (wifiLinkDialog.isShowing()) {
            return;
        }
        wifiLinkDialog.show();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.wifiReceiver = new WifiBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        registerReceiver(this.wifiReceiver, intentFilter);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        unregisterReceiver(this.wifiReceiver);
    }

    public class WifiBroadcastReceiver extends BroadcastReceiver {
        public WifiBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("wifi_state", 0);
                if (intExtra == 0) {
                    Log.d(WifiDefineActivity.TAG, "正在关闭");
                    return;
                }
                if (intExtra == 1) {
                    Log.d(WifiDefineActivity.TAG, "已经关闭");
                    Toast.makeText(WifiDefineActivity.this, "WIFI处于关闭状态", 0).show();
                    return;
                } else {
                    if (intExtra == 2) {
                        Log.d(WifiDefineActivity.TAG, "正在打开");
                        return;
                    }
                    if (intExtra == 3) {
                        Log.d(WifiDefineActivity.TAG, "已经打开");
                        WifiDefineActivity.this.sortScaResult();
                        return;
                    } else {
                        if (intExtra != 4) {
                            return;
                        }
                        Log.d(WifiDefineActivity.TAG, "未知状态");
                        return;
                    }
                }
            }
            if ("android.net.wifi.STATE_CHANGE".equals(intent.getAction())) {
                NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                Log.d(WifiDefineActivity.TAG, "--NetworkInfo--" + networkInfo.toString());
                if (NetworkInfo.State.DISCONNECTED == networkInfo.getState()) {
                    Log.d(WifiDefineActivity.TAG, "wifi没连接上");
                    WifiDefineActivity.this.hidingProgressBar();
                    for (int i = 0; i < WifiDefineActivity.this.realWifiList.size(); i++) {
                        WifiDefineActivity.this.realWifiList.get(i).setState(AppContants.WIFI_STATE_UNCONNECT);
                    }
                    WifiDefineActivity.this.adapter.notifyDataSetChanged();
                    return;
                }
                if (NetworkInfo.State.CONNECTED == networkInfo.getState()) {
                    Log.d(WifiDefineActivity.TAG, "wifi连接上了");
                    WifiDefineActivity.this.hidingProgressBar();
                    WifiInfo connectedWifiInfo = WifiSupport.getConnectedWifiInfo(WifiDefineActivity.this);
                    Toast.makeText(WifiDefineActivity.this, "wifi连接上了", 0).show();
                    WifiDefineActivity.this.connectType = 1;
                    WifiDefineActivity.this.wifiListSet(connectedWifiInfo.getSSID(), WifiDefineActivity.this.connectType);
                    return;
                }
                if (NetworkInfo.State.CONNECTING == networkInfo.getState()) {
                    Log.d(WifiDefineActivity.TAG, "wifi正在连接");
                    WifiDefineActivity.this.showProgressBar();
                    WifiInfo connectedWifiInfo2 = WifiSupport.getConnectedWifiInfo(WifiDefineActivity.this);
                    WifiDefineActivity.this.connectType = 2;
                    WifiDefineActivity.this.wifiListSet(connectedWifiInfo2.getSSID(), WifiDefineActivity.this.connectType);
                    return;
                }
                return;
            }
            if ("android.net.wifi.SCAN_RESULTS".equals(intent.getAction())) {
                Log.d(WifiDefineActivity.TAG, "网络列表变化了");
                WifiDefineActivity.this.wifiListChange();
            }
        }
    }

    public void wifiListChange() {
        sortScaResult();
        WifiInfo connectedWifiInfo = WifiSupport.getConnectedWifiInfo(this);
        if (connectedWifiInfo != null) {
            wifiListSet(connectedWifiInfo.getSSID(), this.connectType);
        }
    }

    public void wifiListSet(String str, int i) {
        WifiBean wifiBean = new WifiBean();
        if (CollectionUtils.isNullOrEmpty(this.realWifiList)) {
            return;
        }
        for (int i2 = 0; i2 < this.realWifiList.size(); i2++) {
            this.realWifiList.get(i2).setState(AppContants.WIFI_STATE_UNCONNECT);
        }
        Collections.sort(this.realWifiList);
        int i3 = -1;
        for (int i4 = 0; i4 < this.realWifiList.size(); i4++) {
            WifiBean wifiBean2 = this.realWifiList.get(i4);
            if (i3 == -1 && ("\"" + wifiBean2.getWifiName() + "\"").equals(str)) {
                wifiBean.setLevel(wifiBean2.getLevel());
                wifiBean.setWifiName(wifiBean2.getWifiName());
                wifiBean.setCapabilities(wifiBean2.getCapabilities());
                if (i == 1) {
                    wifiBean.setState(AppContants.WIFI_STATE_CONNECT);
                } else {
                    wifiBean.setState(AppContants.WIFI_STATE_ON_CONNECTING);
                }
                i3 = i4;
            }
        }
        if (i3 != -1) {
            this.realWifiList.remove(i3);
            this.realWifiList.add(0, wifiBean);
            this.adapter.notifyDataSetChanged();
        }
    }

    private boolean checkPermission() {
        for (String str : NEEDED_PERMISSIONS) {
            if (ActivityCompat.checkSelfPermission(this, str) != 0) {
                return false;
            }
        }
        return true;
    }

    private void requestPermission() {
        ActivityCompat.requestPermissions(this, NEEDED_PERMISSIONS, 0);
    }

    public void sortScaResult() {
        List<ScanResult> listNoSameName = WifiSupport.noSameName(WifiSupport.getWifiScanResult(this));
        this.realWifiList.clear();
        if (CollectionUtils.isNullOrEmpty(listNoSameName)) {
            return;
        }
        for (int i = 0; i < listNoSameName.size(); i++) {
            WifiBean wifiBean = new WifiBean();
            wifiBean.setWifiName(listNoSameName.get(i).SSID);
            wifiBean.setState(AppContants.WIFI_STATE_UNCONNECT);
            wifiBean.setCapabilities(listNoSameName.get(i).capabilities);
            wifiBean.setLevel(WifiSupport.getLevel(listNoSameName.get(i).level) + "");
            this.realWifiList.add(wifiBean);
            Collections.sort(this.realWifiList);
            this.adapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 0) {
            int length = iArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = true;
                    break;
                } else {
                    if (iArr[i2] != 0) {
                        z = false;
                        break;
                    }
                    i2++;
                }
            }
            if (z) {
                this.mHasPermission = true;
                if (WifiSupport.isOpenWifi(this) && this.mHasPermission) {
                    initRecycler();
                    return;
                } else {
                    Toast.makeText(this, "WIFI处于关闭状态或权限获取失败1111", 0).show();
                    return;
                }
            }
            this.mHasPermission = false;
            Toast.makeText(this, "获取权限失败", 0).show();
        }
    }

    public void showProgressBar() {
        this.pbWifiLoading.setVisibility(0);
    }

    public void hidingProgressBar() {
        this.pbWifiLoading.setVisibility(8);
    }
}
