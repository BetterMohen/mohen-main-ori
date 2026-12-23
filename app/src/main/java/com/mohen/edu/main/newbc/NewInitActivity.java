package com.mohen.edu.main.newbc;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes.dex */
public class NewInitActivity extends Activity {
    public static final String KEY_BROADCAST_IP = "BROADCAST_IP";
    public static final String KEY_DEBUG = "DEBUG";
    public static final String KEY_MAX_TIMEOUT = "MAX_TIME_OUT";
    public static final String KEY_PLAN_TYPE = "TYPE_BROADCAST";
    public static final String KEY_PORT = "PORT";
    public static final String KEY_SERVER_IP = "SERVER_IP";
    public static final String KEY_UDP_IP = "UDP_IP";
    public static final String KEY_UDP_PORT = "UDP_PORT";
    public static final String TAG = "johnson";
    public static final int TYPE_BORADCAST_TCP = 2;
    public static final int TYPE_BROADCAST_UDP = 1;
    public static final int TYPE_ONLY_TCP = 3;
    public static final int TYPE_UDP_TEST = 4;
    private Button btnGo;
    private Button btnStart;
    private Button btnStartTcpDirect;
    private EditText etBroadcastIp;
    private EditText etMaxLength;
    private EditText etPort;
    private EditText etServerIp;
    private EditText etUdpRepairIp;
    private EditText etUdpRepairPort;
    private LinearLayout llBroadcast;
    private LinearLayout llServerInfo;
    private LinearLayout llTcpRepairTime;
    private LinearLayout llUdpRepair;
    private RadioGroup rgGroup;
    private TextView tvVersion;
    private int type = 1;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.init_layout);
        this.rgGroup = (RadioGroup) findViewById(R.id.rgGroup);
        this.llServerInfo = (LinearLayout) findViewById(R.id.llServerInfo);
        this.llBroadcast = (LinearLayout) findViewById(R.id.llBroadcast);
        this.llUdpRepair = (LinearLayout) findViewById(R.id.llUdpRepair);
        this.llTcpRepairTime = (LinearLayout) findViewById(R.id.llTcpRepairTime);
        this.etServerIp = (EditText) findViewById(R.id.etServerIp);
        this.etBroadcastIp = (EditText) findViewById(R.id.etBroadcastIp);
        this.etPort = (EditText) findViewById(R.id.etPort);
        this.etUdpRepairIp = (EditText) findViewById(R.id.etUdpIp);
        this.etUdpRepairPort = (EditText) findViewById(R.id.etUdpPort);
        this.etMaxLength = (EditText) findViewById(R.id.etMaxLength);
        TextView textView = (TextView) findViewById(R.id.tvVersion);
        this.tvVersion = textView;
        textView.setText("VLC Version:" + Utils.getVersionName(this));
        Button button = (Button) findViewById(R.id.btnStart);
        this.btnStart = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.newbc.NewInitActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!NewInitActivity.this.etServerIp.getText().toString().equals("") && !NewInitActivity.this.etBroadcastIp.getText().toString().equals("") && !NewInitActivity.this.etPort.getText().toString().equals("") && !NewInitActivity.this.etMaxLength.getText().toString().equals("")) {
                    if (Utils.isIP(NewInitActivity.this.etServerIp.getText().toString()) && Utils.isIP(NewInitActivity.this.etBroadcastIp.getText().toString())) {
                        Intent intent = new Intent(NewInitActivity.this, (Class<?>) NewVlcActivity.class);
                        intent.putExtra(NewInitActivity.KEY_SERVER_IP, NewInitActivity.this.etServerIp.getText().toString().trim());
                        intent.putExtra(NewInitActivity.KEY_BROADCAST_IP, NewInitActivity.this.etBroadcastIp.getText().toString().trim());
                        intent.putExtra(NewInitActivity.KEY_PORT, NewInitActivity.this.etPort.getText().toString().trim());
                        intent.putExtra(NewInitActivity.KEY_MAX_TIMEOUT, NewInitActivity.this.etMaxLength.getText().toString().trim());
                        intent.putExtra(NewInitActivity.KEY_PLAN_TYPE, 2);
                        NewInitActivity.this.startActivity(intent);
                        return;
                    }
                    Toast.makeText(NewInitActivity.this, "非ip地址，请输入正确的信息", 1).show();
                    return;
                }
                Log.d("johnson", "server ip " + NewInitActivity.this.etServerIp.getText().toString() + ", broadcast ip " + NewInitActivity.this.etBroadcastIp.getText().toString() + ", port " + NewInitActivity.this.etPort.getText().toString() + ", maxLength " + NewInitActivity.this.etMaxLength.getText().toString());
                Toast.makeText(NewInitActivity.this, "请输入必要的信息后启动", 0).show();
            }
        });
        Button button2 = (Button) findViewById(R.id.btnStartTcpDirect);
        this.btnStartTcpDirect = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.newbc.NewInitActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent(NewInitActivity.this, (Class<?>) NewVlcActivity.class);
                intent.putExtra(NewInitActivity.KEY_SERVER_IP, NewInitActivity.this.etServerIp.getText().toString().trim());
                intent.putExtra(NewInitActivity.KEY_PORT, NewInitActivity.this.etPort.getText().toString().trim());
                intent.putExtra(NewInitActivity.KEY_PLAN_TYPE, 3);
                NewInitActivity.this.startActivity(intent);
            }
        });
        Button button3 = (Button) findViewById(R.id.btnGo);
        this.btnGo = button3;
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.newbc.NewInitActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (NewInitActivity.this.type == 1) {
                    if (!NewInitActivity.this.etBroadcastIp.getText().toString().equals("") && !NewInitActivity.this.etPort.getText().toString().equals("") && !NewInitActivity.this.etUdpRepairIp.getText().toString().equals("") && !NewInitActivity.this.etUdpRepairPort.getText().toString().equals("")) {
                        if (Utils.isIP(NewInitActivity.this.etBroadcastIp.getText().toString()) && Utils.isIP(NewInitActivity.this.etUdpRepairIp.getText().toString())) {
                            Intent intent = new Intent(NewInitActivity.this, (Class<?>) NewVlcActivity.class);
                            intent.putExtra(NewInitActivity.KEY_BROADCAST_IP, NewInitActivity.this.etBroadcastIp.getText().toString().trim());
                            intent.putExtra(NewInitActivity.KEY_PORT, NewInitActivity.this.etPort.getText().toString().trim());
                            intent.putExtra(NewInitActivity.KEY_UDP_IP, NewInitActivity.this.etUdpRepairIp.getText().toString().trim());
                            intent.putExtra(NewInitActivity.KEY_UDP_PORT, NewInitActivity.this.etUdpRepairPort.getText().toString().trim());
                            intent.putExtra(NewInitActivity.KEY_PLAN_TYPE, 1);
                            NewInitActivity.this.startActivity(intent);
                            return;
                        }
                        Toast.makeText(NewInitActivity.this, "非ip地址，请输入正确的信息", 1).show();
                        return;
                    }
                    Toast.makeText(NewInitActivity.this, "请输入必要的信息后启动", 0).show();
                    return;
                }
                if (NewInitActivity.this.type == 2) {
                    if (!NewInitActivity.this.etServerIp.getText().toString().equals("") && !NewInitActivity.this.etBroadcastIp.getText().toString().equals("") && !NewInitActivity.this.etPort.getText().toString().equals("") && !NewInitActivity.this.etMaxLength.getText().toString().equals("")) {
                        if (Utils.isIP(NewInitActivity.this.etServerIp.getText().toString()) && Utils.isIP(NewInitActivity.this.etBroadcastIp.getText().toString())) {
                            Intent intent2 = new Intent(NewInitActivity.this, (Class<?>) NewVlcActivity.class);
                            intent2.putExtra(NewInitActivity.KEY_SERVER_IP, NewInitActivity.this.etServerIp.getText().toString().trim());
                            intent2.putExtra(NewInitActivity.KEY_BROADCAST_IP, NewInitActivity.this.etBroadcastIp.getText().toString().trim());
                            intent2.putExtra(NewInitActivity.KEY_PORT, NewInitActivity.this.etPort.getText().toString().trim());
                            intent2.putExtra(NewInitActivity.KEY_MAX_TIMEOUT, NewInitActivity.this.etMaxLength.getText().toString().trim());
                            intent2.putExtra(NewInitActivity.KEY_PLAN_TYPE, 2);
                            NewInitActivity.this.startActivity(intent2);
                            return;
                        }
                        Toast.makeText(NewInitActivity.this, "非ip地址，请输入正确的信息", 1).show();
                        return;
                    }
                    Log.d("johnson", "server ip " + NewInitActivity.this.etServerIp.getText().toString() + ", broadcast ip " + NewInitActivity.this.etBroadcastIp.getText().toString() + ", port " + NewInitActivity.this.etPort.getText().toString() + ", maxLength " + NewInitActivity.this.etMaxLength.getText().toString());
                    Toast.makeText(NewInitActivity.this, "请输入必要的信息后启动", 0).show();
                    return;
                }
                if (NewInitActivity.this.type == 3) {
                    if (!NewInitActivity.this.etServerIp.getText().toString().equals("")) {
                        if (Utils.isIP(NewInitActivity.this.etServerIp.getText().toString())) {
                            Intent intent3 = new Intent(NewInitActivity.this, (Class<?>) NewVlcActivity.class);
                            intent3.putExtra(NewInitActivity.KEY_SERVER_IP, NewInitActivity.this.etServerIp.getText().toString().trim());
                            intent3.putExtra(NewInitActivity.KEY_PORT, NewInitActivity.this.etPort.getText().toString().trim());
                            intent3.putExtra(NewInitActivity.KEY_PLAN_TYPE, 3);
                            NewInitActivity.this.startActivity(intent3);
                            return;
                        }
                        Toast.makeText(NewInitActivity.this, "非ip地址，请输入正确的信息", 1).show();
                        return;
                    }
                    Toast.makeText(NewInitActivity.this, "请输入服务端ip地址", 0).show();
                    return;
                }
                if (NewInitActivity.this.type == 4) {
                    NewInitActivity.this.llServerInfo.setVisibility(8);
                    NewInitActivity.this.llBroadcast.setVisibility(8);
                    NewInitActivity.this.llUdpRepair.setVisibility(0);
                    NewInitActivity.this.llTcpRepairTime.setVisibility(8);
                    Intent intent4 = new Intent(NewInitActivity.this, (Class<?>) UdpTestActivity.class);
                    intent4.putExtra(NewInitActivity.KEY_UDP_PORT, NewInitActivity.this.etUdpRepairPort.getText().toString());
                    NewInitActivity.this.startActivity(intent4);
                }
            }
        });
        this.rgGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mohen.edu.main.newbc.NewInitActivity.4
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                Log.d("johnson", "radioGroup " + i);
                if (i == R.id.rbOne) {
                    NewInitActivity.this.type = 1;
                    NewInitActivity.this.llServerInfo.setVisibility(8);
                    NewInitActivity.this.llBroadcast.setVisibility(0);
                    NewInitActivity.this.llUdpRepair.setVisibility(0);
                    NewInitActivity.this.llTcpRepairTime.setVisibility(8);
                    return;
                }
                if (i == R.id.rbTwo) {
                    NewInitActivity.this.type = 2;
                    NewInitActivity.this.llServerInfo.setVisibility(0);
                    NewInitActivity.this.llBroadcast.setVisibility(0);
                    NewInitActivity.this.llUdpRepair.setVisibility(8);
                    NewInitActivity.this.llTcpRepairTime.setVisibility(0);
                    return;
                }
                if (i != R.id.rbThree) {
                    if (i == R.id.rbFour) {
                        NewInitActivity.this.type = 4;
                    }
                } else {
                    NewInitActivity.this.type = 3;
                    NewInitActivity.this.llServerInfo.setVisibility(0);
                    NewInitActivity.this.llBroadcast.setVisibility(8);
                    NewInitActivity.this.llUdpRepair.setVisibility(8);
                    NewInitActivity.this.llTcpRepairTime.setVisibility(8);
                }
            }
        });
    }
}
