package com.mohen.edu.main.adapter;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.PrintPracticeListActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.PracticeOfficialData;
import com.mohen.edu.main.practice.PracticeHelper;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.practice.MoHenPractice;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DynamicPracticeAdapter extends BaseAdapter {
    public static final int MSG_BEGIN = 0;
    public static final int MSG_FAIL = 1;
    public static final int MSG_PDF_ACHIEVE = 6;
    public static final int MSG_PDF_BEGIN = 3;
    public static final int MSG_PDF_FAIL = 4;
    public static final int MSG_PDF_SUCCESS = 5;
    public static final int MSG_SUCCESS = 2;
    private static boolean allowOpenPractice = true;
    private List<PracticeOfficialData> exams;
    private Context mContext;
    private DbManager mDbManager;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.adapter.DynamicPracticeAdapter.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                return;
            }
            if (message.what == 1) {
                ((PrintPracticeListActivity) DynamicPracticeAdapter.this.mContext).hideProgress();
                MoHenApplication.moHenSelf.showToast("解析试题数据出现异常，请检查网络连接");
                return;
            }
            if (message.what == 2) {
                ((PrintPracticeListActivity) DynamicPracticeAdapter.this.mContext).hideProgress();
                return;
            }
            if (message.what == 3) {
                return;
            }
            if (message.what == 4) {
                ((PrintPracticeListActivity) DynamicPracticeAdapter.this.mContext).hideProgress();
                MoHenApplication.moHenSelf.showToast("解析试题数据出现异常，请检查网络连接");
            } else if (message.what == 5) {
                ((PrintPracticeListActivity) DynamicPracticeAdapter.this.mContext).hideProgress();
            } else if (message.what == 6) {
                ((PrintPracticeListActivity) DynamicPracticeAdapter.this.mContext).hideProgress();
            }
        }
    };
    private LayoutInflater mInflater;
    private int type;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public DynamicPracticeAdapter(Context context, List<PracticeOfficialData> list, String str, int i) {
        this.mContext = context;
        this.exams = list;
        this.mDbManager = DbManager.getInstance(context);
        this.type = i;
    }

    public DynamicPracticeAdapter(Context context, List<PracticeOfficialData> list, int i) {
        this.mContext = context;
        this.exams = list;
        this.mDbManager = DbManager.getInstance(context);
        this.type = i;
    }

    public void updateData(List<PracticeOfficialData> list) {
        this.exams = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.exams.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.exams.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (view == null) {
            view = layoutInflaterFrom.inflate(R.layout.dynamic_practice_list_item, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.rlPracticeListAll = (RelativeLayout) view.findViewById(R.id.rlPracticeListAll);
            viewHolder.ivCourseSign = (ImageView) view.findViewById(R.id.ivCourseSign);
            viewHolder.tvCourseName = (TextView) view.findViewById(R.id.tvCourseName);
            viewHolder.tvPracticeInfor = (TextView) view.findViewById(R.id.tvPracticeInfor);
            viewHolder.tvTimeInfo = (TextView) view.findViewById(R.id.tvTimeInfo);
            viewHolder.ivFirstOperation = (ImageView) view.findViewById(R.id.ivFirstOperation);
            viewHolder.ivSecondOperation = (ImageView) view.findViewById(R.id.ivSecondOperation);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.ivCourseSign.setImageResource(getCourseSign(this.mContext, this.exams.get(i).getCourse()));
        viewHolder.tvCourseName.setText(this.exams.get(i).getCourse());
        viewHolder.tvPracticeInfor.setText(this.exams.get(i).getName());
        viewHolder.ivSecondOperation.setVisibility(8);
        if (PracticeHelper.getPracticeTimeInfo(this.exams.get(i).getContent()).equalsIgnoreCase("")) {
            viewHolder.tvTimeInfo.setVisibility(8);
        } else {
            viewHolder.tvTimeInfo.setVisibility(0);
            viewHolder.tvTimeInfo.setText("开始:" + PracticeHelper.getStartTimeInfo(this.exams.get(i).getContent()) + "   结束:" + PracticeHelper.getEndTimeInfo(this.exams.get(i).getContent()));
        }
        if (com.mohen.practice.cfg.PracticeHelper.isSubmitPractice(this.exams.get(i).getContent())) {
            if (ProtectedEyesUtils.getUIMode() != 0) {
                if (ProtectedEyesUtils.getUIMode() == 1) {
                    viewHolder.ivFirstOperation.setImageResource(R.drawable.practice_official_list_look_btn_eyes);
                }
            } else {
                viewHolder.ivFirstOperation.setImageResource(R.drawable.practice_official_list_look_btn);
            }
        } else if (ProtectedEyesUtils.getUIMode() != 0) {
            if (ProtectedEyesUtils.getUIMode() == 1) {
                viewHolder.ivFirstOperation.setImageResource(R.drawable.practice_official_list_write_btn_eyes);
            }
        } else {
            viewHolder.ivFirstOperation.setImageResource(R.drawable.practice_official_list_write_btn);
        }
        viewHolder.ivFirstOperation.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.adapter.DynamicPracticeAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (DynamicPracticeAdapter.this.type != 51) {
                    if (DynamicPracticeAdapter.this.type == 25) {
                        Log.d("johnson", "onClick allowOpenPractice is " + DynamicPracticeAdapter.allowOpenPractice);
                        DynamicPracticeAdapter dynamicPracticeAdapter = DynamicPracticeAdapter.this;
                        dynamicPracticeAdapter.openPracticeModule(((PracticeOfficialData) dynamicPracticeAdapter.exams.get(i)).getContent());
                        return;
                    }
                    return;
                }
                DynamicPracticeAdapter dynamicPracticeAdapter2 = DynamicPracticeAdapter.this;
                dynamicPracticeAdapter2.openPracticeModule(((PracticeOfficialData) dynamicPracticeAdapter2.exams.get(i)).getContent());
            }
        });
        return view;
    }

    class ViewHolder {
        private ImageView ivCourseSign;
        private ImageView ivFirstOperation;
        private ImageView ivSecondOperation;
        private RelativeLayout rlPracticeListAll;
        private TextView tvCourseName;
        private TextView tvPracticeInfor;
        private TextView tvTimeInfo;

        ViewHolder() {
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
        title.setProgressDialogCallback(new MoHenPractice.ProgressDialogCallback() { // from class: com.mohen.edu.main.adapter.DynamicPracticeAdapter.3
            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void setMessage(String str2) {
                ((BaseActivity) DynamicPracticeAdapter.this.mContext).showDialog(str2);
            }

            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void dialogDismiss() {
                ((BaseActivity) DynamicPracticeAdapter.this.mContext).dismissDialog();
            }
        });
        title.setPracticeTimeCallback(new MoHenPractice.PracticeTimeCallback() { // from class: com.mohen.edu.main.adapter.DynamicPracticeAdapter.4
            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void syncServerTimeFail(String str2) {
                MoHenApplication.moHenSelf.showToast("同步后台时间失败：" + str2);
            }

            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void openForbidForNotArriveTime() {
                MoHenApplication.moHenSelf.showToast("试题已下载，尚未到达设定的试题作答时间，请稍候打开试题");
                ((BaseActivity) DynamicPracticeAdapter.this.mContext).dismissDialog();
            }
        });
        title.setSubmitCallback(new MoHenPractice.SubmitSuccessCallback() { // from class: com.mohen.edu.main.adapter.DynamicPracticeAdapter.5
            @Override // com.mohen.practice.MoHenPractice.SubmitSuccessCallback
            public void submitSuccess(String str2, String str3) {
                Log.d("johnson", "practice submit success");
                try {
                    ((PrintPracticeListActivity) DynamicPracticeAdapter.this.mContext).getNewestPracticeInfo();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        title.listenSubmitResult();
        title.downloadPDFByInfo(str);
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

    public static boolean isAllowOpenPractice() {
        return allowOpenPractice;
    }

    public static void setAllowOpenPractice(boolean z) {
        allowOpenPractice = z;
    }
}
