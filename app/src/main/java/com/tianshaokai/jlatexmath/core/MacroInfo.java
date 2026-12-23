package com.tianshaokai.jlatexmath.core;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class MacroInfo {
    public static HashMap<String, MacroInfo> Commands = new HashMap<>(300);
    public static HashMap<String, Object> Packages = new HashMap<>();
    public boolean hasOptions;
    public Method macro;
    public int nbArgs;
    public Object pack;
    public int posOpts;

    public MacroInfo(Object pack, Method macro, int nbArgs) {
        this.hasOptions = false;
        this.pack = pack;
        this.macro = macro;
        this.nbArgs = nbArgs;
    }

    public MacroInfo(Object pack, Method macro, int nbArgs, int posOpts) {
        this(pack, macro, nbArgs);
        this.hasOptions = true;
        this.posOpts = posOpts;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MacroInfo(int nbArgs, int posOpts) {
        this((Object) null, (Method) null, nbArgs);
        this.hasOptions = true;
        this.posOpts = posOpts;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MacroInfo(int nbArgs) {
        this((Object) null, (Method) null, nbArgs);
    }

    public MacroInfo(String className, String methodName, float nbArgs) {
        this.hasOptions = false;
        int i = (int) nbArgs;
        Class<?>[] clsArr = {TeXParser.class, String[].class};
        try {
            Object objNewInstance = Packages.get(className);
            if (objNewInstance == null) {
                objNewInstance = Class.forName(className).getConstructor(new Class[0]).newInstance(new Object[0]);
                Packages.put(className, objNewInstance);
            }
            this.pack = objNewInstance;
            this.macro = objNewInstance.getClass().getDeclaredMethod(methodName, clsArr);
            this.nbArgs = i;
        } catch (Exception e) {
            System.err.println("Cannot load package " + className + LatexConstant.Colon);
            System.err.println(e.toString());
        }
    }

    public MacroInfo(String className, String methodName, float nbArgs, float posOpts) {
        this.hasOptions = false;
        int i = (int) nbArgs;
        Class<?>[] clsArr = {TeXParser.class, String[].class};
        try {
            Object objNewInstance = Packages.get(className);
            if (objNewInstance == null) {
                objNewInstance = Class.forName(className).getConstructor(new Class[0]).newInstance(new Object[0]);
                Packages.put(className, objNewInstance);
            }
            this.pack = objNewInstance;
            this.macro = objNewInstance.getClass().getDeclaredMethod(methodName, clsArr);
            this.nbArgs = i;
            this.hasOptions = true;
            this.posOpts = (int) posOpts;
        } catch (Exception e) {
            System.err.println("Cannot load package " + className + LatexConstant.Colon);
            System.err.println(e.toString());
        }
    }

    public Object invoke(final TeXParser tp, final String[] args) throws ParseException {
        try {
            return this.macro.invoke(this.pack, tp, args);
        } catch (IllegalAccessException e) {
            throw new ParseException("Problem with command " + args[0] + " at position " + tp.getLine() + LatexConstant.Colon + tp.getCol() + StringUtils.f779LF, e);
        } catch (IllegalArgumentException e2) {
            throw new ParseException("Problem with command " + args[0] + " at position " + tp.getLine() + LatexConstant.Colon + tp.getCol() + StringUtils.f779LF, e2);
        } catch (InvocationTargetException e3) {
            throw new ParseException("Problem with command " + args[0] + " at position " + tp.getLine() + LatexConstant.Colon + tp.getCol() + StringUtils.f779LF + e3.getCause().getMessage());
        }
    }
}
