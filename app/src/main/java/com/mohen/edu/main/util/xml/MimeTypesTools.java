package com.mohen.edu.main.util.xml;

import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.practice.cfg.PracticeHelper;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import org.apache.http.protocol.HTTP;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes2.dex */
public class MimeTypesTools {
    public static final String MIMETYPE_PNG = "image/PNG";
    public static final String MIMETYPE_STREAM = "application/octet-stream";
    public static final String MIMETYPE_JPEG = "image/jpeg";
    private static String[][] MIME_MapTable = {new String[]{".3gp", MimeTypes.VIDEO_H263}, new String[]{".apk", UpgradeConfig._INSTALL_TYPE}, new String[]{".asf", "video/x-ms-asf"}, new String[]{".avi", "video/x-msvideo"}, new String[]{".bin", "application/octet-stream"}, new String[]{".bmp", "image/bmp"}, new String[]{".c", HTTP.PLAIN_TEXT_TYPE}, new String[]{".class", "application/octet-stream"}, new String[]{".conf", HTTP.PLAIN_TEXT_TYPE}, new String[]{".cpp", HTTP.PLAIN_TEXT_TYPE}, new String[]{".doc", "application/msword"}, new String[]{".docx", "application/msword"}, new String[]{".xls", "application/msword"}, new String[]{".xlsx", "application/msword"}, new String[]{".exe", "application/octet-stream"}, new String[]{".gif", "image/gif"}, new String[]{".gtar", "application/x-gtar"}, new String[]{".gz", "application/x-gzip"}, new String[]{".h", HTTP.PLAIN_TEXT_TYPE}, new String[]{".htm", "text/html"}, new String[]{".html", "text/html"}, new String[]{".jar", "application/java-archive"}, new String[]{".java", HTTP.PLAIN_TEXT_TYPE}, new String[]{ContentParser._FORMAT_PHOTO_TEMP, MIMETYPE_JPEG}, new String[]{".jpg", MIMETYPE_JPEG}, new String[]{".js", "application/x-javascript"}, new String[]{".log", HTTP.PLAIN_TEXT_TYPE}, new String[]{".m3u", "audio/x-mpegurl"}, new String[]{".m4a", MimeTypes.AUDIO_AAC}, new String[]{".m4b", MimeTypes.AUDIO_AAC}, new String[]{".m4p", MimeTypes.AUDIO_AAC}, new String[]{".m4u", "video/vnd.mpegurl"}, new String[]{".m4v", "video/x-m4v"}, new String[]{".mov", "video/quicktime"}, new String[]{".mp2", "audio/x-mpeg"}, new String[]{".mp3", "audio/mp3"}, new String[]{".mp4", MimeTypes.VIDEO_MP4}, new String[]{".mpc", "application/vnd.mpohun.certificate"}, new String[]{".mpe", MimeTypes.VIDEO_MPEG}, new String[]{".mpeg", MimeTypes.VIDEO_MPEG}, new String[]{".mpg", MimeTypes.VIDEO_MPEG}, new String[]{".mpg4", MimeTypes.VIDEO_MP4}, new String[]{".mpga", MimeTypes.AUDIO_MPEG}, new String[]{".msg", "application/vnd.ms-outlook"}, new String[]{".ogg", "audio/ogg"}, new String[]{PracticeHelper.FORMAT_EXERISE_PDF, "application/pdf"}, new String[]{PracticeHelper.FORMAT_ANSWER_INPUT, "image/png"}, new String[]{".pps", "application/vnd.ms-powerpoint"}, new String[]{".ppt", "application/vnd.ms-powerpoint"}, new String[]{".pptx", "application/vnd.ms-powerpoint"}, new String[]{".prop", HTTP.PLAIN_TEXT_TYPE}, new String[]{".rar", "application/x-rar-compressed"}, new String[]{".rc", HTTP.PLAIN_TEXT_TYPE}, new String[]{".rmvb", "audio/x-pn-realaudio"}, new String[]{".rtf", "application/rtf"}, new String[]{".sh", HTTP.PLAIN_TEXT_TYPE}, new String[]{".tar", "application/x-tar"}, new String[]{".tgz", "application/x-compressed"}, new String[]{".txt", HTTP.PLAIN_TEXT_TYPE}, new String[]{".wav", "audio/x-wav"}, new String[]{".wma", "audio/x-ms-wma"}, new String[]{".wmv", "audio/x-ms-wmv"}, new String[]{".wps", "application/vnd.ms-works"}, new String[]{".xml", HTTP.PLAIN_TEXT_TYPE}, new String[]{".z", "application/x-compress"}, new String[]{".zip", "application/zip"}, new String[]{"", "*/*"}};

    public static String getMIMEType(File file) {
        String str = "*";
        if (file == null) {
            return "*";
        }
        String name = file.getName();
        String lowerCase = name.substring(name.lastIndexOf(LatexConstant.DECIMAL_POINT), name.length()).toLowerCase();
        if (lowerCase.equals("")) {
            return "*";
        }
        int i = 0;
        while (true) {
            String[][] strArr = MIME_MapTable;
            if (i >= strArr.length) {
                return str;
            }
            if (lowerCase.equals(strArr[i][0])) {
                str = MIME_MapTable[i][1];
            }
            i++;
        }
    }

    public static String getMIMEType(String str) {
        String lowerCase = str.substring(str.lastIndexOf(LatexConstant.DECIMAL_POINT), str.length()).toLowerCase();
        String str2 = "*";
        if (lowerCase.equals("")) {
            return "*";
        }
        int i = 0;
        while (true) {
            String[][] strArr = MIME_MapTable;
            if (i >= strArr.length) {
                return str2;
            }
            if (lowerCase.equals(strArr[i][0])) {
                str2 = MIME_MapTable[i][1];
            }
            i++;
        }
    }

    public static boolean isAudioType(String str) {
        return str.equalsIgnoreCase("audio/mp3") || str.equalsIgnoreCase("audio/x-wav") || str.equalsIgnoreCase("audio/x-ms-wma") || str.equalsIgnoreCase("audio/x-ms-wmv") || str.equalsIgnoreCase("audio/ogg") || str.equalsIgnoreCase(MimeTypes.AUDIO_MPEG) || str.equalsIgnoreCase("audio/x-mpegurl") || str.equalsIgnoreCase(MimeTypes.AUDIO_AAC);
    }
}
