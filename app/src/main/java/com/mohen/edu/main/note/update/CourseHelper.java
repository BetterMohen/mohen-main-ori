package com.mohen.edu.main.note.update;

import android.content.Context;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCourse;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CourseHelper {
    private static CourseHelper mHelper;
    private String curCourse;
    private Context mContext;
    private DbManager mManager;

    public CourseHelper(Context context) {
        this.mContext = context;
        this.mManager = DbManager.getInstance(context);
    }

    public static CourseHelper getInstance(Context context) {
        if (mHelper == null) {
            mHelper = new CourseHelper(context);
        }
        return mHelper;
    }

    public String getCurCourse() {
        return this.curCourse;
    }

    public void setCurCourse(String str) {
        this.curCourse = str;
    }

    public String getCourseId(String str) {
        List<NewCourse> courseList = this.mManager.getCourseList(this.mContext);
        String id = courseList.get(0).getId();
        for (int i = 0; i < courseList.size(); i++) {
            if (str.equalsIgnoreCase(courseList.get(i).getName())) {
                id = courseList.get(i).getId();
            }
        }
        return id;
    }
}
