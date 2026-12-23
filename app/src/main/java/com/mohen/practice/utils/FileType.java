package com.mohen.practice.utils;

import com.itextpdf.text.pdf.PdfObject;
import com.mohen.edu.main.util.xml.MimeTypesTools;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.http.protocol.HTTP;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes2.dex */
public class FileType {
    public static final int FILE_TYPE_3GPP = 23;
    public static final int FILE_TYPE_3GPP2 = 24;
    public static final int FILE_TYPE_AMR = 4;
    public static final int FILE_TYPE_AWB = 5;
    public static final int FILE_TYPE_BMP = 34;
    public static final int FILE_TYPE_FL = 51;
    public static final int FILE_TYPE_FLAC = 8;
    public static final int FILE_TYPE_GIF = 32;
    public static final int FILE_TYPE_HTML = 101;
    public static final int FILE_TYPE_HTTPLIVE = 44;
    public static final int FILE_TYPE_IMY = 13;
    public static final int FILE_TYPE_JPEG = 31;
    public static final int FILE_TYPE_M3U = 41;
    public static final int FILE_TYPE_M4A = 2;
    public static final int FILE_TYPE_M4V = 22;
    public static final int FILE_TYPE_MID = 11;
    public static final int FILE_TYPE_MKV = 26;
    public static final int FILE_TYPE_MOV = 27;
    public static final int FILE_TYPE_MP3 = 1;
    public static final int FILE_TYPE_MP4 = 21;
    public static final int FILE_TYPE_MS_EXCEL = 105;
    public static final int FILE_TYPE_MS_POWERPOINT = 106;
    public static final int FILE_TYPE_MS_WORD = 104;
    public static final int FILE_TYPE_OGG = 7;
    public static final int FILE_TYPE_PDF = 102;
    public static final int FILE_TYPE_PLS = 42;
    public static final int FILE_TYPE_PNG = 33;
    public static final int FILE_TYPE_SMF = 12;
    public static final int FILE_TYPE_TEXT = 100;
    public static final int FILE_TYPE_WAV = 3;
    public static final int FILE_TYPE_WBMP = 35;
    public static final int FILE_TYPE_WMA = 6;
    public static final int FILE_TYPE_WMV = 25;
    public static final int FILE_TYPE_WPL = 43;
    public static final int FILE_TYPE_XML = 103;
    public static final int FILE_TYPE_ZIP = 107;
    private static final int FIRST_AUDIO_FILE_TYPE = 1;
    public static final int FIRST_DOC_FILE_TYPE = 100;
    public static final int FIRST_DRM_FILE_TYPE = 51;
    private static final int FIRST_IMAGE_FILE_TYPE = 31;
    private static final int FIRST_MIDI_FILE_TYPE = 11;
    private static final int FIRST_PLAYLIST_FILE_TYPE = 41;
    private static final int FIRST_VIDEO_FILE_TYPE = 21;
    private static final int LAST_AUDIO_FILE_TYPE = 8;
    public static final int LAST_DOC_FILE_TYPE = 107;
    public static final int LAST_DRM_FILE_TYPE = 51;
    private static final int LAST_IMAGE_FILE_TYPE = 35;
    private static final int LAST_MIDI_FILE_TYPE = 13;
    private static final int LAST_PLAYLIST_FILE_TYPE = 44;
    private static final int LAST_VIDEO_FILE_TYPE = 27;
    public static final String UNKNOWN_STRING = "<unknown>";
    public static String sFileExtensions;
    private static HashMap<String, MediaFileType> sFileTypeMap = new HashMap<>();
    private static HashMap<String, Integer> sMimeTypeMap = new HashMap<>();

    public static boolean isAudioFileType(int fileType) {
        if (fileType < 1 || fileType > 8) {
            return fileType >= 11 && fileType <= 13;
        }
        return true;
    }

    public static boolean isDocFileType(int fileType) {
        return fileType >= 100 && fileType <= 107;
    }

    public static boolean isImageFileType(int fileType) {
        return fileType >= 31 && fileType <= 35;
    }

    public static boolean isPlayListFileType(int fileType) {
        return fileType >= 41 && fileType <= 44;
    }

    public static boolean isVideoFileType(int fileType) {
        return fileType >= 21 && fileType <= 27;
    }

    static class MediaFileType {
        int fileType;
        String mimeType;

        MediaFileType(int fileType, String mimeType) {
            this.fileType = fileType;
            this.mimeType = mimeType;
        }
    }

