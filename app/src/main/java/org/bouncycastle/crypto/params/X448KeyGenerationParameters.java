package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes2.dex */
public class X448KeyGenerationParameters extends KeyGenerationParameters {
    public X448KeyGenerationParameters(SecureRandom secureRandom) {
        super(secureRandom, Videoio.CV_CAP_PROP_XI_WB_KR);
    }
}
