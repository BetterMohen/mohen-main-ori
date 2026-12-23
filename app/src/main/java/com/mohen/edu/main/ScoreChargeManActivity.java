package com.mohen.edu.main;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import com.mohen.edu.main.adapter.ScoreChargeManAdapter;
import com.mohen.edu.main.adapter.ScoreItemAdapter;
import com.mohen.edu.main.bean.ScoreChargeManBean;
import com.mohen.edu.main.bean.ScoreItemBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScoreChargeManActivity extends BaseActivity {
    public static final long AUTO_FORGET_TIME = 3000;
    public static final int MSG_DISMISS_ADD_OR_REDUCE_LIST = 0;
    private List<ScoreItemBean> addScoreItemList;
    private String[] addScoreItems;
    private ListView lvItemList;
    private ListView lvMemberList;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.ScoreChargeManActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                ScoreChargeManActivity.this.lvItemList.setVisibility(4);
            }
        }
    };
    private ScoreChargeManAdapter mScoreChargeManAdapter;
    private ScoreItemAdapter mScoreItemAdapter;
    private List<ScoreChargeManBean> memberList;
    private String[] members;
    private List<ScoreItemBean> reduceScoreItemList;
    private String[] reduceScoreItems;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_score_charge_man_layout);
        initView();
        init();
    }

    private void initView() {
        this.lvMemberList = (ListView) findViewById(R.id.lvMemberList);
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
        this.members = getResources().getStringArray(R.array.fake_data);
        this.memberList = new ArrayList();
        for (int i3 = 0; i3 < this.members.length; i3++) {
            ScoreChargeManBean scoreChargeManBean = new ScoreChargeManBean();
            scoreChargeManBean.setUserNumber("s007");
            scoreChargeManBean.setUserName(this.members[i3]);
            scoreChargeManBean.setUserId("");
            this.memberList.add(scoreChargeManBean);
        }
        ScoreChargeManAdapter scoreChargeManAdapter = this.mScoreChargeManAdapter;
        if (scoreChargeManAdapter == null) {
            ScoreChargeManAdapter scoreChargeManAdapter2 = new ScoreChargeManAdapter(this, this.memberList, new ScoreChargeManAdapter.ScoreChargeManCallback() { // from class: com.mohen.edu.main.ScoreChargeManActivity.2
                @Override // com.mohen.edu.main.adapter.ScoreChargeManAdapter.ScoreChargeManCallback
                public void chooseAdd(ScoreChargeManBean scoreChargeManBean2) {
                    ScoreChargeManActivity.this.showScoreItems(true, scoreChargeManBean2);
                }

                @Override // com.mohen.edu.main.adapter.ScoreChargeManAdapter.ScoreChargeManCallback
                public void chooseReduce(ScoreChargeManBean scoreChargeManBean2) {
                    ScoreChargeManActivity.this.showScoreItems(false, scoreChargeManBean2);
                }
            });
            this.mScoreChargeManAdapter = scoreChargeManAdapter2;
            this.lvMemberList.setAdapter((ListAdapter) scoreChargeManAdapter2);
            return;
        }
        scoreChargeManAdapter.updateData(this.memberList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showScoreItems(boolean z, ScoreChargeManBean scoreChargeManBean) {
        if (z) {
            ScoreItemAdapter scoreItemAdapter = this.mScoreItemAdapter;
            if (scoreItemAdapter == null) {
                ScoreItemAdapter scoreItemAdapter2 = new ScoreItemAdapter(this, this.addScoreItemList);
                this.mScoreItemAdapter = scoreItemAdapter2;
                this.lvItemList.setAdapter((ListAdapter) scoreItemAdapter2);
            } else {
                scoreItemAdapter.updateData(this.addScoreItemList);
            }
            this.lvItemList.setOnItemClickListener(new MyOnItemClickListener(z, scoreChargeManBean));
        } else {
            ScoreItemAdapter scoreItemAdapter3 = this.mScoreItemAdapter;
            if (scoreItemAdapter3 == null) {
                ScoreItemAdapter scoreItemAdapter4 = new ScoreItemAdapter(this, this.reduceScoreItemList);
                this.mScoreItemAdapter = scoreItemAdapter4;
                this.lvItemList.setAdapter((ListAdapter) scoreItemAdapter4);
            } else {
                scoreItemAdapter3.updateData(this.reduceScoreItemList);
            }
            this.lvItemList.setOnItemClickListener(new MyOnItemClickListener(z, scoreChargeManBean));
        }
        this.lvItemList.setVisibility(0);
        this.mHandler.sendEmptyMessageDelayed(0, 3000L);
    }

    private class MyOnItemClickListener implements AdapterView.OnItemClickListener {
        private ScoreChargeManBean bean;
        private boolean isAdd;

        public MyOnItemClickListener(boolean z, ScoreChargeManBean scoreChargeManBean) {
            this.isAdd = z;
            this.bean = scoreChargeManBean;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (this.isAdd) {
                Log.d("johnson", "name " + this.bean.getUserName() + " add score because " + ((ScoreItemBean) ScoreChargeManActivity.this.addScoreItemList.get(i)).getItem());
                Toast.makeText(ScoreChargeManActivity.this, this.bean.getUserName() + "加分，加分原因是" + ((ScoreItemBean) ScoreChargeManActivity.this.addScoreItemList.get(i)).getItem(), 0).show();
            } else {
                Log.d("johnson", "name " + this.bean.getUserName() + " reduce score because " + ((ScoreItemBean) ScoreChargeManActivity.this.reduceScoreItemList.get(i)).getItem());
                Toast.makeText(ScoreChargeManActivity.this, this.bean.getUserName() + "减分，减分原因是" + ((ScoreItemBean) ScoreChargeManActivity.this.reduceScoreItemList.get(i)).getItem(), 0).show();
            }
            ScoreChargeManActivity.this.mHandler.removeMessages(0);
            ScoreChargeManActivity.this.lvItemList.setVisibility(4);
        }
    }
}
