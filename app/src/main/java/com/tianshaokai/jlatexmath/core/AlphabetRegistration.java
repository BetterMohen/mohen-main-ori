package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public interface AlphabetRegistration {
    public static final Character.UnicodeBlock[] JLM_GREEK = {Character.UnicodeBlock.GREEK, Character.UnicodeBlock.GREEK_EXTENDED};
    public static final Character.UnicodeBlock[] JLM_CYRILLIC = {Character.UnicodeBlock.CYRILLIC};

    Object getPackage() throws AlphabetRegistrationException;

    String getTeXFontFileName();

    Character.UnicodeBlock[] getUnicodeBlock();
}
