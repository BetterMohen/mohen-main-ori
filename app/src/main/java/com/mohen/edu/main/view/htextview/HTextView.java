package com.mohen.edu.main.view.htextview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes2.dex */
public class HTextView extends TextView {
    private int animateType;
    private AttributeSet attrs;
    private int defStyle;
    private IHText mIHText;

    public HTextView(Context context) {
        super(context);
        this.mIHText = new ScaleText();
        init(null, 0);
    }

    public HTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIHText = new ScaleText();
        init(attributeSet, 0);
    }

    public HTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIHText = new ScaleText();
        init(attributeSet, i);
    }

    private void init(AttributeSet attributeSet, int i) {
        this.attrs = attributeSet;
        this.defStyle = i;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.HTextView);
        this.animateType = typedArrayObtainStyledAttributes.getInt(0, 0);
        String string = typedArrayObtainStyledAttributes.getString(1);
        if (!isInEditMode() && string != null && !string.trim().isEmpty()) {
            setTypeface(Typeface.createFromAsset(getContext().getAssets(), string));
        }
        switch (this.animateType) {
            case 0:
                this.mIHText = new ScaleText();
                break;
            case 1:
                this.mIHText = new EvaporateText();
                break;
            case 2:
                this.mIHText = new FallText();
                break;
            case 3:
                this.mIHText = new SparkleText();
                break;
            case 4:
                this.mIHText = new AnvilText();
                break;
            case 5:
                this.mIHText = new LineText();
                break;
            case 6:
                this.mIHText = new PixelateText();
                break;
            case 7:
                this.mIHText = new TyperText();
                break;
            case 8:
                this.mIHText = new RainBowText();
                break;
        }
        typedArrayObtainStyledAttributes.recycle();
        initHText(attributeSet, i);
    }

    private void initHText(AttributeSet attributeSet, int i) {
        this.mIHText.init(this, attributeSet, i);
    }

    public void animateText(CharSequence charSequence) {
        this.mIHText.animateText(charSequence);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        this.mIHText.onDraw(canvas);
    }

    public void reset(CharSequence charSequence) {
        this.mIHText.reset(charSequence);
    }

    /* JADX INFO: renamed from: com.mohen.edu.main.view.htextview.HTextView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mohen$edu$main$view$htextview$HTextViewType;

        static {
            int[] iArr = new int[HTextViewType.values().length];
            $SwitchMap$com$mohen$edu$main$view$htextview$HTextViewType = iArr;
            try {
                iArr[HTextViewType.SCALE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$view$htextview$HTextViewType[HTextViewType.EVAPORATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$view$htextview$HTextViewType[HTextViewType.FALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$view$htextview$HTextViewType[HTextViewType.PIXELATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$view$htextview$HTextViewType[HTextViewType.ANVIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$view$htextview$HTextViewType[HTextViewType.SPARKLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$view$htextview$HTextViewType[HTextViewType.LINE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$view$htextview$HTextViewType[HTextViewType.TYPER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$view$htextview$HTextViewType[HTextViewType.RAINBOW.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public void setAnimateType(HTextViewType hTextViewType) {
        switch (AnonymousClass1.$SwitchMap$com$mohen$edu$main$view$htextview$HTextViewType[hTextViewType.ordinal()]) {
            case 1:
                this.mIHText = new ScaleText();
                break;
            case 2:
                this.mIHText = new EvaporateText();
                break;
            case 3:
                this.mIHText = new FallText();
                break;
            case 4:
                this.mIHText = new PixelateText();
                break;
            case 5:
                this.mIHText = new AnvilText();
                break;
            case 6:
                this.mIHText = new SparkleText();
                break;
            case 7:
                this.mIHText = new LineText();
                break;
            case 8:
                this.mIHText = new TyperText();
                break;
            case 9:
                this.mIHText = new RainBowText();
                break;
        }
        initHText(this.attrs, this.defStyle);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.animateType = this.animateType;
        return savedState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
        } else {
            super.onRestoreInstanceState(parcelable);
            this.animateType = ((SavedState) parcelable).animateType;
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.mohen.edu.main.view.htextview.HTextView.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int animateType;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.animateType = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.animateType);
        }
    }
}
