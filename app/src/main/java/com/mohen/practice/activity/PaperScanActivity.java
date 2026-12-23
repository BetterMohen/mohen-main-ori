package com.mohen.practice.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.mohen.practice.R;
import com.mohen.practice.entity.PaperAnswerEntity;
import com.mohen.practice.view.AnswerAreaView;
import com.mohen.practice.view.PaperScanAnswerViewLayout;
import com.mohen.practice.view.PracticeMyScrollView;
import java.util.ArrayList;
import java.util.List;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes2.dex */
public class PaperScanActivity extends BaseAppcompatActivity implements View.OnClickListener {
    public static final int MSG_INIT = 0;
    public static final int MSG_LOAD_DATA = 1;
    public static final int MSG_UPDATE = 2;
    public static final int REQUEST_SCAN = 0;
    private List<PaperAnswerEntity> areas;
    private Button btnPhoto;
    private Button btnScan;
    private PaperScanAnswerViewLayout psavLayout;
    private PracticeMyScrollView realScrollView;
    private int sampleWidth = 1200;
    private float scale = 0.0f;
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.activity.PaperScanActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == 0) {
                PaperScanActivity.this.loadData();
                return;
            }
            if (msg.what == 1) {
                if (PaperScanActivity.this.psavLayout != null) {
                    PaperScanActivity.this.psavLayout.requestLayout();
                }
            } else if (msg.what == 2) {
                PaperScanActivity.this.btnScan.setVisibility(8);
                PaperScanActivity.this.realScrollView.setVisibility(0);
            }
        }
    };

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.paper_scan_layout);
        testData();
        init();
        initView();
    }

    private void testData() {
        ArrayList arrayList = new ArrayList();
        this.areas = arrayList;
        arrayList.add(new PaperAnswerEntity("1.", true, 20, 20, 660, 760));
        this.areas.add(new PaperAnswerEntity("2.", true, 530, 20, Videoio.CV_CAP_PROP_XI_SENSOR_DATA_BIT_DEPTH, 260));
        this.areas.add(new PaperAnswerEntity("3.", true, 825, 120, 360, 420));
    }

    private void init() {
        this.scale = getResources().getDisplayMetrics().widthPixels / this.sampleWidth;
    }

    private void initView() {
        this.realScrollView = (PracticeMyScrollView) findViewById(R.id.realScrollView);
        Button button = (Button) findViewById(R.id.btnScan);
        this.btnScan = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(R.id.btnPhoto);
        this.btnPhoto = button2;
        button2.setOnClickListener(this);
        this.realScrollView.setVisibility(4);
        this.btnScan.setVisibility(0);
        PaperScanAnswerViewLayout paperScanAnswerViewLayout = (PaperScanAnswerViewLayout) findViewById(R.id.psavLayout);
        this.psavLayout = paperScanAnswerViewLayout;
        paperScanAnswerViewLayout.init(this.areas, this.scale);
        this.mHandler.sendEmptyMessageDelayed(0, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void loadData() {
        for (int i = 0; i < this.areas.size(); i++) {
            AnswerAreaView answerAreaView = new AnswerAreaView(this, this.areas.get(i));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) (this.areas.get(i).getWidth() * this.scale), (int) (this.areas.get(i).getHeight() * this.scale));
            layoutParams.leftMargin = this.areas.get(i).getX();
            layoutParams.topMargin = this.areas.get(i).getY();
            answerAreaView.setLayoutParams(layoutParams);
            answerAreaView.addAllView();
            this.psavLayout.addView(answerAreaView);
        }
        this.mHandler.sendEmptyMessageDelayed(1, 100L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btnScan) {
            startActivityForResult(new Intent(this, (Class<?>) CaptureActivity.class), 0);
        } else if (view.getId() == R.id.btnPhoto) {
            startActivity(new Intent(this, (Class<?>) PhotoCaptureActivity.class));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 0) {
            Log.d("johnson", "scan result is " + data.getStringExtra("result"));
            this.mHandler.sendEmptyMessageDelayed(2, 1000L);
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
}
