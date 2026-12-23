package com.mohen.edu.main.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.bean.SetScoreItem;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SetScoreAdapter extends BaseAdapter {
    private List<SetScoreItem> beans;
    private SetScoreCallback mCallback;
    private Context mContext;
    private LayoutInflater mInflater;

    public interface SetScoreCallback {
        void chooseItem(SetScoreItem setScoreItem);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public SetScoreAdapter(Context context, List<SetScoreItem> list, SetScoreCallback setScoreCallback) {
        this.mContext = context;
        this.beans = list;
        this.mCallback = setScoreCallback;
    }

    public void updateData(List<SetScoreItem> list) {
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
            view = layoutInflaterFrom.inflate(R.layout.set_score_adapter_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.llScoreItem = (LinearLayout) view.findViewById(R.id.llScoreItem);
            viewHolder.tvName = (TextView) view.findViewById(R.id.tvName);
            viewHolder.tvValue = (TextView) view.findViewById(R.id.tvValue);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvName.setText(this.beans.get(i).getName());
        if (this.beans.get(i).getValue() >= 0) {
            viewHolder.tvValue.setText(LatexConstant.PLUS + this.beans.get(i).getValue() + "分");
        } else {
            viewHolder.tvValue.setText(this.beans.get(i).getValue() + "分");
        }
        viewHolder.llScoreItem.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.adapter.SetScoreAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (SetScoreAdapter.this.mCallback != null) {
                    SetScoreAdapter.this.mCallback.chooseItem((SetScoreItem) SetScoreAdapter.this.beans.get(i));
                }
            }
        });
        return view;
    }

    class ViewHolder {
        private LinearLayout llScoreItem;
        private TextView tvName;
        private TextView tvValue;

        ViewHolder() {
        }
    }
}
