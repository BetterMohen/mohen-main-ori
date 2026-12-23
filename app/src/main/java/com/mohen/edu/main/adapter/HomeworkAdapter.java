package com.mohen.edu.main.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.database.entity.HomeworkDataEntity;
import com.mohen.edu.main.util.CatchPracticeHelper;
import com.mohen.edu.main.util.DateUtil;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HomeworkAdapter extends BaseAdapter {
    private List<HomeworkDataEntity> data;
    private Context mContext;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public HomeworkAdapter(Context context, List<HomeworkDataEntity> list) {
        this.mContext = context;
        this.data = list;
    }

    public void updateData(List<HomeworkDataEntity> list) {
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
            view = layoutInflaterFrom.inflate(R.layout.homework_adapter_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvDate = (TextView) view.findViewById(R.id.tvDate);
            viewHolder.lvItems = (ListView) view.findViewById(R.id.lvItems);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvDate.setText(DateUtil.transferDateString(this.data.get(i).getDate()));
        viewHolder.lvItems.setAdapter((ListAdapter) new HomeworkSingleAdapter(this.mContext, this.data.get(i).getSingleData()));
        CatchPracticeHelper.setListViewHeightBasedOnChildren(viewHolder.lvItems);
        return view;
    }

    class ViewHolder {
        ListView lvItems;
        TextView tvDate;

        ViewHolder() {
        }
    }
}
