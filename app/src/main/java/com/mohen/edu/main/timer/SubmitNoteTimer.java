package com.mohen.edu.main.timer;

import android.content.Context;
import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCompositionPage;
import com.mohen.edu.main.database.entity.NewNotePage;
import com.mohen.edu.main.database.entity.NoteContentParser;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.RichFile;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class SubmitNoteTimer {
    private Context mContext;
    private DbManager mManager;
    private Task mTask;
    private Timer timer;
    private NewNotePage curSubmitPage = null;
    private NewCompositionPage curSubmitCompositionPage = null;

    public void init(Context context) {
        this.timer = new Timer();
        this.mTask = new Task();
        this.mContext = context;
        this.mManager = DbManager.getInstance(context);
    }

    class Task extends TimerTask {
        Task() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            SubmitNoteTimer.this.checkNeedSubmit();
        }
    }

    public void start(long j) {
        this.timer.schedule(this.mTask, 60000L, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkNeedSubmit() {
        Log.d("johnson", "SubmitNoteTimer checkNeedSubmit");
        UserInfo myInfo = MoHenApplication.moHenSelf.getMyInfo();
        if (myInfo == null) {
            return;
        }
        List<NewNotePage> unsyncedPages = this.mManager.getUnsyncedPages(myInfo.getUserId());
        Log.d("johnson", "unSync pages is " + unsyncedPages.size());
        if (unsyncedPages.size() != 0) {
            NewNotePage newNotePage = unsyncedPages.get(0);
            this.curSubmitPage = newNotePage;
            submitPage(newNotePage);
        } else {
            List<NewCompositionPage> unSyncCompositionPage = this.mManager.getUnSyncCompositionPage(myInfo.getUserId());
            if (unSyncCompositionPage.size() != 0) {
                NewCompositionPage newCompositionPage = unSyncCompositionPage.get(0);
                this.curSubmitCompositionPage = newCompositionPage;
                submitCompositionPage(newCompositionPage);
            }
        }
    }

    private void submitPage(final NewNotePage newNotePage) {
        File file;
        File file2;
        byte[] bytesFromFile;
        Log.d("johnson", "will submitPage");
        UserInfo myInfo = MoHenApplication.moHenSelf.getMyInfo();
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        RequestParams requestParams = new RequestParams();
        byte[] bArr = null;
        if (newNotePage.getType() == 12) {
            Log.d("johnson", "lesson page uuid is " + newNotePage.getUuid());
            file2 = new File(ContentParser.getMyLocusPath(newNotePage.getContent(), myInfo.getUserId()));
            if (!file2.exists()) {
                return;
            }
            bytesFromFile = FileUtil.getBytesFromFile(file2.getPath());
            requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile));
        } else if (newNotePage.getType() == 14) {
            Log.d("johnson", "person page uuid is " + newNotePage.getUuid());
            file2 = new File(ContentParser.getPersonNoteLocusPath(newNotePage.getUuid()));
            if (!file2.exists()) {
                return;
            }
            bytesFromFile = FileUtil.getBytesFromFile(file2.getPath());
            requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile));
        } else {
            if (newNotePage.getType() == 10) {
                Log.d("johnson", "error page uuid is " + newNotePage.getUuid());
                RichFile richFile = new RichFile();
                if (new File(ContentParser.getCaptureNoteBackground(newNotePage.getUuid())).exists()) {
                    richFile.addFile(2, ContentParser.getCaptureNoteBackground(newNotePage.getUuid()), ContentParser.getCaptureNoteBackground(newNotePage.getUuid()));
                }
                if (new File(ContentParser.getCaptureNoteLocus(newNotePage.getUuid())).exists()) {
                    richFile.addFile(1, ContentParser.getCaptureNoteLocus(newNotePage.getUuid()), ContentParser.getCaptureNoteLocus(newNotePage.getUuid()));
                }
                richFile.outPut(ContentParser.getCaptureNoteTotal(newNotePage.getUuid()));
                file2 = new File(ContentParser.getCaptureNoteTotal(newNotePage.getUuid()));
                if (!file2.exists()) {
                    return;
                }
                bytesFromFile = FileUtil.getBytesFromFile(file2.getPath());
                requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile));
            } else {
                file = null;
            }
            MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + getParams(newNotePage, myInfo.getUserKey()), bArr, file.getName(), "application/octet-stream", new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.timer.SubmitNoteTimer.1
                @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
                public void onResponse(String str, String str2) {
                    Log.d("johnson", "submit note success, content is " + str);
                    JSONObject object = JSONObject.parseObject(str);
                    if (object.getInteger("result").intValue() == 0) {
                        if (newNotePage.getType() == 12) {
                            SubmitNoteTimer.this.mManager.updateNotePageSyncStatus(SubmitNoteTimer.this.curSubmitPage, 1, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                        } else if (newNotePage.getType() == 14) {
                            SubmitNoteTimer.this.mManager.updatePersonNotePageStatusAfterSync(object.getJSONObject("data").getString("uuid"), object.getJSONObject("data").getString("_id"), object.getJSONObject("data").toJSONString(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
                        } else if (newNotePage.getType() == 10) {
                            SubmitNoteTimer.this.mManager.updatePersonNotePageStatusAfterSync(object.getJSONObject("data").getString("uuid"), object.getJSONObject("data").getString("_id"), object.getJSONObject("data").toJSONString(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
                        }
                        SubmitNoteTimer.this.checkNeedSubmit();
                    }
                }

                @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
                public void onFailure(String str, String str2) {
                    Log.d("johnson", "submit note fail, error is " + str);
                }
            });
        }
        File file3 = file2;
        bArr = bytesFromFile;
        file = file3;
        MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + getParams(newNotePage, myInfo.getUserKey()), bArr, file.getName(), "application/octet-stream", new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.timer.SubmitNoteTimer.1
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str, String str2) {
                Log.d("johnson", "submit note success, content is " + str);
                JSONObject object = JSONObject.parseObject(str);
                if (object.getInteger("result").intValue() == 0) {
                    if (newNotePage.getType() == 12) {
                        SubmitNoteTimer.this.mManager.updateNotePageSyncStatus(SubmitNoteTimer.this.curSubmitPage, 1, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                    } else if (newNotePage.getType() == 14) {
                        SubmitNoteTimer.this.mManager.updatePersonNotePageStatusAfterSync(object.getJSONObject("data").getString("uuid"), object.getJSONObject("data").getString("_id"), object.getJSONObject("data").toJSONString(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
                    } else if (newNotePage.getType() == 10) {
                        SubmitNoteTimer.this.mManager.updatePersonNotePageStatusAfterSync(object.getJSONObject("data").getString("uuid"), object.getJSONObject("data").getString("_id"), object.getJSONObject("data").toJSONString(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
                    }
                    SubmitNoteTimer.this.checkNeedSubmit();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str, String str2) {
                Log.d("johnson", "submit note fail, error is " + str);
            }
        });
    }

    private void submitCompositionPage(NewCompositionPage newCompositionPage) {
        UserInfo myInfo = MoHenApplication.moHenSelf.getMyInfo();
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        RichFile richFile = new RichFile();
        String str = Configure.COMPOSITION_METE + newCompositionPage.getUuid() + NoteContentParser._FORMAT_PART_LOCUS;
        String str2 = Configure.COMPOSITION_METE + newCompositionPage.getUuid() + NoteContentParser._FORMAT_PART_BACKGROUND;
        String str3 = Configure.COMPOSITION_METE + newCompositionPage.getUuid() + NoteContentParser._FORMAT_PART_ALL;
        Log.d("johnson", "combine is " + str3 + ", background type is " + newCompositionPage.getBackground());
        if (newCompositionPage.getBackground() == 1) {
            richFile.addFile(2, str2, str2);
            richFile.addFile(1, str, str);
            richFile.outPut(str3);
            this.mManager.updateOneCompositionPageMD5(new MD5Utils().getFileMD5(str3), newCompositionPage.getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
        } else if (newCompositionPage.getBackground() == 0) {
            richFile.addFile(1, str, str);
            richFile.outPut(str3);
            this.mManager.updateOneCompositionPageMD5(new MD5Utils().getFileMD5(str3), newCompositionPage.getUuid(), MoHenApplication.moHenSelf.getMyInfo().getUserId());
        }
        RequestParams requestParams = new RequestParams();
        File file = new File(str3);
        if (file.exists()) {
            byte[] bytesFromFile = FileUtil.getBytesFromFile(str3);
            requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile));
            MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + getSubmitCompositionPageParams(newCompositionPage, myInfo.getUserKey()), bytesFromFile, file.getName(), "application/octet-stream", new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.timer.SubmitNoteTimer.2
                @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
                public void onResponse(String str4, String str5) {
                    Log.d("johnson", "submit note success, content is " + str4);
                    JSONObject object = JSONObject.parseObject(str4);
                    if (object.getInteger("result").intValue() == 0) {
                        SubmitNoteTimer.this.mManager.updateOneCompositionPageStatus(object.getJSONObject("data").getString("uuid"), object.getJSONObject("data").getString("_id"), object.getJSONObject("data").getString("updateDate"), SubmitNoteTimer.this.curSubmitCompositionPage.getName(), 1, MoHenApplication.moHenSelf.getMyInfo().getUserId());
                        SubmitNoteTimer.this.checkNeedSubmit();
                    }
                }

                @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
                public void onFailure(String str4, String str5) {
                    Log.d("johnson", "submit note fail, error is " + str4);
                }
            });
        }
    }

    private RequestParams getSubmitCompositionPageParams(NewCompositionPage newCompositionPage, String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "MySpace");
        requestParams.put("mode", "uploadNote");
        requestParams.put("key", str);
        requestParams.put("rid", Configure.getRandomString());
        requestParams.put("pid", this.mManager.getCompositionDataId(newCompositionPage.getNoteId(), MoHenApplication.moHenSelf.getMyInfo().getUserId()));
        requestParams.put("id", newCompositionPage.getId());
        requestParams.put("MD5", newCompositionPage.getMd5());
        requestParams.put("uuid", newCompositionPage.getUuid());
        return requestParams;
    }

    private RequestParams getParams(NewNotePage newNotePage, String str) {
        RequestParams requestParams = new RequestParams();
        if (newNotePage.getType() == 12) {
            requestParams.put("cmd", "ClassSpace");
            requestParams.put("mode", "subAnswer");
            requestParams.put("key", str);
            requestParams.put("rid", Configure.getRandomString());
            requestParams.put("id", ContentParser.parserBmpId(newNotePage.getContent()));
            requestParams.put("cfg", "");
            requestParams.put("type", (Object) 0);
        } else if (newNotePage.getType() == 14 || newNotePage.getType() == 10) {
            requestParams.put("cmd", "MySpace");
            requestParams.put("mode", "uploadNote");
            requestParams.put("key", str);
            requestParams.put("rid", Configure.getRandomString());
            requestParams.put("pid", newNotePage.getNoteId());
            requestParams.put("id", newNotePage.getId());
            if (newNotePage.getType() == 14) {
                requestParams.put("MD5", new MD5Utils().getFileMD5(ContentParser.getPersonNoteLocusPath(newNotePage.getUuid())));
            } else if (newNotePage.getType() == 10) {
                requestParams.put("MD5", new MD5Utils().getFileMD5(ContentParser.getCaptureNoteTotal(newNotePage.getUuid())));
            }
            requestParams.put("uuid", newNotePage.getUuid());
        }
        return requestParams;
    }

    public void stop() {
        Log.d("johnson", "SubmitNoteTimer stop");
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
        Task task = this.mTask;
        if (task != null) {
            task.cancel();
            this.mTask = null;
        }
    }
}
