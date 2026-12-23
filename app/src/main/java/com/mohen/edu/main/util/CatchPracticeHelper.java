package com.mohen.edu.main.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.server.HttpService;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes2.dex */
public class CatchPracticeHelper {
    public static final int MAX_CATCH = 20;
    public static final int TYPE_ALL = 4;
    public static final int TYPE_CURRENT_DAY = 0;
    public static final int TYPE_LASTEST_MONTH = 2;
    public static final int TYPE_LASTEST_SIX_MONTH = 3;
    public static final int TYPE_LASTEST_WEEK = 1;
    private IHttpService iHttpService;
    private boolean isHomework;
    private CatchPracticeCallback mCallback;
    private Context mContext;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.util.CatchPracticeHelper.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                CatchPracticeHelper.this.mContext.unbindService(CatchPracticeHelper.this.conn);
            }
            CatchPracticeHelper.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                CatchPracticeHelper.this.iHttpService.registorCallback(CatchPracticeHelper.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CatchPracticeHelper.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.util.CatchPracticeHelper.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 21) {
                if (CatchPracticeHelper.this.mCallback != null) {
                    CatchPracticeHelper.this.mCallback.catchSuccess(str);
                }
            } else if (i == 117) {
                if (CatchPracticeHelper.this.mCallback != null) {
                    CatchPracticeHelper.this.mCallback.catchSuccess(str);
                }
            } else {
                if (i != 118 || CatchPracticeHelper.this.mCallback == null) {
                    return;
                }
                CatchPracticeHelper.this.mCallback.catchSuccess(str);
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 21) {
                if (CatchPracticeHelper.this.mCallback != null) {
                    CatchPracticeHelper.this.mCallback.catchFail(str);
                }
            } else if (i == 117) {
                if (CatchPracticeHelper.this.mCallback != null) {
                    CatchPracticeHelper.this.mCallback.catchFail(str);
                }
            } else {
                if (i != 118 || CatchPracticeHelper.this.mCallback == null) {
                    return;
                }
                CatchPracticeHelper.this.mCallback.catchFail(str);
            }
        }
    };

    public interface CatchPracticeCallback {
        void catchFail(String str);

        void catchSuccess(String str);
    }

    public CatchPracticeHelper(Context context, boolean z, CatchPracticeCallback catchPracticeCallback) {
        this.isHomework = true;
        this.mContext = context;
        this.isHomework = z;
        this.mCallback = catchPracticeCallback;
    }

    public void getPractice(int i, String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getMyDoc"));
        serviceIntent.putExtra("key", Configure.transferUrl(((BaseActivity) this.mContext).getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        if (this.isHomework) {
            serviceIntent.putExtra("type", Configure.transferUrl(LatexConstant.Num_4));
        } else {
            serviceIntent.putExtra("type", Configure.transferUrl(LatexConstant.Num_9));
        }
        serviceIntent.putExtra("top", "20");
        int iTransferDateOfYear = DateUtil.transferDateOfYear(Configure.getCurDate());
        if (i == 0) {
            serviceIntent.putExtra("date", Configure.transferUrl(iTransferDateOfYear + ""));
            if (this.isHomework) {
                serviceIntent.putExtra("flag", Configure.transferUrl("1"));
            } else {
                serviceIntent.putExtra("flag", Configure.transferUrl(LatexConstant.Num_0));
            }
            serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 21);
            this.mContext.bindService(serviceIntent, this.conn, 1);
            return;
        }
        if (i == 1) {
            serviceIntent.putExtra("date", Configure.transferUrl((iTransferDateOfYear - 7) + ""));
            serviceIntent.putExtra("len", Configure.transferUrl(LatexConstant.Num_7));
            if (this.isHomework) {
                serviceIntent.putExtra("flag", Configure.transferUrl("1"));
            } else {
                serviceIntent.putExtra("flag", Configure.transferUrl(LatexConstant.Num_0));
            }
            serviceIntent.putExtra("startID", str);
            serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 117);
            this.mContext.bindService(serviceIntent, this.conn, 1);
            return;
        }
        if (i == 2) {
            serviceIntent.putExtra("date", Configure.transferUrl((iTransferDateOfYear - 30) + ""));
            serviceIntent.putExtra("len", Configure.transferUrl("30"));
            if (this.isHomework) {
                serviceIntent.putExtra("flag", Configure.transferUrl("1"));
            } else {
                serviceIntent.putExtra("flag", Configure.transferUrl(LatexConstant.Num_0));
            }
            serviceIntent.putExtra("startID", str);
            serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 117);
            this.mContext.bindService(serviceIntent, this.conn, 1);
            return;
        }
        if (i != 3) {
            if (i != 4) {
                return;
            }
            if (this.isHomework) {
                serviceIntent.putExtra("flag", Configure.transferUrl("1"));
            } else {
                serviceIntent.putExtra("flag", Configure.transferUrl(LatexConstant.Num_0));
            }
            serviceIntent.putExtra("startID", str);
            serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 118);
            this.mContext.bindService(serviceIntent, this.conn, 1);
            return;
        }
        serviceIntent.putExtra("date", Configure.transferUrl((iTransferDateOfYear - 180) + ""));
        serviceIntent.putExtra("len", Configure.transferUrl("180"));
        if (this.isHomework) {
            serviceIntent.putExtra("flag", Configure.transferUrl("1"));
        } else {
            serviceIntent.putExtra("flag", Configure.transferUrl(LatexConstant.Num_0));
        }
        serviceIntent.putExtra("startID", str);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 117);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    public static void setListViewHeightBasedOnChildren(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return;
        }
        int measuredHeight = 0;
        for (int i = 0; i < adapter.getCount(); i++) {
            View view = adapter.getView(i, null, listView);
            view.measure(0, 0);
            measuredHeight += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = measuredHeight + (listView.getDividerHeight() * (adapter.getCount() - 1));
        listView.setLayoutParams(layoutParams);
    }
}
