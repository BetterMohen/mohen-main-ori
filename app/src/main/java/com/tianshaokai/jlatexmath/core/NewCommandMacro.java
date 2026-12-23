package com.tianshaokai.jlatexmath.core;

import java.util.HashMap;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes2.dex */
public class NewCommandMacro {
    protected static HashMap<String, String> macrocode = new HashMap<>();
    protected static HashMap<String, String> macroreplacement = new HashMap<>();

    public static void addNewCommand(String name, String code, int nbargs) throws ParseException {
        macrocode.put(name, code);
        MacroInfo.Commands.put(name, new MacroInfo("NewCommandMacro", "executeMacro", nbargs));
    }

    public static void addNewCommand(String name, String code, int nbargs, String def) throws ParseException {
        if (macrocode.get(name) != null) {
            throw new ParseException("Command " + name + " already exists ! Use renewcommand instead ...");
        }
        macrocode.put(name, code);
        macroreplacement.put(name, def);
        MacroInfo.Commands.put(name, new MacroInfo("NewCommandMacro", "executeMacro", nbargs, 1.0f));
    }

    public static boolean isMacro(String name) {
        return macrocode.containsKey(name);
    }

    public static void addReNewCommand(String name, String code, int nbargs) {
        if (macrocode.get(name) == null) {
            throw new ParseException("Command " + name + " is not defined ! Use newcommand instead ...");
        }
        macrocode.put(name, code);
        MacroInfo.Commands.put(name, new MacroInfo("NewCommandMacro", "executeMacro", nbargs));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0042 A[LOOP:0: B:9:0x0040->B:10:0x0042, LOOP_END] */
    public String executeMacro(TeXParser tp, String[] args) {
        int i = 0;
        String strReplaceAll = macrocode.get(args[0]);
        int length = args.length - 11;
        int i2 = length + 1;
        if (args[i2] != null) {
            strReplaceAll = strReplaceAll.replaceAll("#1", Matcher.quoteReplacement(args[i2]));
        } else {
            if (macroreplacement.get(args[0]) != null) {
                strReplaceAll = strReplaceAll.replaceAll("#1", Matcher.quoteReplacement(macroreplacement.get(args[0])));
            }
            for (int i3 = 1; i3 <= length; i3++) {
                strReplaceAll = strReplaceAll.replaceAll("#" + (i3 + i), Matcher.quoteReplacement(args[i3]));
            }
            return strReplaceAll;
        }
        i = 1;
        while (i3 <= length) {
            strReplaceAll = strReplaceAll.replaceAll("#" + (i3 + i), Matcher.quoteReplacement(args[i3]));
        }
        return strReplaceAll;
    }
}
