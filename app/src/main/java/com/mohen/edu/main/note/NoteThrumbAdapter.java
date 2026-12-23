package com.mohen.edu.main.note;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NoteThrumbAdapter extends BaseAdapter {
    private boolean isAllowDelete;
    private boolean isDeleting = false;
    private Context mContext;
    private LayoutInflater mInflater;
    private ThrumbItemDeleteListener mListener;
    private List<NoteThrumbEntity> thrumbs;

    public interface ThrumbItemDeleteListener {
        void deleteItem(int i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public NoteThrumbAdapter(Context context, List<NoteThrumbEntity> list, boolean z) {
        this.mContext = context;
        this.thrumbs = list;
        this.isAllowDelete = z;
        this.mInflater = LayoutInflater.from(context);
    }

    public void setDeleteItemListener(ThrumbItemDeleteListener thrumbItemDeleteListener) {
        this.mListener = thrumbItemDeleteListener;
    }

    public void updateResource(List<NoteThrumbEntity> list) {
        this.thrumbs = list;
        notifyDataSetChanged();
    }

    public void refresh(List<NoteThrumbEntity> list) {
        for (int i = 0; i < list.size(); i++) {
            Log.d("johnson", "thrumb " + i + " check status is " + list.get(i).isChecked());
        }
        this.thrumbs = list;
        Log.d("johnson", "thrumbs is " + this.thrumbs);
        Log.d("johnson", "tempThrumbs is " + list);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.thrumbs.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.thrumbs.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            viewInflate = this.mInflater.inflate(R.layout.note_thrumb_item_layout, (ViewGroup) null);
            viewHolder.tvPageNumber = (TextView) viewInflate.findViewById(R.id.tvPageNumber);
            viewHolder.ivThrumb = (ImageView) viewInflate.findViewById(R.id.ivThrumb);
            viewHolder.ivDelete = (ImageView) viewInflate.findViewById(R.id.ivDelete);
            viewHolder.pbProgress = (ProgressBar) viewInflate.findViewById(R.id.loadingProgress);
            viewInflate.setTag(viewHolder);
        } else {
            viewInflate = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        int i2 = i + 1;
        viewHolder.tvPageNumber.setText(i2 + "");
        if (MoHenApplication.getWindowScreenSize()[0] <= 2000) {
            if (i2 > 99) {
                viewHolder.tvPageNumber.setTextSize(9.0f);
            } else {
                viewHolder.tvPageNumber.setTextSize(12.0f);
            }
        } else if (i2 > 99) {
            viewHolder.tvPageNumber.setTextSize(12.0f);
        } else {
            viewHolder.tvPageNumber.setTextSize(16.0f);
        }
        Log.d("johnson", "thrumb " + i + ", check is " + this.thrumbs.get(i).isChecked());
        if (ProtectedEyesUtils.getUIMode() == 0) {
            if (this.thrumbs.get(i).isChecked()) {
                viewHolder.tvPageNumber.setTextColor(Color.parseColor("#f5cf89"));
                viewHolder.ivThrumb.setBackgroundResource(R.drawable.note_thrumb_item_sel);
            } else {
                viewHolder.tvPageNumber.setTextColor(-16777216);
                viewHolder.ivThrumb.setBackgroundResource(R.drawable.note_thrumb_item_nor);
            }
            viewHolder.ivDelete.setImageResource(R.drawable.composition_note_cancel_sel);
            BitmapUtil.rebackImageLayer(viewHolder.ivThrumb);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            if (this.thrumbs.get(i).isChecked()) {
                viewHolder.tvPageNumber.setTextColor(Color.parseColor("#a1a1a1"));
                viewHolder.ivThrumb.setBackgroundResource(R.drawable.note_thrumb_item_sel_eyes);
            } else {
                viewHolder.tvPageNumber.setTextColor(-16777216);
                viewHolder.ivThrumb.setBackgroundResource(R.drawable.note_thrumb_item_nor);
            }
            viewHolder.ivDelete.setImageResource(R.drawable.composition_note_cancel_sel_eyes);
            BitmapUtil.setImageLayer(viewHolder.ivThrumb);
        }
        if (this.isAllowDelete) {
            viewHolder.ivDelete.setVisibility(0);
        } else {
            viewHolder.ivDelete.setVisibility(8);
        }
        if (this.thrumbs.get(i).isDeleteing()) {
            viewHolder.pbProgress.setVisibility(0);
        } else {
            viewHolder.pbProgress.setVisibility(8);
        }
        Log.d("johnson", "thrumb file is " + this.thrumbs.get(i).getThrumbPath());
        if (new File(this.thrumbs.get(i).getThrumbPath()).exists()) {
            viewHolder.ivThrumb.setImageBitmap(BitmapUtil.getFitSampleBitmap(this.thrumbs.get(i).getThrumbPath(), 156, 96));
        }
        viewHolder.ivDelete.setOnClickListener(new MyOnClickListener(i));
        return viewInflate;
    }

    class ViewHolder {
        ImageView ivDelete;
        ImageView ivThrumb;
        ProgressBar pbProgress;
        TextView tvPageNumber;

        ViewHolder() {
        }
    }

    private class MyOnClickListener implements View.OnClickListener {
        private int position;

        public MyOnClickListener(int i) {
            this.position = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!NoteThrumbAdapter.this.isDeleting) {
                if (this.position < NoteThrumbAdapter.this.thrumbs.size()) {
                    ((NoteThrumbEntity) NoteThrumbAdapter.this.thrumbs.get(this.position)).setDeleteing(true);
                    NoteThrumbAdapter.this.isAllowDelete = false;
                    NoteThrumbAdapter.this.notifyDataSetChanged();
                    NoteThrumbAdapter.this.mListener.deleteItem(this.position);
                    return;
                }
                MoHenApplication.moHenSelf.showToast("只剩一页，不允许删除");
                return;
            }
            MoHenApplication.moHenSelf.showToast("正在删除，请稍候操作");
        }
    }

    public void deleteSuccess(int i) {
        this.isDeleting = false;
        if (i < this.thrumbs.size()) {
            this.thrumbs.get(i).setDeleteing(false);
            if (this.thrumbs.size() != 1 && this.thrumbs.get(i).isChecked()) {
                if (i != 0) {
                    this.thrumbs.get(i - 1).setChecked(true);
                } else {
                    this.thrumbs.get(i).setChecked(false);
                    List<NoteThrumbEntity> list = this.thrumbs;
                    list.get(list.size() - 1).setChecked(true);
                }
            }
        }
        this.isAllowDelete = true;
        notifyDataSetChanged();
    }

    public void deletePersonNoteSuccess(int i) {
        this.isAllowDelete = true;
        notifyDataSetChanged();
    }

    public void deleteScreenNoteSuccess(int i) {
        this.isAllowDelete = true;
        notifyDataSetChanged();
    }

    public void deleteFail(int i) {
        this.isDeleting = false;
        this.thrumbs.get(i).setDeleteing(false);
        this.isAllowDelete = true;
        notifyDataSetChanged();
    }
}
