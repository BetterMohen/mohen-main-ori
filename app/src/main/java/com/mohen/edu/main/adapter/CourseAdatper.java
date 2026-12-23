package com.mohen.edu.main.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.database.entity.NewCourse;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CourseAdatper extends BaseAdapter {
    private List<NewCourse> courses;
    private Context mContext;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public CourseAdatper(Context context, List<NewCourse> list) {
        this.mContext = context;
        this.courses = list;
    }

    public void updateData(List<NewCourse> list) {
        this.courses = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.courses.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.courses.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (view == null) {
            view = layoutInflaterFrom.inflate(R.layout.course_adapter_item, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvCourseName = (TextView) view.findViewById(R.id.tvCourseName);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvCourseName.setText(this.courses.get(i).getName());
        return view;
    }

    class ViewHolder {
        private TextView tvCourseName;

        ViewHolder() {
        }
    }
}
