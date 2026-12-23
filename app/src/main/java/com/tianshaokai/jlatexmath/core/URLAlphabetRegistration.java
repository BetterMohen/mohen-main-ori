package com.tianshaokai.jlatexmath.core;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.net.URL;
import java.net.URLClassLoader;

/* JADX INFO: loaded from: classes2.dex */
public class URLAlphabetRegistration implements AlphabetRegistration {
    private Character.UnicodeBlock[] blocks;
    private String language;
    private AlphabetRegistration pack = null;
    private URL url;

    private URLAlphabetRegistration(URL url, String language, Character.UnicodeBlock[] blocks) {
        this.url = url;
        this.language = language;
        this.blocks = blocks;
    }

    public static void register(URL url, String language, Character.UnicodeBlock[] blocks) {
        DefaultTeXFont.registerAlphabet(new URLAlphabetRegistration(url, language, blocks));
    }

    @Override // com.tianshaokai.jlatexmath.core.AlphabetRegistration
    public Character.UnicodeBlock[] getUnicodeBlock() {
        return this.blocks;
    }

    @Override // com.tianshaokai.jlatexmath.core.AlphabetRegistration
    public Object getPackage() throws AlphabetRegistrationException {
        URL[] urlArr = {this.url};
        this.language = this.language.toLowerCase();
        StringBuilder sbAppend = new StringBuilder().append("cn.wdcloud.jlatexmath.core.").append(this.language).append(LatexConstant.DECIMAL_POINT).append(Character.toString(Character.toUpperCase(this.language.charAt(0))));
        String str = this.language;
        try {
            AlphabetRegistration alphabetRegistration = (AlphabetRegistration) Class.forName(sbAppend.append(str.substring(1, str.length())).append("Registration").toString(), true, new URLClassLoader(urlArr)).newInstance();
            this.pack = alphabetRegistration;
            return alphabetRegistration;
        } catch (ClassNotFoundException unused) {
            throw new AlphabetRegistrationException("Class at " + this.url + " cannot be got.");
        } catch (Exception e) {
            throw new AlphabetRegistrationException("Problem in loading the class at " + this.url + " :\n" + e.getMessage());
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.AlphabetRegistration
    public String getTeXFontFileName() {
        return this.pack.getTeXFontFileName();
    }
}
