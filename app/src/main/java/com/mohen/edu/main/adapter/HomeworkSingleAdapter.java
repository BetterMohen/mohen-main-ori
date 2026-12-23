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
import android.widget.TextView;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.HomeworkActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.PracticeOfficialData;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.practice.MoHenPractice;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HomeworkSingleAdapter extends BaseAdapter {
    public static final int MSG_RESET_ALLOW_OPEN = 1;
    private static boolean allowOpenPractice = true;
    private List<PracticeOfficialData> data;
    private Context mContext;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.adapter.HomeworkSingleAdapter.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                HomeworkSingleAdapter.setAllowOpenPractice(true);
            }
        }
    };
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public HomeworkSingleAdapter(Context context, List<PracticeOfficialData> list) {
        this.mContext = context;
        this.data = list;
    }

    public void updateData(List<PracticeOfficialData> list) {
        this.data = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.data.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.data.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (view == null) {
            view = layoutInflaterFrom.inflate(R.layout.homework_single_adapter_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.ivCourseSign = (ImageView) view.findViewById(R.id.ivCourseSign);
            viewHolder.tvCourseName = (TextView) view.findViewById(R.id.tvCourseName);
            viewHolder.tvPracticeInfor = (TextView) view.findViewById(R.id.tvPracticeInfor);
            viewHolder.ivFirstOperation = (ImageView) view.findViewById(R.id.ivFirstOperation);
            viewHolder.ivSecondOperation = (ImageView) view.findViewById(R.id.ivSecondOperation);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.ivCourseSign.setImageResource(getCourseSign(this.mContext, this.data.get(i).getCourse()));
        viewHolder.tvCourseName.setText(this.data.get(i).getCourse());
        viewHolder.tvPracticeInfor.setText(ContentParser.parserDetailName(this.data.get(i).getContent()) + " " + ContentParser.parserDetailTime(this.data.get(i).getContent()));
        if (ContentParser.parserSubmitAnswerExist(this.data.get(i).getContent())) {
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
        viewHolder.ivFirstOperation.setVisibility(0);
        viewHolder.ivSecondOperation.setVisibility(0);
        if (ContentParser.parserCorretExist(this.data.get(i).getContent())) {
            viewHolder.ivSecondOperation.setVisibility(0);
        } else {
            viewHolder.ivSecondOperation.setVisibility(8);
        }
        if (ProtectedEyesUtils.getUIMode() != 0) {
            if (ProtectedEyesUtils.getUIMode() == 1) {
                viewHolder.ivSecondOperation.setImageResource(R.drawable.list_revamp_btn_eyes);
            }
        } else {
            viewHolder.ivSecondOperation.setImageResource(R.drawable.list_revamp_btn);
        }
        viewHolder.ivFirstOperation.setOnClickListener(new MyOnclickListener(this.data.get(i)));
        viewHolder.ivSecondOperation.setOnClickListener(new MyOnclickListener(this.data.get(i)));
        return view;
    }

    class ViewHolder {
        private ImageView ivCourseSign;
        private ImageView ivFirstOperation;
        private ImageView ivSecondOperation;
        private TextView tvCourseName;
        private TextView tvPracticeInfor;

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
        private PracticeOfficialData data;

        public MyOnclickListener(PracticeOfficialData practiceOfficialData) {
            this.data = practiceOfficialData;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((BaseActivity) HomeworkSingleAdapter.this.mContext).getMyInfo() == null) {
                MoHenApplication.moHenSelf.executeLogout();
                return;
            }
            String content = this.data.getContent();
            if (view.getId() == R.id.ivFirstOperation) {
                try {
                    new JSONObject(content);
                    if (HomeworkSingleAdapter.isAllowOpenPractice()) {
                        HomeworkSingleAdapter.setAllowOpenPractice(false);
                        HomeworkSingleAdapter.this.mHandler.sendEmptyMessageDelayed(1, 15000L);
                        HomeworkSingleAdapter.this.openPracticeModule(content);
                    } else {
                        Log.d("johnson", "forbidden this operation, exist open behaviour");
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (view.getId() == R.id.ivSecondOperation) {
                try {
                    new JSONObject(content);
                    if (HomeworkSingleAdapter.isAllowOpenPractice()) {
                        HomeworkSingleAdapter.setAllowOpenPractice(false);
                        HomeworkSingleAdapter.this.mHandler.sendEmptyMessageDelayed(1, 15000L);
                        HomeworkSingleAdapter.this.openPracticeModule(content);
                    } else {
                        Log.d("johnson", "forbidden this operation, exist open behaviour");
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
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
        title.setProgressDialogCallback(new MoHenPractice.ProgressDialogCallback() { // from class: com.mohen.edu.main.adapter.HomeworkSingleAdapter.2
            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void setMessage(String str2) {
                ((BaseActivity) HomeworkSingleAdapter.this.mContext).showDialog(str2);
            }

            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void dialogDismiss() {
                ((BaseActivity) HomeworkSingleAdapter.this.mContext).dismissDialog();
            }
        });
        title.setPracticeTimeCallback(new MoHenPractice.PracticeTimeCallback() { // from class: com.mohen.edu.main.adapter.HomeworkSingleAdapter.3
            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void syncServerTimeFail(String str2) {
                MoHenApplication.moHenSelf.showToast("同步后台时间失败：" + str2);
            }

            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void openForbidForNotArriveTime() {
                MoHenApplication.moHenSelf.showToast("试题已下载，尚未到达设定的试题作答时间，请稍候打开试题");
                ((BaseActivity) HomeworkSingleAdapter.this.mContext).dismissDialog();
            }
        });
        title.setSubmitCallback(new MoHenPractice.SubmitSuccessCallback() { // from class: com.mohen.edu.main.adapter.HomeworkSingleAdapter.4
            @Override // com.mohen.practice.MoHenPractice.SubmitSuccessCallback
            public void submitSuccess(String str2, String str3) {
                try {
                    ((HomeworkActivity) HomeworkSingleAdapter.this.mContext).updateMessageAfterSubmitSuccess(str2, str3);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        title.listenSubmitResult();
        title.downloadPDFByInfo(str);
    }

    public static boolean isAllowOpenPractice() {
        return allowOpenPractice;
    }

    public static void setAllowOpenPractice(boolean z) {
        allowOpenPractice = z;
    }
}
