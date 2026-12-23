package com.mohen.edu.main.vote;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class VoteReulstItemAdapter extends BaseAdapter {
    private List<VoteResultItemEntity> items;
    private Context mContext;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public VoteReulstItemAdapter(Context context, List<VoteResultItemEntity> list) {
        this.mContext = context;
        this.items = list;
    }

    public void refresh(List<VoteResultItemEntity> list) {
        this.items = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.items.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.items.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (view == null) {
            view = layoutInflaterFrom.inflate(R.layout.vote_result_item_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.tvResultSubject = (TextView) view.findViewById(R.id.tvVoteResultSubject);
            viewHolder.pbResultProgress = (ProgressBar) view.findViewById(R.id.pbVoteResult);
            viewHolder.tvResultNumber = (TextView) view.findViewById(R.id.tvVoteNumber);
            viewHolder.tvResultPercent = (TextView) view.findViewById(R.id.tvVotePercent);
            viewHolder.ivChoiceSign = (ImageView) view.findViewById(R.id.ivMyChoiceSign);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvResultSubject.setText(this.items.get(i).getItemName());
        viewHolder.pbResultProgress.setProgress(this.items.get(i).getItemProgress());
        viewHolder.tvResultNumber.setText(this.mContext.getString(R.string.vote_result_item_vote_count, this.items.get(i).getItemVoteCount() + ""));
        viewHolder.tvResultPercent.setText(this.mContext.getString(R.string.vote_result_item_vote_percent, this.items.get(i).getItemPercent()));
        if (this.items.get(i).isMyChoice()) {
            viewHolder.ivChoiceSign.setVisibility(0);
        } else {
            viewHolder.ivChoiceSign.setVisibility(8);
        }
        if (ProtectedEyesUtils.getUIMode() != 0) {
            if (ProtectedEyesUtils.getUIMode() == 1) {
                viewHolder.pbResultProgress.setProgressDrawable(this.mContext.getResources().getDrawable(R.drawable.vote_progress_bar_eyes));
                viewHolder.ivChoiceSign.setImageResource(R.drawable.vote_choice_sign_eyes);
            }
        } else {
            viewHolder.pbResultProgress.setProgressDrawable(this.mContext.getResources().getDrawable(R.drawable.vote_progress_bar));
            viewHolder.ivChoiceSign.setImageResource(R.drawable.vote_choice_sign);
        }
        return view;
    }

    class ViewHolder {
        private ImageView ivChoiceSign;
        private ProgressBar pbResultProgress;
        private TextView tvResultNumber;
        private TextView tvResultPercent;
        private TextView tvResultSubject;

        ViewHolder() {
        }
    }
}