    static {
        addFileType("FLAC", 8, "application/x-flac");
        addFileType("MP3", 1, MimeTypes.AUDIO_MPEG);
        addFileType("M4A", 2, MimeTypes.AUDIO_MP4);
        addFileType("WAV", 3, "audio/x-wav");
        addFileType("AMR", 4, "audio/amr");
        addFileType("AWB", 5, MimeTypes.AUDIO_AMR_WB);
        addFileType("WMA", 6, "audio/x-ms-wma");
        addFileType("OGG", 7, "application/ogg");
        addFileType("MID", 11, "audio/midi");
        addFileType("XMF", 11, "audio/midi");
        addFileType("RTTTL", 11, "audio/midi");
        addFileType("SMF", 12, "audio/sp-midi");
        addFileType("IMY", 13, "audio/imelody");
        addFileType("MP4", 21, MimeTypes.VIDEO_MP4);
        addFileType("M4V", 22, MimeTypes.VIDEO_MP4);
        addFileType("3GP", 23, MimeTypes.VIDEO_H263);
        addFileType("3GPP", 23, MimeTypes.VIDEO_H263);
        addFileType("3G2", 24, "video/3gpp2");
        addFileType("3GPP2", 24, "video/3gpp2");
        addFileType("WMV", 25, "video/x-ms-wmv");
        addFileType("MKV", 26, "video/*");
        addFileType("MOV", 27, "\tvideo/quicktime");
        addFileType("JPG", 31, MimeTypesTools.MIMETYPE_JPEG);
        addFileType("JPEG", 31, MimeTypesTools.MIMETYPE_JPEG);
        addFileType("GIF", 32, "image/gif");
        addFileType("PNG", 33, "image/png");
        addFileType("BMP", 34, "image/x-ms-bmp");
        addFileType("WBMP", 35, "image/vnd.wap.wbmp");
        addFileType("M3U", 41, "audio/x-mpegurl");
        addFileType("PLS", 42, "audio/x-scpls");
        addFileType("WPL", 43, "application/vnd.ms-wpl");
        addFileType("M3U8", 44, "application/vnd.apple.mpegurl");
        addFileType("M3U8", 44, "audio/mpegurl");
        addFileType("M3U8", 44, "audio/x-mpegurl");
        addFileType("FL", 51, "application/x-android-drm-f1");
        addFileType("TXT", 100, HTTP.PLAIN_TEXT_TYPE);
        addFileType("HTM", 101, "text/htm");
        addFileType("HTML", 101, "text/html");
        addFileType(PdfObject.TEXT_PDFDOCENCODING, 102, "application/pdf");
        addFileType("DOC", 104, "application/msword");
        addFileType("XLS", 105, "application/vnd.ms-excel");
        addFileType("PPT", 106, "application/mspowerpoint");
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = sFileTypeMap.keySet().iterator();
        while (it.hasNext()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(it.next());
        }
        sFileExtensions = sb.toString();
    }

    static void addFileType(String extension, int fileType, String mimeType) {
        sFileTypeMap.put(extension, new MediaFileType(fileType, mimeType));
        sMimeTypeMap.put(mimeType, new Integer(fileType));
    }

    public static MediaFileType getFileType(String path) {
        int iLastIndexOf = path.lastIndexOf(LatexConstant.DECIMAL_POINT);
        if (iLastIndexOf < 0) {
            return null;
        }
        return sFileTypeMap.get(path.substring(iLastIndexOf + 1).toUpperCase());
    }

    public static boolean isVideoFileType(String path) {
        MediaFileType fileType = getFileType(path);
        if (fileType != null) {
            return isVideoFileType(fileType.fileType);
        }
        return false;
    }

    public static boolean isAudioFileType(String path) {
        MediaFileType fileType = getFileType(path);
        if (fileType != null) {
            return isAudioFileType(fileType.fileType);
        }
        return false;
    }

    public static boolean isDocFileType(String path) {
        MediaFileType fileType = getFileType(path);
        if (fileType != null) {
            return isDocFileType(fileType.fileType);
        }
        return false;
    }

    public static int getFileTypeForMimeType(String mimeType) {
        Integer num = sMimeTypeMap.get(mimeType);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static boolean isImageFileType(String path) {
        MediaFileType fileType = getFileType(path);
        if (fileType != null) {
            return isImageFileType(fileType.fileType);
        }
        return false;
    }
}
