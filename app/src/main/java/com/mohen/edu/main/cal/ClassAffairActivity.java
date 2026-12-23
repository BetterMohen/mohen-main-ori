package com.mohen.edu.main.cal;

import android.os.Bundle;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.view.MyViewFlow;
import com.mohen.edu.main.view.TitleFlowIndicator;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class ClassAffairActivity extends BaseActivity {
    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Date date = new Date(getIntent().getExtras().getLong("time"));
        setContentView(R.layout.class_affair);
        MyViewFlow myViewFlow = (MyViewFlow) findViewById(R.id.vfViewFlow);
        DataSynchronousAdapter dataSynchronousAdapter = new DataSynchronousAdapter(this, date);
        myViewFlow.setAdapter(dataSynchronousAdapter, dataSynchronousAdapter.getTodayId());
        TitleFlowIndicator titleFlowIndicator = (TitleFlowIndicator) findViewById(R.id.cfiViewflowindic);
        titleFlowIndicator.setTitleProvider(dataSynchronousAdapter);
        myViewFlow.setFlowIndicator(titleFlowIndicator);
    }
}
