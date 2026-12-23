package com.mohen.edu.main.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.bean.ScoreItemBean;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScoreItemAdapter extends BaseAdapter {
    private List<ScoreItemBean> beans;
    private Context mContext;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ScoreItemAdapter(Context context, List<ScoreItemBean> list) {
        this.mContext = context;
        this.beans = list;
    }

    public void updateData(List<ScoreItemBean> list) {
        this.beans = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.beans.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.beans.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (view == null) {
            view = layoutInflaterFrom.inflate(R.layout.score_item_reason_adapter_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvScoreReason = (TextView) view.findViewById(R.id.tvScoreReason);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvScoreReason.setText(this.beans.get(i).getItem());
        return view;
    }

    class ViewHolder {
        private TextView tvScoreReason;

        ViewHolder() {
        }
    }
}
