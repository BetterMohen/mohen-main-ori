package com.mohen.edu.main.cal;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.mohen.edu.main.core.Configure;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class AdapterOfViewPagerCard extends PagerAdapter {
    private RelativeLayoutOfCardCalendar card;
    private Context mContext;
    private OnCellItemClick onCellItemClick;

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(View view) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return Integer.MAX_VALUE;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Parcelable saveState() {
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void startUpdate(View view) {
    }

    public AdapterOfViewPagerCard(Context context) {
        this.mContext = context;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(View view, int i) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar = Calendar.getInstance();
        try {
            calendar.setTime(simpleDateFormat.parse(Configure.getCurDate()));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        calendar.add(2, i - 12);
        RelativeLayoutOfCardCalendar relativeLayoutOfCardCalendar = new RelativeLayoutOfCardCalendar(this.mContext);
        relativeLayoutOfCardCalendar.setOnCellItemClick(this.onCellItemClick);
        relativeLayoutOfCardCalendar.setDateDisplay(calendar);
        relativeLayoutOfCardCalendar.notifyChanges();
        ((ViewPager) view).addView(relativeLayoutOfCardCalendar, 0);
        return relativeLayoutOfCardCalendar;
    }

    public void setOnCellItemClick(OnCellItemClick onCellItemClick) {
        this.onCellItemClick = onCellItemClick;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(View view, int i, Object obj) {
        ((ViewPager) view).removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == ((View) obj);
    }
}
