package com.mohen.edu.main.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.bean.PersonScoreItem;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GroupScoreMemberAdapter extends BaseAdapter {
    private List<PersonScoreItem> beans;
    private Context mContext;
    private LayoutInflater mInflater;

    public interface GroupScoreMemberAdapterCallback {
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public GroupScoreMemberAdapter(Context context, List<PersonScoreItem> list) {
        this.mContext = context;
        this.beans = list;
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
            view = layoutInflaterFrom.inflate(R.layout.group_score_member_adapter_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvMemberName = (TextView) view.findViewById(R.id.tvMemberName);
            viewHolder.cbCheck = (CheckBox) view.findViewById(R.id.cbCheck);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvMemberName.setText(this.beans.get(i).getName());
        if (this.beans.get(i).isCheck()) {
            viewHolder.cbCheck.setChecked(true);
        } else {
            viewHolder.cbCheck.setChecked(false);
        }
        viewHolder.cbCheck.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.mohen.edu.main.adapter.GroupScoreMemberAdapter.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    ((PersonScoreItem) GroupScoreMemberAdapter.this.beans.get(i)).setCheck(true);
                } else {
                    ((PersonScoreItem) GroupScoreMemberAdapter.this.beans.get(i)).setCheck(false);
                }
            }
        });
        return view;
    }

    class ViewHolder {
        private CheckBox cbCheck;
        private TextView tvMemberName;

        ViewHolder() {
        }
    }

    public int getCheckNumber() {
        int i = 0;
        for (int i2 = 0; i2 < this.beans.size(); i2++) {
            if (this.beans.get(i2).isCheck()) {
                i++;
            }
        }
        return i;
    }
}
