package org.mozilla.gecko.util;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.text.lookup.StringLookupFactory;
import org.mozilla.gecko.GeckoThread;
import org.yaml.snakeyaml.TypeDescription;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.error.YAMLException;

/* JADX INFO: loaded from: classes3.dex */
public class DebugConfig {
    private static final String LOGTAG = "GeckoDebugConfig";
    protected List<String> args;
    protected Map<String, String> env;
    protected Map<String, Object> prefs;

    public static class ConfigException extends RuntimeException {
        public ConfigException(String str) {
            super(str);
        }
    }

    public static DebugConfig fromFile(File file) throws FileNotFoundException {
        if (Build.VERSION.SDK_INT < 21) {
            throw new ConfigException("Config version is only supported for SDK_INT >= 21.");
        }
        Constructor constructor = new Constructor((Class<? extends Object>) DebugConfig.class);
        TypeDescription typeDescription = new TypeDescription(DebugConfig.class);
        typeDescription.putMapPropertyType("prefs", String.class, Object.class);
        typeDescription.putMapPropertyType(StringLookupFactory.KEY_ENV, String.class, String.class);
        typeDescription.putListPropertyType("args", String.class);
        Yaml yaml = new Yaml(constructor);
        yaml.addTypeDescription(typeDescription);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                DebugConfig debugConfig = (DebugConfig) yaml.load(fileInputStream);
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
                return debugConfig;
            } catch (YAMLException e) {
                throw new ConfigException(e.getMessage());
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    public void mergeIntoInitInfo(GeckoThread.InitInfo initInfo) {
        if (this.env != null) {
            Log.d(LOGTAG, "Adding environment variables from debug config: " + this.env);
            if (initInfo.extras == null) {
                initInfo.extras = new Bundle();
            }
            int i = 0;
            while (initInfo.extras.getString(StringLookupFactory.KEY_ENV + i) != null) {
                i++;
            }
            for (Map.Entry<String, String> entry : this.env.entrySet()) {
                initInfo.extras.putString(StringLookupFactory.KEY_ENV + i, entry.getKey() + LatexConstant.EQUAL + entry.getValue());
                i++;
            }
        }
        if (this.args != null) {
            Log.d(LOGTAG, "Adding arguments from debug config: " + this.args);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(Arrays.asList(initInfo.args));
            arrayList.addAll(this.args);
            initInfo.args = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        if (this.prefs != null) {
            Log.d(LOGTAG, "Adding prefs from debug config: " + this.prefs);
            HashMap map = new HashMap();
            map.putAll(initInfo.prefs);
            map.putAll(this.prefs);
            initInfo.prefs = Collections.unmodifiableMap(this.prefs);
        }
    }
}
