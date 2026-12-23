package com.mohen.edu.main.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.EduYunActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.bean.MoHenBrowserEntity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MoHenBrowserAdapter extends BaseAdapter {
    private List<MoHenBrowserEntity> entitys;
    private Context mContext;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public MoHenBrowserAdapter(Context context, List<MoHenBrowserEntity> list) {
        this.mContext = context;
        this.entitys = list;
    }

    public void updateData(List<MoHenBrowserEntity> list) {
        this.entitys = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.entitys.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.entitys.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (view == null) {
            view = layoutInflaterFrom.inflate(R.layout.mohen_browser_adapter, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvOrder = (TextView) view.findViewById(R.id.tvOrder);
            viewHolder.tvName = (TextView) view.findViewById(R.id.tvName);
            viewHolder.rlOpen = (RelativeLayout) view.findViewById(R.id.rlOpen);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvOrder.setText(this.entitys.get(i).getOrder() + "");
        viewHolder.tvName.setText(this.entitys.get(i).getName());
        viewHolder.rlOpen.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.adapter.MoHenBrowserAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent();
                intent.putExtra("url", ((MoHenBrowserEntity) MoHenBrowserAdapter.this.entitys.get(i)).getUrl());
                intent.putExtra("name", ((MoHenBrowserEntity) MoHenBrowserAdapter.this.entitys.get(i)).getName());
                intent.setClass(MoHenBrowserAdapter.this.mContext, EduYunActivity.class);
                MoHenBrowserAdapter.this.mContext.startActivity(intent);
            }
        });
        return view;
    }

    class ViewHolder {
        private RelativeLayout rlOpen;
        private TextView tvName;
        private TextView tvOrder;

        ViewHolder() {
        }
    }
}
