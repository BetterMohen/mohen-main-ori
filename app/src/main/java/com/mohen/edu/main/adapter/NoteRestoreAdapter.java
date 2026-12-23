package com.mohen.edu.main.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.database.entity.NoteRestoreEntity;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NoteRestoreAdapter extends BaseAdapter {
    private List<NoteRestoreEntity> entities;
    private Context mContext;
    private LayoutInflater mInflater;
    private int totalType;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public NoteRestoreAdapter(Context context, List<NoteRestoreEntity> list, int i) {
        this.mContext = context;
        this.entities = list;
        this.totalType = i;
    }

    public void updateData(List<NoteRestoreEntity> list, int i) {
        this.entities = list;
        this.totalType = i;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.entities.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.entities.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (view == null) {
            view = layoutInflaterFrom.inflate(R.layout.restore_note_item_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvOrder = (TextView) view.findViewById(R.id.tvOrder);
            viewHolder.tvCourse = (TextView) view.findViewById(R.id.tvCourse);
            viewHolder.tvPersonType = (TextView) view.findViewById(R.id.tvPersonType);
            viewHolder.tvSyncStatus = (TextView) view.findViewById(R.id.tvSyncStatus);
            viewHolder.tvExistPic = (TextView) view.findViewById(R.id.tvExistPic);
            viewHolder.tvExistLocus = (TextView) view.findViewById(R.id.tvExistLocus);
            viewHolder.tvPath = (TextView) view.findViewById(R.id.tvPath);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvPersonType.setVisibility(8);
        int i2 = this.totalType;
        if (i2 == 2) {
            viewHolder.tvOrder.setVisibility(0);
            viewHolder.tvCourse.setVisibility(0);
            viewHolder.tvExistPic.setVisibility(0);
            viewHolder.tvExistLocus.setVisibility(0);
            viewHolder.tvSyncStatus.setVisibility(0);
            viewHolder.tvPath.setVisibility(8);
        } else if (i2 == 4) {
            viewHolder.tvOrder.setVisibility(0);
            viewHolder.tvPath.setVisibility(0);
            viewHolder.tvExistPic.setVisibility(0);
            viewHolder.tvSyncStatus.setVisibility(0);
            viewHolder.tvCourse.setVisibility(8);
            viewHolder.tvExistLocus.setVisibility(8);
        }
        viewHolder.tvOrder.setText(this.entities.get(i).getOrder() + LatexConstant.DECIMAL_POINT);
        if (this.entities.get(i).getSyncStatus() == 1) {
            viewHolder.tvSyncStatus.setText("已上传");
        } else {
            viewHolder.tvSyncStatus.setText("未上传");
        }
        if (this.entities.get(i).isExistPic()) {
            viewHolder.tvExistPic.setText("存在本地图片数据");
        } else {
            viewHolder.tvExistPic.setText("未找到本地图片数据");
        }
        int i3 = this.totalType;
        if (i3 == 2) {
            viewHolder.tvCourse.setText(this.entities.get(i).getCourse());
            if (this.entities.get(i).isExistLocus()) {
                viewHolder.tvExistLocus.setText("存在本地笔迹数据");
            } else {
                viewHolder.tvExistLocus.setText("未找到本地笔迹数据");
            }
        } else if (i3 == 4) {
            viewHolder.tvPath.setText(this.entities.get(i).getPath());
        }
        return view;
    }

    class ViewHolder {
        private TextView tvCourse;
        private TextView tvExistLocus;
        private TextView tvExistPic;
        private TextView tvOrder;
        private TextView tvPath;
        private TextView tvPersonType;
        private TextView tvSyncStatus;

        ViewHolder() {
        }
    }
}
