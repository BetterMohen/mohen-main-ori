package com.mohen.edu.main.video;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.adapter.HomeworkAdapter;
import com.mohen.edu.main.adapter.PracticeAdapter;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.HomeworkDataEntity;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.PracticeOfficialData;
import com.mohen.edu.main.util.CatchPracticeHelper;
import com.mohen.edu.main.util.SyncServerTimeUtils;
import com.mohen.edu.main.view.CourseChoiceDialog;
import com.mohen.practice.cfg.PracticeHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NewVideoInfoActivity extends BaseActivity implements RadioGroup.OnCheckedChangeListener, View.OnClickListener {
    private List<NewCourse> courses;
    private RelativeLayout llCourseArea;
    private ListView lvConetnt;
    private CourseChoiceDialog mCourseChoice;
    private HomeworkAdapter mHomeworkAdapter;
    private DbManager mManager;
    private PracticeAdapter mPracticeAdapter;
    private RadioButton rbAll;
    private RadioButton rbMonth;
    private RadioButton rbSixMonth;
    private RadioButton rbWeek;
    private RadioGroup rgDateChoice;
    private TextView tvChooseCourse;
    private int curType = 1;
    private String curCourse = "";
    private List<PracticeOfficialData> curMessages = new ArrayList();
    private boolean curConditionEnd = true;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_new_video_info);
        initView();
        init();
    }

    private void initView() {
        this.lvConetnt = (ListView) findViewById(R.id.lvContent);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.rgDateChoice);
        this.rgDateChoice = radioGroup;
        radioGroup.setOnCheckedChangeListener(this);
        this.rbWeek = (RadioButton) findViewById(R.id.rbWeek);
        this.rbMonth = (RadioButton) findViewById(R.id.rbMonth);
        this.rbSixMonth = (RadioButton) findViewById(R.id.rbSixMonth);
        this.rbAll = (RadioButton) findViewById(R.id.rbAll);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.llCourseArea);
        this.llCourseArea = relativeLayout;
        relativeLayout.setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.tvChooseCourse);
        this.tvChooseCourse = textView;
        textView.setText(getString(R.string.course_title) + getString(R.string.all_course));
    }

    private void init() {
        this.curCourse = getString(R.string.all_course);
        DbManager dbManager = DbManager.getInstance(this);
        this.mManager = dbManager;
        this.courses = dbManager.getCourseList(this);
        listenListView();
        this.courses.add(0, new NewCourse("", getString(R.string.all_course), ""));
        CourseChoiceDialog courseChoiceDialogCreateDialog = CourseChoiceDialog.createDialog(this, true);
        this.mCourseChoice = courseChoiceDialogCreateDialog;
        courseChoiceDialogCreateDialog.setChoiceCallback(new CourseChoiceDialog.ChoiceCallback() { // from class: com.mohen.edu.main.video.NewVideoInfoActivity.1
            @Override // com.mohen.edu.main.view.CourseChoiceDialog.ChoiceCallback
            public void chooseCourse(String str) {
                NewVideoInfoActivity.this.tvChooseCourse.setText(NewVideoInfoActivity.this.getString(R.string.course_title) + str);
                NewVideoInfoActivity.this.curCourse = str;
                NewVideoInfoActivity newVideoInfoActivity = NewVideoInfoActivity.this;
                newVideoInfoActivity.notifyUpdateWhenCourseChanged(newVideoInfoActivity.curCourse);
            }
        });
        this.mCourseChoice.setCourseData(this.courses);
        this.mCourseChoice.initView();
        new SyncServerTimeUtils(this, new SyncServerTimeUtils.SyncCallback() { // from class: com.mohen.edu.main.video.NewVideoInfoActivity.2
            @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
            public void startGetServerTime() {
            }

            @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
            public void getServerTimeSuccess() {
                MoHenApplication.moHenSelf.showToast("同步时间成功");
                NewVideoInfoActivity.this.getPracticeData(1, "");
            }

            @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
            public void getServerTimeFail(String str) {
                MoHenApplication.moHenSelf.showToast("同步后台时间失败，使用平板日期加载试题");
                NewVideoInfoActivity.this.getPracticeData(1, "");
            }
        }).getServerTime(getMyInfo().getUserKey());
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    private void listenListView() {
        this.lvConetnt.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.mohen.edu.main.video.NewVideoInfoActivity.3
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                View childAt;
                if (i == 0) {
                    View childAt2 = NewVideoInfoActivity.this.lvConetnt.getChildAt(0);
                    if (childAt2 == null || childAt2.getTop() != 0) {
                        return;
                    }
                    Log.d("johnson", "##### 滚动到顶部 #####");
                    return;
                }
                if (i + i2 == i3 && (childAt = NewVideoInfoActivity.this.lvConetnt.getChildAt(NewVideoInfoActivity.this.lvConetnt.getChildCount() - 1)) != null && childAt.getBottom() == NewVideoInfoActivity.this.lvConetnt.getHeight()) {
                    Log.d("johnson", "##### 滚动到底部 ######");
                    NewVideoInfoActivity.this.scrollToEnd();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPracticeData(int i, String str) {
        setCurConditionEnd(false);
        new CatchPracticeHelper(this, false, new CatchPracticeHelper.CatchPracticeCallback() { // from class: com.mohen.edu.main.video.NewVideoInfoActivity.4
            @Override // com.mohen.edu.main.util.CatchPracticeHelper.CatchPracticeCallback
            public void catchSuccess(String str2) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    if (jSONArray.length() < 20) {
                        NewVideoInfoActivity.this.setCurConditionEnd(true);
                    } else {
                        NewVideoInfoActivity.this.setCurConditionEnd(false);
                    }
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        if (jSONArray.getJSONObject(i2).getInt("exttype") == 25) {
                            PracticeOfficialData practiceOfficialData = new PracticeOfficialData();
                            practiceOfficialData.setId(PracticeHelper.getPracticeId(jSONArray.getString(i2)));
                            practiceOfficialData.setName(jSONArray.getJSONObject(i2).getString("name"));
                            practiceOfficialData.setCourse(jSONArray.getJSONObject(i2).getString("extstr"));
                            practiceOfficialData.setUid(((BaseActivity) NewVideoInfoActivity.this.mContext).getMyInfo().getUserId());
                            practiceOfficialData.setContent(jSONArray.getJSONObject(i2).toString());
                            practiceOfficialData.setDate(jSONArray.getJSONObject(i2).getInt("uDate"));
                            practiceOfficialData.setType(25);
                            if (!NewVideoInfoActivity.this.isExistInMessages(practiceOfficialData)) {
                                NewVideoInfoActivity.this.curMessages.add(practiceOfficialData);
                            }
                        }
                    }
                    NewVideoInfoActivity.this.mManager.insertPracticeOfficialData(NewVideoInfoActivity.this.curMessages);
                    NewVideoInfoActivity.this.getPracticeSuccess(false);
                    NewVideoInfoActivity.this.dismissDialog();
                    if (NewVideoInfoActivity.this.curMessages.size() == 0) {
                        MoHenApplication.moHenSelf.showToast("未能查找到符合条件的试题数据");
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.util.CatchPracticeHelper.CatchPracticeCallback
            public void catchFail(String str2) {
                NewVideoInfoActivity.this.setCurConditionEnd(true);
                NewVideoInfoActivity.this.dismissDialog();
                MoHenApplication.moHenSelf.showToast("获取试题数据失败，加载本地试题数据：" + str2);
                int i2 = NewVideoInfoActivity.this.curType;
                if (i2 == 1) {
                    NewVideoInfoActivity newVideoInfoActivity = NewVideoInfoActivity.this;
                    newVideoInfoActivity.curMessages = newVideoInfoActivity.mManager.queryPracticeOfficialMessages(NewVideoInfoActivity.this.curType, NewVideoInfoActivity.this.getMyInfo().getUserId());
                } else if (i2 == 2) {
                    NewVideoInfoActivity newVideoInfoActivity2 = NewVideoInfoActivity.this;
                    newVideoInfoActivity2.curMessages = newVideoInfoActivity2.mManager.queryPracticeOfficialMessages(NewVideoInfoActivity.this.curType, NewVideoInfoActivity.this.getMyInfo().getUserId());
                } else if (i2 == 3) {
                    NewVideoInfoActivity newVideoInfoActivity3 = NewVideoInfoActivity.this;
                    newVideoInfoActivity3.curMessages = newVideoInfoActivity3.mManager.queryPracticeOfficialMessages(NewVideoInfoActivity.this.curType, NewVideoInfoActivity.this.getMyInfo().getUserId());
                } else if (i2 == 4) {
                    NewVideoInfoActivity newVideoInfoActivity4 = NewVideoInfoActivity.this;
                    newVideoInfoActivity4.curMessages = newVideoInfoActivity4.mManager.queryPracticeOfficialMessages(NewVideoInfoActivity.this.curType, NewVideoInfoActivity.this.getMyInfo().getUserId());
                }
                NewVideoInfoActivity.this.getPracticeSuccess(false);
            }
        }).getPractice(i, str);
        showDialog("正在获取发布的微课信息，请稍候...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPracticeSuccess(boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.curMessages.size(); i++) {
            if (this.curCourse.equalsIgnoreCase(getString(R.string.all_course))) {
                if (!existDate(arrayList, this.curMessages.get(i).getDate())) {
                    arrayList.add(Integer.valueOf(this.curMessages.get(i).getDate()));
                }
            } else if (!existDate(arrayList, this.curMessages.get(i).getDate()) && this.curMessages.get(i).getCourse().equalsIgnoreCase(this.curCourse)) {
                arrayList.add(Integer.valueOf(this.curMessages.get(i).getDate()));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < this.curMessages.size(); i3++) {
                if (this.curCourse.equalsIgnoreCase(getString(R.string.all_course))) {
                    if (arrayList.get(i2).intValue() == this.curMessages.get(i3).getDate()) {
                        arrayList3.add(this.curMessages.get(i3));
                    }
                } else if (arrayList.get(i2).intValue() == this.curMessages.get(i3).getDate() && this.curCourse.equalsIgnoreCase(this.curMessages.get(i3).getCourse())) {
                    arrayList3.add(this.curMessages.get(i3));
                }
            }
            arrayList2.add(new HomeworkDataEntity(arrayList.get(i2).intValue(), arrayList3));
        }
        if (z) {
            if (this.mHomeworkAdapter == null) {
                this.mHomeworkAdapter = new HomeworkAdapter(this, arrayList2);
            }
            this.lvConetnt.setAdapter((ListAdapter) this.mHomeworkAdapter);
            return;
        }
        updateHomeworkAdapter(arrayList2);
    }

    private void updateHomeworkAdapter(List<HomeworkDataEntity> list) {
        HomeworkAdapter homeworkAdapter = this.mHomeworkAdapter;
        if (homeworkAdapter == null) {
            HomeworkAdapter homeworkAdapter2 = new HomeworkAdapter(this, list);
            this.mHomeworkAdapter = homeworkAdapter2;
            this.lvConetnt.setAdapter((ListAdapter) homeworkAdapter2);
            return;
        }
        homeworkAdapter.updateData(list);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        this.curMessages.clear();
        setCurConditionEnd(true);
        this.curCourse = getString(R.string.all_course);
        this.tvChooseCourse.setText(getString(R.string.course_title) + this.curCourse);
        switch (i) {
            case R.id.rbAll /* 2131231711 */:
                this.curType = 4;
                getPracticeData(4, "");
                break;
            case R.id.rbMonth /* 2131231735 */:
                this.curType = 2;
                getPracticeData(2, "");
                break;
            case R.id.rbSixMonth /* 2131231746 */:
                this.curType = 3;
                getPracticeData(3, "");
                break;
            case R.id.rbWeek /* 2131231752 */:
                this.curType = 1;
                getPracticeData(1, "");
                break;
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() != R.id.llCourseArea) {
            return;
        }
        this.mCourseChoice.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyUpdateWhenCourseChanged(String str) {
        if (str.equalsIgnoreCase(getString(R.string.all_course))) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.curMessages.size(); i++) {
                if (!existDate(arrayList, this.curMessages.get(i).getDate())) {
                    arrayList.add(Integer.valueOf(this.curMessages.get(i).getDate()));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ArrayList arrayList3 = new ArrayList();
                for (int i3 = 0; i3 < this.curMessages.size(); i3++) {
                    if (arrayList.get(i2).intValue() == this.curMessages.get(i3).getDate()) {
                        arrayList3.add(this.curMessages.get(i3));
                    }
                }
                arrayList2.add(new HomeworkDataEntity(arrayList.get(i2).intValue(), arrayList3));
            }
            updateHomeworkAdapter(arrayList2);
            arrayList.clear();
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i4 = 0; i4 < this.curMessages.size(); i4++) {
            if (this.curMessages.get(i4).getCourse().equalsIgnoreCase(str)) {
                arrayList4.add(this.curMessages.get(i4));
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
            if (!existDate(arrayList5, ((PracticeOfficialData) arrayList4.get(i5)).getDate())) {
                arrayList5.add(Integer.valueOf(((PracticeOfficialData) arrayList4.get(i5)).getDate()));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ArrayList arrayList7 = new ArrayList();
            for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                if (arrayList5.get(i6).intValue() == ((PracticeOfficialData) arrayList4.get(i7)).getDate()) {
                    arrayList7.add((PracticeOfficialData) arrayList4.get(i7));
                }
            }
            arrayList6.add(new HomeworkDataEntity(arrayList5.get(i6).intValue(), arrayList7));
        }
        updateHomeworkAdapter(arrayList6);
        arrayList4.clear();
        arrayList5.clear();
    }

    public void updateMessageAfterSubmitSuccess(String str, String str2) {
        for (int i = 0; i < this.curMessages.size(); i++) {
            try {
                if (this.curMessages.get(i).getId().equalsIgnoreCase(str)) {
                    JSONObject jSONObject = new JSONObject(this.curMessages.get(i).getContent());
                    jSONObject.put(ServerConfigInfo.CONFIG_DESC, new JSONObject(str2));
                    PracticeOfficialData practiceOfficialData = this.curMessages.get(i);
                    practiceOfficialData.setContent(jSONObject.toString());
                    this.curMessages.set(i, practiceOfficialData);
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return;
            }
        }
        getPracticeSuccess(true);
    }

    private boolean existDate(List<Integer> list, int i) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2).intValue() == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isExistInMessages(PracticeOfficialData practiceOfficialData) {
        Iterator<PracticeOfficialData> it = this.curMessages.iterator();
        while (it.hasNext()) {
            if (it.next().getId().equalsIgnoreCase(practiceOfficialData.getId())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollToEnd() {
        if (isCurConditionEnd()) {
            return;
        }
        int i = this.curType;
        List<PracticeOfficialData> list = this.curMessages;
        getPracticeData(i, list.get(list.size() - 1).getId());
    }

    public boolean isCurConditionEnd() {
        return this.curConditionEnd;
    }

    public void setCurConditionEnd(boolean z) {
        this.curConditionEnd = z;
    }
}
