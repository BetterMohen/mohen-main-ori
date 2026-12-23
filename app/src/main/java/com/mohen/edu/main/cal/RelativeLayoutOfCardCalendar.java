package com.mohen.edu.main.cal;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class RelativeLayoutOfCardCalendar extends RelativeLayout {
    private LinearLayout cardGrid;
    private TextView cardTitle;
    private ArrayList<CheckableLayout> cells;
    private Calendar dateDisplay;
    private int itemLayout;
    private OnCellItemClick mOnCellItemClick;
    private OnItemRender mOnItemRender;
    private OnItemRender mOnItemRenderDefault;

    private int getDaySpacing(int i) {
        if (1 == i) {
            return 6;
        }
        return i - 2;
    }

    private int getDaySpacingEnd(int i) {
        return 8 - i;
    }

    public RelativeLayoutOfCardCalendar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.itemLayout = R.layout.card_item_simple;
        this.cells = new ArrayList<>();
        init(context);
    }

    public RelativeLayoutOfCardCalendar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.itemLayout = R.layout.card_item_simple;
        this.cells = new ArrayList<>();
        init(context);
    }

    public RelativeLayoutOfCardCalendar(Context context) {
        super(context);
        this.itemLayout = R.layout.card_item_simple;
        this.cells = new ArrayList<>();
        init(context);
    }

    private void init(Context context) {
        if (isInEditMode()) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.card_view, (ViewGroup) null, false);
        if (this.dateDisplay == null) {
            this.dateDisplay = Calendar.getInstance();
        }
        this.cardTitle = (TextView) viewInflate.findViewById(R.id.cardTitle);
        this.cardGrid = (LinearLayout) viewInflate.findViewById(R.id.cardGrid);
        this.cardTitle.setText(new SimpleDateFormat("MMM yyyy", Locale.getDefault()).format(this.dateDisplay.getTime()));
        Calendar calendar = Calendar.getInstance();
        calendar.set(7, 2);
        ((TextView) viewInflate.findViewById(R.id.cardDay1)).setText(calendar.getDisplayName(7, 1, Locale.getDefault()));
        calendar.add(7, 1);
        ((TextView) viewInflate.findViewById(R.id.cardDay2)).setText(calendar.getDisplayName(7, 1, Locale.getDefault()));
        calendar.add(7, 1);
        ((TextView) viewInflate.findViewById(R.id.cardDay3)).setText(calendar.getDisplayName(7, 1, Locale.getDefault()));
        calendar.add(7, 1);
        ((TextView) viewInflate.findViewById(R.id.cardDay4)).setText(calendar.getDisplayName(7, 1, Locale.getDefault()));
        calendar.add(7, 1);
        ((TextView) viewInflate.findViewById(R.id.cardDay5)).setText(calendar.getDisplayName(7, 1, Locale.getDefault()));
        calendar.add(7, 1);
        ((TextView) viewInflate.findViewById(R.id.cardDay6)).setText(calendar.getDisplayName(7, 1, Locale.getDefault()));
        calendar.add(7, 1);
        ((TextView) viewInflate.findViewById(R.id.cardDay7)).setText(calendar.getDisplayName(7, 1, Locale.getDefault()));
        if (ProtectedEyesUtils.getUIMode() == 0) {
            ((TextView) viewInflate.findViewById(R.id.cardDay1)).setTextColor(Color.parseColor("#32cd99"));
            ((TextView) viewInflate.findViewById(R.id.cardDay2)).setTextColor(Color.parseColor("#32cd99"));
            ((TextView) viewInflate.findViewById(R.id.cardDay3)).setTextColor(Color.parseColor("#32cd99"));
            ((TextView) viewInflate.findViewById(R.id.cardDay4)).setTextColor(Color.parseColor("#32cd99"));
            ((TextView) viewInflate.findViewById(R.id.cardDay5)).setTextColor(Color.parseColor("#32cd99"));
            ((TextView) viewInflate.findViewById(R.id.cardDay6)).setTextColor(Color.parseColor("#32cd99"));
            ((TextView) viewInflate.findViewById(R.id.cardDay7)).setTextColor(Color.parseColor("#32cd99"));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            ((TextView) viewInflate.findViewById(R.id.cardDay1)).setTextColor(Color.parseColor("#3D392B"));
            ((TextView) viewInflate.findViewById(R.id.cardDay2)).setTextColor(Color.parseColor("#3D392B"));
            ((TextView) viewInflate.findViewById(R.id.cardDay3)).setTextColor(Color.parseColor("#3D392B"));
            ((TextView) viewInflate.findViewById(R.id.cardDay4)).setTextColor(Color.parseColor("#3D392B"));
            ((TextView) viewInflate.findViewById(R.id.cardDay5)).setTextColor(Color.parseColor("#3D392B"));
            ((TextView) viewInflate.findViewById(R.id.cardDay6)).setTextColor(Color.parseColor("#3D392B"));
            ((TextView) viewInflate.findViewById(R.id.cardDay7)).setTextColor(Color.parseColor("#3D392B"));
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        new Intent().setClass(context, ClassAffairActivity.class);
        for (int i = 0; i < this.cardGrid.getChildCount(); i++) {
            LinearLayout linearLayout = (LinearLayout) this.cardGrid.getChildAt(i);
            for (int i2 = 0; i2 < linearLayout.getChildCount(); i2++) {
                CheckableLayout checkableLayout = (CheckableLayout) linearLayout.getChildAt(i2);
                checkableLayout.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.cal.RelativeLayoutOfCardCalendar.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Iterator it = RelativeLayoutOfCardCalendar.this.cells.iterator();
                        while (it.hasNext()) {
                            ((CheckableLayout) it.next()).setChecked(false);
                        }
                        ((CheckableLayout) view).setChecked(true);
                        if (RelativeLayoutOfCardCalendar.this.getOnCellItemClick() != null) {
                            RelativeLayoutOfCardCalendar.this.getOnCellItemClick().onCellClick(view, (CardGridItem) view.getTag());
                        }
                    }
                });
                checkableLayout.addView(layoutInflaterFrom.inflate(this.itemLayout, (ViewGroup) checkableLayout, false));
                this.cells.add(checkableLayout);
            }
        }
        addView(viewInflate);
        this.mOnItemRenderDefault = new OnItemRender() { // from class: com.mohen.edu.main.cal.RelativeLayoutOfCardCalendar.2
            @Override // com.mohen.edu.main.cal.OnItemRender
            public void onRender(CheckableLayout checkableLayout2, CardGridItem cardGridItem) {
                ((TextView) checkableLayout2.getChildAt(0)).setText(cardGridItem.getDayOfMonth().toString());
            }
        };
    }

    private void updateCells() {
        Calendar calendar;
        Calendar calendar2;
        Integer numValueOf = 0;
        Calendar calendar3 = this.dateDisplay;
        if (calendar3 != null) {
            calendar = (Calendar) calendar3.clone();
        } else {
            calendar = Calendar.getInstance();
        }
        calendar.set(5, 1);
        int daySpacing = getDaySpacing(calendar.get(7));
        if (daySpacing > 0) {
            Calendar calendar4 = Calendar.getInstance();
            calendar4.set(2, calendar.get(2));
            calendar4.add(2, -1);
            calendar4.set(5, calendar4.getActualMaximum(5));
            int i = calendar4.get(5);
            for (int i2 = (i - daySpacing) + 1; i2 < i + 1; i2++) {
                CheckableLayout checkableLayout = this.cells.get(numValueOf.intValue());
                checkableLayout.setTag(new CardGridItem(Integer.valueOf(i2)).setEnabled(false));
                checkableLayout.setEnabled(false);
                OnItemRender onItemRender = this.mOnItemRender;
                if (onItemRender == null) {
                    onItemRender = this.mOnItemRenderDefault;
                }
                onItemRender.onRender(checkableLayout, (CardGridItem) checkableLayout.getTag());
                numValueOf = Integer.valueOf(numValueOf.intValue() + 1);
            }
        }
        calendar.set(5, calendar.getActualMaximum(5));
        int i3 = calendar.get(5) + 1;
        Calendar calendar5 = Calendar.getInstance();
        int i4 = calendar5.get(1);
        int i5 = calendar5.get(2) - 1;
        int i6 = calendar5.get(5);
        for (int i7 = calendar.get(5); i7 < i3; i7++) {
            calendar.set(5, i7);
            Calendar calendar6 = (Calendar) calendar.clone();
            CheckableLayout checkableLayout2 = this.cells.get(numValueOf.intValue());
            checkableLayout2.setTag(new CardGridItem(Integer.valueOf(i7)).setEnabled(true).setDate(calendar6));
            checkableLayout2.setEnabled(true);
            checkableLayout2.setVisibility(0);
            OnItemRender onItemRender2 = this.mOnItemRender;
            if (onItemRender2 == null) {
                onItemRender2 = this.mOnItemRenderDefault;
            }
            onItemRender2.onRender(checkableLayout2, (CardGridItem) checkableLayout2.getTag());
            if (i7 == i6 && calendar.get(1) == i4 && calendar.get(2) == i5 + 1) {
                checkableLayout2.setBackgroundResource(R.color.week_day_text_color);
            }
            numValueOf = Integer.valueOf(numValueOf.intValue() + 1);
        }
        Calendar calendar7 = this.dateDisplay;
        if (calendar7 != null) {
            calendar2 = (Calendar) calendar7.clone();
        } else {
            calendar2 = Calendar.getInstance();
        }
        calendar2.set(5, calendar2.getActualMaximum(5));
        int daySpacingEnd = getDaySpacingEnd(calendar2.get(7));
        if (daySpacingEnd > 0) {
            int i8 = 0;
            while (i8 < daySpacingEnd) {
                CheckableLayout checkableLayout3 = this.cells.get(numValueOf.intValue());
                i8++;
                checkableLayout3.setTag(new CardGridItem(Integer.valueOf(i8)).setEnabled(false));
                checkableLayout3.setEnabled(false);
                checkableLayout3.setVisibility(0);
                OnItemRender onItemRender3 = this.mOnItemRender;
                if (onItemRender3 == null) {
                    onItemRender3 = this.mOnItemRenderDefault;
                }
                onItemRender3.onRender(checkableLayout3, (CardGridItem) checkableLayout3.getTag());
                numValueOf = Integer.valueOf(numValueOf.intValue() + 1);
            }
        }
        Logger.debug("Calendar card counter is " + numValueOf + "; cells size is " + this.cells.size());
        int size = this.cells.size() - numValueOf.intValue();
        if (size == 14) {
            LinearLayout linearLayout = this.cardGrid;
            linearLayout.getChildAt(linearLayout.getChildCount() - 1).setVisibility(8);
            LinearLayout linearLayout2 = this.cardGrid;
            linearLayout2.getChildAt(linearLayout2.getChildCount() - 2).setVisibility(8);
        }
        if (size == 7) {
            LinearLayout linearLayout3 = this.cardGrid;
            linearLayout3.getChildAt(linearLayout3.getChildCount() - 1).setVisibility(8);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.cells.size() <= 0) {
            return;
        }
        int i5 = (i3 - i) / 7;
        Iterator<CheckableLayout> it = this.cells.iterator();
        while (it.hasNext()) {
            it.next().getLayoutParams().height = i5;
        }
    }

    public int getItemLayout() {
        return this.itemLayout;
    }

    public void setItemLayout(int i) {
        this.itemLayout = i;
    }

    public OnItemRender getOnItemRender() {
        return this.mOnItemRender;
    }

    public void setOnItemRender(OnItemRender onItemRender) {
        this.mOnItemRender = onItemRender;
    }

    public Calendar getDateDisplay() {
        return this.dateDisplay;
    }

    public void setDateDisplay(Calendar calendar) {
        this.dateDisplay = calendar;
        this.cardTitle.setText(new SimpleDateFormat("MMM yyyy", Locale.getDefault()).format(calendar.getTime()));
    }

    public OnCellItemClick getOnCellItemClick() {
        return this.mOnCellItemClick;
    }

    public void setOnCellItemClick(OnCellItemClick onCellItemClick) {
        this.mOnCellItemClick = onCellItemClick;
    }

    public void notifyChanges() {
        updateCells();
    }
}
