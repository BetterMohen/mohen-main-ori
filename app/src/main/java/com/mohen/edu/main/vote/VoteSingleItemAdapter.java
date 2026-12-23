package com.mohen.edu.main.vote;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.ServerFileProcessor;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.edu.main.util.UriUtils;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.nostra13.universalimageloader.core.display.RoundedBitmapDisplayer;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class VoteSingleItemAdapter extends BaseAdapter implements ServerFileProcessor.ServerFileListener {
    private List<VoteSingleItem> items;
    private TellChecking mCheckingListener;
    private Context mContext;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.vote.VoteSingleItemAdapter.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            VoteSingleItemAdapter.this.notifyDataSetChanged();
        }
    };
    private LayoutInflater mInflater;
    private DisplayImageOptions mOptions;
    private boolean solid;
    private String userKey;
    private String voteId;
    private List<VoteItemEntity> voteItems;

    public interface TellChecking {
        void changeCheckStatus(int i, boolean z);

        void setChecking();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadFail(int i, int i2, String str, Object obj, int i3) {
    }

    public VoteSingleItemAdapter(Context context, String str, List<VoteSingleItem> list, TellChecking tellChecking, boolean z, List<VoteItemEntity> list2, String str2) {
        this.mContext = context;
        this.userKey = str;
        this.items = list;
        this.voteItems = list2;
        this.voteId = str2;
        this.mCheckingListener = tellChecking;
        this.solid = z;
        initDisplayOptions();
        new Thread(new Runnable() { // from class: com.mohen.edu.main.vote.VoteSingleItemAdapter.2
            @Override // java.lang.Runnable
            public void run() {
                VoteSingleItemAdapter.this.checkVoteItemPicture();
            }
        }).start();
    }

    public void refresh(List<VoteSingleItem> list, boolean z) {
        this.items = list;
        notifyDataSetChanged();
        this.solid = z;
    }

    private void initDisplayOptions() {
        this.mOptions = new DisplayImageOptions.Builder().showImageOnLoading(R.drawable.photo_submit_default).showImageForEmptyUri(R.drawable.photo_submit_default).showImageOnFail(R.drawable.photo_submit_default).imageScaleType(ImageScaleType.EXACTLY).displayer(new RoundedBitmapDisplayer(2)).cacheInMemory(false).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkVoteItemPicture() {
        for (final int i = 0; i < this.voteItems.size(); i++) {
            String picId = this.voteItems.get(i).getPicId();
            final String md5 = this.voteItems.get(i).getMd5();
            if (!picId.equals("000000000000000000000000") && !VoteConfig.isVoteItemPictureExist(this.voteId, i)) {
                if (CdnUtils.isUseOldDownload()) {
                    ServerFileProcessor.loadVotePic(this, getDownloadFileUrl(picId), md5, VoteConfig.getVoteItemPictureName(this.voteId, i), ((BaseActivity) this.mContext).getMyInfo(), 0);
                } else {
                    CdnUtils.getPracticeLocus(picId, ((BaseActivity) this.mContext).getMyInfo().getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.vote.VoteSingleItemAdapter.3
                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlSuccess(String str) {
                            VoteSingleItemAdapter voteSingleItemAdapter = VoteSingleItemAdapter.this;
                            ServerFileProcessor.loadVotePic(voteSingleItemAdapter, str, md5, VoteConfig.getVoteItemPictureName(voteSingleItemAdapter.voteId, i), ((BaseActivity) VoteSingleItemAdapter.this.mContext).getMyInfo(), 0);
                        }

                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlFail(final String str) {
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.vote.VoteSingleItemAdapter.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Toast.makeText(MoHenApplication.getContext(), str, 0).show();
                                }
                            });
                        }
                    });
                }
            }
        }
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
            view = layoutInflaterFrom.inflate(R.layout.vote_single_item_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.rlItemLayout = (RelativeLayout) view.findViewById(R.id.rlItemLayout);
            viewHolder.rlOrderArea = (RelativeLayout) view.findViewById(R.id.rlOrderArea);
            viewHolder.tvOrder = (TextView) view.findViewById(R.id.tvOrder);
            viewHolder.tvName = (TextView) view.findViewById(R.id.tvName);
            viewHolder.tvName.setSelected(true);
            viewHolder.ivIcon = (ImageView) view.findViewById(R.id.ivIcon);
            viewHolder.ckCheck = (CheckBox) view.findViewById(R.id.cbCheck);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tvOrder.setText(this.items.get(i).getOrder() + "");
        viewHolder.tvName.setText(this.items.get(i).getName());
        if (ProtectedEyesUtils.getUIMode() == 0) {
            if (isInvalidFileId(this.items.get(i).getFid())) {
                viewHolder.ivIcon.setImageResource(R.drawable.vote_item_default_icon);
            } else {
                ImageLoader.getInstance().displayImage("file://" + VoteConfig.getVoteItemPictureName(this.voteId, i), viewHolder.ivIcon, this.mOptions);
            }
            BitmapUtil.rebackImageLayer(viewHolder.ivIcon);
            viewHolder.rlItemLayout.setBackgroundResource(R.drawable.vote_item_background);
            viewHolder.rlOrderArea.setBackgroundResource(R.drawable.vote_item_order_background);
            viewHolder.ckCheck.setButtonDrawable(R.drawable.vote_achieve_checkbox);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            if (isInvalidFileId(this.items.get(i).getFid())) {
                viewHolder.ivIcon.setImageResource(R.drawable.vote_item_default_icon_eyes);
            } else {
                ImageLoader.getInstance().displayImage("file://" + VoteConfig.getVoteItemPictureName(this.voteId, i), viewHolder.ivIcon, this.mOptions);
            }
            BitmapUtil.setImageLayer(viewHolder.ivIcon);
            viewHolder.rlItemLayout.setBackgroundResource(R.drawable.vote_item_background_eyes);
            viewHolder.rlOrderArea.setBackgroundResource(R.drawable.vote_item_order_background_eyes);
            viewHolder.ckCheck.setButtonDrawable(R.drawable.vote_achieve_checkbox_eyes);
        }
        if (this.solid) {
            if (this.items.get(i).isCheck()) {
                viewHolder.ckCheck.setChecked(true);
            } else {
                viewHolder.ckCheck.setChecked(false);
            }
            viewHolder.ckCheck.setEnabled(false);
        } else {
            if (this.items.get(i).isCheck()) {
                viewHolder.ckCheck.setChecked(true);
            } else {
                viewHolder.ckCheck.setChecked(false);
            }
            viewHolder.ckCheck.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.vote.VoteSingleItemAdapter.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (((VoteSingleItem) VoteSingleItemAdapter.this.items.get(i)).isCheck()) {
                        ((VoteSingleItem) VoteSingleItemAdapter.this.items.get(i)).setCheck(false);
                        VoteSingleItemAdapter.this.mCheckingListener.changeCheckStatus(i, false);
                    } else {
                        ((VoteSingleItem) VoteSingleItemAdapter.this.items.get(i)).setCheck(true);
                        VoteSingleItemAdapter.this.mCheckingListener.changeCheckStatus(i, true);
                    }
                }
            });
        }
        viewHolder.ivIcon.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.vote.VoteSingleItemAdapter.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (VoteConfig.isVoteItemPictureExist(VoteSingleItemAdapter.this.voteId, i)) {
                    Intent intent = new Intent(UpgradeConfig._INSTALL_ACTION);
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.addFlags(268435456);
                    intent.setDataAndType(UriUtils.getUri(VoteSingleItemAdapter.this.mContext, intent, new File(VoteConfig.getVoteItemPictureName(VoteSingleItemAdapter.this.voteId, i))), "image/*");
                    VoteSingleItemAdapter.this.mContext.startActivity(intent);
                    return;
                }
                MoHenApplication.moHenSelf.showToast("图片正在下载，请稍候再查看");
            }
        });
        return view;
    }

    class ViewHolder {
        private CheckBox ckCheck;
        private ImageView ivIcon;
        private RelativeLayout rlItemLayout;
        private RelativeLayout rlOrderArea;
        private TextView tvName;
        private TextView tvOrder;

        ViewHolder() {
        }
    }

    public boolean isInvalidFileId(String str) {
        return str.equals("000000000000000000000000");
    }

    private String getDownloadFileUrl(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", Configure.transferUrl("ClassSpace"));
        requestParams.put("mode", Configure.transferUrl("downloadByFid"));
        requestParams.put("key", Configure.transferUrl(this.userKey));
        requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
        requestParams.put("id", Configure.transferUrl(str));
        return ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadSuccess(int i, int i2, String str, Object obj, int i3) {
        Log.d("johnson", "load success " + str);
        this.mHandler.sendEmptyMessage(0);
    }
}
