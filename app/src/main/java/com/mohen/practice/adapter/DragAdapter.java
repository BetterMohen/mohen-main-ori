package com.mohen.practice.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.mohen.practice.R;
import com.mohen.practice.entity.GridItem;
import com.nostra13.universalimageloader.core.ImageLoader;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DragAdapter extends BaseAdapter implements DragGridBaseAdapter {
    private List<HashMap<String, Object>> list;
    private int mHidePosition = -1;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public DragAdapter(Context context, List<HashMap<String, Object>> list) {
        this.list = list;
        this.mInflater = LayoutInflater.from(context);
    }

    public void updateData(List<HashMap<String, Object>> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.list.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate = this.mInflater.inflate(R.layout.grid_item, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.item_image);
        TextView textView = (TextView) viewInflate.findViewById(R.id.item_text);
        ImageLoader.getInstance().displayImage("file://" + ((GridItem) this.list.get(position).get("item_image")).getPath(), imageView);
        textView.setText((CharSequence) this.list.get(position).get("item_text"));
        if (position == this.mHidePosition) {
            viewInflate.setVisibility(4);
        }
        return viewInflate;
    }

    @Override // com.mohen.practice.adapter.DragGridBaseAdapter
    public void reorderItems(int oldPosition, int newPosition) {
        HashMap<String, Object> map = this.list.get(oldPosition);
        if (oldPosition < newPosition) {
            while (oldPosition < newPosition) {
                int i = oldPosition + 1;
                Collections.swap(this.list, oldPosition, i);
                oldPosition = i;
            }
        } else if (oldPosition > newPosition) {
            while (oldPosition > newPosition) {
                Collections.swap(this.list, oldPosition, oldPosition - 1);
                oldPosition--;
            }
        }
        this.list.set(newPosition, map);
    }

    @Override // com.mohen.practice.adapter.DragGridBaseAdapter
    public void setHideItem(int hidePosition) {
        this.mHidePosition = hidePosition;
        notifyDataSetChanged();
    }

    @Override // com.mohen.practice.adapter.DragGridBaseAdapter
    public void removeItem(int removePosition) {
        this.list.remove(removePosition);
        notifyDataSetChanged();
    }

    public void addItem(int position, HashMap<String, Object> hashMap) {
        if (this.list.size() >= position) {
            this.list.add(position, hashMap);
        } else {
            this.list.add(hashMap);
        }
        notifyDataSetChanged();
    }

    public void clear() {
        this.list.clear();
        notifyDataSetChanged();
    }

    public List<HashMap<String, Object>> getData() {
        return this.list;
    }
}
