package com.mohen.edu.main.adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.bean.PersonScoreItem;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScorePersonAdapter extends BaseAdapter {
    private List<PersonScoreItem> beans;
    private ScorePersonCallback mCallback;
    private Context mContext;
    private LayoutInflater mInflater;

    public interface ScorePersonCallback {
        void setScore(PersonScoreItem personScoreItem);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ScorePersonAdapter(Context context, List<PersonScoreItem> list, ScorePersonCallback scorePersonCallback) {
        this.mContext = context;
        this.beans = list;
        this.mCallback = scorePersonCallback;
    }

    public void updateData(List<PersonScoreItem> list) {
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
            view = layoutInflaterFrom.inflate(R.layout.score_person_adapter_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvAccount = (TextView) view.findViewById(R.id.tvAccount);
            viewHolder.tvName = (TextView) view.findViewById(R.id.tvName);
            viewHolder.btnScore = (Button) view.findViewById(R.id.btnScore);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        Log.d("johnson", "ScorePersonAdapter will set name is " + this.beans.get(i).getName());
        viewHolder.tvAccount.setText(this.beans.get(i).getAccount());
        viewHolder.tvName.setText(this.beans.get(i).getName());
        viewHolder.btnScore.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.adapter.ScorePersonAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ScorePersonAdapter.this.mCallback != null) {
                    ScorePersonAdapter.this.mCallback.setScore((PersonScoreItem) ScorePersonAdapter.this.beans.get(i));
                }
            }
        });
        return view;
    }

    class ViewHolder {
        private Button btnScore;
        private TextView tvAccount;
        private TextView tvName;

        ViewHolder() {
        }
    }
}
