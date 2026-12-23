package com.mohen.edu.main.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.bean.GroupScoreItem;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScoreGroupAdapter extends BaseAdapter {
    private List<GroupScoreItem> beans;
    private ScoreGroupCallback mCallback;
    private Context mContext;
    private LayoutInflater mInflater;

    public interface ScoreGroupCallback {
        void setScore(GroupScoreItem groupScoreItem);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ScoreGroupAdapter(Context context, List<GroupScoreItem> list, ScoreGroupCallback scoreGroupCallback) {
        this.mContext = context;
        this.beans = list;
        this.mCallback = scoreGroupCallback;
    }

    public void updateData(List<GroupScoreItem> list) {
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
            view = layoutInflaterFrom.inflate(R.layout.score_group_adapter_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvName = (TextView) view.findViewById(R.id.tvName);
            viewHolder.tvInclude = (TextView) view.findViewById(R.id.tvInclude);
            viewHolder.btnScore = (Button) view.findViewById(R.id.btnScore);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvName.setText(this.beans.get(i).getGroupName());
        if (this.beans.get(i).getGroupMembers() == null) {
            viewHolder.tvInclude.setText(LatexConstant.Num_0);
        } else {
            viewHolder.tvInclude.setText(this.beans.get(i).getGroupMembers().size() + "");
        }
        viewHolder.btnScore.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.adapter.ScoreGroupAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ScoreGroupAdapter.this.mCallback != null) {
                    ScoreGroupAdapter.this.mCallback.setScore((GroupScoreItem) ScoreGroupAdapter.this.beans.get(i));
                }
            }
        });
        return view;
    }

    class ViewHolder {
        private Button btnScore;
        private TextView tvInclude;
        private TextView tvName;

        ViewHolder() {
        }
    }
}
