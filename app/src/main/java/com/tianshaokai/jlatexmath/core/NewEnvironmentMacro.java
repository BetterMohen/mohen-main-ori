package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class NewEnvironmentMacro extends NewCommandMacro {
    public static void addNewEnvironment(String name, String begdef, String enddef, int nbArgs) throws ParseException {
        int i = nbArgs + 1;
        addNewCommand(name + "@env", begdef + " #" + i + " " + enddef, i);
    }

    public static void addReNewEnvironment(String name, String begdef, String enddef, int nbArgs) throws ParseException {
        if (macrocode.get(name + "@env") == null) {
            throw new ParseException("Environment " + name + "is not defined ! Use newenvironment instead ...");
        }
        int i = nbArgs + 1;
        addReNewCommand(name + "@env", begdef + " #" + i + " " + enddef, i);
    }
}
