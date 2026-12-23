package com.mohen.edu.main.cal;

import android.content.Context;
import android.os.AsyncTask;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.view.TitleInterface;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class DataSynchronousAdapter extends BaseAdapter implements TitleInterface {
    private static final int dayLength = 10;
    private static final int daySize = 21;
    private static DateFormat mDateFormat;
    private LayoutInflater mInflater;
    private static Date[] dateArray = new Date[21];
    private static String[] contentArray = new String[21];

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public int getTodayId() {
        return 10;
    }

    private class AdapterViewHolder {
        TextView mDateTextView;
        ProgressBar mProgressBar;
        View mView;

        private AdapterViewHolder() {
        }
    }

    public DataSynchronousAdapter(Context context, Date date) {
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        makeDateArray(date);
        mDateFormat = new SimpleDateFormat(context.getString(R.string.date_fromat_string));
    }

    @Override // android.widget.Adapter
    public String getItem(int i) {
        return contentArray[i];
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return drawView(i, view);
    }

    private class PickupDataTask extends AsyncTask<Object, Object, Object> {
        private Integer position;
        private View view;

        private PickupDataTask() {
        }

        @Override // android.os.AsyncTask
        protected Object doInBackground(Object... objArr) {
            this.position = (Integer) objArr[0];
            this.view = (View) objArr[1];
            try {
                Thread.sleep(3000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return DataSynchronousAdapter.this.getTitleString(this.position.intValue());
        }

        @Override // android.os.AsyncTask
        protected void onPostExecute(Object obj) {
            DataSynchronousAdapter.contentArray[this.position.intValue()] = (String) obj;
            DataSynchronousAdapter.this.drawView(this.position.intValue(), this.view);
            this.view.postInvalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View drawView(int i, View view) {
        AdapterViewHolder adapterViewHolder;
        if (view == null) {
            view = this.mInflater.inflate(R.layout.one_day_layout, (ViewGroup) null);
            adapterViewHolder = new AdapterViewHolder();
            adapterViewHolder.mProgressBar = (ProgressBar) view.findViewById(R.id.pbProgressBar);
            adapterViewHolder.mDateTextView = (TextView) view.findViewById(R.id.date);
            adapterViewHolder.mView = view.findViewById(R.id.content);
            view.setTag(adapterViewHolder);
        } else {
            adapterViewHolder = (AdapterViewHolder) view.getTag();
        }
        String item = getItem(i);
        if (item != null) {
            adapterViewHolder.mProgressBar.setVisibility(8);
            adapterViewHolder.mDateTextView.setText(item);
            adapterViewHolder.mView.setVisibility(0);
        } else {
            new PickupDataTask().execute(Integer.valueOf(i), view);
            adapterViewHolder.mView.setVisibility(8);
            adapterViewHolder.mProgressBar.setVisibility(0);
        }
        return view;
    }

    @Override // com.mohen.edu.main.view.TitleInterface
    public String getTitleString(int i) {
        return mDateFormat.format(dateArray[i]);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return dateArray.length;
    }

    public Date getTodayDate() {
        return dateArray[10];
    }

    private void makeDateArray(Date date) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        calendar2.setTime(date);
        dateArray[10] = calendar.getTime();
        for (int i = 1; i <= 10; i++) {
            calendar.add(5, -1);
            dateArray[10 - i] = calendar.getTime();
            calendar2.add(5, 1);
            dateArray[i + 10] = calendar2.getTime();
        }
    }
}
