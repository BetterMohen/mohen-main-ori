package com.mohen.edu.main.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.bean.ScoreGroupBean;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScoreMointorGridAdapter extends BaseAdapter {
    private List<ScoreGroupBean> beans;
    private ScoreGroupCallback mCallback;
    private Context mContext;
    private LayoutInflater mInflater;

    public interface ScoreGroupCallback {
        void chooseAdd(ScoreGroupBean scoreGroupBean);

        void chooseReduce(ScoreGroupBean scoreGroupBean);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ScoreMointorGridAdapter(Context context, List<ScoreGroupBean> list, ScoreGroupCallback scoreGroupCallback) {
        this.mContext = context;
        this.beans = list;
        this.mCallback = scoreGroupCallback;
    }

    public void updateData(List<ScoreGroupBean> list) {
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
    public View getView(final int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (view == null) {
            view = layoutInflaterFrom.inflate(R.layout.score_monitor_adapter_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvGroupName = (TextView) view.findViewById(R.id.tvGroupName);
            viewHolder.rlAddScore = (RelativeLayout) view.findViewById(R.id.rlAddLayout);
            viewHolder.rlReduceScore = (RelativeLayout) view.findViewById(R.id.rlReduceLayout);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvGroupName.setText(this.beans.get(i).getGroupName());
        viewHolder.rlAddScore.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.adapter.ScoreMointorGridAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ScoreMointorGridAdapter.this.mCallback != null) {
                    ScoreMointorGridAdapter.this.mCallback.chooseAdd((ScoreGroupBean) ScoreMointorGridAdapter.this.beans.get(i));
                }
            }
        });
        viewHolder.rlReduceScore.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.adapter.ScoreMointorGridAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ScoreMointorGridAdapter.this.mCallback != null) {
                    ScoreMointorGridAdapter.this.mCallback.chooseReduce((ScoreGroupBean) ScoreMointorGridAdapter.this.beans.get(i));
                }
            }
        });
        return view;
    }

    class ViewHolder {
        private RelativeLayout rlAddScore;
        private RelativeLayout rlReduceScore;
        private TextView tvGroupName;

        ViewHolder() {
        }
    }
}
