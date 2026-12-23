package com.mohen.edu.main.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.mohen.edu.main.PersonalLearningActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.bean.ShowSetEntity;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.login.AppHelper;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ShowSetAdapter extends BaseAdapter {
    private List<ShowSetEntity> beans;
    private AppHelper mAppHelper = new AppHelper(MoHenApplication.moHenSelf.getFunctionApplication());
    private Context mContext;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ShowSetAdapter(Context context, List<ShowSetEntity> list) {
        this.mContext = context;
        this.beans = list;
    }

    public void updateData(List<ShowSetEntity> list) {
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
            view = layoutInflaterFrom.inflate(R.layout.activity_show_set_item, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.rlAll = (RelativeLayout) view.findViewById(R.id.rlAll);
            viewHolder.tvName = (TextView) view.findViewById(R.id.tvName);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvName.setText(this.beans.get(i).getModuleName());
        viewHolder.rlAll.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.adapter.ShowSetAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (((ShowSetEntity) ShowSetAdapter.this.beans.get(i)).isControlUse() && MoHenApplication.moHenSelf.isConnected()) {
                    Toast.makeText(ShowSetAdapter.this.mContext, "上课禁止使用", 0).show();
                }
                if (!((ShowSetEntity) ShowSetAdapter.this.beans.get(i)).getModuleName().equals("复习本")) {
                    if (((ShowSetEntity) ShowSetAdapter.this.beans.get(i)).isLocal()) {
                        Intent intent = new Intent();
                        intent.setClassName(((ShowSetEntity) ShowSetAdapter.this.beans.get(i)).getPkgName(), ((ShowSetEntity) ShowSetAdapter.this.beans.get(i)).getClsName());
                        ShowSetAdapter.this.mContext.startActivity(intent);
                        return;
                    }
                    MoHenApplication.moHenSelf.startDefineApplication(((ShowSetEntity) ShowSetAdapter.this.beans.get(i)).getPkgName(), ((ShowSetEntity) ShowSetAdapter.this.beans.get(i)).getClsName(), false);
                    return;
                }
                if (MoHenApplication.moHenSelf.isConnected()) {
                    Toast.makeText(ShowSetAdapter.this.mContext, "上课不允许使用", 0).show();
                    return;
                }
                if (AppHelper.isDefineApplication()) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("url", ShowSetAdapter.this.mAppHelper.getNetAddress());
                    intent2.putExtra("isErrorBook", true);
                    intent2.setClass(ShowSetAdapter.this.mContext, PersonalLearningActivity.class);
                    ShowSetAdapter.this.mContext.startActivity(intent2);
                    return;
                }
                MoHenApplication.moHenSelf.startDefineApplication(Configure.APP_EVERYDAY_TEST[0], Configure.APP_EVERYDAY_TEST[1], false);
            }
        });
        return view;
    }

    class ViewHolder {
        private RelativeLayout rlAll;
        private TextView tvName;

        ViewHolder() {
        }
    }
}
