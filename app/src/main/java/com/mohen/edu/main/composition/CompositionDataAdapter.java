package com.mohen.edu.main.composition;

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
public class CompositionDataAdapter extends BaseAdapter {
    private List<CompositionItem> compositionList;
    private Context mContext;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public CompositionDataAdapter(Context context, List<CompositionItem> list) {
        this.mContext = context;
        this.compositionList = list;
    }

    public void updateCompositionList(List<CompositionItem> list) {
        this.compositionList = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.compositionList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.compositionList.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.composition_item_layout, viewGroup, false);
            ViewHelper viewHelper = new ViewHelper();
            viewHelper.tvCompositionName = (TextView) viewInflate.findViewById(R.id.tvCompositionName);
            viewHelper.tvCreateTime = (TextView) viewInflate.findViewById(R.id.tvCreateTime);
            viewHelper.ivSyncSign = (ImageView) viewInflate.findViewById(R.id.ivSyncSign);
            viewInflate.setTag(viewHelper);
            return viewInflate;
        }
        return view;
    }

    class ViewHelper {
        ImageView ivSyncSign;
        TextView tvCompositionName;
        TextView tvCreateTime;

        ViewHelper() {
        }
    }
}
