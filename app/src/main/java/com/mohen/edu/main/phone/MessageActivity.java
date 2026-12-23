package com.mohen.edu.main.phone;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class MessageActivity extends BaseActivity implements View.OnClickListener {
    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_message_layout);
    }

    private String getMessages() {
        String str;
        StringBuilder sb = new StringBuilder();
        try {
            Cursor cursorQuery = getContentResolver().query(Uri.parse("content://sms/"), new String[]{"_id", "address", "person", "body", "date", "type"}, null, null, "date desc");
            if (cursorQuery.moveToFirst()) {
                int columnIndex = cursorQuery.getColumnIndex("person");
                int columnIndex2 = cursorQuery.getColumnIndex("address");
                int columnIndex3 = cursorQuery.getColumnIndex("body");
                int columnIndex4 = cursorQuery.getColumnIndex("date");
                int columnIndex5 = cursorQuery.getColumnIndex("type");
                do {
                    String string = cursorQuery.getString(columnIndex);
                    String string2 = cursorQuery.getString(columnIndex2);
                    String string3 = cursorQuery.getString(columnIndex3);
                    String str2 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date(Long.parseLong(cursorQuery.getString(columnIndex4))));
                    int i = cursorQuery.getInt(columnIndex5);
                    if (i == 1) {
                        str = "接收";
                    } else {
                        str = i == 2 ? "发送" : "";
                    }
                    sb.append(LatexConstant.Bracket_Left);
                    sb.append(string + LatexConstant.COMMA);
                    sb.append(string2 + LatexConstant.COMMA);
                    sb.append(string3 + LatexConstant.COMMA);
                    sb.append(str2 + LatexConstant.COMMA);
                    sb.append(str);
                    sb.append("] ");
                } while (cursorQuery.moveToNext());
            } else {
                sb.append("no result!");
            }
            sb.append("getSmsInPhone has executed!");
        } catch (SQLiteException e) {
            Log.d("johnson", e.getMessage());
        }
        return sb.toString();
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }
}
