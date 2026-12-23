package com.mohen.edu.main;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import com.mohen.edu.main.adapter.ScoreItemAdapter;
import com.mohen.edu.main.adapter.ScoreMointorGridAdapter;
import com.mohen.edu.main.bean.ScoreGroupBean;
import com.mohen.edu.main.bean.ScoreItemBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScoreMonitorActivity extends BaseActivity {
    public static final long AUTO_FORGET_TIME = 3000;
    public static final int MSG_DISMISS_ADD_OR_REDUCE_LIST = 0;
    private List<ScoreItemBean> addScoreItemList;
    private String[] addScoreItems;
    private GridView gridView;
    private String[] groupMember;
    private ListView lvItemList;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.ScoreMonitorActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                ScoreMonitorActivity.this.lvItemList.setVisibility(4);
            }
        }
    };
    private ScoreItemAdapter mScoreItemAdapter;
    private ScoreMointorGridAdapter mScoreMonitorGridAdapter;
    private List<ScoreGroupBean> memberList;
    private List<ScoreItemBean> reduceScoreItemList;
    private String[] reduceScoreItems;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_score_monitor_layout);
        initView();
        init();
    }

    private void initView() {
        this.gridView = (GridView) findViewById(R.id.gridView);
        this.lvItemList = (ListView) findViewById(R.id.lvItemList);
    }

    private void init() {
        this.addScoreItems = getResources().getStringArray(R.array.add_score_list);
        this.reduceScoreItems = getResources().getStringArray(R.array.reduce_score_list);
        this.addScoreItemList = new ArrayList();
        for (int i = 0; i < this.addScoreItems.length; i++) {
            ScoreItemBean scoreItemBean = new ScoreItemBean();
            scoreItemBean.setItem(this.addScoreItems[i]);
            scoreItemBean.setId("");
            this.addScoreItemList.add(scoreItemBean);
        }
        this.reduceScoreItemList = new ArrayList();
        for (int i2 = 0; i2 < this.reduceScoreItems.length; i2++) {
            ScoreItemBean scoreItemBean2 = new ScoreItemBean();
            scoreItemBean2.setItem(this.reduceScoreItems[i2]);
            scoreItemBean2.setId("");
            this.reduceScoreItemList.add(scoreItemBean2);
        }
        this.groupMember = getResources().getStringArray(R.array.group_fake_data);
        this.memberList = new ArrayList();
        for (int i3 = 0; i3 < this.groupMember.length; i3++) {
            ScoreGroupBean scoreGroupBean = new ScoreGroupBean();
            scoreGroupBean.setGroupId("");
            scoreGroupBean.setGroupName(this.groupMember[i3]);
            this.memberList.add(scoreGroupBean);
        }
        ScoreMointorGridAdapter scoreMointorGridAdapter = this.mScoreMonitorGridAdapter;
        if (scoreMointorGridAdapter == null) {
            ScoreMointorGridAdapter scoreMointorGridAdapter2 = new ScoreMointorGridAdapter(this, this.memberList, new ScoreMointorGridAdapter.ScoreGroupCallback() { // from class: com.mohen.edu.main.ScoreMonitorActivity.2
                @Override // com.mohen.edu.main.adapter.ScoreMointorGridAdapter.ScoreGroupCallback
                public void chooseAdd(ScoreGroupBean scoreGroupBean2) {
                    ScoreMonitorActivity.this.showScoreItems(true, scoreGroupBean2);
                }

                @Override // com.mohen.edu.main.adapter.ScoreMointorGridAdapter.ScoreGroupCallback
                public void chooseReduce(ScoreGroupBean scoreGroupBean2) {
                    ScoreMonitorActivity.this.showScoreItems(false, scoreGroupBean2);
                }
            });
            this.mScoreMonitorGridAdapter = scoreMointorGridAdapter2;
            this.gridView.setAdapter((ListAdapter) scoreMointorGridAdapter2);
            return;
        }
        scoreMointorGridAdapter.updateData(this.memberList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showScoreItems(boolean z, ScoreGroupBean scoreGroupBean) {
        if (z) {
            ScoreItemAdapter scoreItemAdapter = this.mScoreItemAdapter;
            if (scoreItemAdapter == null) {
                ScoreItemAdapter scoreItemAdapter2 = new ScoreItemAdapter(this, this.addScoreItemList);
                this.mScoreItemAdapter = scoreItemAdapter2;
                this.lvItemList.setAdapter((ListAdapter) scoreItemAdapter2);
            } else {
                scoreItemAdapter.updateData(this.addScoreItemList);
            }
            this.lvItemList.setOnItemClickListener(new MyOnItemClickListener(z, scoreGroupBean));
        } else {
            ScoreItemAdapter scoreItemAdapter3 = this.mScoreItemAdapter;
            if (scoreItemAdapter3 == null) {
                ScoreItemAdapter scoreItemAdapter4 = new ScoreItemAdapter(this, this.reduceScoreItemList);
                this.mScoreItemAdapter = scoreItemAdapter4;
                this.lvItemList.setAdapter((ListAdapter) scoreItemAdapter4);
            } else {
                scoreItemAdapter3.updateData(this.reduceScoreItemList);
            }
            this.lvItemList.setOnItemClickListener(new MyOnItemClickListener(z, scoreGroupBean));
        }
        this.lvItemList.setVisibility(0);
        this.mHandler.sendEmptyMessageDelayed(0, 3000L);
    }

    private class MyOnItemClickListener implements AdapterView.OnItemClickListener {
        private ScoreGroupBean bean;
        private boolean isAdd;

        public MyOnItemClickListener(boolean z, ScoreGroupBean scoreGroupBean) {
            this.isAdd = z;
            this.bean = scoreGroupBean;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (this.isAdd) {
                Log.d("johnson", "name " + this.bean.getGroupName() + " add score because " + ((ScoreItemBean) ScoreMonitorActivity.this.addScoreItemList.get(i)).getItem());
                Toast.makeText(ScoreMonitorActivity.this, this.bean.getGroupName() + "加分，加分原因是" + ((ScoreItemBean) ScoreMonitorActivity.this.addScoreItemList.get(i)).getItem(), 0).show();
            } else {
                Log.d("johnson", "name " + this.bean.getGroupName() + " reduce score because " + ((ScoreItemBean) ScoreMonitorActivity.this.reduceScoreItemList.get(i)).getItem());
                Toast.makeText(ScoreMonitorActivity.this, this.bean.getGroupName() + "减分，减分原因是" + ((ScoreItemBean) ScoreMonitorActivity.this.reduceScoreItemList.get(i)).getItem(), 0).show();
            }
            ScoreMonitorActivity.this.mHandler.removeMessages(0);
            ScoreMonitorActivity.this.lvItemList.setVisibility(4);
        }
    }
}
