package com.mohen.edu.main.phone;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.mohen.edu.main.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PhoneItemAdapter extends BaseAdapter {
    private List<PhoneItem> beans;
    private Context mContext;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public PhoneItemAdapter(Context context, List<PhoneItem> list) {
        this.mContext = context;
        this.beans = list;
    }

    public void updateData(List<PhoneItem> list) {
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
            view = layoutInflaterFrom.inflate(R.layout.phone_item_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.rlPhoneItem = (RelativeLayout) view.findViewById(R.id.rlPhoneItem);
            viewHolder.tvName = (TextView) view.findViewById(R.id.tvName);
            viewHolder.tvNumber = (TextView) view.findViewById(R.id.tvNumber);
            viewHolder.ivDail = (ImageView) view.findViewById(R.id.ivDail);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvName.setText(this.beans.get(i).getName());
        viewHolder.tvNumber.setText(this.beans.get(i).getNumber());
        viewHolder.rlPhoneItem.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.phone.PhoneItemAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (PhoneUtils.isSIMCardExist(PhoneItemAdapter.this.mContext)) {
                    PhoneUtils.callPhone(PhoneItemAdapter.this.mContext, ((PhoneItem) PhoneItemAdapter.this.beans.get(i)).getNumber());
                } else {
                    Toast.makeText(PhoneItemAdapter.this.mContext, "未检测到SIM卡，请插入SIM卡再拨打电话", 0).show();
                }
            }
        });
        return view;
    }

    class ViewHolder {
        private ImageView ivDail;
        private RelativeLayout rlPhoneItem;
        private TextView tvName;
        private TextView tvNumber;

        ViewHolder() {
        }
    }
}
