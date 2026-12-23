package com.mohen.edu.main.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.mohen.edu.main.R;
import com.mohen.edu.main.adapter.SetScoreAdapter;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.bean.SetScoreItem;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ScoreItemDialog extends Dialog implements View.OnClickListener {
    private GridView addScoreGridView;
    private SetScoreAdapter mAddScoreSetAdapter;
    private ScoreItemDialogCallback mCallback;
    private Context mContext;
    private SetScoreAdapter mReduceScoreSetAdapter;
    private ArrayList<View> pageview;
    private GridView reduceScoreGridView;
    private TextView tvAddScore;
    private TextView tvReduceScore;
    private ViewPager viewPager;

    public interface ScoreItemDialogCallback {
        void setScore(SetScoreItem setScoreItem);
    }

    public ScoreItemDialog(Context context, ScoreItemDialogCallback scoreItemDialogCallback) {
        super(context, R.style.CustomDialog);
        this.mContext = context;
        this.mCallback = scoreItemDialogCallback;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(this.mContext).inflate(R.layout.score_item_dialog_layout, (ViewGroup) null), new ViewGroup.LayoutParams(MoHenApplication.moHenSelf.getWidth() / 2, MoHenApplication.moHenSelf.getHeight() / 2));
        setCanceledOnTouchOutside(false);
        initView();
    }

    private void initView() {
        this.viewPager = (ViewPager) findViewById(R.id.viewPager);
        LayoutInflater layoutInflater = getLayoutInflater();
        View viewInflate = layoutInflater.inflate(R.layout.score_dialog_set_score_layout, (ViewGroup) null);
        View viewInflate2 = layoutInflater.inflate(R.layout.score_dialog_set_score_layout, (ViewGroup) null);
        this.addScoreGridView = (GridView) viewInflate.findViewById(R.id.gridview);
        this.reduceScoreGridView = (GridView) viewInflate2.findViewById(R.id.gridview);
        loadAddScoreItems();
        loadReduceScoreItems();
        this.tvAddScore = (TextView) findViewById(R.id.tvAddScore);
        this.tvReduceScore = (TextView) findViewById(R.id.tvReduceScore);
        this.tvAddScore.setOnClickListener(this);
        this.tvReduceScore.setOnClickListener(this);
        ArrayList<View> arrayList = new ArrayList<>();
        this.pageview = arrayList;
        arrayList.add(viewInflate);
        this.pageview.add(viewInflate2);
        this.viewPager.setAdapter(new PagerAdapter() { // from class: com.mohen.edu.main.view.ScoreItemDialog.1
            @Override // androidx.viewpager.widget.PagerAdapter
            public boolean isViewFromObject(View view, Object obj) {
                return view == obj;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public int getCount() {
                return ScoreItemDialog.this.pageview.size();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public void destroyItem(View view, int i, Object obj) {
                ((ViewPager) view).removeView((View) ScoreItemDialog.this.pageview.get(i));
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public Object instantiateItem(View view, int i) {
                ((ViewPager) view).addView((View) ScoreItemDialog.this.pageview.get(i));
                return ScoreItemDialog.this.pageview.get(i);
            }
        });
        this.viewPager.setCurrentItem(0);
        this.tvAddScore.setTextColor(-16776961);
        this.viewPager.addOnPageChangeListener(new MyOnPageChangeListener());
    }

    public class MyOnPageChangeListener implements ViewPager.OnPageChangeListener {
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        public MyOnPageChangeListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            if (i == 0) {
                Log.d("johnson", "select page 0");
                ScoreItemDialog.this.tvAddScore.setTextColor(-16776961);
                ScoreItemDialog.this.tvReduceScore.setTextColor(-16777216);
            } else if (i == 1) {
                Log.d("johnson", "select page 1");
                ScoreItemDialog.this.tvAddScore.setTextColor(-16777216);
                ScoreItemDialog.this.tvReduceScore.setTextColor(-16776961);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.tvAddScore) {
            this.viewPager.setCurrentItem(0);
        } else {
            if (id != R.id.tvReduceScore) {
                return;
            }
            this.viewPager.setCurrentItem(1);
        }
    }

    private void loadAddScoreItems() {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.add_score_list);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            SetScoreItem setScoreItem = new SetScoreItem();
            setScoreItem.setId("");
            setScoreItem.setName(str);
            setScoreItem.setValue(1);
            arrayList.add(setScoreItem);
        }
        SetScoreAdapter setScoreAdapter = this.mAddScoreSetAdapter;
        if (setScoreAdapter == null) {
            SetScoreAdapter setScoreAdapter2 = new SetScoreAdapter(this.mContext, arrayList, new SetScoreAdapter.SetScoreCallback() { // from class: com.mohen.edu.main.view.ScoreItemDialog.2
                @Override // com.mohen.edu.main.adapter.SetScoreAdapter.SetScoreCallback
                public void chooseItem(SetScoreItem setScoreItem2) {
                    if (ScoreItemDialog.this.mCallback != null) {
                        ScoreItemDialog.this.mCallback.setScore(setScoreItem2);
                    }
                    ScoreItemDialog.this.dismiss();
                }
            });
            this.mAddScoreSetAdapter = setScoreAdapter2;
            this.addScoreGridView.setAdapter((ListAdapter) setScoreAdapter2);
            return;
        }
        setScoreAdapter.updateData(arrayList);
    }

    private void loadReduceScoreItems() {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.reduce_score_list);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            SetScoreItem setScoreItem = new SetScoreItem();
            setScoreItem.setId("");
            setScoreItem.setName(str);
            setScoreItem.setValue(-1);
            arrayList.add(setScoreItem);
        }
        SetScoreAdapter setScoreAdapter = this.mReduceScoreSetAdapter;
        if (setScoreAdapter == null) {
            SetScoreAdapter setScoreAdapter2 = new SetScoreAdapter(this.mContext, arrayList, new SetScoreAdapter.SetScoreCallback() { // from class: com.mohen.edu.main.view.ScoreItemDialog.3
                @Override // com.mohen.edu.main.adapter.SetScoreAdapter.SetScoreCallback
                public void chooseItem(SetScoreItem setScoreItem2) {
                    if (ScoreItemDialog.this.mCallback != null) {
                        ScoreItemDialog.this.mCallback.setScore(setScoreItem2);
                    }
                    ScoreItemDialog.this.dismiss();
                }
            });
            this.mReduceScoreSetAdapter = setScoreAdapter2;
            this.reduceScoreGridView.setAdapter((ListAdapter) setScoreAdapter2);
            return;
        }
        setScoreAdapter.updateData(arrayList);
    }
}
