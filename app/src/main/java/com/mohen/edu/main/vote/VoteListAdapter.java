package com.mohen.edu.main.vote;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class VoteListAdapter extends BaseAdapter {
    private List<String> items;
    private Context mContext;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public VoteListAdapter(Context context, List<String> list) {
        this.mContext = context;
        this.items = list;
    }

    public void refresh(List<String> list) {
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
    public View getView(final int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (view == null) {
            view = layoutInflaterFrom.inflate(R.layout.vote_list_adapter_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.rlVoteListItemAll = (RelativeLayout) view.findViewById(R.id.rlVoteListItemAll);
            viewHolder.rlVoteItemIconLayout = (RelativeLayout) view.findViewById(R.id.rlVoteItemIconLayout);
            viewHolder.tvFirstName = (TextView) view.findViewById(R.id.tvVoteFirstName);
            viewHolder.tvVoteName = (TextView) view.findViewById(R.id.tvVoteName);
            viewHolder.tvVoteName.setSelected(true);
            viewHolder.tvVoteTime = (TextView) view.findViewById(R.id.tvVoteTime);
            viewHolder.rlOperation = (RelativeLayout) view.findViewById(R.id.rlVoteItemOperation);
            viewHolder.rlCount = (RelativeLayout) view.findViewById(R.id.rlVoteItemCountics);
            viewHolder.ivLookIcon = (ImageView) view.findViewById(R.id.ivLookIcon);
            viewHolder.tvOperationText = (TextView) view.findViewById(R.id.tvOperationText);
            viewHolder.ivCountIcon = (ImageView) view.findViewById(R.id.ivCountIcon);
            viewHolder.tvCountText = (TextView) view.findViewById(R.id.tvCountText);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (ProtectedEyesUtils.getUIMode() != 0) {
            if (ProtectedEyesUtils.getUIMode() == 1) {
                viewHolder.rlVoteListItemAll.setBackgroundResource(R.drawable.vote_list_item_background_eyes);
                viewHolder.rlVoteItemIconLayout.setBackgroundResource(R.drawable.vote_item_icon_background_eyes);
                viewHolder.tvVoteName.setTextColor(Color.parseColor("#3D392B"));
                viewHolder.ivLookIcon.setImageResource(R.drawable.vote_look_icon_eyes);
                viewHolder.ivCountIcon.setImageResource(R.drawable.vote_count_eyes);
                viewHolder.tvOperationText.setTextColor(Color.parseColor("#929292"));
                viewHolder.tvCountText.setTextColor(Color.parseColor("#929292"));
                BitmapUtil.setImageLayer(viewHolder.ivLookIcon);
            }
        } else {
            viewHolder.rlVoteListItemAll.setBackgroundResource(R.drawable.vote_list_item_background);
            viewHolder.rlVoteItemIconLayout.setBackgroundResource(getVoteItemBackground(i));
            viewHolder.tvVoteName.setTextColor(-16777216);
            viewHolder.ivLookIcon.setImageResource(R.drawable.vote_look_icon);
            viewHolder.ivCountIcon.setImageResource(R.drawable.vote_count);
            viewHolder.tvOperationText.setTextColor(Color.parseColor("#666666"));
            viewHolder.tvCountText.setTextColor(Color.parseColor("#666666"));
            BitmapUtil.rebackImageLayer(viewHolder.ivLookIcon);
        }
        try {
            JSONObject jSONObject = new JSONObject(this.items.get(i));
            String string = jSONObject.getString("name");
            String string2 = jSONObject.getString("cDate");
            viewHolder.tvVoteName.setText(string);
            viewHolder.tvVoteTime.setText(DateUtil.transferDateString(Integer.parseInt(string2)));
            if (!string.equals("")) {
                viewHolder.tvFirstName.setText(string.substring(0, 1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        viewHolder.rlOperation.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.vote.VoteListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent(VoteListAdapter.this.mContext, (Class<?>) VoteMainActivity.class);
                intent.putExtra("key", true);
                intent.putExtra("content", (String) VoteListAdapter.this.items.get(i));
                VoteListAdapter.this.mContext.startActivity(intent);
            }
        });
        viewHolder.rlCount.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.vote.VoteListAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent(VoteListAdapter.this.mContext, (Class<?>) VoteResultActivity.class);
                intent.putExtra("content", (String) VoteListAdapter.this.items.get(i));
                VoteListAdapter.this.mContext.startActivity(intent);
            }
        });
        return view;
    }

    class ViewHolder {
        private ImageView ivCountIcon;
        private ImageView ivLookIcon;
        private RelativeLayout rlCount;
        private RelativeLayout rlOperation;
        private RelativeLayout rlVoteItemIconLayout;
        private RelativeLayout rlVoteListItemAll;
        private TextView tvCountText;
        private TextView tvFirstName;
        private TextView tvOperationText;
        private TextView tvVoteName;
        private TextView tvVoteTime;

        ViewHolder() {
        }
    }

    private int getVoteItemBackground(int i) {
        TypedArray typedArrayObtainTypedArray = this.mContext.getResources().obtainTypedArray(R.array.vote_list_item_icon_color);
        int length = typedArrayObtainTypedArray.length();
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = typedArrayObtainTypedArray.getResourceId(i2, 0);
        }
        typedArrayObtainTypedArray.recycle();
        return iArr[i % 8];
    }
}
