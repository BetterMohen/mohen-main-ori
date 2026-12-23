package com.mohen.edu.main.phone;

import android.app.ScreencapManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.provider.CallLog;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.mohen.edu.main.ClassGroupActivity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.UserPhoneInfo;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class PhoneUtils {
    public static boolean isSIMCardExist(Context context) {
        int simState = ((TelephonyManager) context.getSystemService("phone")).getSimState();
        return (simState == 0 || simState == 1) ? false : true;
    }

    public static boolean isTowSimCardExist(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        boolean z = false;
        int simState = telephonyManager.getSimState(0);
        int simState2 = telephonyManager.getSimState(1);
        boolean z2 = (simState == 0 || simState == 1) ? false : true;
        if (simState2 != 0 && simState2 != 1) {
            z = true;
        }
        return z2 & z;
    }

    public static void openMessage(Context context) {
        MoHenApplication.moHenSelf.startDefineApplication("com.android.messaging", "com.android.messaging.ui.conversationlist.ConversationListActivity", false);
    }

    public static String getSimIMEI(Context context) {
        return ((ScreencapManager) context.getSystemService("screencap")).getIMEI();
    }

    public static String getSimIMSI(Context context) {
        return ((ScreencapManager) context.getSystemService("screencap")).getIMSI();
    }

    public static String getICCID(Context context) {
        return ((ScreencapManager) context.getSystemService("screencap")).getICCID();
    }

    public static void endCall(Context context) {
        try {
            Object telephonyObject = getTelephonyObject(context);
            if (telephonyObject != null) {
                Method method = telephonyObject.getClass().getMethod("endCall", new Class[0]);
                method.setAccessible(true);
                method.invoke(telephonyObject, new Object[0]);
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (SecurityException e4) {
            e4.printStackTrace();
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
        }
    }

    private static Object getTelephonyObject(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            Method declaredMethod = telephonyManager.getClass().getDeclaredMethod("getITelephony", new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(telephonyManager, new Object[0]);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        } catch (SecurityException e4) {
            e4.printStackTrace();
            return null;
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
            return null;
        }
    }

    private static void answerRingingCallWithReflect(Context context) {
        try {
            Object telephonyObject = getTelephonyObject(context);
            if (telephonyObject != null) {
                Method method = telephonyObject.getClass().getMethod("answerRingingCall", new Class[0]);
                method.setAccessible(true);
                method.invoke(telephonyObject, new Object[0]);
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (SecurityException e4) {
            e4.printStackTrace();
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
        }
    }

    private static void answerRingingCallWithBroadcast(Context context) {
        if (!((AudioManager) context.getSystemService("audio")).isWiredHeadsetOn()) {
            Intent intent = new Intent("android.intent.action.HEADSET_PLUG");
            intent.putExtra(ClassGroupActivity.KEY_SATUS, 1);
            intent.putExtra("microphone", 0);
            intent.putExtra("name", "");
            context.sendBroadcast(intent);
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(1, 79));
            context.sendOrderedBroadcast(intent2, null);
            Intent intent3 = new Intent("android.intent.action.HEADSET_PLUG");
            intent3.putExtra(ClassGroupActivity.KEY_SATUS, 0);
            intent3.putExtra("microphone", 0);
            intent3.putExtra("name", "");
            context.sendBroadcast(intent3);
            return;
        }
        Intent intent4 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent4.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(1, 79));
        context.sendOrderedBroadcast(intent4, null);
    }

    public static void answerRingingCall(Context context) {
        if (Build.VERSION.SDK_INT >= 9) {
            answerRingingCallWithBroadcast(context);
        } else {
            answerRingingCallWithReflect(context);
        }
    }

    public static void callPhone(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            context.startActivity(new Intent("android.intent.action.CALL", Uri.parse("tel:" + str)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void dialPhone(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            context.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + str)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isPhoneNumberValid(String str) {
        return Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{4})[- ]?(\\d{4})$").matcher(str).matches() || Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{5})$").matcher(str).matches();
    }

    public static boolean isDefaultPhoneCallApp(Context context) {
        TelecomManager telecomManager;
        if (Build.VERSION.SDK_INT < 23 || (telecomManager = (TelecomManager) context.getSystemService("telecom")) == null) {
            return false;
        }
        return telecomManager.getDefaultDialerPackage().equals(context.getPackageName());
    }

    public static List<PhoneRecord> getCallHistoryList(Context context, ContentResolver contentResolver, List<UserPhoneInfo> list) {
        Cursor cursorQuery = contentResolver.query(CallLog.Calls.CONTENT_URI, new String[]{"name", "number", "type", "date", "duration"}, null, null, "date DESC");
        ArrayList arrayList = new ArrayList();
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.moveToFirst();
            int i = 0;
            while (true) {
                if (!(!cursorQuery.isAfterLast()) || !(i < 50)) {
                    break;
                }
                PhoneRecord phoneRecord = new PhoneRecord();
                cursorQuery.getString(0);
                String string = cursorQuery.getString(1);
                String callName = getCallName(list, string);
                if (callName.equalsIgnoreCase("")) {
                    callName = "未知";
                }
                phoneRecord.setName(callName);
                phoneRecord.setNumber(string);
                int i2 = Integer.parseInt(cursorQuery.getString(2));
                if (i2 == 1) {
                    phoneRecord.setType(0);
                } else if (i2 == 2) {
                    phoneRecord.setType(1);
                } else if (i2 == 3) {
                    phoneRecord.setType(2);
                }
                phoneRecord.setTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(Long.parseLong(cursorQuery.getString(3)))));
                int i3 = Integer.parseInt(cursorQuery.getString(4));
                phoneRecord.setSpend((i3 / 60) + "分" + (i3 % 60) + "秒");
                arrayList.add(phoneRecord);
                i++;
                cursorQuery.moveToNext();
            }
        }
        return arrayList;
    }

    private static String getCallName(List<UserPhoneInfo> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            if (str.equalsIgnoreCase(list.get(i).getWhiteNumber())) {
                return list.get(i).getWhiteCall();
            }
        }
        return "";
    }
}
