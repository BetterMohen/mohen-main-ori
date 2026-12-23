package com.mohen.practice.utils;

import android.content.Context;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.text.Editable;
import android.widget.EditText;
import com.mohen.practice.R;

/* JADX INFO: loaded from: classes2.dex */
public class KeyBoardUtil {
    private EditText editText;
    private Keyboard keyboard;
    private KeyboardView keyboardView;
    private KeyboardView.OnKeyboardActionListener listener = new KeyboardView.OnKeyboardActionListener() { // from class: com.mohen.practice.utils.KeyBoardUtil.1
        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onPress(int primaryCode) {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onRelease(int primaryCode) {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onText(CharSequence text) {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeDown() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeLeft() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeRight() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeUp() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onKey(int primaryCode, int[] keyCodes) {
            Editable text = KeyBoardUtil.this.editText.getText();
            int selectionStart = KeyBoardUtil.this.editText.getSelectionStart();
            if (primaryCode == -200 || primaryCode == -100) {
                if (text == null || text.length() <= 0 || selectionStart <= 0) {
                    return;
                }
                text.delete(selectionStart - 1, selectionStart);
                return;
            }
            if (primaryCode == -20 || primaryCode == -10) {
                KeyBoardUtil.this.keyboardView.setVisibility(8);
                return;
            }
            if (primaryCode != -5) {
                if (primaryCode == -3) {
                    text.clear();
                    text.insert(KeyBoardUtil.this.editText.getSelectionStart(), KeyBoardUtil.this.mContext.getString(R.string.judge_no));
                    return;
                }
                if (primaryCode != -2) {
                    if (KeyBoardUtil.this.editText.getText().toString().equals(KeyBoardUtil.this.mContext.getString(R.string.judge_yes)) || KeyBoardUtil.this.editText.getText().toString().equals(KeyBoardUtil.this.mContext.getString(R.string.judge_no))) {
                        text.clear();
                        selectionStart = KeyBoardUtil.this.editText.getSelectionStart();
                    }
                    char[] charArray = KeyBoardUtil.this.editText.getText().toString().toCharArray();
                    if (KeyBoardUtil.this.isDuplicateChar(charArray, primaryCode)) {
                        return;
                    }
                    int i = 65;
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        if (primaryCode < charArray[i2] && charArray[i2] - primaryCode < i) {
                            i = charArray[i2] - primaryCode;
                            selectionStart = i2;
                        }
                    }
                    text.insert(selectionStart, Character.toString((char) primaryCode));
                    return;
                }
                text.clear();
                text.insert(KeyBoardUtil.this.editText.getSelectionStart(), KeyBoardUtil.this.mContext.getString(R.string.judge_yes));
            }
        }
    };
    private Context mContext;

    public KeyBoardUtil(KeyboardView keyboardView, EditText editText, Context mContext) {
        this.keyboardView = keyboardView;
        this.editText = editText;
        this.mContext = mContext;
        this.keyboard = new Keyboard(editText.getContext(), R.xml.key);
        this.keyboardView.setOnKeyboardActionListener(this.listener);
        this.keyboardView.setKeyboard(this.keyboard);
        this.keyboardView.setEnabled(true);
        this.keyboardView.setPreviewEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDuplicateChar(char[] array, int primaryCode) {
        for (char c : array) {
            if (primaryCode == c) {
                return true;
            }
        }
        return false;
    }

    public void showKeyboard() {
        int visibility = this.keyboardView.getVisibility();
        if (visibility == 8 || visibility == 4) {
            this.keyboardView.setVisibility(0);
        }
    }
}
