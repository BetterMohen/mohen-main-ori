package com.mohen.edu.main.phone;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.UserPhoneInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PhoneMainActivity extends BaseActivity implements View.OnClickListener {
    private int applyCount = 0;
    private ListView lvPhoneItems;
    private ListView lvPhoneRecords;
    private DbManager mManager;
    private PermissionUtils mPermissionUtils;
    private PhoneHelper mPhoneHelper;
    private PhoneItemAdapter mPhoneItemAdapter;
    private PhoneRecordAdapter mPhoneRecordAdapter;
    private RelativeLayout rlEnterMessage;
    private RelativeLayout rlUpdate;

    static /* synthetic */ int access$308(PhoneMainActivity phoneMainActivity) {
        int i = phoneMainActivity.applyCount;
        phoneMainActivity.applyCount = i + 1;
        return i;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.phone_main_activity_layout);
        this.mManager = DbManager.getInstance(this);
        this.mPhoneHelper = new PhoneHelper(this);
        initView();
        loadData();
        this.mPhoneHelper.setPhoneUtilCallback(new PhoneHelper.PhoneUtilCallback() { // from class: com.mohen.edu.main.phone.PhoneMainActivity.1
            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void clearPhoneIccidInfo(boolean z, String str) {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void getIMEIAccountResult(boolean z, String str) {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void getMyPhoneICCID(boolean z, String str) {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void updatePhoneInfoFail(String str) {
                MoHenApplication.moHenSelf.showToast(str);
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void updatePhoneInfoSuccess() {
                PhoneMainActivity.this.loadData();
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void hasSetIMEI(boolean z, String str) {
                if (!z) {
                    PhoneMainActivity.this.showBindDialog();
                } else if (PhoneMainActivity.this.getMyInfo() != null) {
                    PhoneMainActivity.this.mPhoneHelper.updatePhoneInfos(PhoneMainActivity.this.getMyInfo().getUserKey(), MoHenApplication.moHenSelf.getSchoolId());
                }
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void setIMEIResult(boolean z, String str) {
                if (z) {
                    MoHenApplication.moHenSelf.showToast("绑定SIM卡成功");
                } else {
                    MoHenApplication.moHenSelf.showToast("绑定SIM卡失败：" + str);
                }
            }
        });
        init();
        Log.d("johnson", "isSystemExist two sim card is " + PhoneUtils.isTowSimCardExist(this));
        Log.d("johnson", "MainActivity iccid is " + PhoneUtils.getICCID(this));
    }

    private void initView() {
        this.lvPhoneItems = (ListView) findViewById(R.id.lvPhoneItems);
        this.lvPhoneRecords = (ListView) findViewById(R.id.lvPhontRecords);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rlUpdate);
        this.rlUpdate = relativeLayout;
        relativeLayout.setOnClickListener(this);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R.id.rlEnterMessage);
        this.rlEnterMessage = relativeLayout2;
        relativeLayout2.setOnClickListener(this);
        PermissionUtils permissionUtils = PermissionUtils.getInstance();
        this.mPermissionUtils = permissionUtils;
        permissionUtils.setPermissionCallback(new PermissionUtils.PermissionCallback() { // from class: com.mohen.edu.main.phone.PhoneMainActivity.2
            @Override // com.mohen.edu.main.phone.PermissionUtils.PermissionCallback
            public void permissionSuccess() {
                Log.d("johnson", "permission success");
            }

            @Override // com.mohen.edu.main.phone.PermissionUtils.PermissionCallback
            public void permissionFail() {
                Log.d("johnson", "permission fail");
                if (PhoneMainActivity.this.applyCount < 2) {
                    PhoneMainActivity.access$308(PhoneMainActivity.this);
                    PhoneMainActivity.this.mPermissionUtils.applyPermission(PhoneMainActivity.this);
                } else {
                    PhoneMainActivity.this.finish();
                }
            }
        });
        this.mPermissionUtils.applyPermission(this);
    }

    private void init() {
        if (!PhoneUtils.isSIMCardExist(this) || getMyInfo() == null) {
            return;
        }
        this.mPhoneHelper.checkHasSetImei(getMyInfo().getUserKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBindDialog() {
        new AlertDialog.Builder(this).setTitle("注意").setMessage("请确认这是您自己的电话卡，确认后点击‘绑定’，电话卡被绑定后不能修改").setCancelable(false).setNegativeButton("以后再说", new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.phone.PhoneMainActivity.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                PhoneMainActivity.this.dismissDialog();
            }
        }).setPositiveButton("绑定", new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.phone.PhoneMainActivity.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (PhoneMainActivity.this.mPhoneHelper == null || PhoneMainActivity.this.getMyInfo() == null) {
                    return;
                }
                PhoneMainActivity.this.mPhoneHelper.setSIMCardIMEIToAccount(PhoneMainActivity.this.getMyInfo().getUserKey(), PhoneUtils.getICCID(PhoneMainActivity.this));
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadData() {
        List<UserPhoneInfo> allUserPhones = this.mManager.getAllUserPhones(this, MoHenApplication.moHenSelf.getUserNumber(), 0);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < allUserPhones.size(); i++) {
            PhoneItem phoneItem = new PhoneItem();
            phoneItem.setName(allUserPhones.get(i).getWhiteCall());
            phoneItem.setNumber(allUserPhones.get(i).getWhiteNumber());
            arrayList.add(phoneItem);
        }
        PhoneItemAdapter phoneItemAdapter = this.mPhoneItemAdapter;
        if (phoneItemAdapter == null) {
            PhoneItemAdapter phoneItemAdapter2 = new PhoneItemAdapter(this, arrayList);
            this.mPhoneItemAdapter = phoneItemAdapter2;
            this.lvPhoneItems.setAdapter((ListAdapter) phoneItemAdapter2);
            return;
        }
        phoneItemAdapter.updateData(arrayList);
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.rlUpdate) {
            if (getMyInfo() != null) {
                this.mPhoneHelper.updatePhoneInfos(getMyInfo().getUserKey(), MoHenApplication.moHenSelf.getSchoolId());
            }
        } else if (view.getId() == R.id.rlEnterMessage) {
            PhoneUtils.openMessage(this);
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        List<PhoneRecord> callHistoryList = PhoneUtils.getCallHistoryList(null, getContentResolver(), this.mManager.getAllUserPhones(this, MoHenApplication.moHenSelf.getUserNumber(), 0));
        PhoneRecordAdapter phoneRecordAdapter = this.mPhoneRecordAdapter;
        if (phoneRecordAdapter == null) {
            PhoneRecordAdapter phoneRecordAdapter2 = new PhoneRecordAdapter(this, callHistoryList);
            this.mPhoneRecordAdapter = phoneRecordAdapter2;
            this.lvPhoneRecords.setAdapter((ListAdapter) phoneRecordAdapter2);
            return;
        }
        phoneRecordAdapter.updateData(callHistoryList);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        this.mPermissionUtils.onRequestPermissionsResult(i, strArr, iArr);
    }
}
