package com.mohen.edu.main;

import android.os.Bundle;
import android.widget.ExpandableListView;
import com.mohen.edu.main.adapter.ExpandListViewAdapter;
import com.mohen.edu.main.bean.SpaceUnitChildBean;
import com.mohen.edu.main.bean.SpaceUnitGroupBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SpaceClearActivity extends BaseActivity {
    public static final String GROUP_ONE = "清理墨痕缓冲文件";
    public static final String GROUP_ONE_FIVE = "拍照缓存";
    public static final String GROUP_ONE_FOUR = "笔记类缓存";
    public static final String GROUP_ONE_ONE = "随堂测试缓存";
    public static final String GROUP_ONE_SIX = "投票缓存";
    public static final String GROUP_ONE_THREE = "思维导图缓存";
    public static final String GROUP_ONE_TWO = "升级更新缓存";
    public static final String GROUP_THREE = "清理系统文件";
    public static final String GROUP_TWO = "清理大文件";
    private List<ArrayList<SpaceUnitChildBean>> childs;
    private ExpandableListView expandListView;
    private ArrayList<SpaceUnitGroupBean> groups;
    private ExpandListViewAdapter mExpandAdapter;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_space_clear);
        init();
        initData();
    }

    private void init() {
        this.expandListView = (ExpandableListView) findViewById(R.id.expandListView);
        this.groups = new ArrayList<>();
        this.childs = new ArrayList();
    }

    private void initData() {
        this.groups.add(new SpaceUnitGroupBean(GROUP_ONE, false, false, false));
        this.groups.add(new SpaceUnitGroupBean(GROUP_TWO, false, false, false));
        this.groups.add(new SpaceUnitGroupBean(GROUP_THREE, false, false, false));
        ArrayList<SpaceUnitChildBean> arrayList = new ArrayList<>();
        arrayList.add(new SpaceUnitChildBean("", 0.0d, "", GROUP_ONE_ONE, "/sdcard/mohen/practice/", 0.0d, false, false));
        arrayList.add(new SpaceUnitChildBean("", 0.0d, "", GROUP_ONE_TWO, "/sdcard/mohen/insatll/", 0.0d, false, false));
        arrayList.add(new SpaceUnitChildBean("", 0.0d, "", GROUP_ONE_THREE, "/sdcard/mohen/mind/", 0.0d, false, false));
        arrayList.add(new SpaceUnitChildBean("", 0.0d, "", GROUP_ONE_FOUR, "/sdcard/mohen/note/", 0.0d, false, false));
        arrayList.add(new SpaceUnitChildBean("", 0.0d, "", GROUP_ONE_FIVE, "/sdcard/mohen/photo/", 0.0d, false, false));
        arrayList.add(new SpaceUnitChildBean("", 0.0d, "", GROUP_ONE_SIX, "/sdcard/mohen/vote/", 0.0d, false, false));
        this.childs.add(arrayList);
        notifyExpandListView();
    }

    private void notifyExpandListView() {
        ExpandListViewAdapter expandListViewAdapter = this.mExpandAdapter;
        if (expandListViewAdapter == null) {
            ExpandListViewAdapter expandListViewAdapter2 = new ExpandListViewAdapter(this, this.childs, this.groups);
            this.mExpandAdapter = expandListViewAdapter2;
            this.expandListView.setAdapter(expandListViewAdapter2);
            return;
        }
        expandListViewAdapter.updateExpandListViewResource(this.childs, this.groups);
    }
}
