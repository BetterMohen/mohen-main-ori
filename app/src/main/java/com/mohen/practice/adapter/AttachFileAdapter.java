package com.mohen.practice.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.mohen.practice.R;
import com.mohen.practice.entity.AttachFileUnit;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AttachFileAdapter extends BaseAdapter {
    private List<AttachFileUnit> attachs;
    private Context mContext;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public AttachFileAdapter(Context mContext, List<AttachFileUnit> attachs) {
        this.mContext = mContext;
        this.attachs = attachs;
    }

    public void updateData(List<AttachFileUnit> attachs) {
        this.attachs = attachs;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.attachs.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.attachs.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (convertView == null) {
            convertView = layoutInflaterFrom.inflate(R.layout.attach_file_item_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvAttachName = (TextView) convertView.findViewById(R.id.tvAttachName);
            viewHolder.ivAttachIcon = (ImageView) convertView.findViewById(R.id.ivAttachIcon);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        viewHolder.tvAttachName.setText(this.attachs.get(position).getName());
        viewHolder.ivAttachIcon.setImageResource(R.drawable.attach_icon_audio);
        return convertView;
    }

    class ViewHolder {
        private ImageView ivAttachIcon;
        private TextView tvAttachName;

        ViewHolder() {
        }
    }
}
