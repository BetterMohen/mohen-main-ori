package com.mohen.edu.main.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.bean.SpaceUnitChildBean;
import com.mohen.edu.main.bean.SpaceUnitGroupBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ExpandListViewAdapter extends BaseExpandableListAdapter {
    private List<ArrayList<SpaceUnitChildBean>> childList;
    private Context context;
    private ArrayList<SpaceUnitGroupBean> parentList;

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i, int i2) {
        return true;
    }

    public ExpandListViewAdapter(Context context, List<ArrayList<SpaceUnitChildBean>> list, ArrayList<SpaceUnitGroupBean> arrayList) {
        this.context = context;
        this.childList = list;
        this.parentList = arrayList;
    }

    public void updateExpandListViewResource(List<ArrayList<SpaceUnitChildBean>> list, ArrayList<SpaceUnitGroupBean> arrayList) {
        this.childList = list;
        this.parentList = arrayList;
        notifyDataSetChanged();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.parentList.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        return this.childList.get(i).size();
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i) {
        return this.parentList.get(i);
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i, int i2) {
        return this.childList.get(i).get(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        ParentViewHolder parentViewHolder;
        if (view == null) {
            view = View.inflate(this.context, R.layout.expand_group_layout, null);
            parentViewHolder = new ParentViewHolder();
            parentViewHolder.tv = (TextView) view.findViewById(R.id.tvExpandGroupTitle);
            view.setTag(parentViewHolder);
        } else {
            parentViewHolder = (ParentViewHolder) view.getTag();
        }
        parentViewHolder.tv.setText(this.parentList.get(i).getTitle());
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        ChildViewHolder childViewHolder;
        if (view == null) {
            view = View.inflate(this.context, R.layout.expand_child_layout, null);
            childViewHolder = new ChildViewHolder();
            childViewHolder.tv = (TextView) view.findViewById(R.id.tvExpandChildTitle);
            view.setTag(childViewHolder);
        } else {
            childViewHolder = (ChildViewHolder) view.getTag();
        }
        childViewHolder.tv.setText(this.childList.get(i).get(i2).getFileName());
        return view;
    }

    public class ChildViewHolder {
        TextView tv;

        public ChildViewHolder() {
        }
    }

    public class ParentViewHolder {
        TextView tv;

        public ParentViewHolder() {
        }
    }
}
