package com.mohen.edu.main.practice;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.ServerFile;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.ServerFileUtil;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PracticeHelper {
    private Context mContext;
    private List<ServerFile> mServerFiles = new ArrayList();
    private String practiceInfo;
    private int practiceOperateType;
    private String selectDate;
    private UserInfo userInfo;

    public PracticeHelper(Context context, UserInfo userInfo, String str, int i, String str2) {
        this.mContext = context;
        this.userInfo = userInfo;
        this.practiceInfo = str;
        this.practiceOperateType = i;
        this.selectDate = str2;
    }

    public void openPractice() {
        initServerFiles();
        downloadPracticeFile();
    }

    public void initServerFiles() {
        this.mServerFiles.clear();
        int practiceType = getPracticeType(this.practiceInfo);
        int practiceStatus = getPracticeStatus(this.practiceInfo);
        int i = this.practiceOperateType;
        if (i != 0) {
            if (i == 1) {
                if (practiceType == 1) {
                    CdnUtils.getPracticeOrNoteBackgroundUrl(ContentParser.parserBmpId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.15
                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlFail(String str) {
                        }

                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlSuccess(String str) {
                            PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getQuestionSourcePath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserBitmapFileMD5(PracticeHelper.this.practiceInfo)));
                        }
                    });
                    CdnUtils.getPracticeLocus(ContentParser.parserOtherLocusId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.16
                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlFail(String str) {
                        }

                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlSuccess(String str) {
                            PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getOtherLocusPath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserOtherLocusMD5(PracticeHelper.this.practiceInfo)));
                        }
                    });
                    if (ContentParser.parserMyCorretExist(this.practiceInfo)) {
                        CdnUtils.getPracticeLocus(ContentParser.parserMyCorretId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.17
                            @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                            public void getCdnUrlFail(String str) {
                            }

                            @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                            public void getCdnUrlSuccess(String str) {
                                PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getMyCorretPath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserMyCorretLocusMD5(PracticeHelper.this.practiceInfo)));
                            }
                        });
                        return;
                    }
                    return;
                }
                if (practiceType == 2) {
                    CdnUtils.getPracticeOrNoteBackgroundUrl(ContentParser.parserBmpId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.18
                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlFail(String str) {
                        }

                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlSuccess(String str) {
                            PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getQuestionSourcePath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserBitmapFileMD5(PracticeHelper.this.practiceInfo)));
                        }
                    });
                    CdnUtils.getPracticeLocus(ContentParser.parserOtherLocusId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.19
                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlFail(String str) {
                        }

                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlSuccess(String str) {
                            PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getPracticeCorretPhotoPath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserOtherLocusMD5(PracticeHelper.this.practiceInfo)));
                        }
                    });
                    if (ContentParser.parserMyCorretExist(this.practiceInfo)) {
                        CdnUtils.getPracticeLocus(ContentParser.parserMyCorretId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.20
                            @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                            public void getCdnUrlFail(String str) {
                            }

                            @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                            public void getCdnUrlSuccess(String str) {
                                PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getMyCorretPath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserMyCorretLocusMD5(PracticeHelper.this.practiceInfo)));
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (practiceType == 1) {
            if (practiceStatus == 0) {
                CdnUtils.getPracticeOrNoteBackgroundUrl(ContentParser.parserBmpId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.1
                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlSuccess(String str) {
                        PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getQuestionSourcePath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserBitmapFileMD5(PracticeHelper.this.practiceInfo)));
                    }

                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlFail(final String str) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.practice.PracticeHelper.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Toast.makeText(MoHenApplication.getContext(), str, 0).show();
                            }
                        });
                    }
                });
                return;
            }
            if (practiceStatus == 1) {
                CdnUtils.getPracticeOrNoteBackgroundUrl(ContentParser.parserBmpId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.2
                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlSuccess(String str) {
                        PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getQuestionSourcePath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserBitmapFileMD5(PracticeHelper.this.practiceInfo)));
                    }

                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlFail(final String str) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.practice.PracticeHelper.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Toast.makeText(MoHenApplication.getContext(), str, 0).show();
                            }
                        });
                    }
                });
                CdnUtils.getPracticeLocus(ContentParser.parserLocusId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.3
                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlSuccess(String str) {
                        PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getMyLocusPath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserLocusFileMD5(PracticeHelper.this.practiceInfo)));
                    }

                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlFail(final String str) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.practice.PracticeHelper.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Toast.makeText(MoHenApplication.getContext(), str, 0).show();
                            }
                        });
                    }
                });
                return;
            } else {
                if (practiceStatus == 2) {
                    CdnUtils.getPracticeOrNoteBackgroundUrl(ContentParser.parserBmpId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.4
                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlFail(String str) {
                        }

                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlSuccess(String str) {
                            PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getQuestionSourcePath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserBitmapFileMD5(PracticeHelper.this.practiceInfo)));
                        }
                    });
                    CdnUtils.getPracticeLocus(ContentParser.parserLocusId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.5
                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlFail(String str) {
                        }

                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlSuccess(String str) {
                            PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getMyLocusPath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserLocusFileMD5(PracticeHelper.this.practiceInfo)));
                        }
                    });
                    CdnUtils.getPracticeLocus(ContentParser.parserOtherCorretId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.6
                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlFail(String str) {
                        }

                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlSuccess(String str) {
                            PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getOtherCorretPath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserOtherCorretLocusMD5(PracticeHelper.this.practiceInfo)));
                        }
                    });
                    return;
                }
                return;
            }
        }
        if (practiceType == 2) {
            if (practiceStatus == 0) {
                return;
            }
            if (practiceStatus == 1) {
                CdnUtils.getPracticeLocus(ContentParser.parserLocusId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.7
                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlFail(String str) {
                    }

                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlSuccess(String str) {
                        PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getPracticeRealCapturePhotoPath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserLocusFileMD5(PracticeHelper.this.practiceInfo)));
                    }
                });
                return;
            } else {
                if (practiceStatus == 2) {
                    CdnUtils.getPracticeLocus(ContentParser.parserLocusId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.8
                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlFail(String str) {
                        }

                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlSuccess(String str) {
                            PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getPracticeRealCapturePhotoPath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserLocusFileMD5(PracticeHelper.this.practiceInfo)));
                        }
                    });
                    CdnUtils.getPracticeLocus(ContentParser.parserOtherCorretId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.9
                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlFail(String str) {
                        }

                        @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                        public void getCdnUrlSuccess(String str) {
                            PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getOtherCorretPath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserOtherCorretLocusMD5(PracticeHelper.this.practiceInfo)));
                        }
                    });
                    return;
                }
                return;
            }
        }
        if (practiceType == 3) {
            if (practiceStatus == 0) {
                CdnUtils.getPracticeOrNoteBackgroundUrl(ContentParser.parserBmpId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.10
                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlFail(String str) {
                    }

                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlSuccess(String str) {
                        PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getQuestionSourcePath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserBitmapFileMD5(PracticeHelper.this.practiceInfo)));
                    }
                });
                return;
            }
            if (practiceStatus == 1) {
                CdnUtils.getPracticeOrNoteBackgroundUrl(ContentParser.parserBmpId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.11
                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlFail(String str) {
                    }

                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlSuccess(String str) {
                        PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getQuestionSourcePath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserBitmapFileMD5(PracticeHelper.this.practiceInfo)));
                    }
                });
                CdnUtils.getPracticeLocus(ContentParser.parserCommitAnswerFileId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.12
                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlFail(String str) {
                    }

                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlSuccess(String str) {
                        PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getAnswerTotalLocus(PracticeHelper.this.practiceInfo), ContentParser.parserCommitAnswerFileMD5(PracticeHelper.this.practiceInfo)));
                    }
                });
            } else if (practiceStatus == 2) {
                CdnUtils.getPracticeOrNoteBackgroundUrl(ContentParser.parserBmpId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.13
                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlFail(String str) {
                    }

                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlSuccess(String str) {
                        PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getQuestionSourcePath(PracticeHelper.this.practiceInfo, PracticeHelper.this.userInfo.getUserId()), ContentParser.parserBitmapFileMD5(PracticeHelper.this.practiceInfo)));
                    }
                });
                CdnUtils.getPracticeLocus(ContentParser.parserCommitAnswerFileId(this.practiceInfo), this.userInfo.getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.practice.PracticeHelper.14
                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlFail(String str) {
                    }

                    @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                    public void getCdnUrlSuccess(String str) {
                        PracticeHelper.this.mServerFiles.add(new ServerFile(str, ContentParser.getAnswerTotalLocus(PracticeHelper.this.practiceInfo), ContentParser.parserCommitAnswerFileMD5(PracticeHelper.this.practiceInfo)));
                    }
                });
            }
        }
    }

    public void downloadPracticeFile() {
        if (this.mServerFiles.size() != 0) {
            ServerFileUtil serverFileUtil = new ServerFileUtil(this.mServerFiles.get(0).getFileUrl(), this.mServerFiles.get(0).getMd5(), this.mServerFiles.get(0).getStorePath());
            serverFileUtil.setCheckFileListener(new ServerFileUtil.CheckFileListener() { // from class: com.mohen.edu.main.practice.PracticeHelper.21
                @Override // com.mohen.edu.main.util.ServerFileUtil.CheckFileListener
                public void checkFileSuccess() {
                    PracticeHelper.this.mServerFiles.remove(0);
                    PracticeHelper.this.downloadPracticeFile();
                }

                @Override // com.mohen.edu.main.util.ServerFileUtil.CheckFileListener
                public void checkFileFail(String str) {
                    MoHenApplication.moHenSelf.showToast("file download fail");
                }
            });
            serverFileUtil.checkFile(true);
            return;
        }
        if (Configure.getNowPracticeActivity() != null) {
            Configure.getNowPracticeActivity().exit();
        }
        Intent intent = new Intent();
        intent.setClass(this.mContext, DetailClassRoomTestActivity.class);
        intent.putExtra(ClassRoomTestActivity.PRACTICE_KEY, this.practiceInfo);
        intent.putExtra(ClassRoomTestActivity.PRACTICE_OPERATE_TYPE, this.practiceOperateType);
        intent.putExtra(ClassRoomTestActivity.PRACTICE_DATE, this.selectDate);
        this.mContext.startActivity(intent);
    }

    public static int getPracticeType(String str) {
        return ContentParser.parserPracticeFormat(str);
    }

    public static int getPracticeStatus(String str) {
        if (ContentParser.parserCorrectExist(str)) {
            return 2;
        }
        return ContentParser.parserSubmitAnswerExist(str) ? 1 : 0;
    }

    public static String getPracticeTimeInfo(String str) {
        try {
            String string = new JSONObject(str).getJSONObject("examInfo").getString("time");
            return (string == null || string.equalsIgnoreCase("")) ? "" : string;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getStartTimeInfo(String str) {
        try {
            String string = new JSONObject(new JSONObject(str).getJSONObject("examInfo").getString("time")).getString("startTime");
            return (string == null || string.equalsIgnoreCase("")) ? "" : string;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getEndTimeInfo(String str) {
        try {
            String string = new JSONObject(new JSONObject(str).getJSONObject("examInfo").getString("time")).getString("endTime");
            return (string == null || string.equalsIgnoreCase("")) ? "" : string;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
