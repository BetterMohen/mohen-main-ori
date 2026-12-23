package com.mohen.practice.adapter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.loopj.android.http.RequestParams;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.MediaHelper;
import com.mohen.practice.entity.AttachFileUnit;
import com.mohen.practice.utils.FileOpenUtil;
import com.mohen.practice.utils.FileType;
import com.mohen.practice.utils.ServerFileUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MyAttachFileAdapter extends BaseAdapter {
    private List<AttachFileUnit> attachs;
    private Context mContext;
    private LayoutInflater mInflater;
    private MediaHelper mMediaHelper;
    private String practiceInfo;
    private String uid;
    private int curPlayAudioTiOrder = 0;
    private int curPlayAudioListOrder = 0;
    private int tiOrder = 0;
    private List<Boolean> fileWholeSign = new ArrayList();

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public MyAttachFileAdapter(Context mContext, List<AttachFileUnit> attachs, MediaHelper mMediaHelper) {
        this.mContext = mContext;
        this.attachs = attachs;
        this.mMediaHelper = mMediaHelper;
    }

    public void setInfo(String uid, String practiceInfo, int curPlayAudioTiOrder, int curPlayAudioListOrder, int tiOrder, List<Boolean> fileWholeSign) {
        this.uid = uid;
        this.practiceInfo = practiceInfo;
        this.curPlayAudioTiOrder = curPlayAudioTiOrder;
        this.curPlayAudioListOrder = curPlayAudioListOrder;
        this.tiOrder = tiOrder;
        this.fileWholeSign = fileWholeSign;
    }

    public void updateData(List<AttachFileUnit> attachs) {
        this.attachs = attachs;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.attachs.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.attachs.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.attach_file_item_layout, (ViewGroup) null);
        final ViewHolder viewHolder = new ViewHolder();
        viewHolder.tvAttachName = (TextView) viewInflate.findViewById(R.id.tvAttachName);
        viewHolder.ivAttachIcon = (ImageView) viewInflate.findViewById(R.id.ivAttachIcon);
        viewHolder.ivDownload = (ImageView) viewInflate.findViewById(R.id.ivDownload);
        viewHolder.ivOpen = (ImageView) viewInflate.findViewById(R.id.ivOpen);
        viewHolder.ivAudioOperation = (ImageView) viewInflate.findViewById(R.id.ivAudioOperation);
        viewHolder.pbProgress = (ProgressBar) viewInflate.findViewById(R.id.pbProgress);
        viewInflate.setTag(viewHolder);
        viewHolder.tvAttachName.setText(this.attachs.get(position).getName());
        viewHolder.ivAttachIcon.setImageResource(R.drawable.attach_icon_doc);
        viewHolder.ivDownload.setImageResource(R.drawable.attach_file_download);
        viewHolder.ivOpen.setImageResource(R.drawable.attach_file_open);
        if (FileType.isDocFileType(this.attachs.get(position).getName())) {
            viewHolder.ivAttachIcon.setImageResource(R.drawable.attach_icon_doc);
        } else if (FileType.isImageFileType(this.attachs.get(position).getName())) {
            viewHolder.ivAttachIcon.setImageResource(R.drawable.attach_icon_pic);
        } else if (FileType.isAudioFileType(this.attachs.get(position).getName())) {
            viewHolder.ivAttachIcon.setImageResource(R.drawable.attach_icon_audio);
            viewHolder.ivOpen.setVisibility(8);
            viewHolder.ivAudioOperation.setVisibility(0);
            if (this.mMediaHelper.getMediaPlayer() != null && this.mMediaHelper.getMediaPlayer().isPlaying() && this.curPlayAudioTiOrder == this.tiOrder && this.curPlayAudioListOrder == position) {
                viewHolder.ivAudioOperation.setImageResource(R.drawable.audio_pause);
            } else {
                viewHolder.ivAudioOperation.setImageResource(R.drawable.audio_play);
            }
        } else if (FileType.isVideoFileType(this.attachs.get(position).getName())) {
            viewHolder.ivAttachIcon.setImageResource(R.drawable.attach_icon_video);
        }
        if (position < this.fileWholeSign.size() && this.fileWholeSign.get(position).booleanValue()) {
            viewHolder.ivDownload.setVisibility(8);
            if (!FileType.isAudioFileType(this.attachs.get(position).getName())) {
                viewHolder.ivOpen.setVisibility(0);
                viewHolder.ivAudioOperation.setVisibility(8);
                viewHolder.pbProgress.setVisibility(8);
            } else {
                viewHolder.ivOpen.setVisibility(8);
                viewHolder.ivAudioOperation.setVisibility(0);
                viewHolder.pbProgress.setVisibility(8);
            }
        } else {
            viewHolder.ivDownload.setVisibility(0);
            viewHolder.ivOpen.setVisibility(8);
            viewHolder.ivAudioOperation.setVisibility(8);
            viewHolder.pbProgress.setVisibility(8);
        }
        viewHolder.ivDownload.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.adapter.MyAttachFileAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                viewHolder.ivDownload.setVisibility(8);
                viewHolder.ivOpen.setVisibility(8);
                viewHolder.pbProgress.setVisibility(0);
                ServerFileUtil serverFileUtil = new ServerFileUtil(MyAttachFileAdapter.this.getAttachFileUrl(MyApplication.getUserKey(), ((AttachFileUnit) MyAttachFileAdapter.this.attachs.get(position)).getId()), ((AttachFileUnit) MyAttachFileAdapter.this.attachs.get(position)).getMd5(), ((AttachFileUnit) MyAttachFileAdapter.this.attachs.get(position)).getPath());
                serverFileUtil.setCheckFileListener(new ServerFileUtil.CheckFileListener() { // from class: com.mohen.practice.adapter.MyAttachFileAdapter.1.1
                    @Override // com.mohen.practice.utils.ServerFileUtil.CheckFileListener
                    public void checkFileSuccess() {
                        try {
                            Toast.makeText(MyAttachFileAdapter.this.mContext, "文件下载成功", 0).show();
                            viewHolder.ivDownload.setVisibility(8);
                            viewHolder.pbProgress.setVisibility(8);
                            if (position < MyAttachFileAdapter.this.attachs.size()) {
                                if (FileType.isAudioFileType(((AttachFileUnit) MyAttachFileAdapter.this.attachs.get(position)).getName())) {
                                    viewHolder.ivOpen.setVisibility(8);
                                    viewHolder.ivAudioOperation.setVisibility(0);
                                } else {
                                    viewHolder.ivOpen.setVisibility(0);
                                    viewHolder.ivAudioOperation.setVisibility(8);
                                }
                                MyAttachFileAdapter.this.fileWholeSign.set(position, true);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    @Override // com.mohen.practice.utils.ServerFileUtil.CheckFileListener
                    public void checkFileFail(String reason) {
                        try {
                            Toast.makeText(MyAttachFileAdapter.this.mContext, "文件下载失败", 0).show();
                            viewHolder.ivOpen.setVisibility(8);
                            viewHolder.ivDownload.setVisibility(0);
                            viewHolder.pbProgress.setVisibility(8);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
                serverFileUtil.checkFile(true);
            }
        });
        viewHolder.ivOpen.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.adapter.MyAttachFileAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    if (FileType.isVideoFileType(((AttachFileUnit) MyAttachFileAdapter.this.attachs.get(position)).getName())) {
                        ComponentName componentName = new ComponentName("com.mohen.edu.videoplayer", "com.mohen.edu.videoplayer.MainActivity");
                        Intent intent = new Intent();
                        intent.setComponent(componentName);
                        intent.setFlags(268435456);
                        intent.putExtra("videoPath", ((AttachFileUnit) MyAttachFileAdapter.this.attachs.get(position)).getPath());
                        MyAttachFileAdapter.this.mContext.startActivity(intent);
                    } else {
                        FileOpenUtil.openFile(((AttachFileUnit) MyAttachFileAdapter.this.attachs.get(position)).getName(), new File(((AttachFileUnit) MyAttachFileAdapter.this.attachs.get(position)).getPath()), MyAttachFileAdapter.this.mContext);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(MyAttachFileAdapter.this.mContext, "不存在打开该类型文件的应用", 0).show();
                }
            }
        });
        viewHolder.ivAudioOperation.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.adapter.MyAttachFileAdapter.3
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (MyAttachFileAdapter.this.mMediaHelper.getPlaySignString() != null && !MediaHelper.makePlaySignString(MyAttachFileAdapter.this.uid, 0, MyAttachFileAdapter.this.curPlayAudioListOrder, MyAttachFileAdapter.this.curPlayAudioListOrder, 0, MyAttachFileAdapter.this.practiceInfo).equals(MyAttachFileAdapter.this.mMediaHelper.getPlaySignString())) {
                    MyAttachFileAdapter.this.mMediaHelper.release();
                }
                if (MyAttachFileAdapter.this.mMediaHelper.getMediaPlayer() != null) {
                    if (MyAttachFileAdapter.this.curPlayAudioTiOrder != MyAttachFileAdapter.this.tiOrder || MyAttachFileAdapter.this.curPlayAudioListOrder != position) {
                        MyAttachFileAdapter.this.mMediaHelper.release();
                        MyAttachFileAdapter myAttachFileAdapter = MyAttachFileAdapter.this;
                        myAttachFileAdapter.playNewAudio(viewHolder, position, myAttachFileAdapter.attachs);
                        return;
                    } else if (MyAttachFileAdapter.this.mMediaHelper.getMediaPlayer().isPlaying()) {
                        viewHolder.ivAudioOperation.setImageResource(R.drawable.audio_play);
                        MyAttachFileAdapter.this.mMediaHelper.pause();
                        return;
                    } else {
                        viewHolder.ivAudioOperation.setImageResource(R.drawable.audio_pause);
                        MyAttachFileAdapter.this.mMediaHelper.restart();
                        return;
                    }
                }
                viewHolder.ivOpen.setVisibility(8);
                viewHolder.ivAudioOperation.setVisibility(0);
                viewHolder.ivAudioOperation.setImageResource(R.drawable.audio_pause);
                MyAttachFileAdapter myAttachFileAdapter2 = MyAttachFileAdapter.this;
                myAttachFileAdapter2.playNewAudio(viewHolder, position, myAttachFileAdapter2.attachs);
            }
        });
        return viewInflate;
    }

    class ViewHolder {
        public ImageView ivAttachIcon;
        public ImageView ivAudioOperation;
        public ImageView ivDownload;
        public ImageView ivOpen;
        public ProgressBar pbProgress;
        public TextView tvAttachName;

        ViewHolder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getAttachFileUrl(String key, String id) {
        if (id == null || id.equals("")) {
            Log.e("johnson", "parser practice id is null");
            return "";
        }
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", Config.transferUrl("ClassSpace"));
        requestParams.put("mode", Config.transferUrl("downloadByFid"));
        requestParams.put("key", Config.transferUrl(key));
        requestParams.put("rid", Config.transferUrl(Config.getRandomString()));
        requestParams.put("id", Config.transferUrl(id));
        StringBuilder sb = new StringBuilder();
        MyApplication myApplication = MyApplication.self;
        String string = sb.append(MyApplication.getUrlHeader()).append("?").append(requestParams.toString()).toString();
        Log.d("johnson", "practice url is " + string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playNewAudio(final ViewHolder holder, int position, List<AttachFileUnit> attachs) {
        this.mMediaHelper.init(new MediaHelper.MediaPlayerCallback() { // from class: com.mohen.practice.adapter.MyAttachFileAdapter.4
            @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
            public void playProgress(int progress) {
            }

            @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
            public void playProgress(int progress, int tiId, int index) {
            }

            @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
            public void playComplete() {
                holder.ivAudioOperation.setImageResource(R.drawable.audio_play);
                Log.d("johnson", "play end");
            }

            @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
            public void playBreak() {
                holder.ivAudioOperation.setImageResource(R.drawable.audio_play);
                Log.d("johnson", "play break");
                MyAttachFileAdapter.this.notifyDataSetChanged();
            }
        });
        this.mMediaHelper.play(attachs.get(position).getPath());
        this.curPlayAudioTiOrder = this.tiOrder;
        this.curPlayAudioListOrder = position;
        this.mMediaHelper.setPlaySignString(MediaHelper.makePlaySignString(this.uid, 0, position, position, 0, this.practiceInfo));
    }
}
