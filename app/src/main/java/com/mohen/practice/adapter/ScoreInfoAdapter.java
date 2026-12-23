package com.mohen.practice.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.entity.PaperCorrectQuestionUnit;
import com.mohen.practice.entity.PaperCorrectRectUnit;
import com.mohen.practice.utils.IndexComparator;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ScoreInfoAdapter extends BaseAdapter {
    private List<PaperCorrectRectUnit> afterOrderUnits;
    private Context mContext;
    private LayoutInflater mInflater;
    private List<PaperCorrectQuestionUnit> questionUnits;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public ScoreInfoAdapter(Context mContext, List<PaperCorrectQuestionUnit> questionUnits) {
        this.mContext = mContext;
        this.questionUnits = questionUnits;
        orderQutstionUnit();
    }

    public void updateData(List<PaperCorrectQuestionUnit> questionUnits) {
        this.questionUnits = questionUnits;
        orderQutstionUnit();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return getCorrectCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.afterOrderUnits.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (convertView == null) {
            convertView = layoutInflaterFrom.inflate(R.layout.score_info_item_layout, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.llItemInfo = (LinearLayout) convertView.findViewById(R.id.llItemInfo);
            viewHolder.tvBigOrder = (TextView) convertView.findViewById(R.id.tvBigOrder);
            viewHolder.tvOrder = (TextView) convertView.findViewById(R.id.tvOrder);
            viewHolder.tvTotal = (TextView) convertView.findViewById(R.id.tvTotal);
            viewHolder.tvGetScore = (TextView) convertView.findViewById(R.id.tvGetScore);
            viewHolder.tvRightAnswer = (TextView) convertView.findViewById(R.id.tvRightAnswer);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        PaperCorrectRectUnit paperCorrectRectUnit = this.afterOrderUnits.get(position);
        if (position % 2 == 0) {
            viewHolder.llItemInfo.setBackgroundColor(Color.parseColor("#F5FAFF"));
        } else {
            viewHolder.llItemInfo.setBackgroundColor(-1);
        }
        viewHolder.tvBigOrder.setText(paperCorrectRectUnit.getId() + "、");
        if (paperCorrectRectUnit.isSingle()) {
            viewHolder.tvOrder.setVisibility(0);
            viewHolder.tvOrder.setText(LatexConstant.Parenthesis_Left + paperCorrectRectUnit.getRectId() + LatexConstant.Parenthesis_Right);
        } else {
            viewHolder.tvOrder.setVisibility(0);
            viewHolder.tvOrder.setText(LatexConstant.Parenthesis_Left + paperCorrectRectUnit.getRectId() + LatexConstant.DECIMAL_POINT + paperCorrectRectUnit.getSid() + LatexConstant.Parenthesis_Right);
        }
        viewHolder.tvTotal.setText(paperCorrectRectUnit.getSetScore() + "");
        viewHolder.tvGetScore.setText(paperCorrectRectUnit.getScore() > 0.0d ? paperCorrectRectUnit.getScore() + "" : LatexConstant.Num_0);
        if (paperCorrectRectUnit.getRightAnswer().equals("")) {
            viewHolder.tvRightAnswer.setText("/");
        } else {
            viewHolder.tvRightAnswer.setText(paperCorrectRectUnit.getRightAnswer());
        }
        if (paperCorrectRectUnit.getScore() >= paperCorrectRectUnit.getSetScore() || paperCorrectRectUnit.getSetScore() == 0.0d) {
            if (MyApplication.getUiMode() != 0) {
                if (MyApplication.getUiMode() == 1) {
                    viewHolder.tvGetScore.setTextColor(this.mContext.getResources().getColor(R.color.practice_get_score_zero_eyes));
                }
            } else {
                viewHolder.tvGetScore.setTextColor(this.mContext.getResources().getColor(R.color.practice_get_score_zero));
            }
        } else if (MyApplication.getUiMode() != 0) {
            if (MyApplication.getUiMode() == 1) {
                viewHolder.tvGetScore.setTextColor(this.mContext.getResources().getColor(R.color.practice_get_score_not_zero_eyes));
            }
        } else {
            viewHolder.tvGetScore.setTextColor(this.mContext.getResources().getColor(R.color.practice_get_score_not_zero));
        }
        return convertView;
    }

    class ViewHolder {
        private LinearLayout llItemInfo;
        private TextView tvBigOrder;
        private TextView tvGetScore;
        private TextView tvOrder;
        private TextView tvRightAnswer;
        private TextView tvTotal;

        ViewHolder() {
        }
    }

    private int getCorrectCount() {
        int i = 0;
        for (int i2 = 0; i2 < this.questionUnits.size(); i2++) {
            for (int i3 = 0; i3 < this.questionUnits.get(i2).getmRectUnits().size(); i3++) {
                i++;
            }
        }
        return i;
    }

    private void orderQutstionUnit() {
        ArrayList arrayList = new ArrayList();
        this.afterOrderUnits = arrayList;
        arrayList.clear();
        for (int i = 0; i < this.questionUnits.size(); i++) {
            putPaperCorrectRectByOrder(this.questionUnits.get(i).getmRectUnits(), this.afterOrderUnits);
        }
    }

    private void putPaperCorrectRectByOrder(List<PaperCorrectRectUnit> sourceList, List<PaperCorrectRectUnit> orderList) {
        Collections.sort(sourceList, new IndexComparator());
        for (int i = 0; i < sourceList.size(); i++) {
            orderList.add(sourceList.get(i));
        }
    }
}
