package com.mohen.edu.main;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HangAppsActivity extends BaseActivity {
    private static final String ACTION_REFRESH_APP = "com.hzlib.broadcast.action_refresh_app";
    private static final String TAG = "HangAppsActivity";
    private AppAdapter adapter;
    private GridView gridView;
    private TextView tvEmpty;
    private final List<AppInfo> appInfoList = new ArrayList();
    private final HashMap<String, ResolveInfo> resolveInfoMap = new HashMap<>();
    private final BroadcastReceiver appChangeReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.HangAppsActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            Log.d(HangAppsActivity.TAG, "onReceive action = " + action);
            if (HangAppsActivity.ACTION_REFRESH_APP.equals(action)) {
                HangAppsActivity.this.loadApps();
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_hang_apps);
        initViews();
        loadApps();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        registerReceiver(this.appChangeReceiver, new IntentFilter(ACTION_REFRESH_APP));
        Log.d(TAG, "appChangeReceiver registered");
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        try {
            unregisterReceiver(this.appChangeReceiver);
            Log.d(TAG, "appChangeReceiver unregistered");
        } catch (Exception unused) {
        }
    }

    private void initViews() {
        this.gridView = (GridView) findViewById(R.id.gridView);
        this.tvEmpty = (TextView) findViewById(R.id.tvEmpty);
        View viewFindViewById = findViewById(R.id.btnBack);
        AppAdapter appAdapter = new AppAdapter();
        this.adapter = appAdapter;
        this.gridView.setAdapter((ListAdapter) appAdapter);
        this.gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mohen.edu.main.HangAppsActivity.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                HangAppsActivity.this.launchApp(i);
            }
        });
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.HangAppsActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HangAppsActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadApps() {
        ArrayList<String> hatApps = getHatApps();
        if (hatApps == null || hatApps.isEmpty()) {
            this.tvEmpty.setVisibility(0);
            this.gridView.setVisibility(8);
            return;
        }
        PackageManager packageManager = getPackageManager();
        this.resolveInfoMap.clear();
        this.appInfoList.clear();
        for (String str : hatApps) {
            if (str != null && !str.trim().isEmpty()) {
                if (str.startsWith("com.mohen")) {
                    Log.d(TAG, "skip mohen app: " + str);
                } else if (str.equals("com.noahedu.knowledge") || str.startsWith("com.noahedu.knowledge.")) {
                    Log.d(TAG, "skip noahedu app: " + str);
                } else {
                    Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
                    if (launchIntentForPackage == null) {
                        Log.w(TAG, "no launch intent for " + str);
                    } else {
                        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(launchIntentForPackage, 0);
                        if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                            ResolveInfo resolveInfo = listQueryIntentActivities.get(0);
                            this.resolveInfoMap.put(str, resolveInfo);
                            AppInfo appInfo = new AppInfo();
                            appInfo.packageName = str;
                            appInfo.label = resolveInfo.loadLabel(packageManager).toString();
                            appInfo.icon = resolveInfo.loadIcon(packageManager);
                            this.appInfoList.add(appInfo);
                        }
                    }
                }
            }
        }
        if (this.appInfoList.isEmpty()) {
            this.tvEmpty.setVisibility(0);
            this.gridView.setVisibility(8);
        } else {
            this.tvEmpty.setVisibility(8);
            this.gridView.setVisibility(0);
            this.adapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchApp(int i) {
        if (i < 0 || i >= this.appInfoList.size()) {
            return;
        }
        AppInfo appInfo = this.appInfoList.get(i);
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(appInfo.packageName);
        if (launchIntentForPackage == null) {
            Toast.makeText(this, "无法启动 " + appInfo.label, 0).show();
            return;
        }
        launchIntentForPackage.addFlags(268435456);
        try {
            startActivity(launchIntentForPackage);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "启动失败：" + appInfo.label, 0).show();
        }
    }

    private ArrayList<String> getHatApps() {
        ArrayList<String> arrayList = new ArrayList<>();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = getContentResolver().query(Uri.parse("content://com.example.edcationcloud/desktop_applist"), null, null, null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(0);
                        if (string != null && !string.isEmpty()) {
                            arrayList.add(string);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "读取应用列表失败", 0).show();
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    private static class AppInfo {
        Drawable icon;
        String label;
        String packageName;

        private AppInfo() {
        }
    }

    private class AppAdapter extends BaseAdapter {
        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        private AppAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return HangAppsActivity.this.appInfoList.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return HangAppsActivity.this.appInfoList.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ViewHolder viewHolder;
            if (view == null) {
                view = LayoutInflater.from(HangAppsActivity.this).inflate(R.layout.item_hang_app, viewGroup, false);
                viewHolder = new ViewHolder();
                viewHolder.ivAppIcon = (ImageView) view.findViewById(R.id.ivAppIcon);
                viewHolder.tvAppName = (TextView) view.findViewById(R.id.tvAppName);
                view.setTag(viewHolder);
            } else {
                viewHolder = (ViewHolder) view.getTag();
            }
            AppInfo appInfo = (AppInfo) HangAppsActivity.this.appInfoList.get(i);
            if (appInfo.icon != null) {
                viewHolder.ivAppIcon.setImageDrawable(appInfo.icon);
            } else {
                viewHolder.ivAppIcon.setImageResource(android.R.drawable.sym_def_app_icon);
            }
            viewHolder.tvAppName.setText(appInfo.label);
            return view;
        }

        class ViewHolder {
            ImageView ivAppIcon;
            TextView tvAppName;

            ViewHolder() {
            }
        }
    }
}
