package com.mohen.edu.main.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.adapter.CourseAdatper;
import com.mohen.edu.main.database.entity.NewCourse;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CourseChoiceDialog extends Dialog {
    private static CourseChoiceDialog mCustomProgressDialog;
    private List<NewCourse> courses;
    private ListView lvCourseList;
    private ChoiceCallback mChoiceCallback;
    private Context mContext;
    private CourseAdatper mCourseAdapter;

    public interface ChoiceCallback {
        void chooseCourse(String str);
    }

    private void updateView() {
    }

    public void setChoiceCallback(ChoiceCallback choiceCallback) {
        this.mChoiceCallback = choiceCallback;
    }

    public CourseChoiceDialog(Context context) {
        super(context);
    }

    public CourseChoiceDialog(Context context, int i) {
        super(context, i);
        this.mContext = context;
    }

    public static CourseChoiceDialog createDialog(Context context) {
        return createDialog(context, false);
    }

    public static CourseChoiceDialog createDialog(Context context, boolean z) {
        CourseChoiceDialog courseChoiceDialog = new CourseChoiceDialog(context, R.style.CustomDialog);
        mCustomProgressDialog = courseChoiceDialog;
        courseChoiceDialog.setContentView(R.layout.homework_course_dialog_layout);
        mCustomProgressDialog.getWindow().getAttributes().gravity = 53;
        mCustomProgressDialog.getWindow().getAttributes().x = 20;
        mCustomProgressDialog.getWindow().getAttributes().y = 100;
        mCustomProgressDialog.setCancelable(z);
        return mCustomProgressDialog;
    }

    public void initView() {
        this.lvCourseList = (ListView) mCustomProgressDialog.findViewById(R.id.lvCourseList);
        updateView();
        init();
    }

    private void init() {
        CourseAdatper courseAdatper = this.mCourseAdapter;
        if (courseAdatper == null) {
            CourseAdatper courseAdatper2 = new CourseAdatper(this.mContext, this.courses);
            this.mCourseAdapter = courseAdatper2;
            this.lvCourseList.setAdapter((ListAdapter) courseAdatper2);
        } else {
            courseAdatper.updateData(this.courses);
        }
        this.lvCourseList.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mohen.edu.main.view.CourseChoiceDialog.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                Log.d("johnson", "choose " + ((NewCourse) CourseChoiceDialog.this.courses.get(i)).getName());
                if (CourseChoiceDialog.this.mChoiceCallback != null) {
                    CourseChoiceDialog.this.mChoiceCallback.chooseCourse(((NewCourse) CourseChoiceDialog.this.courses.get(i)).getName());
                }
                CourseChoiceDialog.this.dismiss();
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.mohen.edu.main.view.CourseChoiceDialog.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
            }
        });
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (mCustomProgressDialog == null || z) {
            return;
        }
        dismiss();
    }

    public void setCourseData(List<NewCourse> list) {
        this.courses = list;
    }
}
