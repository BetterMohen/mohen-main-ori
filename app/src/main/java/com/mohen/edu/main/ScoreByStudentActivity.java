package com.mohen.edu.main;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.mohen.edu.main.adapter.GroupScoreMemberAdapter;
import com.mohen.edu.main.adapter.ScoreGroupAdapter;
import com.mohen.edu.main.adapter.ScorePersonAdapter;
import com.mohen.edu.main.bean.GroupScoreItem;
import com.mohen.edu.main.bean.PersonScoreItem;
import com.mohen.edu.main.bean.SetScoreItem;
import com.mohen.edu.main.view.ScoreItemDialog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScoreByStudentActivity extends BaseActivity {
    private Button btnAppraise;
    private TextView groupLayout;
    private ListView groupListView;
    private GridView groupMemberGridView;
    private LinearLayout llGroupMemberLayout;
    private GroupScoreMemberAdapter mGroupScoreMemberAdapter;
    private ScoreGroupAdapter mScoreGroupAdapter;
    private ScorePersonAdapter mScorePersonAdapter;
    private ArrayList<View> pageview;
    private GridView personGridView;
    private TextView personLayout;
    private ViewPager viewPager;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.score_by_student_layout);
        init();
    }

    private void init() {
        this.viewPager = (ViewPager) findViewById(R.id.viewPager);
        LayoutInflater layoutInflater = getLayoutInflater();
        View viewInflate = layoutInflater.inflate(R.layout.score_person_layout, (ViewGroup) null);
        View viewInflate2 = layoutInflater.inflate(R.layout.score_group_layout, (ViewGroup) null);
        this.personGridView = (GridView) viewInflate.findViewById(R.id.gridview);
        this.groupListView = (ListView) viewInflate2.findViewById(R.id.listview);
        this.groupMemberGridView = (GridView) viewInflate2.findViewById(R.id.gridview);
        this.llGroupMemberLayout = (LinearLayout) viewInflate2.findViewById(R.id.llGroupMemberLayout);
        Button button = (Button) viewInflate2.findViewById(R.id.btnAppraise);
        this.btnAppraise = button;
        button.setOnClickListener(this);
        loadPersonScoreData();
        loadGroupScoreData();
        this.personLayout = (TextView) findViewById(R.id.personLayout);
        this.groupLayout = (TextView) findViewById(R.id.groupLayout);
        this.personLayout.setOnClickListener(this);
        this.groupLayout.setOnClickListener(this);
        ArrayList<View> arrayList = new ArrayList<>();
        this.pageview = arrayList;
        arrayList.add(viewInflate);
        this.pageview.add(viewInflate2);
        this.viewPager.setAdapter(new PagerAdapter() { // from class: com.mohen.edu.main.ScoreByStudentActivity.1
            @Override // androidx.viewpager.widget.PagerAdapter
            public boolean isViewFromObject(View view, Object obj) {
                return view == obj;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public int getCount() {
                return ScoreByStudentActivity.this.pageview.size();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public void destroyItem(View view, int i, Object obj) {
                ((ViewPager) view).removeView((View) ScoreByStudentActivity.this.pageview.get(i));
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public Object instantiateItem(View view, int i) {
                ((ViewPager) view).addView((View) ScoreByStudentActivity.this.pageview.get(i));
                return ScoreByStudentActivity.this.pageview.get(i);
            }
        });
        this.viewPager.setCurrentItem(0);
        this.personLayout.setTextColor(-16776961);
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
                ScoreByStudentActivity.this.personLayout.setTextColor(-16776961);
                ScoreByStudentActivity.this.groupLayout.setTextColor(-16777216);
            } else if (i == 1) {
                Log.d("johnson", "select page 1");
                ScoreByStudentActivity.this.personLayout.setTextColor(-16777216);
                ScoreByStudentActivity.this.groupLayout.setTextColor(-16776961);
            }
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.groupLayout) {
            this.viewPager.setCurrentItem(1);
        } else {
            if (id != R.id.personLayout) {
                return;
            }
            this.viewPager.setCurrentItem(0);
        }
    }

    private void loadPersonScoreData() {
        String[] stringArray = getResources().getStringArray(R.array.student_list);
        String[] stringArray2 = getResources().getStringArray(R.array.student_account_list);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < stringArray.length; i++) {
            PersonScoreItem personScoreItem = new PersonScoreItem();
            personScoreItem.setAccount(stringArray2[i]);
            personScoreItem.setId("");
            personScoreItem.setName(stringArray[i]);
            arrayList.add(personScoreItem);
        }
        ScorePersonAdapter scorePersonAdapter = this.mScorePersonAdapter;
        if (scorePersonAdapter == null) {
            ScorePersonAdapter scorePersonAdapter2 = new ScorePersonAdapter(this, arrayList, new ScorePersonAdapter.ScorePersonCallback() { // from class: com.mohen.edu.main.ScoreByStudentActivity.2
                @Override // com.mohen.edu.main.adapter.ScorePersonAdapter.ScorePersonCallback
                public void setScore(final PersonScoreItem personScoreItem2) {
                    new ScoreItemDialog(ScoreByStudentActivity.this.mContext, new ScoreItemDialog.ScoreItemDialogCallback() { // from class: com.mohen.edu.main.ScoreByStudentActivity.2.1
                        @Override // com.mohen.edu.main.view.ScoreItemDialog.ScoreItemDialogCallback
                        public void setScore(SetScoreItem setScoreItem) {
                            if (setScoreItem.getValue() >= 0) {
                                Log.d("johnson", "给同学" + personScoreItem2.getName() + "加" + setScoreItem.getValue() + "分");
                            } else {
                                Log.d("johnson", "给同学" + personScoreItem2.getName() + "减" + Math.abs(setScoreItem.getValue()) + "分");
                            }
                        }
                    }).show();
                }
            });
            this.mScorePersonAdapter = scorePersonAdapter2;
            this.personGridView.setAdapter((ListAdapter) scorePersonAdapter2);
            return;
        }
        scorePersonAdapter.updateData(arrayList);
    }

    private void loadGroupScoreData() {
        String[] stringArray = getResources().getStringArray(R.array.group_fake_data);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < stringArray.length; i++) {
            GroupScoreItem groupScoreItem = new GroupScoreItem();
            groupScoreItem.setId("");
            groupScoreItem.setGroupName(stringArray[i]);
            groupScoreItem.setGroupMembers(getGroupMembers(i));
            arrayList.add(groupScoreItem);
        }
        ScoreGroupAdapter scoreGroupAdapter = this.mScoreGroupAdapter;
        if (scoreGroupAdapter == null) {
            ScoreGroupAdapter scoreGroupAdapter2 = new ScoreGroupAdapter(this, arrayList, new ScoreGroupAdapter.ScoreGroupCallback() { // from class: com.mohen.edu.main.ScoreByStudentActivity.3
                @Override // com.mohen.edu.main.adapter.ScoreGroupAdapter.ScoreGroupCallback
                public void setScore(GroupScoreItem groupScoreItem2) {
                    ScoreByStudentActivity.this.llGroupMemberLayout.setVisibility(0);
                    if (ScoreByStudentActivity.this.mGroupScoreMemberAdapter == null) {
                        ScoreByStudentActivity.this.mGroupScoreMemberAdapter = new GroupScoreMemberAdapter(ScoreByStudentActivity.this.mContext, groupScoreItem2.getGroupMembers());
                        ScoreByStudentActivity.this.groupMemberGridView.setAdapter((ListAdapter) ScoreByStudentActivity.this.mGroupScoreMemberAdapter);
                        ScoreByStudentActivity.this.btnAppraise.setText(ScoreByStudentActivity.this.getString(R.string.appraise_number, new Object[]{ScoreByStudentActivity.this.mGroupScoreMemberAdapter.getCheckNumber() + ""}));
                    } else {
                        ScoreByStudentActivity.this.mGroupScoreMemberAdapter.updateData(groupScoreItem2.getGroupMembers());
                        ScoreByStudentActivity.this.btnAppraise.setText(ScoreByStudentActivity.this.getString(R.string.appraise_number, new Object[]{ScoreByStudentActivity.this.mGroupScoreMemberAdapter.getCheckNumber() + ""}));
                    }
                }
            });
            this.mScoreGroupAdapter = scoreGroupAdapter2;
            this.groupListView.setAdapter((ListAdapter) scoreGroupAdapter2);
            return;
        }
        scoreGroupAdapter.updateData(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private List<PersonScoreItem> getGroupMembers(int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        switch (i) {
            case 0:
                String[] stringArray = getResources().getStringArray(R.array.group_0_members);
                while (i2 < stringArray.length) {
                    PersonScoreItem personScoreItem = new PersonScoreItem();
                    personScoreItem.setId("");
                    personScoreItem.setAccount("s001");
                    personScoreItem.setName(stringArray[i2]);
                    personScoreItem.setCheck(true);
                    arrayList.add(personScoreItem);
                    i2++;
                }
                return arrayList;
            case 1:
                String[] stringArray2 = getResources().getStringArray(R.array.group_1_members);
                while (i2 < stringArray2.length) {
                    PersonScoreItem personScoreItem2 = new PersonScoreItem();
                    personScoreItem2.setId("");
                    personScoreItem2.setAccount("s001");
                    personScoreItem2.setName(stringArray2[i2]);
                    personScoreItem2.setCheck(true);
                    arrayList.add(personScoreItem2);
                    i2++;
                }
                return arrayList;
            case 2:
                String[] stringArray3 = getResources().getStringArray(R.array.group_2_members);
                while (i2 < stringArray3.length) {
                    PersonScoreItem personScoreItem3 = new PersonScoreItem();
                    personScoreItem3.setId("");
                    personScoreItem3.setAccount("s001");
                    personScoreItem3.setName(stringArray3[i2]);
                    personScoreItem3.setCheck(true);
                    arrayList.add(personScoreItem3);
                    i2++;
                }
                return arrayList;
            case 3:
                String[] stringArray4 = getResources().getStringArray(R.array.group_3_members);
                while (i2 < stringArray4.length) {
                    PersonScoreItem personScoreItem4 = new PersonScoreItem();
                    personScoreItem4.setId("");
                    personScoreItem4.setAccount("s001");
                    personScoreItem4.setName(stringArray4[i2]);
                    personScoreItem4.setCheck(true);
                    arrayList.add(personScoreItem4);
                    i2++;
                }
                return arrayList;
            case 4:
                String[] stringArray5 = getResources().getStringArray(R.array.group_4_members);
                while (i2 < stringArray5.length) {
                    PersonScoreItem personScoreItem5 = new PersonScoreItem();
                    personScoreItem5.setId("");
                    personScoreItem5.setAccount("s001");
                    personScoreItem5.setName(stringArray5[i2]);
                    personScoreItem5.setCheck(true);
                    arrayList.add(personScoreItem5);
                    i2++;
                }
                return arrayList;
            case 5:
                String[] stringArray6 = getResources().getStringArray(R.array.group_5_members);
                while (i2 < stringArray6.length) {
                    PersonScoreItem personScoreItem6 = new PersonScoreItem();
                    personScoreItem6.setId("");
                    personScoreItem6.setAccount("s001");
                    personScoreItem6.setName(stringArray6[i2]);
                    personScoreItem6.setCheck(true);
                    arrayList.add(personScoreItem6);
                    i2++;
                }
                return arrayList;
            case 6:
                String[] stringArray7 = getResources().getStringArray(R.array.group_6_members);
                while (i2 < stringArray7.length) {
                    PersonScoreItem personScoreItem7 = new PersonScoreItem();
                    personScoreItem7.setId("");
                    personScoreItem7.setAccount("s001");
                    personScoreItem7.setName(stringArray7[i2]);
                    personScoreItem7.setCheck(true);
                    arrayList.add(personScoreItem7);
                    i2++;
                }
                return arrayList;
            case 7:
                String[] stringArray8 = getResources().getStringArray(R.array.group_7_members);
                while (i2 < stringArray8.length) {
                    PersonScoreItem personScoreItem8 = new PersonScoreItem();
                    personScoreItem8.setId("");
                    personScoreItem8.setAccount("s001");
                    personScoreItem8.setName(stringArray8[i2]);
                    personScoreItem8.setCheck(true);
                    arrayList.add(personScoreItem8);
                    i2++;
                }
                return arrayList;
            case 8:
                String[] stringArray9 = getResources().getStringArray(R.array.group_8_members);
                while (i2 < stringArray9.length) {
                    PersonScoreItem personScoreItem9 = new PersonScoreItem();
                    personScoreItem9.setId("");
                    personScoreItem9.setAccount("s001");
                    personScoreItem9.setName(stringArray9[i2]);
                    personScoreItem9.setCheck(true);
                    arrayList.add(personScoreItem9);
                    i2++;
                }
                return arrayList;
            default:
                return arrayList;
        }
    }
}
