package com.mohen.edu.main.video.tan;

/* JADX INFO: loaded from: classes2.dex */
public class Danmaku {
    public static final String COLOR_BLUE = "#ff0000ff";
    public static final String COLOR_GREEN = "#ff00ff00";
    public static final String COLOR_PURPLE = "#ffff00ff";
    public static final String COLOR_RED = "#ffff0000";
    public static final String COLOR_WHITE = "#ffffffff";
    public static final String COLOR_YELLOW = "#ffffff00";
    public static final int DEFAULT_TEXT_SIZE = 24;
    public String color;
    public Mode mode;
    public int size;
    public String text;

    @Deprecated
    public TextSize textSize;

    public enum Mode {
        scroll,
        top,
        bottom
    }

    @Deprecated
    public enum TextSize {
        normal,
        small,
        large
    }

    public Danmaku() {
        this.textSize = null;
        this.size = 24;
        this.mode = Mode.scroll;
        this.color = COLOR_WHITE;
    }

    @Deprecated
    public Danmaku(String str, TextSize textSize, Mode mode, String str2) {
        this.textSize = null;
        this.size = 24;
        Mode mode2 = Mode.scroll;
        this.text = str;
        this.textSize = textSize;
        this.mode = mode;
        this.color = str2;
    }

    public Danmaku(String str, int i, Mode mode, String str2) {
        this.textSize = null;
        this.size = 24;
        Mode mode2 = Mode.scroll;
        this.text = str;
        this.size = i;
        this.mode = mode;
        this.color = str2;
    }

    public String toString() {
        return "Danmaku{text='" + this.text + "', textSize=" + this.size + ", mode=" + this.mode + ", color='" + this.color + "'}";
    }
}
