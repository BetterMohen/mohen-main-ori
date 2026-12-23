package com.mohen.edu.main.practice;

import android.os.Bundle;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.bean.AnswerCardBean;
import com.mohen.edu.main.bean.CorrectBean;
import com.mohen.edu.main.board.ObjectiveBoardItem;
import com.mohen.edu.main.board.SubjectiveBoardItem;
import com.mohen.edu.main.board.SuperBoardItem;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.JsonUtil;
import com.mohen.edu.main.util.RichFile;
import com.mohen.edu.main.view.CommonDialog;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DetailClassRoomTestActivity extends ClassRoomTestActivity {
    @Override // com.mohen.edu.main.practice.ClassRoomTestActivity, com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.mohen.edu.main.practice.ClassRoomTestActivity
    void submit() {
        if (this.boardStatus) {
            hideBoard();
        }
        initDialog();
    }

    @Override // com.mohen.edu.main.practice.ClassRoomTestActivity
    void exit() {
        try {
            save();
            release();
            hideBoard();
            unregisterReceiver(this.receiver);
            Configure.setNowPracticeActivity(null);
            if (MoHenApplication.moHenSelf.getAnswerMap() != null) {
                MoHenApplication.moHenSelf.getAnswerMap().clear();
            }
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.edu.main.practice.ClassRoomTestActivity
    void save() {
        if (this.practiceModel == 0) {
            if (PracticeHelper.getPracticeStatus(this.practiceInfo) == 0) {
                int practiceType = PracticeHelper.getPracticeType(this.practiceInfo);
                if (practiceType == 1) {
                    byte[] writeContent = getWriteContent();
                    if (writeContent != null) {
                        FileUtil.saveByteToFile(writeContent, ContentParser.getMyLocusPath(this.practiceInfo, this.myInfo.getUserId()));
                        return;
                    }
                    return;
                }
                if (practiceType != 3) {
                    return;
                }
                RichFile richFile = new RichFile();
                Iterator<Map.Entry<Integer, SuperBoardItem>> it = MoHenApplication.moHenSelf.getAnswerMap().entrySet().iterator();
                while (it.hasNext()) {
                    SuperBoardItem value = it.next().getValue();
                    if (value instanceof SubjectiveBoardItem) {
                        SubjectiveBoardItem subjectiveBoardItem = (SubjectiveBoardItem) value;
                        AnswerCardBean answerCardBean = new AnswerCardBean();
                        answerCardBean.setId(subjectiveBoardItem.getOrder());
                        answerCardBean.setType(1);
                        answerCardBean.setAnswer("");
                        answerCardBean.setPath(ContentParser.getAnswerCardItemLocusName(subjectiveBoardItem.getOrder(), ContentParser.parserBmpId(this.practiceInfo)));
                        answerCardBean.setScore(0);
                        richFile.addFile(1, JsonUtil.editJsonMessageConfig(answerCardBean), ContentParser.getAnswerCardItemLocusName(subjectiveBoardItem.getOrder(), ContentParser.parserBmpId(this.practiceInfo)));
                    } else if (value instanceof ObjectiveBoardItem) {
                        ObjectiveBoardItem objectiveBoardItem = (ObjectiveBoardItem) value;
                        AnswerCardBean answerCardBean2 = new AnswerCardBean();
                        answerCardBean2.setId(objectiveBoardItem.getOrder());
                        answerCardBean2.setType(0);
                        answerCardBean2.setAnswer(objectiveBoardItem.getAnswer());
                        answerCardBean2.setPath("");
                        answerCardBean2.setScore(0);
                        richFile.addFile(0, JsonUtil.editJsonMessageConfig(answerCardBean2), "");
                    }
                }
                richFile.outPut(ContentParser.getAnswerTotalLocus(this.practiceInfo));
                return;
            }
            if (PracticeHelper.getPracticeStatus(this.practiceInfo) != 2 || ContentParser.parserMyCorretExist(this.practiceInfo)) {
                return;
            }
            byte[] changeContent = getChangeContent();
            if (changeContent != null) {
                FileUtil.saveByteToFile(changeContent, ContentParser.getMyCorretPath(this.practiceInfo, this.myInfo.getUserId()));
            }
            String strCollectScoreInfo = this.pbvBoardView.collectScoreInfo();
            RichFile richFile2 = new RichFile();
            CorrectBean correctBean = new CorrectBean();
            correctBean.setFileName(ContentParser.getMyCorretPath(this.practiceInfo, this.myInfo.getUserId()));
            richFile2.addFile(1, JsonUtil.editJsonMessageConfig(correctBean), ContentParser.getMyCorretPath(this.practiceInfo, this.myInfo.getUserId()));
            richFile2.addFile(0, strCollectScoreInfo, null);
            richFile2.outPut(ContentParser.getFileTotalCorrect(this.practiceInfo, this.myInfo.getUserId()));
            return;
        }
        if (this.practiceModel != 1 || ContentParser.parserMyCorretExist(this.practiceInfo)) {
            return;
        }
        byte[] changeContent2 = getChangeContent();
        if (changeContent2 != null) {
            FileUtil.saveByteToFile(changeContent2, ContentParser.getMyCorretPath(this.practiceInfo, this.myInfo.getUserId()));
        }
        String strCollectScoreInfo2 = this.pbvBoardView.collectScoreInfo();
        RichFile richFile3 = new RichFile();
        CorrectBean correctBean2 = new CorrectBean();
        correctBean2.setFileName(ContentParser.getMyCorretPath(this.practiceInfo, this.myInfo.getUserId()));
        richFile3.addFile(1, JsonUtil.editJsonMessageConfig(correctBean2), ContentParser.getMyCorretPath(this.practiceInfo, this.myInfo.getUserId()));
        richFile3.addFile(0, strCollectScoreInfo2, null);
        richFile3.outPut(ContentParser.getFileTotalCorrect(this.practiceInfo, this.myInfo.getUserId()));
    }

    private void initDialog() {
        this.dialog = new CommonDialog(this.mContext, 0);
        this.dialog.setTitle(this.mContext.getString(R.string.practice_submit_title));
        this.dialog.setMessage(this.mContext.getString(R.string.practice_submit_title));
        this.dialog.setPositive(this.mContext.getString(R.string.yes));
        this.dialog.setNegtive(this.mContext.getString(R.string.no));
        this.dialog.setOnClickBottomListener(new CommonDialog.OnClickBottomListener() { // from class: com.mohen.edu.main.practice.DetailClassRoomTestActivity.1
            @Override // com.mohen.edu.main.view.CommonDialog.OnClickBottomListener
            public void onPositiveClick() {
                DetailClassRoomTestActivity.this.hideAllBar();
                DetailClassRoomTestActivity.this.save();
                DetailClassRoomTestActivity.this.submitStatus = true;
                DetailClassRoomTestActivity.this.mCommitModel.submit(DetailClassRoomTestActivity.this.practiceInfo, DetailClassRoomTestActivity.this.pbvBoardView);
                DetailClassRoomTestActivity.this.dialog.dismiss();
            }

            @Override // com.mohen.edu.main.view.CommonDialog.OnClickBottomListener
            public void onNegtiveClick() {
                DetailClassRoomTestActivity.this.hideAllBar();
                DetailClassRoomTestActivity.this.dialog.dismiss();
            }
        });
        this.dialog.show();
    }

    @Override // com.mohen.edu.main.practice.ClassRoomTestActivity
    void forceSubmit() {
        if (PracticeHelper.getPracticeStatus(this.practiceInfo) == 0) {
            save();
            this.mCommitModel.submit(this.practiceInfo, this.pbvBoardView);
        } else {
            if (this.practiceModel != 1 || ContentParser.parserMyCorretExist(this.practiceInfo)) {
                return;
            }
            save();
            this.mCommitModel.submit(this.practiceInfo, this.pbvBoardView);
        }
    }

    @Override // com.mohen.edu.main.practice.ClassRoomTestActivity
    void release() {
        this.selfWriteWorkspace = null;
        this.selfChangeWorkspace = null;
        this.backgroundLayout.removeAllViews();
        this.contentLayout.removeAllViews();
        this.changeLayout.removeAllViews();
    }
}
