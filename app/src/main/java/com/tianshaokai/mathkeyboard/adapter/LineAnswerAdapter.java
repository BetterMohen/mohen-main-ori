package com.tianshaokai.mathkeyboard.adapter;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mohen.practice.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class LineAnswerAdapter extends BaseAdapter {
    private List<LineAnswer> answers;
    private DeleteCallback mCallback;
    private Context mContext;
    private LayoutInflater mInflater;

    public interface DeleteCallback {
        void delete(int position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public LineAnswerAdapter(Context mContext, List<LineAnswer> answers, DeleteCallback mCallback) {
        this.mContext = mContext;
        this.answers = answers;
        this.mCallback = mCallback;
    }

    public void updateData(List<LineAnswer> answers) {
        this.answers = answers;
        notifyDataSetChanged();
        notifyDataSetInvalidated();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.answers.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.answers.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        if (convertView == null) {
            convertView = layoutInflaterFrom.inflate(R.layout.layout_line_answer, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.ivAnswer = (ImageView) convertView.findViewById(R.id.ivLineAnswer);
            viewHolder.ivDelete = (ImageView) convertView.findViewById(R.id.ivDelete);
            viewHolder.llAnswerBackground = (LinearLayout) convertView.findViewById(R.id.llAnswerBackground);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        Log.d("johnson", "answer reload image " + this.answers.get(position).getThrumbPath());
        viewHolder.ivAnswer.setImageBitmap(BitmapFactory.decodeFile(this.answers.get(position).getThrumbPath()));
        viewHolder.ivDelete.setImageResource(R.drawable.answer_line_delete);
        viewHolder.ivDelete.setOnClickListener(new View.OnClickListener() { // from class: com.tianshaokai.mathkeyboard.adapter.LineAnswerAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LineAnswerAdapter.this.mCallback.delete(position);
            }
        });
        if (this.answers.get(position).isSelect()) {
            viewHolder.llAnswerBackground.setBackgroundResource(R.drawable.line_answer_select_background);
            viewHolder.ivDelete.setVisibility(0);
        } else {
            viewHolder.llAnswerBackground.setBackgroundResource(R.drawable.line_answer_normal_background);
            viewHolder.ivDelete.setVisibility(8);
        }
        return convertView;
    }

    class ViewHolder {
        private ImageView ivAnswer;
        private ImageView ivDelete;
        private LinearLayout llAnswerBackground;

        ViewHolder() {
        }
    }
}
