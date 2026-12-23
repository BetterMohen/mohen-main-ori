package com.mohen.edu.main.phone;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.mohen.edu.main.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PhoneRecordAdapter extends BaseAdapter {
    private List<PhoneRecord> beans;
    private Context mContext;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public PhoneRecordAdapter(Context context, List<PhoneRecord> list) {
        this.mContext = context;
        this.beans = list;
    }

    public void updateData(List<PhoneRecord> list) {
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
            view = layoutInflaterFrom.inflate(R.layout.phone_record_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.ivPhoneType = (ImageView) view.findViewById(R.id.ivPhoneType);
            viewHolder.tvName = (TextView) view.findViewById(R.id.tvName);
            viewHolder.tvSpend = (TextView) view.findViewById(R.id.tvSpend);
            viewHolder.tvTime = (TextView) view.findViewById(R.id.tvTime);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (this.beans.get(i).getType() != 0) {
            if (this.beans.get(i).getType() != 1) {
                if (this.beans.get(i).getType() == 2) {
                    viewHolder.ivPhoneType.setImageResource(R.mipmap.icon_phone_missed);
                }
            } else {
                viewHolder.ivPhoneType.setImageResource(R.mipmap.icon_phone_call);
            }
        } else {
            viewHolder.ivPhoneType.setImageResource(R.mipmap.icon_phone_called);
        }
        viewHolder.tvName.setText(this.beans.get(i).getName());
        viewHolder.tvSpend.setText(this.beans.get(i).getSpend());
        viewHolder.tvTime.setText(this.beans.get(i).getTime());
        return view;
    }

    class ViewHolder {
        private ImageView ivPhoneType;
        private TextView tvName;
        private TextView tvSpend;
        private TextView tvTime;

        ViewHolder() {
        }
    }
}
