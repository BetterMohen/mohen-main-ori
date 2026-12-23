package com.mohen.edu.main.sync.write;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.mohen.edu.main.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GroupMemberAdapter extends BaseAdapter {
    private Context mContext;
    private LayoutInflater mInflater;
    private List<GroupMember> members;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public GroupMemberAdapter(Context context, List<GroupMember> list) {
        this.mContext = context;
        this.members = list;
        this.mInflater = LayoutInflater.from(context);
    }

    public void refresh(List<GroupMember> list) {
        this.members = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.members.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.members.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            viewInflate = this.mInflater.inflate(R.layout.group_member_adapter_item, (ViewGroup) null);
            viewHolder.ivMemberIcon = (ImageView) viewInflate.findViewById(R.id.ivMemberIcon);
            viewHolder.tvMemberName = (TextView) viewInflate.findViewById(R.id.tvMemberName);
            viewInflate.setTag(viewHolder);
        } else {
            viewInflate = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.ivMemberIcon.setImageResource(R.drawable.member_head_icon);
        viewHolder.tvMemberName.setText(this.members.get(i).getName());
        return viewInflate;
    }

    class ViewHolder {
        ImageView ivMemberIcon;
        TextView tvMemberName;

        ViewHolder() {
        }
    }
}
