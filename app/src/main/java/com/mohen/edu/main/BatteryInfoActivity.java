package com.mohen.edu.main;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.util.FileUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BatteryInfoActivity extends BaseActivity {
    private List<FileItem> data = new ArrayList();
    private ListView lvList;
    private FileAdapter mAdapter;
    private TextView tvBatteryInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.battery_info_layout);
        initView();
        init();
    }

    private void initView() {
        this.lvList = (ListView) findViewById(R.id.lvList);
        this.tvBatteryInfo = (TextView) findViewById(R.id.tvBatteryInfo);
    }

    private void init() {
        this.data.clear();
        File[] fileArrListFiles = new File(Configure.TEMP_PHOTO_METE).listFiles();
        for (int i = 0; i < fileArrListFiles.length; i++) {
            if (fileArrListFiles[i].getName().endsWith(".txt")) {
                FileItem fileItem = new FileItem();
                fileItem.setFileName(fileArrListFiles[i].getName());
                fileItem.setFilePath(fileArrListFiles[i].getPath());
                this.data.add(fileItem);
            }
        }
        FileAdapter fileAdapter = this.mAdapter;
        if (fileAdapter == null) {
            FileAdapter fileAdapter2 = new FileAdapter(this, this.data);
            this.mAdapter = fileAdapter2;
            this.lvList.setAdapter((ListAdapter) fileAdapter2);
        } else {
            fileAdapter.updateData(this.data);
        }
        this.lvList.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mohen.edu.main.BatteryInfoActivity.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                BatteryInfoActivity.this.tvBatteryInfo.setText(FileUtil.readSaveNumber(((FileItem) BatteryInfoActivity.this.data.get(i2)).getFilePath()));
            }
        });
    }

    class FileAdapter extends BaseAdapter {
        private List<FileItem> items;
        private Context mContext;
        private LayoutInflater mInflater;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public FileAdapter(Context context, List<FileItem> list) {
            this.mContext = context;
            this.items = list;
        }

        public void updateData(List<FileItem> list) {
            this.items = list;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.items.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.items.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ViewHolder viewHolder;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
            this.mInflater = layoutInflaterFrom;
            if (view == null) {
                view = layoutInflaterFrom.inflate(R.layout.file_item_layout, (ViewGroup) null);
                viewHolder = new ViewHolder();
                viewHolder.tvFile = (TextView) view.findViewById(R.id.tvFile);
                view.setTag(viewHolder);
            } else {
                viewHolder = (ViewHolder) view.getTag();
            }
            viewHolder.tvFile.setText(this.items.get(i).getFileName());
            return view;
        }

        class ViewHolder {
            private TextView tvFile;

            ViewHolder() {
            }
        }
    }

    class FileItem {
        String fileName;
        String filePath;

        FileItem() {
        }

        public String getFileName() {
            return this.fileName;
        }

        public void setFileName(String str) {
            this.fileName = str;
        }

        public String getFilePath() {
            return this.filePath;
        }

        public void setFilePath(String str) {
            this.filePath = str;
        }
    }
}
