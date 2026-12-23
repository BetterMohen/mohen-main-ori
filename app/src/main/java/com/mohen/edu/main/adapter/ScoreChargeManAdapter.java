package com.mohen.edu.main.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.bean.ScoreChargeManBean;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScoreChargeManAdapter extends BaseAdapter {
    private List<ScoreChargeManBean> beans;
    private ScoreChargeManCallback mCallback;
    private Context mContext;
    private LayoutInflater mInflater;

    public interface ScoreChargeManCallback {
        void chooseAdd(ScoreChargeManBean scoreChargeManBean);

        void chooseReduce(ScoreChargeManBean scoreChargeManBean);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ScoreChargeManAdapter(Context context, List<ScoreChargeManBean> list, ScoreChargeManCallback scoreChargeManCallback) {
        this.mContext = context;
        this.beans = list;
        this.mCallback = scoreChargeManCallback;
    }

    public void updateData(List<ScoreChargeManBean> list) {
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
            view = layoutInflaterFrom.inflate(R.layout.score_charge_man_adapter_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvUserNumber = (TextView) view.findViewById(R.id.tvUserNumber);
            viewHolder.tvUserName = (TextView) view.findViewById(R.id.tvUserName);
            viewHolder.rlAddScore = (RelativeLayout) view.findViewById(R.id.rlAddScore);
            viewHolder.rlReduceScore = (RelativeLayout) view.findViewById(R.id.rlReduceScore);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvUserNumber.setText(this.beans.get(i).getUserNumber());
        viewHolder.tvUserName.setText(this.beans.get(i).getUserName());
        viewHolder.rlAddScore.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.adapter.ScoreChargeManAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ScoreChargeManAdapter.this.mCallback != null) {
                    ScoreChargeManAdapter.this.mCallback.chooseAdd((ScoreChargeManBean) ScoreChargeManAdapter.this.beans.get(i));
                }
            }
        });
        viewHolder.rlReduceScore.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.adapter.ScoreChargeManAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ScoreChargeManAdapter.this.mCallback != null) {
                    ScoreChargeManAdapter.this.mCallback.chooseReduce((ScoreChargeManBean) ScoreChargeManAdapter.this.beans.get(i));
                }
            }
        });
        return view;
    }

    class ViewHolder {
        private RelativeLayout rlAddScore;
        private RelativeLayout rlReduceScore;
        private TextView tvUserName;
        private TextView tvUserNumber;

        ViewHolder() {
        }
    }
}
