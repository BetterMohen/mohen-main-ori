package com.mohen.edu.main.wifisettings.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.internal.widget.RecyclerView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.wifisettings.app.AppContants;
import com.mohen.edu.main.wifisettings.bean.WifiBean;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WifiListAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private Context mContext;
    private onItemClickListener onItemClickListener;
    private List<WifiBean> resultList;

    public interface onItemClickListener {
        void onItemClick(View view, int i, Object obj);
    }

    public void setOnItemClickListener(onItemClickListener onitemclicklistener) {
        this.onItemClickListener = onitemclicklistener;
    }

    public WifiListAdapter(Context context, List<WifiBean> list) {
        this.mContext = context;
        this.resultList = list;
    }

    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(LayoutInflater.from(this.mContext).inflate(R.layout.item_wifi_list, viewGroup, false));
    }

    public void onBindViewHolder(MyViewHolder myViewHolder, final int i) {
        final WifiBean wifiBean = this.resultList.get(i);
        myViewHolder.tvItemWifiName.setText(wifiBean.getWifiName());
        myViewHolder.tvItemWifiStatus.setText(LatexConstant.Parenthesis_Left + wifiBean.getState() + LatexConstant.Parenthesis_Right);
        if (i == 0 && (AppContants.WIFI_STATE_ON_CONNECTING.equals(wifiBean.getState()) || AppContants.WIFI_STATE_CONNECT.equals(wifiBean.getState()))) {
            myViewHolder.tvItemWifiName.setTextColor(this.mContext.getResources().getColor(R.color.homecolor1));
            myViewHolder.tvItemWifiStatus.setTextColor(this.mContext.getResources().getColor(R.color.homecolor1));
        } else {
            myViewHolder.tvItemWifiName.setTextColor(this.mContext.getResources().getColor(R.color.gray_home));
            myViewHolder.tvItemWifiStatus.setTextColor(this.mContext.getResources().getColor(R.color.gray_home));
        }
        myViewHolder.itemview.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.wifisettings.adapter.WifiListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WifiListAdapter.this.onItemClickListener.onItemClick(view, i, wifiBean);
            }
        });
    }

    public void replaceAll(List<WifiBean> list) {
        if (this.resultList.size() > 0) {
            this.resultList.clear();
        }
        this.resultList.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.resultList.size();
    }

    static class MyViewHolder extends RecyclerView.ViewHolder {
        View itemview;
        TextView tvItemWifiName;
        TextView tvItemWifiStatus;

        public MyViewHolder(View view) {
            super(view);
            this.itemview = view;
            this.tvItemWifiName = (TextView) view.findViewById(R.id.tv_item_wifi_name);
            this.tvItemWifiStatus = (TextView) view.findViewById(R.id.tv_item_wifi_status);
        }
    }
}
