package com.mohen.edu.main.board;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.itextpdf.text.html.HtmlTags;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.bean.AnswerCardBean;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.edu.main.database.entity.AnswerData;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.svg.SVGEditorEx;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.JsonUtil;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.RichFile;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class BoardItemAdapter extends BaseAdapter implements AdaptiveScaleView.InputAnswerListener {
    public static final int MSG_COMBINE_THRUMB = 3;
    public static final int MSG_CROP_CORRECT_LOCUS = 2;
    public static final int MSG_CROP_MY_LOCUS = 1;
    private HashMap<Integer, SuperBoardItem> answerMap;
    private String[] answerStringArray;
    private boolean[] cardItemCheckStatus;
    private String content;
    private int count;
    private boolean isSolid;
    private boolean isTeacherDefine;
    private Context mContext;
    private AdaptiveScaleView mDragScaleView;
    private LayoutInflater mInflater;
    private WindowManager mSubjectiveAnswerInputManager;
    private SVGEditorEx mSvgEditor;
    private int practiceBoardType;
    private String practiceId;
    private byte[] data1 = null;
    private byte[] data2 = null;
    private int correctMinX = 0;
    private int correctMinY = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.board.BoardItemAdapter.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                if (message.what == 1) {
                    Log.d("johnson", "receive my locus message start time is " + DateUtil.getCurrentDetailTime());
                    byte[] bArr = (byte[]) message.obj;
                    Bundle data = message.getData();
                    int i = data.getInt(HtmlTags.WIDTH);
                    int i2 = data.getInt(HtmlTags.HEIGHT);
                    data.getString("path");
                    if (BoardItemAdapter.this.mSvgEditor != null && bArr != null && bArr.length != 0 && i > 0 && i2 > 0) {
                        BoardItemAdapter.this.mSvgEditor.parse(bArr);
                        BoardItemAdapter boardItemAdapter = BoardItemAdapter.this;
                        boardItemAdapter.data1 = BitmapUtil.cropBitmap(boardItemAdapter.mSvgEditor.getSvgThumb(1250, 728), i, i2);
                        BoardItemAdapter.this.mSvgEditor.newDocument(1250.0f, 728.0f);
                    }
                    Log.d("johnson", "receive my locus message end time is " + DateUtil.getCurrentDetailTime());
                } else if (message.what == 2) {
                    Log.d("johnson", "receive correct locus message start time is " + DateUtil.getCurrentDetailTime());
                    byte[] bArr2 = (byte[]) message.obj;
                    Bundle data2 = message.getData();
                    int i3 = data2.getInt(HtmlTags.WIDTH);
                    int i4 = data2.getInt(HtmlTags.HEIGHT);
                    data2.getString("path");
                    int i5 = data2.getInt("position");
                    String string = data2.getString("id");
                    if (BoardItemAdapter.this.mSvgEditor != null && bArr2 != null && bArr2.length != 0 && i3 > 0 && i4 > 0) {
                        BoardItemAdapter.this.mSvgEditor.parse(bArr2);
                        BoardItemAdapter boardItemAdapter2 = BoardItemAdapter.this;
                        boardItemAdapter2.data2 = BitmapUtil.cropBitmap(boardItemAdapter2.mSvgEditor.getSvgThumb(1250, 728), i3, i4);
                        BitmapUtil.mergeHomeworkBitmap(BoardItemAdapter.this.data1, BoardItemAdapter.this.data2, BoardItemAdapter.this.correctMinX, BoardItemAdapter.this.correctMinY, i5, string, BoardItemAdapter.this.mHandler);
                        BoardItemAdapter.this.mSvgEditor.newDocument(1250.0f, 728.0f);
                    }
                    Log.d("johnson", "receive correct locus message end time is " + DateUtil.getCurrentDetailTime());
                    BoardItemAdapter.this.startCheckCorrectLocus();
                } else if (message.what == 3) {
                    BoardItemAdapter.this.notifyDataSetChanged();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            super.handleMessage(message);
        }
    };

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public BoardItemAdapter(Context context, boolean z, boolean z2, String str, int i, String str2, SVGEditorEx sVGEditorEx) {
        this.count = 0;
        this.answerMap = new HashMap<>();
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
        this.isSolid = z;
        this.isTeacherDefine = z2;
        this.practiceId = str;
        this.practiceBoardType = i;
        this.content = str2;
        this.mSvgEditor = sVGEditorEx;
        if (MoHenApplication.moHenSelf.getAnswerMap() == null) {
            MoHenApplication.moHenSelf.setAnswerMap(this.answerMap);
        } else if (MoHenApplication.moHenSelf.getAnswerMap().size() != 0) {
            HashMap<Integer, SuperBoardItem> answerMap = MoHenApplication.moHenSelf.getAnswerMap();
            this.answerMap = answerMap;
            this.count = answerMap.size();
        }
        String[] strArr = new String[7];
        this.answerStringArray = strArr;
        strArr[0] = this.mContext.getString(R.string.choices_a);
        this.answerStringArray[1] = this.mContext.getString(R.string.choices_b);
        this.answerStringArray[2] = this.mContext.getString(R.string.choices_c);
        this.answerStringArray[3] = this.mContext.getString(R.string.choices_d);
        this.answerStringArray[4] = this.mContext.getString(R.string.choices_e);
        this.answerStringArray[5] = this.mContext.getString(R.string.judge_yes);
        this.answerStringArray[6] = this.mContext.getString(R.string.judge_no);
    }

    public void updateAnswerMap(boolean z) {
        this.isTeacherDefine = z;
        HashMap<Integer, SuperBoardItem> answerMap = MoHenApplication.moHenSelf.getAnswerMap();
        this.answerMap = answerMap;
        this.count = answerMap.size();
        Log.d("johnson", "update answer map count is " + this.count);
    }

    public void notifyNotAllowAdjust() {
        HashMap<Integer, SuperBoardItem> map = this.answerMap;
        if (map == null) {
            return;
        }
        Iterator<Map.Entry<Integer, SuperBoardItem>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            SuperBoardItem value = it.next().getValue();
            if (value instanceof SubjectiveBoardItem) {
                ((SubjectiveBoardItem) value).setAllowEdit(false);
            } else if (value instanceof ObjectiveBoardItem) {
                ((ObjectiveBoardItem) value).setAllowEdit(false);
            } else if (value instanceof StarBoardItem) {
                ((StarBoardItem) value).setAllowEdit(false);
            }
        }
        notifyDataSetChanged();
    }

    public void addObjectiveItem() {
        if (this.answerMap.containsKey(Integer.valueOf(this.count))) {
            this.answerMap.remove(Integer.valueOf(this.count));
        }
        this.answerMap.put(Integer.valueOf(this.count), new ObjectiveBoardItem(this.mContext, false, "", this.count, "", "", 0, true));
        this.count++;
        notifyDataSetChanged();
        refreshAnswerMap();
    }

    public void addSubjectiveItem() {
        if (this.answerMap.containsKey(Integer.valueOf(this.count))) {
            this.answerMap.remove(Integer.valueOf(this.count));
        }
        this.answerMap.put(Integer.valueOf(this.count), new SubjectiveBoardItem(false, "", this.count, "", 0, true, false, false, ""));
        this.count++;
        notifyDataSetChanged();
        refreshAnswerMap();
    }

    public void addStarItem() {
        if (this.answerMap.containsKey(Integer.valueOf(this.count))) {
            this.answerMap.remove(Integer.valueOf(this.count));
        }
        if (Configure.isKeepStar) {
            this.answerMap.put(Integer.valueOf(this.count), new StarBoardItem(this.count, 0, true));
        } else {
            this.answerMap.put(Integer.valueOf(this.count), new StarBoardItem(this.count, -1, true));
        }
        this.count++;
        notifyDataSetChanged();
        refreshAnswerMap();
    }

    public void reduceItem() {
        if (isAnySubjectiveExpand()) {
            Context context = this.mContext;
            ((BaseActivity) context).parentToast(context.getString(R.string.pls_close_expand_before_delete_operation));
            return;
        }
        int i = this.count;
        if (i > 0) {
            int i2 = i - 1;
            this.count = i2;
            if (this.answerMap.containsKey(Integer.valueOf(i2))) {
                this.answerMap.remove(Integer.valueOf(this.count));
            }
            notifyDataSetChanged();
        }
    }

    public boolean checkIsAnyExpand() {
        if (!isAnySubjectiveExpand()) {
            return false;
        }
        Context context = this.mContext;
        ((BaseActivity) context).parentToast(context.getString(R.string.pls_close_expand_before_hide_card));
        return true;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.answerMap.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.answerMap.get(Integer.valueOf(i));
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        View viewInflate;
        if (view == null) {
            viewInflate = this.mInflater.inflate(R.layout.adapter_board_item, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.rlOrderArea = (RelativeLayout) viewInflate.findViewById(R.id.rlOrderArea);
            viewHolder.ivOrderBackground = (ImageView) viewInflate.findViewById(R.id.ivOrderBackground);
            viewHolder.tvOrder = (TextView) viewInflate.findViewById(R.id.tvOrder);
            viewHolder.rlAnswerWriteArea = (RelativeLayout) viewInflate.findViewById(R.id.rlAnswerWriteArea);
            viewHolder.ivAnswerThrumb = (ImageView) viewInflate.findViewById(R.id.ivAnswerThrumb);
            viewHolder.tvAnswerObjectiveView = (TextView) viewInflate.findViewById(R.id.tvAnswerObjectiveView);
            viewHolder.rlGetScoreArea = (RelativeLayout) viewInflate.findViewById(R.id.rlGetScoreArea);
            viewHolder.tvGetScoreTitle = (TextView) viewInflate.findViewById(R.id.tvGetScoreTitle);
            viewHolder.ivGetScoreStar = (ImageView) viewInflate.findViewById(R.id.ivGetScoreStar);
            viewHolder.ivReferenceAnswerSign = (ImageView) viewInflate.findViewById(R.id.ivReferenceAnswerSign);
            viewHolder.rlAnswerChoiceArea = (RelativeLayout) viewInflate.findViewById(R.id.rlAnswerChoiceArea);
            viewHolder.cbChoiceA = (CheckBox) viewInflate.findViewById(R.id.cbChoiceA);
            viewHolder.cbChoiceB = (CheckBox) viewInflate.findViewById(R.id.cbChoiceB);
            viewHolder.cbChoiceC = (CheckBox) viewInflate.findViewById(R.id.cbChoiceC);
            viewHolder.cbChoiceD = (CheckBox) viewInflate.findViewById(R.id.cbChoiceD);
            viewHolder.cbChoiceE = (CheckBox) viewInflate.findViewById(R.id.cbChoiceE);
            viewHolder.rlAnswerJudgeArea = (RelativeLayout) viewInflate.findViewById(R.id.rlAnswerJudgeArea);
            viewHolder.cbJudgeYes = (CheckBox) viewInflate.findViewById(R.id.cbJudgeYes);
            viewHolder.cbJudgeNo = (CheckBox) viewInflate.findViewById(R.id.cbJudgeNo);
            viewHolder.rlStandAnswerArea = (RelativeLayout) viewInflate.findViewById(R.id.rlStandAnswerArea);
            viewHolder.tvStandAnswerContent = (TextView) viewInflate.findViewById(R.id.tvStandAnswerContent);
            viewHolder.rlStarArea = (RelativeLayout) viewInflate.findViewById(R.id.rlStarArea);
            viewHolder.tvStarOrder = (TextView) viewInflate.findViewById(R.id.tvStarOrder);
            viewHolder.rbStar = (RatingBar) viewInflate.findViewById(R.id.rbStar);
            viewHolder.rbStarEyes = (RatingBar) viewInflate.findViewById(R.id.rbStarEyes);
            viewHolder.rlSetScore = (RadioGroup) viewInflate.findViewById(R.id.rlSetScore);
            viewHolder.cb0 = (RadioButton) viewInflate.findViewById(R.id.cbZero);
            viewHolder.cb1 = (RadioButton) viewInflate.findViewById(R.id.cbOne);
            viewHolder.cb2 = (RadioButton) viewInflate.findViewById(R.id.cbTwo);
            viewHolder.cb3 = (RadioButton) viewInflate.findViewById(R.id.cbThree);
            viewHolder.cb4 = (RadioButton) viewInflate.findViewById(R.id.cbFour);
            viewHolder.cb5 = (RadioButton) viewInflate.findViewById(R.id.cbFive);
            viewHolder.cb6 = (RadioButton) viewInflate.findViewById(R.id.cbSix);
            viewHolder.cb7 = (RadioButton) viewInflate.findViewById(R.id.cbSeven);
            viewHolder.cb8 = (RadioButton) viewInflate.findViewById(R.id.cbEight);
            viewHolder.cb9 = (RadioButton) viewInflate.findViewById(R.id.cbNine);
            viewHolder.cb10 = (RadioButton) viewInflate.findViewById(R.id.cbTen);
            viewInflate.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
            viewInflate = view;
        }
        RadioButton[] radioButtonArr = !Configure.isKeepStar ? new RadioButton[]{viewHolder.cb0, viewHolder.cb1, viewHolder.cb2, viewHolder.cb3, viewHolder.cb4, viewHolder.cb5, viewHolder.cb6, viewHolder.cb7, viewHolder.cb8, viewHolder.cb9, viewHolder.cb10} : null;
        if (ProtectedEyesUtils.getUIMode() != 0) {
            if (ProtectedEyesUtils.getUIMode() == 1) {
                viewHolder.ivOrderBackground.setImageResource(R.drawable.order_switch_eyes);
                viewHolder.cbChoiceA.setBackgroundResource(R.drawable.checkbox_background_eyes);
                viewHolder.cbChoiceB.setBackgroundResource(R.drawable.checkbox_background_eyes);
                viewHolder.cbChoiceC.setBackgroundResource(R.drawable.checkbox_background_eyes);
                viewHolder.cbChoiceD.setBackgroundResource(R.drawable.checkbox_background_eyes);
                viewHolder.cbChoiceE.setBackgroundResource(R.drawable.checkbox_background_eyes);
                viewHolder.cbJudgeYes.setBackgroundResource(R.drawable.checkbox_background_eyes);
                viewHolder.cbJudgeNo.setBackgroundResource(R.drawable.checkbox_background_eyes);
                viewHolder.ivGetScoreStar.setImageResource(R.drawable.rating_star_sel_eyes);
                viewHolder.tvAnswerObjectiveView.setTextColor(Color.parseColor("#333333"));
                if (Configure.isKeepStar) {
                    viewHolder.rbStar.setVisibility(8);
                    viewHolder.rbStarEyes.setVisibility(0);
                    viewHolder.rlSetScore.setVisibility(8);
                } else {
                    viewHolder.rbStar.setVisibility(8);
                    viewHolder.rbStarEyes.setVisibility(8);
                    viewHolder.rlSetScore.setVisibility(0);
                }
            }
        } else {
            viewHolder.ivOrderBackground.setImageResource(R.drawable.order_switch);
            viewHolder.cbChoiceA.setBackgroundResource(R.drawable.checkbox_background);
            viewHolder.cbChoiceB.setBackgroundResource(R.drawable.checkbox_background);
            viewHolder.cbChoiceC.setBackgroundResource(R.drawable.checkbox_background);
            viewHolder.cbChoiceD.setBackgroundResource(R.drawable.checkbox_background);
            viewHolder.cbChoiceE.setBackgroundResource(R.drawable.checkbox_background);
            viewHolder.cbJudgeYes.setBackgroundResource(R.drawable.checkbox_background);
            viewHolder.cbJudgeNo.setBackgroundResource(R.drawable.checkbox_background);
            viewHolder.ivGetScoreStar.setImageResource(R.drawable.rating_star_sel);
            viewHolder.tvAnswerObjectiveView.setTextColor(-16776961);
            if (Configure.isKeepStar) {
                viewHolder.rbStar.setVisibility(0);
                viewHolder.rbStarEyes.setVisibility(8);
                viewHolder.rlSetScore.setVisibility(8);
            } else {
                viewHolder.rbStar.setVisibility(8);
                viewHolder.rbStarEyes.setVisibility(8);
                viewHolder.rlSetScore.setVisibility(0);
            }
        }
        if (!Configure.isKeepStar) {
            if (ProtectedEyesUtils.getUIMode() != 0) {
                if (ProtectedEyesUtils.getUIMode() == 1) {
                    viewHolder.cb0.setBackgroundResource(R.drawable.radio_background_eyes);
                    viewHolder.cb1.setBackgroundResource(R.drawable.radio_background_eyes);
                    viewHolder.cb2.setBackgroundResource(R.drawable.radio_background_eyes);
                    viewHolder.cb3.setBackgroundResource(R.drawable.radio_background_eyes);
                    viewHolder.cb4.setBackgroundResource(R.drawable.radio_background_eyes);
                    viewHolder.cb5.setBackgroundResource(R.drawable.radio_background_eyes);
                    viewHolder.cb6.setBackgroundResource(R.drawable.radio_background_eyes);
                    viewHolder.cb7.setBackgroundResource(R.drawable.radio_background_eyes);
                    viewHolder.cb8.setBackgroundResource(R.drawable.radio_background_eyes);
                    viewHolder.cb9.setBackgroundResource(R.drawable.radio_background_eyes);
                    viewHolder.cb10.setBackgroundResource(R.drawable.radio_background_eyes);
                }
            } else {
                viewHolder.cb0.setBackgroundResource(R.drawable.radio_background);
                viewHolder.cb1.setBackgroundResource(R.drawable.radio_background);
                viewHolder.cb2.setBackgroundResource(R.drawable.radio_background);
                viewHolder.cb3.setBackgroundResource(R.drawable.radio_background);
                viewHolder.cb4.setBackgroundResource(R.drawable.radio_background);
                viewHolder.cb5.setBackgroundResource(R.drawable.radio_background);
                viewHolder.cb6.setBackgroundResource(R.drawable.radio_background);
                viewHolder.cb7.setBackgroundResource(R.drawable.radio_background);
                viewHolder.cb8.setBackgroundResource(R.drawable.radio_background);
                viewHolder.cb9.setBackgroundResource(R.drawable.radio_background);
                viewHolder.cb10.setBackgroundResource(R.drawable.radio_background);
            }
        }
        if (!(this.answerMap.get(Integer.valueOf(i)) instanceof StarBoardItem)) {
            if (this.answerMap.get(Integer.valueOf(i)) instanceof ObjectiveBoardItem) {
                setObjectiveViewControl(i, viewHolder);
                CheckBox[] checkBoxArr = {viewHolder.cbChoiceA, viewHolder.cbChoiceB, viewHolder.cbChoiceC, viewHolder.cbChoiceD, viewHolder.cbChoiceE, viewHolder.cbJudgeYes, viewHolder.cbJudgeNo};
                setObjectiveInitCheckBoxStatus(i, checkBoxArr);
                setCheckBoxClickListener(new MyOnCheckedClickListener(i, checkBoxArr), checkBoxArr, this.isSolid);
            } else if (this.answerMap.get(Integer.valueOf(i)) instanceof SubjectiveBoardItem) {
                viewHolder.rlOrderArea.setVisibility(0);
                viewHolder.rlAnswerChoiceArea.setVisibility(8);
                viewHolder.rlAnswerJudgeArea.setVisibility(8);
                viewHolder.rlStandAnswerArea.setVisibility(8);
                viewHolder.rlStarArea.setVisibility(8);
                viewHolder.rlAnswerWriteArea.setVisibility(0);
                viewHolder.rlGetScoreArea.setVisibility(0);
                if (Configure.isKeepStar) {
                    viewHolder.ivGetScoreStar.setVisibility(0);
                } else {
                    viewHolder.ivGetScoreStar.setVisibility(8);
                }
                if (!((SubjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getAnswer().equals("")) {
                    viewHolder.ivReferenceAnswerSign.setVisibility(0);
                }
                if (!((SubjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).isShowTeacherAnswer()) {
                    if (Configure.isKeepStar) {
                        if (ProtectedEyesUtils.getUIMode() != 0) {
                            if (ProtectedEyesUtils.getUIMode() == 1) {
                                viewHolder.rbStarEyes.setRating(((SubjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getGetScore());
                            }
                        } else {
                            viewHolder.rbStar.setRating(((SubjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getGetScore());
                        }
                    }
                    viewHolder.ivAnswerThrumb.setVisibility(0);
                    if (ProtectedEyesUtils.getUIMode() != 0) {
                        if (ProtectedEyesUtils.getUIMode() == 1) {
                            viewHolder.ivReferenceAnswerSign.setImageResource(R.drawable.reference_answer_nor_eyes);
                        }
                    } else {
                        viewHolder.ivReferenceAnswerSign.setImageResource(R.drawable.reference_answer_nor);
                    }
                    viewHolder.tvAnswerObjectiveView.setVisibility(8);
                    if (ContentParser.parserCorrectExist(this.content)) {
                        File file = new File(ContentParser.getAnswerItemCombineThrumbName(i, this.practiceId));
                        File file2 = new File(ContentParser.getAnswerCardItemThrumbName(i, this.practiceId));
                        File file3 = new File(ContentParser.getAnswerItemCorrectThrumbName(i, this.practiceId));
                        if (file.exists()) {
                            Bitmap bitmapConvertToBitmap = BitmapUtil.convertToBitmap(ContentParser.getAnswerItemCombineThrumbName(i, this.practiceId));
                            if (bitmapConvertToBitmap != null) {
                                viewHolder.ivAnswerThrumb.setImageBitmap(bitmapConvertToBitmap);
                                setThrumbHasBackground(viewHolder.ivAnswerThrumb);
                            } else {
                                viewHolder.ivAnswerThrumb.setImageBitmap(null);
                                setThrumbNoBackground(viewHolder.ivAnswerThrumb);
                            }
                        } else if (file2.exists()) {
                            Bitmap bitmapConvertToBitmap2 = BitmapUtil.convertToBitmap(ContentParser.getAnswerCardItemThrumbName(i, this.practiceId));
                            if (bitmapConvertToBitmap2 != null) {
                                viewHolder.ivAnswerThrumb.setImageBitmap(bitmapConvertToBitmap2);
                                setThrumbHasBackground(viewHolder.ivAnswerThrumb);
                            } else {
                                viewHolder.ivAnswerThrumb.setImageBitmap(null);
                                viewHolder.ivAnswerThrumb.setBackgroundResource(R.drawable.subjective_no_background);
                            }
                        } else if (file3.exists()) {
                            Bitmap bitmapConvertToBitmap3 = BitmapUtil.convertToBitmap(ContentParser.getAnswerItemCorrectThrumbName(i, this.practiceId));
                            if (bitmapConvertToBitmap3 != null) {
                                viewHolder.ivAnswerThrumb.setImageBitmap(bitmapConvertToBitmap3);
                                setThrumbHasBackground(viewHolder.ivAnswerThrumb);
                            } else {
                                viewHolder.ivAnswerThrumb.setImageBitmap(null);
                                viewHolder.ivAnswerThrumb.setBackgroundResource(R.drawable.subjective_no_background);
                            }
                        } else {
                            viewHolder.ivAnswerThrumb.setImageBitmap(null);
                            if (ContentParser.parserChangeExist(this.content) || ContentParser.parserCorrectExist(this.content)) {
                                setThrumbHasBackground(viewHolder.ivAnswerThrumb);
                            } else {
                                viewHolder.ivAnswerThrumb.setImageBitmap(null);
                                viewHolder.ivAnswerThrumb.setBackgroundResource(R.drawable.subjective_no_background);
                            }
                        }
                    } else if (new File(ContentParser.getAnswerCardItemThrumbName(i, this.practiceId)).exists()) {
                        Bitmap bitmapConvertToBitmap4 = BitmapUtil.convertToBitmap(ContentParser.getAnswerCardItemThrumbName(i, this.practiceId));
                        if (bitmapConvertToBitmap4 != null) {
                            viewHolder.ivAnswerThrumb.setImageBitmap(bitmapConvertToBitmap4);
                        }
                        setThrumbHasBackground(viewHolder.ivAnswerThrumb);
                    } else {
                        viewHolder.ivAnswerThrumb.setImageBitmap(null);
                        viewHolder.ivAnswerThrumb.setBackgroundResource(R.drawable.subjective_no_background);
                    }
                    viewHolder.ivAnswerThrumb.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.board.BoardItemAdapter.4
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            if (BoardItemAdapter.this.isAnySubjectiveExpand()) {
                                return;
                            }
                            BoardItemAdapter.this.openSubjectiveAnswerInput(i);
                        }
                    });
                } else {
                    viewHolder.ivAnswerThrumb.setVisibility(8);
                    if (ProtectedEyesUtils.getUIMode() != 0) {
                        if (ProtectedEyesUtils.getUIMode() == 1) {
                            viewHolder.ivReferenceAnswerSign.setImageResource(R.drawable.reference_answer_sel_eyes);
                        }
                    } else {
                        viewHolder.ivReferenceAnswerSign.setImageResource(R.drawable.reference_answer_sel);
                    }
                    viewHolder.tvAnswerObjectiveView.setVisibility(0);
                    viewHolder.tvAnswerObjectiveView.setText(((SubjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getAnswer());
                }
                if (((SubjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).isAllowEdit()) {
                    viewHolder.rlOrderArea.setEnabled(true);
                    viewHolder.ivOrderBackground.setVisibility(0);
                    viewHolder.ivAnswerThrumb.setClickable(true);
                    viewHolder.tvOrder.setText((i + 1) + "");
                    if (MoHenApplication.getWindowScreenSize()[0] <= 2000) {
                        viewHolder.tvOrder.setTextSize(10.0f);
                    } else {
                        viewHolder.tvOrder.setTextSize(14.0f);
                    }
                    if (this.isSolid) {
                        viewHolder.rlOrderArea.setEnabled(false);
                        viewHolder.ivOrderBackground.setVisibility(8);
                    } else {
                        viewHolder.rlOrderArea.setEnabled(true);
                        viewHolder.ivOrderBackground.setVisibility(0);
                    }
                } else {
                    viewHolder.rlOrderArea.setEnabled(false);
                    viewHolder.ivOrderBackground.setVisibility(4);
                    viewHolder.ivAnswerThrumb.setClickable(false);
                    viewHolder.tvOrder.setText((i + 1) + LatexConstant.DECIMAL_POINT);
                    if (MoHenApplication.getWindowScreenSize()[0] <= 2000) {
                        viewHolder.tvOrder.setTextSize(13.0f);
                    } else {
                        viewHolder.tvOrder.setTextSize(18.0f);
                    }
                }
                if (this.isTeacherDefine) {
                    viewHolder.rlOrderArea.setEnabled(false);
                    viewHolder.ivOrderBackground.setVisibility(8);
                    viewHolder.tvOrder.setText((i + 1) + LatexConstant.DECIMAL_POINT);
                }
                if (ContentParser.parserTeacherCorrectExist(this.content)) {
                    viewHolder.rlGetScoreArea.setVisibility(0);
                    if (Configure.isKeepStar) {
                        viewHolder.ivGetScoreStar.setVisibility(0);
                    } else {
                        viewHolder.ivGetScoreStar.setVisibility(8);
                    }
                    viewHolder.tvGetScoreTitle.setText(this.mContext.getString(R.string.practice_total_subjective_get_score, ((SubjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getGetScore() + ""));
                } else {
                    viewHolder.rlGetScoreArea.setVisibility(8);
                }
            }
        } else {
            viewHolder.rlOrderArea.setClickable(false);
            viewHolder.rlOrderArea.setVisibility(8);
            viewHolder.ivOrderBackground.setVisibility(4);
            viewHolder.rlAnswerWriteArea.setVisibility(8);
            viewHolder.rlGetScoreArea.setVisibility(8);
            viewHolder.rlAnswerChoiceArea.setVisibility(8);
            viewHolder.rlAnswerJudgeArea.setVisibility(8);
            viewHolder.rlStandAnswerArea.setVisibility(8);
            viewHolder.rlStarArea.setVisibility(0);
            viewHolder.tvStarOrder.setText((i + 1) + LatexConstant.DECIMAL_POINT);
            if (Configure.isKeepStar) {
                viewHolder.rbStar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: com.mohen.edu.main.board.BoardItemAdapter.2
                    @Override // android.widget.RatingBar.OnRatingBarChangeListener
                    public void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
                        ((StarBoardItem) BoardItemAdapter.this.answerMap.get(Integer.valueOf(i))).setStar((int) f);
                        BoardItemAdapter.this.refreshAnswerMap();
                    }
                });
                viewHolder.rbStarEyes.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: com.mohen.edu.main.board.BoardItemAdapter.3
                    @Override // android.widget.RatingBar.OnRatingBarChangeListener
                    public void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
                        ((StarBoardItem) BoardItemAdapter.this.answerMap.get(Integer.valueOf(i))).setStar((int) f);
                        BoardItemAdapter.this.refreshAnswerMap();
                    }
                });
            }
            if (Configure.isKeepStar) {
                if (ProtectedEyesUtils.getUIMode() != 0) {
                    if (ProtectedEyesUtils.getUIMode() == 1) {
                        viewHolder.rbStarEyes.setRating(((StarBoardItem) this.answerMap.get(Integer.valueOf(i))).getStar());
                    }
                } else {
                    viewHolder.rbStar.setRating(((StarBoardItem) this.answerMap.get(Integer.valueOf(i))).getStar());
                }
            } else {
                setRadioButtonInitStatus(radioButtonArr, ((StarBoardItem) this.answerMap.get(Integer.valueOf(i))).getStar(), i);
                for (RadioButton radioButton : radioButtonArr) {
                    radioButton.setOnClickListener(new MyRadioButtonCheckedListener(i, radioButtonArr));
                }
            }
            if (((StarBoardItem) this.answerMap.get(Integer.valueOf(i))).isAllowEdit()) {
                if (Configure.isKeepStar) {
                    if (ProtectedEyesUtils.getUIMode() != 0) {
                        if (ProtectedEyesUtils.getUIMode() == 1) {
                            viewHolder.rbStarEyes.setEnabled(true);
                        }
                    } else {
                        viewHolder.rbStar.setEnabled(true);
                    }
                } else {
                    setRadioButtonAbleStatus(radioButtonArr, true);
                }
                viewHolder.tvOrder.setText((((StarBoardItem) this.answerMap.get(Integer.valueOf(i))).getOrder() + 1) + LatexConstant.DECIMAL_POINT);
            } else {
                if (Configure.isKeepStar) {
                    if (ProtectedEyesUtils.getUIMode() != 0) {
                        if (ProtectedEyesUtils.getUIMode() == 1) {
                            viewHolder.rbStarEyes.setEnabled(false);
                        }
                    } else {
                        viewHolder.rbStar.setEnabled(false);
                    }
                } else {
                    setRadioButtonAbleStatus(radioButtonArr, false);
                }
                viewHolder.tvOrder.setText((((StarBoardItem) this.answerMap.get(Integer.valueOf(i))).getOrder() + 1) + LatexConstant.DECIMAL_POINT);
            }
        }
        viewHolder.rlOrderArea.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.board.BoardItemAdapter.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (BoardItemAdapter.this.isAnySubjectiveExpand()) {
                    return;
                }
                if (BoardItemAdapter.this.answerMap.get(Integer.valueOf(i)) instanceof ObjectiveBoardItem) {
                    BoardItemAdapter.this.answerMap.remove(Integer.valueOf(i));
                    BoardItemAdapter.this.answerMap.put(Integer.valueOf(i), new SubjectiveBoardItem(false, "", i, "", 0, true, false, false, ""));
                    BoardItemAdapter.this.refreshAnswerMap();
                    BoardItemAdapter.this.notifyDataSetChanged();
                    return;
                }
                if (BoardItemAdapter.this.answerMap.get(Integer.valueOf(i)) instanceof SubjectiveBoardItem) {
                    BoardItemAdapter.this.answerMap.remove(Integer.valueOf(i));
                    BoardItemAdapter.this.answerMap.put(Integer.valueOf(i), new ObjectiveBoardItem(BoardItemAdapter.this.mContext, false, "", i, "", "", 0, true));
                    BoardItemAdapter.this.refreshAnswerMap();
                    BoardItemAdapter.this.notifyDataSetChanged();
                }
            }
        });
        viewHolder.ivReferenceAnswerSign.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.board.BoardItemAdapter.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (((SubjectiveBoardItem) BoardItemAdapter.this.answerMap.get(Integer.valueOf(i))).isShowTeacherAnswer()) {
                    ((SubjectiveBoardItem) BoardItemAdapter.this.answerMap.get(Integer.valueOf(i))).setShowTeacherAnswer(false);
                } else {
                    ((SubjectiveBoardItem) BoardItemAdapter.this.answerMap.get(Integer.valueOf(i))).setShowTeacherAnswer(true);
                }
                BoardItemAdapter.this.refreshAnswerMap();
                BoardItemAdapter.this.notifyDataSetChanged();
            }
        });
        return viewInflate;
    }

    class ViewHolder {
        private RadioButton cb0;
        private RadioButton cb1;
        private RadioButton cb10;
        private RadioButton cb2;
        private RadioButton cb3;
        private RadioButton cb4;
        private RadioButton cb5;
        private RadioButton cb6;
        private RadioButton cb7;
        private RadioButton cb8;
        private RadioButton cb9;
        private CheckBox cbChoiceA;
        private CheckBox cbChoiceB;
        private CheckBox cbChoiceC;
        private CheckBox cbChoiceD;
        private CheckBox cbChoiceE;
        private CheckBox cbJudgeNo;
        private CheckBox cbJudgeYes;
        private ImageView ivAnswerThrumb;
        private ImageView ivGetScoreStar;
        private ImageView ivOrderBackground;
        private ImageView ivReferenceAnswerSign;
        private RatingBar rbStar;
        private RatingBar rbStarEyes;
        private RelativeLayout rlAnswerChoiceArea;
        private RelativeLayout rlAnswerJudgeArea;
        private RelativeLayout rlAnswerWriteArea;
        private RelativeLayout rlGetScoreArea;
        private RelativeLayout rlOrderArea;
        private RadioGroup rlSetScore;
        private RelativeLayout rlStandAnswerArea;
        private RelativeLayout rlStarArea;
        private TextView tvAnswerObjectiveView;
        private TextView tvGetScoreTitle;
        private TextView tvOrder;
        private TextView tvStandAnswerContent;
        private TextView tvStarOrder;

        ViewHolder() {
        }
    }

    private void setObjectiveViewControl(int i, ViewHolder viewHolder) {
        boolean zIsAuto = ((ObjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).isAuto();
        int type = ((ObjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getType();
        boolean zIsAllowEdit = ((ObjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).isAllowEdit();
        String rightAnswer = ((ObjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getRightAnswer();
        if (zIsAuto) {
            viewHolder.rlOrderArea.setVisibility(0);
            viewHolder.rlAnswerWriteArea.setVisibility(8);
            viewHolder.rlGetScoreArea.setVisibility(8);
            viewHolder.rlStarArea.setVisibility(8);
            viewHolder.rlOrderArea.setEnabled(false);
            viewHolder.ivOrderBackground.setVisibility(4);
            viewHolder.tvOrder.setText((i + 1) + LatexConstant.DECIMAL_POINT);
            if (MoHenApplication.getWindowScreenSize()[0] <= 2000) {
                viewHolder.tvOrder.setTextSize(13.0f);
            } else {
                viewHolder.tvOrder.setTextSize(18.0f);
            }
            if (type == 0) {
                viewHolder.rlAnswerChoiceArea.setVisibility(0);
                viewHolder.rlAnswerJudgeArea.setVisibility(0);
            } else if (type == 1 || type == 2) {
                viewHolder.rlAnswerChoiceArea.setVisibility(0);
                viewHolder.rlAnswerJudgeArea.setVisibility(8);
            } else if (type == 3) {
                viewHolder.rlAnswerChoiceArea.setVisibility(8);
                viewHolder.rlAnswerJudgeArea.setVisibility(0);
            }
        } else {
            viewHolder.rlOrderArea.setVisibility(0);
            viewHolder.rlAnswerWriteArea.setVisibility(8);
            viewHolder.rlGetScoreArea.setVisibility(8);
            viewHolder.rlStarArea.setVisibility(8);
            if (!zIsAllowEdit) {
                viewHolder.rlOrderArea.setEnabled(false);
                viewHolder.ivOrderBackground.setVisibility(4);
                viewHolder.tvOrder.setText((i + 1) + LatexConstant.DECIMAL_POINT);
                if (MoHenApplication.getWindowScreenSize()[0] <= 2000) {
                    viewHolder.tvOrder.setTextSize(13.0f);
                } else {
                    viewHolder.tvOrder.setTextSize(18.0f);
                }
                if (type == 0) {
                    viewHolder.rlAnswerChoiceArea.setVisibility(0);
                    viewHolder.rlAnswerJudgeArea.setVisibility(0);
                } else if (type == 1 || type == 2) {
                    viewHolder.rlAnswerChoiceArea.setVisibility(0);
                    viewHolder.rlAnswerJudgeArea.setVisibility(8);
                } else if (type == 3) {
                    viewHolder.rlAnswerChoiceArea.setVisibility(8);
                    viewHolder.rlAnswerJudgeArea.setVisibility(0);
                }
            } else if (this.practiceBoardType == 6) {
                viewHolder.ivOrderBackground.setVisibility(4);
                viewHolder.rlOrderArea.setEnabled(false);
                viewHolder.tvOrder.setText((i + 1) + LatexConstant.DECIMAL_POINT);
                if (MoHenApplication.getWindowScreenSize()[0] <= 2000) {
                    viewHolder.tvOrder.setTextSize(13.0f);
                } else {
                    viewHolder.tvOrder.setTextSize(18.0f);
                }
            } else {
                viewHolder.rlOrderArea.setEnabled(true);
                viewHolder.ivOrderBackground.setVisibility(0);
                viewHolder.tvOrder.setText((i + 1) + "");
                if (MoHenApplication.getWindowScreenSize()[0] <= 2000) {
                    viewHolder.tvOrder.setTextSize(10.0f);
                } else {
                    viewHolder.tvOrder.setTextSize(14.0f);
                }
                viewHolder.rlAnswerChoiceArea.setVisibility(0);
                viewHolder.rlAnswerJudgeArea.setVisibility(0);
            }
        }
        if (this.isTeacherDefine) {
            viewHolder.rlOrderArea.setEnabled(false);
            viewHolder.ivOrderBackground.setVisibility(8);
            viewHolder.tvOrder.setText((i + 1) + LatexConstant.DECIMAL_POINT);
        }
        if (!rightAnswer.equals("")) {
            viewHolder.rlStandAnswerArea.setVisibility(0);
            viewHolder.tvStandAnswerContent.setText(((ObjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getRightAnswer());
            viewHolder.tvStandAnswerContent.getPaint().setFlags(8);
            viewHolder.tvStandAnswerContent.getPaint().setAntiAlias(true);
            return;
        }
        viewHolder.rlStandAnswerArea.setVisibility(8);
    }

    private void setObjectiveInitCheckBoxStatus(int i, CheckBox[] checkBoxArr) {
        for (int i2 = 0; i2 < checkBoxArr.length; i2++) {
            if (((ObjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getAnswer().contains(this.answerStringArray[i2])) {
                if (((ObjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getRightAnswer().equals("")) {
                    checkBoxArr[i2].setChecked(true);
                } else if (isRightAnswer(((ObjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getRightAnswer(), checkBoxArr[i2].getText().toString())) {
                    checkBoxArr[i2].setChecked(true);
                } else if (ProtectedEyesUtils.getUIMode() == 0) {
                    checkBoxArr[i2].setBackgroundResource(R.drawable.checkbox_wrong_background);
                } else if (ProtectedEyesUtils.getUIMode() == 1) {
                    checkBoxArr[i2].setBackgroundResource(R.drawable.checkbox_wrong_background_eyes);
                }
            } else {
                checkBoxArr[i2].setChecked(false);
            }
        }
    }

    private void setCheckBoxClickListener(MyOnCheckedClickListener myOnCheckedClickListener, CheckBox[] checkBoxArr, boolean z) {
        if (z) {
            for (CheckBox checkBox : checkBoxArr) {
                checkBox.setClickable(false);
            }
            return;
        }
        for (CheckBox checkBox2 : checkBoxArr) {
            checkBox2.setOnClickListener(myOnCheckedClickListener);
        }
    }

    private class MyOnCheckedClickListener implements View.OnClickListener {
        private CheckBox[] checkBoxs;
        private int position;

        public MyOnCheckedClickListener(int i, CheckBox[] checkBoxArr) {
            this.position = i;
            this.checkBoxs = checkBoxArr;
            boolean zIsAllowEdit = ((ObjectiveBoardItem) BoardItemAdapter.this.answerMap.get(Integer.valueOf(i))).isAllowEdit();
            if (zIsAllowEdit) {
                for (CheckBox checkBox : checkBoxArr) {
                    checkBox.setClickable(true);
                }
            } else {
                for (CheckBox checkBox2 : checkBoxArr) {
                    checkBox2.setClickable(false);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int type;
            int i = 0;
            if (view.getId() != R.id.cbJudgeYes && view.getId() != R.id.cbJudgeNo) {
                if (!((ObjectiveBoardItem) BoardItemAdapter.this.answerMap.get(Integer.valueOf(this.position))).isAuto() || (type = ((ObjectiveBoardItem) BoardItemAdapter.this.answerMap.get(Integer.valueOf(this.position))).getType()) == 0 || type == 2) {
                    this.checkBoxs[5].setChecked(false);
                    this.checkBoxs[6].setChecked(false);
                } else if (type == 1) {
                    if (view.getId() == R.id.cbChoiceA) {
                        this.checkBoxs[1].setChecked(false);
                        this.checkBoxs[2].setChecked(false);
                        this.checkBoxs[3].setChecked(false);
                        this.checkBoxs[4].setChecked(false);
                    } else if (view.getId() == R.id.cbChoiceB) {
                        this.checkBoxs[0].setChecked(false);
                        this.checkBoxs[2].setChecked(false);
                        this.checkBoxs[3].setChecked(false);
                        this.checkBoxs[4].setChecked(false);
                    } else if (view.getId() == R.id.cbChoiceC) {
                        this.checkBoxs[0].setChecked(false);
                        this.checkBoxs[1].setChecked(false);
                        this.checkBoxs[3].setChecked(false);
                        this.checkBoxs[4].setChecked(false);
                    } else if (view.getId() == R.id.cbChoiceD) {
                        this.checkBoxs[0].setChecked(false);
                        this.checkBoxs[1].setChecked(false);
                        this.checkBoxs[2].setChecked(false);
                        this.checkBoxs[4].setChecked(false);
                    } else if (view.getId() == R.id.cbChoiceE) {
                        this.checkBoxs[0].setChecked(false);
                        this.checkBoxs[1].setChecked(false);
                        this.checkBoxs[2].setChecked(false);
                        this.checkBoxs[3].setChecked(false);
                    }
                }
            } else if (view.getId() == R.id.cbJudgeYes) {
                this.checkBoxs[0].setChecked(false);
                this.checkBoxs[1].setChecked(false);
                this.checkBoxs[2].setChecked(false);
                this.checkBoxs[3].setChecked(false);
                this.checkBoxs[4].setChecked(false);
                this.checkBoxs[5].setChecked(true);
                this.checkBoxs[6].setChecked(false);
            } else if (view.getId() == R.id.cbJudgeNo) {
                this.checkBoxs[0].setChecked(false);
                this.checkBoxs[1].setChecked(false);
                this.checkBoxs[2].setChecked(false);
                this.checkBoxs[3].setChecked(false);
                this.checkBoxs[4].setChecked(false);
                this.checkBoxs[5].setChecked(false);
                this.checkBoxs[6].setChecked(true);
            }
            StringBuilder sb = new StringBuilder();
            while (true) {
                CheckBox[] checkBoxArr = this.checkBoxs;
                if (i >= checkBoxArr.length) {
                    break;
                }
                if (checkBoxArr[i].isChecked()) {
                    sb.append(this.checkBoxs[i].getText().toString());
                }
                i++;
            }
            if (((ObjectiveBoardItem) BoardItemAdapter.this.answerMap.get(Integer.valueOf(this.position))) != null) {
                ((ObjectiveBoardItem) BoardItemAdapter.this.answerMap.get(Integer.valueOf(this.position))).setAnswer(sb.toString());
            }
            BoardItemAdapter.this.refreshAnswerMap();
        }
    }

    private void setRadioButtonAbleStatus(RadioButton[] radioButtonArr, boolean z) {
        if (z) {
            for (RadioButton radioButton : radioButtonArr) {
                radioButton.setEnabled(true);
            }
        } else {
            for (RadioButton radioButton2 : radioButtonArr) {
                radioButton2.setEnabled(false);
            }
        }
    }

    private void setRadioButtonInitStatus(RadioButton[] radioButtonArr, int i, int i2) {
        Log.d("johnson", "设置" + i2 + " radio button的状态，score = " + i);
        if (i >= 0 && i <= 10) {
            for (int i3 = 0; i3 < radioButtonArr.length; i3++) {
                if (i3 == i) {
                    radioButtonArr[i3].setChecked(true);
                } else {
                    radioButtonArr[i3].setChecked(false);
                }
            }
            return;
        }
        for (RadioButton radioButton : radioButtonArr) {
            radioButton.setChecked(false);
        }
    }

    private class MyRadioButtonCheckedListener implements View.OnClickListener {
        private RadioButton[] buttons;
        private int position;

        public MyRadioButtonCheckedListener(int i, RadioButton[] radioButtonArr) {
            this.position = i;
            this.buttons = radioButtonArr;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (int i = 0; i < this.buttons.length; i++) {
                if (view.getId() == this.buttons[i].getId()) {
                    Log.d("johnson", "设置" + this.position + " 分数为" + i);
                    ((StarBoardItem) BoardItemAdapter.this.answerMap.get(Integer.valueOf(this.position))).setStar(i);
                }
            }
        }
    }

    private boolean isRightAnswer(String str, String str2) {
        return str.contains(str2);
    }

    public void refreshAnswerMap() {
        this.count = this.answerMap.size();
        MoHenApplication.moHenSelf.setAnswerMap(this.answerMap);
    }

    private void setThrumbHasBackground(ImageView imageView) {
        if (ProtectedEyesUtils.getUIMode() == 0) {
            imageView.setBackgroundResource(R.drawable.subjective_has_background);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            imageView.setBackgroundResource(R.drawable.subjective_has_background_eyes);
        }
    }

    private void setThrumbNoBackground(ImageView imageView) {
        if (ProtectedEyesUtils.getUIMode() == 0) {
            imageView.setBackgroundResource(R.drawable.subjective_no_background);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            imageView.setBackgroundResource(R.drawable.subjective_no_background_eyes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAnySubjectiveExpand() {
        HashMap<Integer, SuperBoardItem> map = this.answerMap;
        if (map == null) {
            return false;
        }
        Iterator<Map.Entry<Integer, SuperBoardItem>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            SuperBoardItem value = it.next().getValue();
            if ((value instanceof SubjectiveBoardItem) && ((SubjectiveBoardItem) value).isExpand()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openSubjectiveAnswerInput(int i) {
        SubjectiveBoardItem subjectiveBoardItem = (SubjectiveBoardItem) this.answerMap.get(Integer.valueOf(i));
        subjectiveBoardItem.setExpand(true);
        refreshAnswerMap();
        notifyDataSetChanged();
        this.mSubjectiveAnswerInputManager = (WindowManager) this.mContext.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.flags = 40;
        layoutParams.format = -3;
        if (subjectiveBoardItem.getWidth() == 0 && subjectiveBoardItem.getHeight() == 0) {
            layoutParams.width = SubjectiveBoardItem.DEFAULT_WIDTH;
            layoutParams.height = 465;
        } else {
            layoutParams.width = subjectiveBoardItem.getWidth();
            layoutParams.height = subjectiveBoardItem.getHeight();
        }
        layoutParams.alpha = 1.0f;
        layoutParams.gravity = 17;
        layoutParams.x = 0;
        layoutParams.y = 0;
        AdaptiveScaleView adaptiveScaleView = new AdaptiveScaleView(this.mContext);
        this.mDragScaleView = adaptiveScaleView;
        adaptiveScaleView.setInfo(this.mSubjectiveAnswerInputManager, layoutParams, i, this.practiceId);
        this.mDragScaleView.setInputAnswerListener(this);
        this.mSubjectiveAnswerInputManager.addView(this.mDragScaleView, layoutParams);
    }

    private void closeSubjectiveAnswerInput() {
        WindowManager windowManager = this.mSubjectiveAnswerInputManager;
        if (windowManager != null) {
            windowManager.removeView(this.mDragScaleView);
        }
    }

    private boolean checkFileExist(String str) {
        return new File(str).exists();
    }

    public String collectOnlyObjectiveResult() {
        StringBuffer stringBuffer = new StringBuffer();
        String str = LatexConstant.Bracket_Left;
        stringBuffer.append(LatexConstant.Bracket_Left);
        for (int i = 0; i < this.count; i++) {
            if (this.answerMap.containsKey(Integer.valueOf(i)) && (this.answerMap.get(Integer.valueOf(i)) instanceof ObjectiveBoardItem)) {
                stringBuffer.append("{\"id\":\"" + i + "\",");
                stringBuffer.append("\"answer\":\"" + ((ObjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getAnswer() + "\"},");
            }
        }
        String strSubstring = stringBuffer.toString().substring(0, stringBuffer.toString().length() - 1);
        StringBuffer stringBuffer2 = new StringBuffer();
        if (strSubstring.length() != 0) {
            str = strSubstring;
        }
        stringBuffer2.append(str);
        stringBuffer2.append(LatexConstant.Bracket_Right);
        return stringBuffer2.toString();
    }

    public void collectTotalResult() {
        RichFile richFile = new RichFile();
        for (int i = 0; i < this.count; i++) {
            if (this.answerMap.containsKey(Integer.valueOf(i))) {
                if (this.answerMap.get(Integer.valueOf(i)) instanceof ObjectiveBoardItem) {
                    AnswerCardBean answerCardBean = new AnswerCardBean();
                    answerCardBean.setId(i);
                    answerCardBean.setType(0);
                    answerCardBean.setAnswer(((ObjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).getAnswer().toString());
                    answerCardBean.setPath("");
                    richFile.addFile(0, JsonUtil.editJsonMessageConfig(answerCardBean), null);
                } else if (this.answerMap.get(Integer.valueOf(i)) instanceof SubjectiveBoardItem) {
                    AnswerCardBean answerCardBean2 = new AnswerCardBean();
                    answerCardBean2.setId(i);
                    answerCardBean2.setType(1);
                    answerCardBean2.setAnswer("");
                    answerCardBean2.setScore(0);
                    answerCardBean2.setPath(ContentParser.getAnswerCardItemLocusName(i, this.practiceId));
                    richFile.addFile(0, JsonUtil.editJsonMessageConfig(answerCardBean2), ContentParser.getAnswerCardItemLocusName(i, this.practiceId));
                }
            }
        }
        richFile.outPut(ContentParser.getFileStyleSubmitAnswer(this.content));
    }

    public String collectTotalScore() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.count; i++) {
            if (this.answerMap.containsKey(Integer.valueOf(i)) && (this.answerMap.get(Integer.valueOf(i)) instanceof StarBoardItem)) {
                AnswerCardBean answerCardBean = new AnswerCardBean();
                answerCardBean.setId(i);
                answerCardBean.setType(1);
                answerCardBean.setScore(((StarBoardItem) this.answerMap.get(Integer.valueOf(i))).getStar());
                answerCardBean.setPath("");
                arrayList.add(answerCardBean);
            }
        }
        return JsonUtil.transferJson(arrayList);
    }

    public void loadOnlyObjectiveResult() {
        ObjectiveBoardItem objectiveBoardItem;
        ObjectiveBoardItem objectiveBoardItem2;
        this.answerMap.clear();
        List<AnswerData> list = ContentParser.parserSubmitAnswer(this.content);
        List<AnswerData> list2 = ContentParser.parserRightAnswer(this.content);
        for (int i = 0; i < list.size(); i++) {
            if (i < list2.size()) {
                if (isJudgeAnswer(list2.get(i).getAnswer())) {
                    objectiveBoardItem2 = new ObjectiveBoardItem(this.mContext, false, "", i, list.get(i).getAnswer(), list2.get(i).getAnswer(), 3, false);
                } else {
                    objectiveBoardItem2 = new ObjectiveBoardItem(this.mContext, false, "", i, list.get(i).getAnswer(), list2.get(i).getAnswer(), 2, false);
                }
                this.answerMap.put(Integer.valueOf(objectiveBoardItem2.getOrder()), objectiveBoardItem2);
            } else {
                if (isJudgeAnswer(list.get(i).getAnswer())) {
                    objectiveBoardItem = new ObjectiveBoardItem(this.mContext, false, "", i, list.get(i).getAnswer(), "", 3, false);
                } else {
                    objectiveBoardItem = new ObjectiveBoardItem(this.mContext, false, "", i, list.get(i).getAnswer(), "", 2, false);
                }
                this.answerMap.put(Integer.valueOf(objectiveBoardItem.getOrder()), objectiveBoardItem);
            }
        }
        refreshAnswerMap();
        notifyDataSetChanged();
    }

    public void loadResult() {
        ObjectiveBoardItem objectiveBoardItem;
        this.answerMap.clear();
        List<AnswerData> list = ContentParser.parserAnswers(this.content);
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getType() == 0) {
                if (isJudgeAnswer(list.get(i).getAnswer())) {
                    objectiveBoardItem = new ObjectiveBoardItem(this.mContext, false, "", i, list.get(i).getAnswer(), list.get(i).getAnswerFromTeacher(), 3, false);
                } else {
                    objectiveBoardItem = new ObjectiveBoardItem(this.mContext, false, "", i, list.get(i).getAnswer(), list.get(i).getAnswerFromTeacher(), 2, false);
                }
                this.answerMap.put(Integer.valueOf(objectiveBoardItem.getOrder()), objectiveBoardItem);
            } else if (list.get(i).getType() == 1) {
                SubjectiveBoardItem subjectiveBoardItem = new SubjectiveBoardItem(true, "", i, "", list.get(i).getScore(), false, false, false, list.get(i).getAnswer());
                this.answerMap.put(Integer.valueOf(subjectiveBoardItem.getOrder()), subjectiveBoardItem);
            }
        }
        refreshAnswerMap();
        notifyDataSetChanged();
    }

    public void loadCacheAnswer(String str, boolean z) {
        this.answerMap.clear();
        String strDecodeFile = new RichFile().DecodeFile(str, Configure.PRACTICE_METE);
        Log.d("johnson", "cfg is " + strDecodeFile);
        try {
            JSONArray jSONArray = new JSONArray(strDecodeFile);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                int i2 = jSONObject.getInt("type");
                if (i2 == 0) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.getString("cfg"));
                    ObjectiveBoardItem objectiveBoardItem = new ObjectiveBoardItem(this.mContext, false, "", jSONObject2.getInt("id"), jSONObject2.getString("answer"), "", 0, !z);
                    this.answerMap.put(Integer.valueOf(objectiveBoardItem.getOrder()), objectiveBoardItem);
                } else if (i2 == 1) {
                    SubjectiveBoardItem subjectiveBoardItem = new SubjectiveBoardItem(false, "", new JSONObject(jSONObject.getString("cfg")).getInt("id"), "", 0, !z, false, false, "");
                    this.answerMap.put(Integer.valueOf(subjectiveBoardItem.getOrder()), subjectiveBoardItem);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        refreshAnswerMap();
        notifyDataSetChanged();
    }

    public void loadScoreIDoInfo() {
        this.answerMap.clear();
        try {
            JSONArray jSONArray = new JSONArray(new JSONArray(new JSONObject(this.content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("checkedlist")).getJSONObject(0).getString("ans"));
            for (int i = 0; i < jSONArray.length(); i++) {
                this.answerMap.put(Integer.valueOf(i), new StarBoardItem(jSONArray.getJSONObject(i).getInt("id"), jSONArray.getJSONObject(i).getInt("score"), false));
            }
            notifyDataSetChanged();
        } catch (JSONException e) {
            e.printStackTrace();
        }
        refreshAnswerMap();
    }

    public void loadScoreOtherDoInfo() {
        this.answerMap.clear();
        try {
            JSONArray jSONArray = new JSONArray(new JSONArray(new JSONObject(this.content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist")).getJSONObject(0).getString("ans"));
            for (int i = 0; i < jSONArray.length(); i++) {
                this.answerMap.put(Integer.valueOf(i), new StarBoardItem(jSONArray.getJSONObject(i).getInt("id"), jSONArray.getJSONObject(i).getInt("score"), false));
            }
            notifyDataSetChanged();
        } catch (JSONException e) {
            e.printStackTrace();
        }
        refreshAnswerMap();
    }

    public void loadCacheScoreInfo(String str) {
        this.answerMap.clear();
        try {
            JSONArray jSONArray = new JSONArray(new RichFile().DecodeFile(str, Configure.PRACTICE_METE));
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getJSONObject(i).getInt("type") == 0) {
                    JSONArray jSONArray2 = new JSONArray(jSONArray.getJSONObject(i).getString("cfg"));
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        this.answerMap.put(Integer.valueOf(i2), new StarBoardItem(jSONArray2.getJSONObject(i2).getInt("id"), jSONArray2.getJSONObject(i2).getInt("score"), true));
                    }
                }
            }
            notifyDataSetChanged();
        } catch (JSONException e) {
            e.printStackTrace();
        }
        refreshAnswerMap();
    }

    public void loadCorrectResultFromTeacher() {
        ObjectiveBoardItem objectiveBoardItem;
        this.answerMap.clear();
        List<AnswerData> list = ContentParser.parserSubmitAnswer(this.content);
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getType() == 0) {
                if (isJudgeAnswer(list.get(i).getAnswerFromTeacher())) {
                    objectiveBoardItem = new ObjectiveBoardItem(this.mContext, false, "", i, list.get(i).getAnswer(), list.get(i).getAnswerFromTeacher(), 3, false);
                } else {
                    objectiveBoardItem = new ObjectiveBoardItem(this.mContext, false, "", i, list.get(i).getAnswer(), list.get(i).getAnswerFromTeacher(), 2, false);
                }
                this.answerMap.put(Integer.valueOf(i), objectiveBoardItem);
            } else if (list.get(i).getType() == 1) {
                this.answerMap.put(Integer.valueOf(i), new SubjectiveBoardItem(false, "", i, "", list.get(i).getScore(), false, false, false, list.get(i).getAnswerFromTeacher()));
            }
        }
        notifyDataSetChanged();
        refreshAnswerMap();
    }

    private boolean isJudgeAnswer(String str) {
        return str.contains(this.mContext.getString(R.string.judge_yes)) || str.contains(this.mContext.getString(R.string.judge_no));
    }

    public void setEidt(boolean z) {
        this.isSolid = !z;
        notifyDataSetChanged();
    }

    @Override // com.mohen.edu.main.board.AdaptiveScaleView.InputAnswerListener
    public void achieveInput(int i) {
        SubjectiveBoardItem subjectiveBoardItem = (SubjectiveBoardItem) this.answerMap.get(Integer.valueOf(i));
        subjectiveBoardItem.setThrumbPath(ContentParser.getAnswerCardItemThrumbName(i, this.practiceId));
        subjectiveBoardItem.setExpand(false);
        refreshAnswerMap();
        notifyDataSetChanged();
        closeSubjectiveAnswerInput();
    }

    @Override // com.mohen.edu.main.board.AdaptiveScaleView.InputAnswerListener
    public void notifyNewSize(int i, int i2, int i3) {
        ((SubjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).setSubjectiveSize(i2, i3);
        refreshAnswerMap();
        notifyDataSetChanged();
    }

    public void startCombineLocus(String str, int i) {
        new MyThread(this.practiceId, i).start();
    }

    class MyThread extends Thread {
        private String id;
        private int position;

        public MyThread(String str, int i) {
            this.id = str;
            this.position = i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
        }
    }

    class CropThread extends Thread {
        private File correctThrumb;
        private String id;
        private File locusThrumb;
        private int offsetX;
        private int offsetY;
        private int position;

        public CropThread(String str, int i, int i2, int i3) {
            this.id = str;
            this.position = i;
            this.offsetX = i2;
            this.offsetY = i3;
            this.locusThrumb = new File(ContentParser.getAnswerCardItemThrumbName(i, str));
            this.correctThrumb = new File(ContentParser.getAnswerItemCorrectThrumbName(i, str));
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z = true;
            while (z) {
                if (this.locusThrumb.exists() && this.correctThrumb.exists()) {
                    Log.d("johnson", "combine thrumb start time is " + DateUtil.getCurrentDetailTime());
                    FileUtil.saveByteToFile(BitmapUtil.mergeHomeworkBitmap(ContentParser.getAnswerCardItemThrumbName(this.position, this.id), ContentParser.getAnswerItemCorrectThrumbName(this.position, this.id), this.offsetX, this.offsetY), ContentParser.getAnswerItemCombineThrumbName(this.position, this.id));
                    Log.d("johnson", "combine thrumb end time is " + DateUtil.getCurrentDetailTime());
                    z = false;
                    BoardItemAdapter.this.mHandler.sendEmptyMessage(3);
                } else {
                    try {
                        sleep(100L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            super.run();
        }
    }

    public void initCheckCorrectLocusInfo() {
        this.cardItemCheckStatus = new boolean[this.count];
        for (int i = 0; i < this.count; i++) {
            if ((this.answerMap.get(Integer.valueOf(i)) instanceof SubjectiveBoardItem) && !((SubjectiveBoardItem) this.answerMap.get(Integer.valueOf(i))).isShowTeacherAnswer()) {
                this.cardItemCheckStatus[i] = true;
            }
        }
        startCheckCorrectLocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCheckCorrectLocus() {
        int iFindNextNeedCheckPosition = findNextNeedCheckPosition();
        this.data1 = null;
        this.data2 = null;
        if (iFindNextNeedCheckPosition == -1) {
            notifyDataSetChanged();
            return;
        }
        notifyDataSetChanged();
        this.cardItemCheckStatus[iFindNextNeedCheckPosition] = false;
        Log.d("johnson", "begin deal with " + iFindNextNeedCheckPosition + " locus, time is " + DateUtil.getCurrentDetailTime());
        startCombineLocus(this.practiceId, iFindNextNeedCheckPosition);
    }

    private int findNextNeedCheckPosition() {
        int i = 0;
        while (true) {
            boolean[] zArr = this.cardItemCheckStatus;
            if (i >= zArr.length) {
                return -1;
            }
            if (zArr[i]) {
                return i;
            }
            i++;
        }
    }
}
