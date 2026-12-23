package com.mohen.edu.main.core;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.NewPhoto;
import com.mohen.edu.main.database.entity.NoteContentParser;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.MD5Utils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class ServerFileProcessor {
    public static final int _STATUS_LOAD_FAIL = 1;
    public static final int _STATUS_LOAD_SUCCESS = 0;
    public static final int _TYPE_LOAD_CAPTURE_TOTAL_DATA = 13;
    public static final int _TYPE_LOAD_COMPOSITION_PAGE = 14;
    public static final int _TYPE_LOAD_HOMEWORK_ANSWER_COMBINE = 11;
    public static final int _TYPE_LOAD_HOMEWORK_CORRECT_LOCUS = 10;
    public static final int _TYPE_LOAD_HOMEWORK_SUBMIT_ANSWER = 9;
    public static final int _TYPE_LOAD_I_TO_OTHER_LOCUS = 6;
    public static final int _TYPE_LOAD_MY_LOCUS = 4;
    public static final int _TYPE_LOAD_MY_PIC = 2;
    public static final int _TYPE_LOAD_NOTE_PIC = 8;
    public static final int _TYPE_LOAD_OTHER_LOCUS = 5;
    public static final int _TYPE_LOAD_OTHER_PIC = 3;
    public static final int _TYPE_LOAD_OTHER_TO_I_LOCUS = 7;
    public static final int _TYPE_LOAD_PERSON_NOTE_LOCUS = 12;
    public static final int _TYPE_LOAD_QUESTION = 1;
    public static final int _TYPE_LOAD_SYNC_PHOTO = 0;
    public static final int _TYPE_LOAD_VOTE_PIC = 15;
    public static final int _TYPE_NOTHING = -1;

    public interface ServerFileListener {
        void loadFail(int i, int i2, String str, Object obj, int i3);

        void loadSuccess(int i, int i2, String str, Object obj, int i3);
    }

    public static void loadSyncPhoto(ServerFileListener serverFileListener, NewPhoto newPhoto, UserInfo userInfo, int i) {
        checkServerFile(serverFileListener, newPhoto.getBigUrl(), newPhoto.getMd5(), newPhoto.getPath(), 0, -1, newPhoto, i);
    }

    public static void loadVotePic(ServerFileListener serverFileListener, String str, String str2, String str3, UserInfo userInfo, int i) {
        checkServerFile(serverFileListener, str, str2, str3, 15, -1, null, i);
    }

    public static void loadQuestionBitmap(final ServerFileListener serverFileListener, final UserInfo userInfo, final String str, final int i, final int i2) {
        if (CdnUtils.isUseOldDownload()) {
            checkServerFile(serverFileListener, ContentParser.getPracticeOrNoteBmpUrl(userInfo, ContentParser.parserBmpId(str)), ContentParser.parserBitmapFileMD5(str), ContentParser.getQuestionSourcePath(str, userInfo.getUserId()), 1, i, str, i2);
        } else {
            CdnUtils.getPracticeOrNoteBackgroundUrl(ContentParser.parserBmpId(str), userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.ServerFileProcessor.1
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str2) {
                    ServerFileProcessor.checkServerFile(serverFileListener, str2, ContentParser.parserBitmapFileMD5(str), ContentParser.getQuestionSourcePath(str, userInfo.getUserId()), 1, i, str, i2);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str2) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.ServerFileProcessor.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str2, 0).show();
                        }
                    });
                }
            });
        }
    }

    public static void loadMyPic(final ServerFileListener serverFileListener, final UserInfo userInfo, final String str, final int i, final int i2) {
        if (CdnUtils.isUseOldDownload()) {
            checkServerFile(serverFileListener, ContentParser.getPracticePictureOrLocus(userInfo, ContentParser.parserLocusId(str)), ContentParser.parserLocusFileMD5(str), ContentParser.getPracticeRealCapturePhotoPath(str, userInfo.getUserId()), 2, i, str, i2);
        } else {
            CdnUtils.getPracticeLocus(ContentParser.parserLocusId(str), userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.ServerFileProcessor.2
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str2) {
                    ServerFileProcessor.checkServerFile(serverFileListener, str2, ContentParser.parserLocusFileMD5(str), ContentParser.getPracticeRealCapturePhotoPath(str, userInfo.getUserId()), 2, i, str, i2);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str2) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.ServerFileProcessor.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str2, 0).show();
                        }
                    });
                }
            });
        }
    }

    public static void loadOtherPic(final ServerFileListener serverFileListener, final UserInfo userInfo, final String str, final int i, final int i2) {
        if (CdnUtils.isUseOldDownload()) {
            checkServerFile(serverFileListener, ContentParser.getPracticePictureOrLocus(userInfo, ContentParser.parserOtherLocusId(str)), ContentParser.parserOtherLocusMD5(str), ContentParser.getPracticeCorretPhotoPath(str, userInfo.getUserId()), 3, i, str, i2);
        } else {
            CdnUtils.getPracticeLocus(ContentParser.parserOtherLocusId(str), userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.ServerFileProcessor.3
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str2) {
                    ServerFileProcessor.checkServerFile(serverFileListener, str2, ContentParser.parserOtherLocusMD5(str), ContentParser.getPracticeCorretPhotoPath(str, userInfo.getUserId()), 3, i, str, i2);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str2) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.ServerFileProcessor.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str2, 0).show();
                        }
                    });
                }
            });
        }
    }

    public static void loadMyLocus(final ServerFileListener serverFileListener, final UserInfo userInfo, final String str, final int i, final int i2) {
        if (CdnUtils.isUseOldDownload()) {
            checkServerFile(serverFileListener, ContentParser.getPracticePictureOrLocus(userInfo, ContentParser.parserLocusId(str)), ContentParser.parserLocusFileMD5(str), ContentParser.getMyLocusPath(str, userInfo.getUserId()), 4, i, str, i2);
        } else {
            CdnUtils.getPracticeLocus(ContentParser.parserLocusId(str), userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.ServerFileProcessor.4
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str2) {
                    ServerFileProcessor.checkServerFile(serverFileListener, str2, ContentParser.parserLocusFileMD5(str), ContentParser.getMyLocusPath(str, userInfo.getUserId()), 4, i, str, i2);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str2) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.ServerFileProcessor.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str2, 0).show();
                        }
                    });
                }
            });
        }
    }

    public static void loadLessonNoteLocus(final ServerFileListener serverFileListener, final UserInfo userInfo, final String str, final int i, final int i2) {
        if (CdnUtils.isUseOldDownload()) {
            checkServerFile(serverFileListener, ContentParser.getPracticePictureOrLocus(userInfo, ContentParser.parserLocusId(str)), ContentParser.parserLocusFileMD5(str), ContentParser.getLessonNoteLocusPath(str, userInfo.getUserId()), 4, i, str, i2);
        } else {
            CdnUtils.getPracticeLocus(ContentParser.parserLocusId(str), userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.ServerFileProcessor.5
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str2) {
                    ServerFileProcessor.checkServerFile(serverFileListener, str2, ContentParser.parserLocusFileMD5(str), ContentParser.getLessonNoteLocusPath(str, userInfo.getUserId()), 4, i, str, i2);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str2) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.ServerFileProcessor.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str2, 0).show();
                        }
                    });
                }
            });
        }
    }

    public static void loadOtherLocus(final ServerFileListener serverFileListener, final UserInfo userInfo, final String str, final int i, final int i2) {
        if (CdnUtils.isUseOldDownload()) {
            checkServerFile(serverFileListener, ContentParser.getPracticePictureOrLocus(userInfo, ContentParser.parserOtherLocusId(str)), ContentParser.parserOtherLocusMD5(str), ContentParser.getOtherLocusPath(str, userInfo.getUserId()), 5, i, str, i2);
        } else {
            CdnUtils.getPracticeLocus(ContentParser.parserOtherLocusId(str), userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.ServerFileProcessor.6
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str2) {
                    ServerFileProcessor.checkServerFile(serverFileListener, str2, ContentParser.parserOtherLocusMD5(str), ContentParser.getOtherLocusPath(str, userInfo.getUserId()), 5, i, str, i2);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str2) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.ServerFileProcessor.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str2, 0).show();
                        }
                    });
                }
            });
        }
    }

    public static void loadIToOtherLocus(final ServerFileListener serverFileListener, final UserInfo userInfo, final String str, final int i, final int i2) {
        if (CdnUtils.isUseOldDownload()) {
            checkServerFile(serverFileListener, ContentParser.getPracticePictureOrLocus(userInfo, ContentParser.parserMyCorretId(str)), ContentParser.parserMyCorretLocusMD5(str), ContentParser.getMyCorretPath(str, userInfo.getUserId()), 6, i, str, i2);
        } else {
            CdnUtils.getPracticeLocus(ContentParser.parserMyCorretId(str), userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.ServerFileProcessor.7
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str2) {
                    ServerFileProcessor.checkServerFile(serverFileListener, str2, ContentParser.parserMyCorretLocusMD5(str), ContentParser.getMyCorretPath(str, userInfo.getUserId()), 6, i, str, i2);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str2) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.ServerFileProcessor.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str2, 0).show();
                        }
                    });
                }
            });
        }
    }

    public static void loadOtherToILocus(final ServerFileListener serverFileListener, final UserInfo userInfo, final String str, final int i, final int i2) {
        if (CdnUtils.isUseOldDownload()) {
            checkServerFile(serverFileListener, ContentParser.getPracticePictureOrLocus(userInfo, ContentParser.parserOtherCorretId(str)), ContentParser.parserOtherCorretLocusMD5(str), ContentParser.getOtherCorretPath(str, userInfo.getUserId()), 7, i, str, i2);
        } else {
            CdnUtils.getPracticeLocus(ContentParser.parserOtherCorretId(str), userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.ServerFileProcessor.8
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str2) {
                    ServerFileProcessor.checkServerFile(serverFileListener, str2, ContentParser.parserOtherCorretLocusMD5(str), ContentParser.getOtherCorretPath(str, userInfo.getUserId()), 7, i, str, i2);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str2) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.ServerFileProcessor.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str2, 0).show();
                        }
                    });
                }
            });
        }
    }

    public static void loadNotePic(final ServerFileListener serverFileListener, final UserInfo userInfo, String str, final String str2, final int i, final int i2) {
        if (CdnUtils.isUseOldDownload()) {
            checkServerFile(serverFileListener, ContentParser.getPracticeOrNoteBmpUrl(userInfo, str), ContentParser.parserBitmapFileMD5(str2), ContentParser.getQuestionSourcePath(str2, userInfo.getUserId()), 8, i, str2, i2);
        } else {
            CdnUtils.getPracticeOrNoteBackgroundUrl(str, userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.ServerFileProcessor.9
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str3) {
                    ServerFileProcessor.checkServerFile(serverFileListener, str3, ContentParser.parserBitmapFileMD5(str2), ContentParser.getQuestionSourcePath(str2, userInfo.getUserId()), 8, i, str2, i2);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str3) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.ServerFileProcessor.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str3, 0).show();
                        }
                    });
                }
            });
        }
    }

    public static void loadPersonNoteLocus(ServerFileListener serverFileListener, String str, String str2, String str3, int i) {
        checkServerFile(serverFileListener, str, str2, ContentParser.getPersonNoteLocusPath(str3), 12, -1, null, i);
    }

    public static void loadCaptureNoteFile(ServerFileListener serverFileListener, String str, String str2, String str3, String str4, int i) {
        checkServerFile(serverFileListener, str, str2, ContentParser.getCaptureNoteTotal(str3), 13, -1, str4, i);
    }

    public static void loadCompositionPageFile(ServerFileListener serverFileListener, String str, String str2, String str3, String str4, int i) {
        checkServerFile(serverFileListener, str, str2, Configure.COMPOSITION_METE + str3 + NoteContentParser._FORMAT_PART_ALL, 14, -1, str4, i);
    }

    public static void checkServerFile(ServerFileListener serverFileListener, String str, String str2, String str3, int i, int i2, Object obj, int i3) {
        if (str.contains("000000000000000000000000")) {
            serverFileListener.loadSuccess(i, i2, str3, obj, i3);
            return;
        }
        if (new File(str3).exists()) {
            String fileMD5 = new MD5Utils().getFileMD5(str3);
            Log.d("johnson", "get md5 is " + str2);
            Log.d("johnson", "file md5 is " + fileMD5);
            if (str2.equalsIgnoreCase(new MD5Utils().getFileMD5(str3))) {
                serverFileListener.loadSuccess(i, i2, str3, obj, i3);
                return;
            } else {
                loadFile(serverFileListener, str, str3, i, i2, obj, i3);
                return;
            }
        }
        loadFile(serverFileListener, str, str3, i, i2, obj, i3);
    }

    private static void loadFile(final ServerFileListener serverFileListener, final String str, final String str2, final int i, final int i2, final Object obj, final int i3) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.core.ServerFileProcessor.10
            @Override // java.lang.Runnable
            public void run() {
                Log.d("johnson", "will load file " + str);
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setRequestMethod("GET");
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        FileOutputStream fileOutputStream = new FileOutputStream(str2);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i4 = inputStream.read(bArr);
                            if (i4 != -1) {
                                fileOutputStream.write(bArr, 0, i4);
                            } else {
                                inputStream.close();
                                fileOutputStream.close();
                                serverFileListener.loadSuccess(i, i2, str2, obj, i3);
                                return;
                            }
                        }
                    } else {
                        serverFileListener.loadFail(i, i2, "server error:" + responseCode, obj, i3);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    serverFileListener.loadFail(i, i2, e.toString(), obj, i3);
                }
            }
        }).start();
    }
}
