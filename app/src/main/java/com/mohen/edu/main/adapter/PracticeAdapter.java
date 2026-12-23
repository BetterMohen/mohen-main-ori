package com.mohen.edu.main.adapter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.NewInformationActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.NewInformationData;
import com.mohen.edu.main.practice.PracticeHelper;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.video.VideoPlayerActivity;
import com.mohen.practice.MoHenPractice;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PracticeAdapter extends BaseAdapter {
    public static final int MSG_BEGIN = 10;
    public static final int MSG_FAIL = 11;
    public static final int MSG_PDF_ACHIEVE = 16;
    public static final int MSG_PDF_BEGIN = 13;
    public static final int MSG_PDF_FAIL = 14;
    public static final int MSG_PDF_SUCCESS = 15;
    public static final int MSG_RESET_ALLOW_OPEN = 17;
    public static final int MSG_SUCCESS = 12;
    public static final int TYPE_PRACTICE = 0;
    public static final int TYPE_VIDEO = 1;
    private static boolean allowOpenPractice = true;
    private String curChoiceVideoContent;
    private IHttpService iHttpService;
    private List<NewInformationData> informations;
    private Context mContext;
    private LayoutInflater mInflater;
    private PracticeHelper mPracticeHelper;
    private String selectDate;
    private int type;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.adapter.PracticeAdapter.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 8) {
                MoHenApplication.moHenSelf.showToast(PracticeAdapter.this.mContext.getString(R.string.load_fail_note_bitmap));
                return;
            }
            if (message.what == 1) {
                MoHenApplication.moHenSelf.showToast(PracticeAdapter.this.mContext.getString(R.string.load_fail_practice_bitmap));
                return;
            }
            if (message.what == 10) {
                return;
            }
            if (message.what == 11) {
                ((NewInformationActivity) PracticeAdapter.this.mContext).hideProgress();
                MoHenApplication.moHenSelf.showToast("解析试题数据出现异常，请检查网络连接");
                return;
            }
            if (message.what == 12) {
                ((NewInformationActivity) PracticeAdapter.this.mContext).hideProgress();
                return;
            }
            if (message.what == 13) {
                return;
            }
            if (message.what == 14) {
                ((NewInformationActivity) PracticeAdapter.this.mContext).hideProgress();
                MoHenApplication.moHenSelf.showToast("解析试题数据出现异常，请检查网络连接");
            } else if (message.what == 15) {
                ((NewInformationActivity) PracticeAdapter.this.mContext).hideProgress();
            } else if (message.what == 16) {
                ((NewInformationActivity) PracticeAdapter.this.mContext).hideProgress();
            } else if (message.what == 17) {
                boolean unused = PracticeAdapter.allowOpenPractice = true;
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.adapter.PracticeAdapter.5
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                PracticeAdapter.this.mContext.unbindService(PracticeAdapter.this.conn);
            }
            PracticeAdapter.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                PracticeAdapter.this.iHttpService.registorCallback(PracticeAdapter.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            PracticeAdapter.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.adapter.PracticeAdapter.6
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 103) {
                return;
            }
            Log.d("johnson", "error message is " + str);
            MoHenApplication.moHenSelf.showToast("获取微课视频url错误" + str + "，请检查网络");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 103) {
                return;
            }
            Log.d("johnson", "success result is " + str);
            Intent intent = new Intent(PracticeAdapter.this.mContext, (Class<?>) VideoPlayerActivity.class);
            intent.putExtra("content", PracticeAdapter.this.curChoiceVideoContent);
            intent.putExtra("url", str);
            PracticeAdapter.this.mContext.startActivity(intent);
        }
    };

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public PracticeAdapter(Context context, List<NewInformationData> list, String str, int i) {
        this.type = 0;
        this.mContext = context;
        this.informations = list;
        this.selectDate = str;
        this.type = i;
    }

    public void updatePractices(List<NewInformationData> list) {
        this.informations = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.informations.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.informations.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (view == null) {
            view = layoutInflaterFrom.inflate(R.layout.adapter_new_information, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.rlPracticeListAll = (RelativeLayout) view.findViewById(R.id.rlPracticeListAll);
            viewHolder.ivCourseSign = (ImageView) view.findViewById(R.id.ivCourseSign);
            viewHolder.tvCourseName = (TextView) view.findViewById(R.id.tvCourseName);
            viewHolder.tvStatus = (TextView) view.findViewById(R.id.tvStatus);
            viewHolder.tvPracticeInfor = (TextView) view.findViewById(R.id.tvPracticeInfor);
            viewHolder.ivFirstOperation = (ImageView) view.findViewById(R.id.ivFirstOperation);
            viewHolder.ivSecondOperation = (ImageView) view.findViewById(R.id.ivSecondOperation);
            viewHolder.ivOpenVideo = (ImageView) view.findViewById(R.id.ivOpenVideo);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.ivCourseSign.setImageResource(getCourseSign(this.mContext, this.informations.get(i).getCourse()));
        viewHolder.tvCourseName.setText(this.informations.get(i).getCourse());
        viewHolder.tvPracticeInfor.setText(ContentParser.parserDetailName(this.informations.get(i).getContent()) + " " + ContentParser.parserDetailTime(this.informations.get(i).getContent()));
        if (ContentParser.parserSubmitAnswerExist(this.informations.get(i).getContent())) {
            if (ProtectedEyesUtils.getUIMode() != 0) {
                if (ProtectedEyesUtils.getUIMode() == 1) {
                    viewHolder.ivFirstOperation.setImageResource(R.drawable.list_look_btn_eyes);
                }
            } else {
                viewHolder.ivFirstOperation.setImageResource(R.drawable.list_look_btn);
            }
        } else if (ProtectedEyesUtils.getUIMode() != 0) {
            if (ProtectedEyesUtils.getUIMode() == 1) {
                viewHolder.ivFirstOperation.setImageResource(R.drawable.list_write_btn_eyes);
            }
        } else {
            viewHolder.ivFirstOperation.setImageResource(R.drawable.list_write_btn);
        }
        int i2 = this.type;
        if (i2 == 0) {
            viewHolder.ivFirstOperation.setVisibility(0);
            viewHolder.ivSecondOperation.setVisibility(0);
            viewHolder.ivOpenVideo.setVisibility(8);
        } else if (i2 == 1) {
            viewHolder.ivFirstOperation.setVisibility(8);
            viewHolder.ivSecondOperation.setVisibility(8);
            viewHolder.ivOpenVideo.setVisibility(0);
        }
        if (ContentParser.parserCorretExist(this.informations.get(i).getContent())) {
            viewHolder.ivSecondOperation.setVisibility(0);
        } else {
            viewHolder.ivSecondOperation.setVisibility(8);
        }
        if (ProtectedEyesUtils.getUIMode() != 0) {
            if (ProtectedEyesUtils.getUIMode() == 1) {
                viewHolder.rlPracticeListAll.setBackgroundResource(R.drawable.practice_list_background_eyes);
                viewHolder.ivSecondOperation.setImageResource(R.drawable.list_revamp_btn_eyes);
                viewHolder.ivOpenVideo.setImageResource(R.drawable.list_look_btn_eyes);
            }
        } else {
            viewHolder.rlPracticeListAll.setBackgroundResource(R.drawable.practice_list_background);
            viewHolder.ivSecondOperation.setImageResource(R.drawable.list_revamp_btn);
            viewHolder.ivOpenVideo.setImageResource(R.drawable.list_look_btn);
        }
        viewHolder.ivFirstOperation.setOnClickListener(new MyOnclickListener(this.informations.get(i)));
        viewHolder.ivSecondOperation.setOnClickListener(new MyOnclickListener(this.informations.get(i)));
        viewHolder.ivOpenVideo.setOnClickListener(new MyOnclickListener(this.informations.get(i)));
        return view;
    }

    class ViewHolder {
        private ImageView ivCourseSign;
        private ImageView ivFirstOperation;
        private ImageView ivOpenVideo;
        private ImageView ivSecondOperation;
        private RelativeLayout rlPracticeListAll;
        private TextView tvCourseName;
        private TextView tvPracticeInfor;
        private TextView tvStatus;

        ViewHolder() {
        }
    }

    private int getCourseSign(Context context, String str) {
        TypedArray typedArrayObtainTypedArray;
        String[] stringArray = context.getResources().getStringArray(R.array.course_array);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            typedArrayObtainTypedArray = context.getResources().obtainTypedArray(R.array.course_little_icon_array);
        } else {
            typedArrayObtainTypedArray = ProtectedEyesUtils.getUIMode() == 1 ? context.getResources().obtainTypedArray(R.array.course_little_icon_array_eyes) : null;
        }
        int length = typedArrayObtainTypedArray.length();
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = typedArrayObtainTypedArray.getResourceId(i, 0);
        }
        typedArrayObtainTypedArray.recycle();
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            if (str.equalsIgnoreCase(stringArray[i2])) {
                return iArr[i2];
            }
        }
        return ProtectedEyesUtils.getUIMode() == 0 ? R.drawable.list_default_icon : R.drawable.list_default_icon_eyes;
    }

    private class MyOnclickListener implements View.OnClickListener {
        private NewInformationData information;

        public MyOnclickListener(NewInformationData newInformationData) {
            this.information = newInformationData;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserInfo myInfo = ((BaseActivity) PracticeAdapter.this.mContext).getMyInfo();
            if (myInfo == null) {
                MoHenApplication.moHenSelf.executeLogout();
                return;
            }
            String content = this.information.getContent();
            if (view.getId() == R.id.ivFirstOperation) {
                try {
                    JSONObject jSONObject = new JSONObject(content);
                    int i = jSONObject.getInt("exttype");
                    int i2 = jSONObject.getInt("flag");
                    if (i == 25 && i2 == 0 && ContentParser.parserPracticeFormat(content) == 6) {
                        Log.d("johnson", "open pdf");
                        if (PracticeAdapter.allowOpenPractice) {
                            PracticeAdapter.setAllowOpenPractice(false);
                            PracticeAdapter.this.openPracticeModule(content);
                        } else {
                            Log.d("johnson", "forbidden this operation, exist open behaviour");
                        }
                    } else {
                        PracticeAdapter.this.mPracticeHelper = new PracticeHelper(PracticeAdapter.this.mContext, myInfo, content, 0, PracticeAdapter.this.selectDate);
                        PracticeAdapter.this.mPracticeHelper.openPractice();
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (view.getId() == R.id.ivSecondOperation) {
                try {
                    JSONObject jSONObject2 = new JSONObject(content);
                    int i3 = jSONObject2.getInt("exttype");
                    int i4 = jSONObject2.getInt("flag");
                    if (i3 == 25 && i4 == 0 && ContentParser.parserPracticeFormat(content) == 6) {
                        if (PracticeAdapter.allowOpenPractice) {
                            PracticeAdapter.setAllowOpenPractice(false);
                            PracticeAdapter.this.mHandler.sendEmptyMessageDelayed(17, 20000L);
                            PracticeAdapter.this.openPracticeModule(content);
                        } else {
                            Log.d("johnson", "forbidden this operation, exist open behaviour");
                        }
                    } else {
                        PracticeAdapter.this.mPracticeHelper = new PracticeHelper(PracticeAdapter.this.mContext, myInfo, content, 1, PracticeAdapter.this.selectDate);
                        PracticeAdapter.this.mPracticeHelper.openPractice();
                    }
                    return;
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (view.getId() == R.id.ivOpenVideo) {
                PracticeAdapter.this.parserVideoId(this.information.getContent());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openPracticeModule(String str) {
        MoHenApplication.hookWebView();
        UserInfo myInfo = ((BaseActivity) this.mContext).getMyInfo();
        MoHenPractice.init(this.mContext, 0, myInfo.getUserKey(), myInfo.getUserId(), ProtectedEyesUtils.getUIMode(), DevicesModel.getDeviceStyle(), MoHenApplication.moHenSelf.getFunctionHideCorrect(), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand());
        MoHenPractice.setDomain(MoHenApplication.moHenSelf.getVPNServerDomin()).setHeader(ImportantUrl.getActualAddressPreURL()).setCdnHeader(Configure.CDN_DOWNLOAD_URL);
        MoHenPractice.setSchoolName(myInfo.getUserSchool());
        MoHenPractice title = MoHenPractice.setUserName(myInfo.getUserName()).setTitle(this.mContext.getString(R.string.practice_mohen_title));
        Log.d("johnson", "userkey is " + myInfo.getUserKey() + ", userId is " + myInfo.getUserId());
        Log.d("johnson", "header is " + ImportantUrl.getActualAddressPreURL());
        Log.d("johnson", "cdn header is http://cdn.mo-hen.com/mhcdn/");
        Log.d("johnson", "school name is " + myInfo.getUserSchool() + ", user name is " + myInfo.getUserName());
        title.setProgressDialogCallback(new MoHenPractice.ProgressDialogCallback() { // from class: com.mohen.edu.main.adapter.PracticeAdapter.2
            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void setMessage(String str2) {
                ((BaseActivity) PracticeAdapter.this.mContext).showDialog(str2);
            }

            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void dialogDismiss() {
                ((BaseActivity) PracticeAdapter.this.mContext).dismissDialog();
            }
        });
        title.setPracticeTimeCallback(new MoHenPractice.PracticeTimeCallback() { // from class: com.mohen.edu.main.adapter.PracticeAdapter.3
            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void syncServerTimeFail(String str2) {
                MoHenApplication.moHenSelf.showToast("同步后台时间失败：" + str2);
            }

            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void openForbidForNotArriveTime() {
                MoHenApplication.moHenSelf.showToast("试题已下载，尚未到达设定的试题作答时间，请稍候打开试题");
                ((BaseActivity) PracticeAdapter.this.mContext).dismissDialog();
            }
        });
        title.setSubmitCallback(new MoHenPractice.SubmitSuccessCallback() { // from class: com.mohen.edu.main.adapter.PracticeAdapter.4
            @Override // com.mohen.practice.MoHenPractice.SubmitSuccessCallback
            public void submitSuccess(String str2, String str3) {
                try {
                    ((NewInformationActivity) PracticeAdapter.this.mContext).getNewestPracticeInfo();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        title.listenSubmitResult();
        title.downloadPDFByInfo(str);
        FileUtil.saveByteToFile(str.getBytes(), "/sdcard/mohen/practice/test.json");
    }

    public static boolean isAllowOpenPractice() {
        return allowOpenPractice;
    }

    public static void setAllowOpenPractice(boolean z) {
        allowOpenPractice = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parserVideoId(String str) {
        try {
            this.curChoiceVideoContent = str;
            getVideoUrl(new JSONObject(str).getJSONObject("examInfo").getString("third_id"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void getVideoUrl(String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Cloud"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getTaiWK"));
        serviceIntent.putExtra("key", Configure.transferUrl(((BaseActivity) this.mContext).getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(str));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 103);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }
}
