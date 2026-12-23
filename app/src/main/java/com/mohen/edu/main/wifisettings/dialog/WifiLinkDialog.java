package com.mohen.edu.main.wifisettings.dialog;

import android.app.Dialog;
import android.content.Context;
import android.net.wifi.WifiConfiguration;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.wifisettings.WifiSupport;

/* JADX INFO: loaded from: classes2.dex */
public class WifiLinkDialog extends Dialog implements View.OnClickListener {
    private Button cancel_button;
    private String capabilities;
    private Button cofirm_button;
    private Context mContext;
    private EditText password_edit;
    private TextView text_name;
    private String text_nameString;

    public WifiLinkDialog(Context context, int i, String str, String str2) {
        super(context, i);
        this.text_nameString = str;
        this.capabilities = str2;
        this.mContext = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.setting_wifi_link_dialog, (ViewGroup) null);
        setContentView(viewInflate);
        initView(viewInflate);
        this.text_name.setText(this.text_nameString);
        initListener();
    }

    private void initListener() {
        this.cancel_button.setOnClickListener(this);
        this.cofirm_button.setOnClickListener(this);
        this.password_edit.addTextChangedListener(new TextWatcher() { // from class: com.mohen.edu.main.wifisettings.dialog.WifiLinkDialog.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (WifiLinkDialog.this.capabilities.contains("WPA") || WifiLinkDialog.this.capabilities.contains("WPA2") || WifiLinkDialog.this.capabilities.contains("WPS")) {
                    if (WifiLinkDialog.this.password_edit.getText() != null || WifiLinkDialog.this.password_edit.getText().toString().length() >= 8) {
                        WifiLinkDialog.this.cofirm_button.setClickable(true);
                        return;
                    } else {
                        WifiLinkDialog.this.cofirm_button.setClickable(false);
                        return;
                    }
                }
                if (WifiLinkDialog.this.capabilities.contains("WEP")) {
                    if (WifiLinkDialog.this.password_edit.getText() != null || WifiLinkDialog.this.password_edit.getText().toString().length() >= 8) {
                        WifiLinkDialog.this.cofirm_button.setClickable(true);
                    } else {
                        WifiLinkDialog.this.cofirm_button.setClickable(false);
                    }
                }
            }
        });
    }

    private void initView(View view) {
        this.text_name = (TextView) view.findViewById(R.id.wifi_title);
        this.password_edit = (EditText) view.findViewById(R.id.password_edit);
        this.cancel_button = (Button) view.findViewById(R.id.cancel_button);
        this.cofirm_button = (Button) view.findViewById(R.id.cofirm_button);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.cancel_button) {
            dismiss();
            return;
        }
        if (id != R.id.cofirm_button) {
            return;
        }
        WifiConfiguration wifiConfigurationIsExsits = WifiSupport.isExsits(this.text_nameString, getContext());
        if (wifiConfigurationIsExsits == null) {
            WifiSupport.addNetWork(WifiSupport.createWifiConfig(this.text_nameString, this.password_edit.getText().toString(), WifiSupport.getWifiCipher(this.capabilities)), getContext());
        } else {
            WifiSupport.addNetWork(wifiConfigurationIsExsits, getContext());
        }
        dismiss();
    }
}
