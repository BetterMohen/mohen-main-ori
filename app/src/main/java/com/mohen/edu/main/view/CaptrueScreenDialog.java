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
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.NewCourse;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CaptrueScreenDialog extends Dialog {
    private static CaptrueScreenDialog mCurstomDialog;
    private List<NewCourse> courses;
    private ListView lvList;
    private CaptureScreenDialogCallback mCallback;
    private Context mContext;
    private CourseAdatper mCourseAdapter;

    public interface CaptureScreenDialogCallback {
        void setInCourse(NewCourse newCourse);
    }

    private void updateView() {
    }

    public void setCaptureScreenDialogCallback(CaptureScreenDialogCallback captureScreenDialogCallback) {
        this.mCallback = captureScreenDialogCallback;
    }

    public CaptrueScreenDialog(Context context, List<NewCourse> list) {
        super(context);
        this.courses = list;
    }

    public CaptrueScreenDialog(Context context, int i) {
        super(context, i);
        this.mContext = context;
    }

    public static CaptrueScreenDialog createDialog(Context context) {
        return createDialog(context, false);
    }

    public static CaptrueScreenDialog createDialog(Context context, boolean z) {
        CaptrueScreenDialog captrueScreenDialog = new CaptrueScreenDialog(context, R.style.CustomDialog);
        mCurstomDialog = captrueScreenDialog;
        captrueScreenDialog.setContentView(R.layout.capture_screen_dialog_layout);
        mCurstomDialog.getWindow().getAttributes().gravity = 17;
        mCurstomDialog.getWindow().getAttributes().width = MoHenApplication.moHenSelf.getWidth() / 4;
        mCurstomDialog.setCancelable(z);
        return mCurstomDialog;
    }

    public void initView() {
        this.lvList = (ListView) mCurstomDialog.findViewById(R.id.lvList);
        updateView();
        init();
    }

    private void init() {
        CourseAdatper courseAdatper = this.mCourseAdapter;
        if (courseAdatper == null) {
            CourseAdatper courseAdatper2 = new CourseAdatper(this.mContext, this.courses);
            this.mCourseAdapter = courseAdatper2;
            this.lvList.setAdapter((ListAdapter) courseAdatper2);
        } else {
            courseAdatper.updateData(this.courses);
        }
        this.lvList.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mohen.edu.main.view.CaptrueScreenDialog.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                Log.d("johnson", "choose " + ((NewCourse) CaptrueScreenDialog.this.courses.get(i)).getName());
                if (CaptrueScreenDialog.this.mCallback != null) {
                    CaptrueScreenDialog.this.mCallback.setInCourse((NewCourse) CaptrueScreenDialog.this.courses.get(i));
                }
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.mohen.edu.main.view.CaptrueScreenDialog.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
            }
        });
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (mCurstomDialog == null || z) {
            return;
        }
        dismiss();
    }

    public void setCourseList(List<NewCourse> list) {
        this.courses = list;
    }
}
