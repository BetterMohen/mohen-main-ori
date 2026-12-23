package com.mohen.edu.main.cal;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes.dex */
public class ViewPagerOfCardCalendar extends ViewPager {
    private static final int solidItem = 12;
    private AdapterOfViewPagerCard mAdapterOfPagerCard;

    public ViewPagerOfCardCalendar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        init(context);
    }

    public ViewPagerOfCardCalendar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public ViewPagerOfCardCalendar(Context context) {
        super(context);
        init(context);
    }

    public AdapterOfViewPagerCard getCardPagerAdapter() {
        return this.mAdapterOfPagerCard;
    }

    private void init(Context context) {
        AdapterOfViewPagerCard adapterOfViewPagerCard = new AdapterOfViewPagerCard(context);
        this.mAdapterOfPagerCard = adapterOfViewPagerCard;
        setAdapter(adapterOfViewPagerCard);
        setCurrentItem(12);
    }
}
