package com.itextpdf.text;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes.dex */
public final class Version {
    public static String AGPL = " (AGPL-version)";
    private static Version version;
    private String iText = "iText®";
    private String release = "5.5.8";
    private String iTextVersion = this.iText + " " + this.release + " ©2000-2015 iText Group NV";
    private String key = null;

    public static Version getInstance() {
        if (version == null) {
            Version version2 = new Version();
            version = version2;
            synchronized (version2) {
                try {
                    Class<?> cls = Class.forName("com.itextpdf.license.LicenseKey");
                    String[] strArr = (String[]) cls.getMethod("getLicenseeInfo", new Class[0]).invoke(cls.newInstance(), new Object[0]);
                    if (strArr[3] != null && strArr[3].trim().length() > 0) {
                        version.key = strArr[3];
                    } else {
                        version.key = "Trial version ";
                        if (strArr[5] == null) {
                            StringBuilder sb = new StringBuilder();
                            Version version3 = version;
                            version3.key = sb.append(version3.key).append("unauthorised").toString();
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            Version version4 = version;
                            version4.key = sb2.append(version4.key).append(strArr[5]).toString();
                        }
                    }
                    if (strArr[4] != null && strArr[4].trim().length() > 0) {
                        version.iTextVersion = strArr[4];
                    } else if (strArr[2] != null && strArr[2].trim().length() > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        Version version5 = version;
                        version5.iTextVersion = sb3.append(version5.iTextVersion).append(" (").append(strArr[2]).toString();
                        if (!version.key.toLowerCase().startsWith("trial")) {
                            StringBuilder sb4 = new StringBuilder();
                            Version version6 = version;
                            version6.iTextVersion = sb4.append(version6.iTextVersion).append("; licensed version)").toString();
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            Version version7 = version;
                            version7.iTextVersion = sb5.append(version7.iTextVersion).append("; ").append(version.key).append(LatexConstant.Parenthesis_Right).toString();
                        }
                    } else if (strArr[0] != null && strArr[0].trim().length() > 0) {
                        StringBuilder sb6 = new StringBuilder();
                        Version version8 = version;
                        version8.iTextVersion = sb6.append(version8.iTextVersion).append(" (").append(strArr[0]).toString();
                        if (!version.key.toLowerCase().startsWith("trial")) {
                            StringBuilder sb7 = new StringBuilder();
                            Version version9 = version;
                            version9.iTextVersion = sb7.append(version9.iTextVersion).append("; licensed version)").toString();
                        } else {
                            StringBuilder sb8 = new StringBuilder();
                            Version version10 = version;
                            version10.iTextVersion = sb8.append(version10.iTextVersion).append("; ").append(version.key).append(LatexConstant.Parenthesis_Right).toString();
                        }
                    } else {
                        throw new Exception();
                    }
                } catch (Exception unused) {
                    StringBuilder sb9 = new StringBuilder();
                    Version version11 = version;
                    version11.iTextVersion = sb9.append(version11.iTextVersion).append(AGPL).toString();
                }
            }
        }
        return version;
    }

    public String getProduct() {
        return this.iText;
    }

    public String getRelease() {
        return this.release;
    }

    public String getVersion() {
        return this.iTextVersion;
    }

    public String getKey() {
        return this.key;
    }

    public static boolean isAGPLVersion() {
        return getInstance().getVersion().indexOf(AGPL) > 0;
    }
}
