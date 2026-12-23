package org.mozilla.gecko.process;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;

/* JADX INFO: loaded from: classes3.dex */
final class ServiceUtils {
    private static final String DEFAULT_ISOLATED_CONTENT_SERVICE_NAME_SUFFIX = "0";

    private ServiceUtils() {
    }

    private static StringBuilder startSvcName(GeckoProcessType geckoProcessType) {
        StringBuilder sb = new StringBuilder(GeckoChildProcessServices.class.getName());
        sb.append("$").append(geckoProcessType);
        return sb;
    }

    public static String buildSvcName(GeckoProcessType geckoProcessType, String... strArr) {
        StringBuilder sbStartSvcName = startSvcName(geckoProcessType);
        for (String str : strArr) {
            sbStartSvcName.append(str);
        }
        return sbStartSvcName.toString();
    }

    public static String buildIsolatedSvcName(GeckoProcessType geckoProcessType) {
        if (geckoProcessType == GeckoProcessType.CONTENT) {
            return buildSvcName(geckoProcessType, "0");
        }
        return buildSvcName(geckoProcessType, new String[0]);
    }

    private static String buildSvcNamePrefix(GeckoProcessType geckoProcessType) {
        return startSvcName(geckoProcessType).toString();
    }

    public static int getServiceFlags(Context context, GeckoProcessType geckoProcessType) {
        try {
            return context.getPackageManager().getServiceInfo(new ComponentName(context, buildIsolatedSvcName(geckoProcessType)), 0).flags;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private static ServiceInfo[] getServiceList(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 4).services;
        } catch (PackageManager.NameNotFoundException unused) {
            throw new AssertionError("Should not happen: Can't get package info of own package");
        }
    }

    public static int getServiceCount(Context context, GeckoProcessType geckoProcessType) {
        ServiceInfo[] serviceList = getServiceList(context);
        String strBuildSvcNamePrefix = buildSvcNamePrefix(geckoProcessType);
        int i = 0;
        for (ServiceInfo serviceInfo : serviceList) {
            String str = serviceInfo.name;
            if (str.startsWith(strBuildSvcNamePrefix) && (str.length() == strBuildSvcNamePrefix.length() || Character.isDigit(str.codePointAt(strBuildSvcNamePrefix.length())))) {
                i++;
            }
        }
        if (i > 0) {
            return i;
        }
        throw new RuntimeException("Could not count " + strBuildSvcNamePrefix + " services in manifest");
    }
}
