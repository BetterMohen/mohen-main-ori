package com.mohen.practice.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import com.mohen.practice.R;
import com.mohen.practice.entity.GridItem;
import com.nostra13.universalimageloader.core.ImageLoader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class OtherDragAdapter extends BaseAdapter implements DragGridBaseAdapter {
    private Context context;
    private List<GridItem> data;
    private GridView mGridView;
    private int mHidePosition;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public OtherDragAdapter(Context context, List<GridItem> dataList) {
        ArrayList arrayList = new ArrayList();
        this.data = arrayList;
        this.mHidePosition = -1;
        this.context = context;
        arrayList.addAll(dataList);
    }

    public void setData(List<GridItem> dataList) {
        this.data.clear();
        this.data.addAll(dataList);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.data.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.data.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        if (this.mGridView == null) {
            this.mGridView = (GridView) parent;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        this.mInflater = layoutInflaterFrom;
        if (convertView == null) {
            convertView = layoutInflaterFrom.inflate(R.layout.grid_item_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.ivImage = (ImageView) convertView.findViewById(R.id.ivImage);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        ImageLoader.getInstance().displayImage("file://" + this.data.get(position).getPath(), viewHolder.ivImage);
        return convertView;
    }

    class ViewHolder {
        private ImageView ivImage;

        ViewHolder() {
        }
    }

    @Override // com.mohen.practice.adapter.DragGridBaseAdapter
    public void reorderItems(int oldPosition, int newPosition) {
        this.data.add(newPosition, this.data.remove(oldPosition));
    }

    @Override // com.mohen.practice.adapter.DragGridBaseAdapter
    public void setHideItem(int hidePosition) {
        this.mHidePosition = hidePosition;
        notifyDataSetChanged();
    }

    @Override // com.mohen.practice.adapter.DragGridBaseAdapter
    public void removeItem(int removePosition) {
        this.data.remove(removePosition);
        notifyDataSetChanged();
    }
}
