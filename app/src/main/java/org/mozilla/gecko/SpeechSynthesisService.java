package org.mozilla.gecko;

import android.os.Build;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.util.Log;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SpeechSynthesisService {
    private static final String LOGTAG = "GeckoSpeechSynthesis";
    private static Object sTTS;

    /* JADX INFO: Access modifiers changed from: private */
    @WrapForJNI(dispatchTo = "gecko")
    public static native void dispatchBoundary(String str, int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    @WrapForJNI(dispatchTo = "gecko")
    public static native void dispatchEnd(String str);

    /* JADX INFO: Access modifiers changed from: private */
    @WrapForJNI(dispatchTo = "gecko")
    public static native void dispatchError(String str);

    /* JADX INFO: Access modifiers changed from: private */
    @WrapForJNI(dispatchTo = "gecko")
    public static native void dispatchStart(String str);

    /* JADX INFO: Access modifiers changed from: private */
    @WrapForJNI(dispatchTo = "gecko")
    public static native void doneRegisteringVoices();

    /* JADX INFO: Access modifiers changed from: private */
    @WrapForJNI(dispatchTo = "gecko")
    public static native void registerVoice(String str, String str2, String str3, boolean z, boolean z2);

    @WrapForJNI(calledFrom = "gecko")
    public static void initSynth() {
        initSynthInternal();
    }

    private static void initSynthInternal() {
        if (sTTS != null) {
            return;
        }
        sTTS = new TextToSpeech(GeckoAppShell.getApplicationContext(), new TextToSpeech.OnInitListener() { // from class: org.mozilla.gecko.SpeechSynthesisService.1
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public void onInit(int i) {
                if (i == 0) {
                    SpeechSynthesisService.setUtteranceListener();
                    SpeechSynthesisService.registerVoicesByLocale();
                } else {
                    Log.w(SpeechSynthesisService.LOGTAG, "Failed to initialize TextToSpeech");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TextToSpeech getTTS() {
        return (TextToSpeech) sTTS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void registerVoicesByLocale() {
        ThreadUtils.postToBackgroundThread(new Runnable() { // from class: org.mozilla.gecko.SpeechSynthesisService.2
            @Override // java.lang.Runnable
            public void run() {
                Locale language;
                TextToSpeech tts = SpeechSynthesisService.getTTS();
                if (Build.VERSION.SDK_INT >= 18) {
                    language = tts.getDefaultLanguage();
                } else {
                    language = tts.getLanguage();
                }
                for (Locale locale : SpeechSynthesisService.getAvailableLanguages()) {
                    Set<String> features = tts.getFeatures(locale);
                    boolean z = false;
                    boolean z2 = features != null && features.contains("embeddedTts");
                    String string = locale.toString();
                    String str = "moz-tts:android:" + string;
                    String displayName = locale.getDisplayName();
                    String strReplace = string.replace("_", LatexConstant.MINUS);
                    boolean z3 = !z2;
                    if (language == locale) {
                        z = true;
                    }
                    SpeechSynthesisService.registerVoice(str, displayName, strReplace, z3, z);
                }
                SpeechSynthesisService.doneRegisteringVoices();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<Locale> getAvailableLanguages() {
        Set<Locale> availableLanguages;
        if (Build.VERSION.SDK_INT >= 23 && (availableLanguages = getTTS().getAvailableLanguages()) != null) {
            return availableLanguages;
        }
        HashSet hashSet = new HashSet();
        for (Locale locale : Locale.getAvailableLocales()) {
            if (locale.getVariant().isEmpty() && getTTS().isLanguageAvailable(locale) > 0) {
                hashSet.add(locale);
            }
        }
        return hashSet;
    }

    @WrapForJNI(calledFrom = "gecko")
    public static String speak(String str, String str2, float f, float f2, float f3) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        String string = UUID.randomUUID().toString();
        speakInternal(str, str2, f, f2, f3, string, atomicBoolean);
        if (atomicBoolean.get()) {
            return string;
        }
        return null;
    }

    private static void speakInternal(String str, String str2, float f, float f2, float f3, String str3, AtomicBoolean atomicBoolean) {
        if (sTTS == null) {
            Log.w(LOGTAG, "TextToSpeech is not initialized");
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("volume", Float.toString(f3));
        map.put("utteranceId", str3);
        TextToSpeech textToSpeech = (TextToSpeech) sTTS;
        textToSpeech.setLanguage(new Locale(str.substring(16)));
        textToSpeech.setSpeechRate(f);
        textToSpeech.setPitch(f2);
        atomicBoolean.set(textToSpeech.speak(str2, 0, map) == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setUtteranceListener() {
        if (sTTS == null) {
            Log.w(LOGTAG, "TextToSpeech is not initialized");
        } else {
            getTTS().setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: org.mozilla.gecko.SpeechSynthesisService.3
                @Override // android.speech.tts.UtteranceProgressListener
                public void onDone(String str) {
                    SpeechSynthesisService.dispatchEnd(str);
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onError(String str) {
                    SpeechSynthesisService.dispatchError(str);
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onStart(String str) {
                    SpeechSynthesisService.dispatchStart(str);
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onStop(String str, boolean z) {
                    if (z) {
                        SpeechSynthesisService.dispatchEnd(str);
                    } else {
                        SpeechSynthesisService.dispatchError(str);
                    }
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onRangeStart(String str, int i, int i2, int i3) {
                    SpeechSynthesisService.dispatchBoundary(str, i, i2);
                }
            });
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    public static void stop() {
        stopInternal();
    }

    private static void stopInternal() {
        if (sTTS == null) {
            Log.w(LOGTAG, "TextToSpeech is not initialized");
            return;
        }
        getTTS().stop();
        if (Build.VERSION.SDK_INT < 23) {
            dispatchEnd(null);
        }
    }
}
