package com.tianshaokai.jlatexmath.core;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.TypedValue;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TeXFormula {
    public static final int BOLD = 2;
    public static final int ITALIC = 4;
    private static final int OVER_DEL = 0;
    protected static final float PREC = 1.0E-7f;
    public static final int ROMAN = 8;
    public static final int SANSSERIF = 1;
    public static final int SERIF = 0;
    public static final int TYPEWRITER = 16;
    private static final int UNDER_DEL = 1;
    public static final String VERSION = "1.0.3";
    public boolean isColored;
    protected Map<String, String> jlmXMLMap;
    public List<MiddleAtom> middle;
    private TeXParser parser;
    public Atom root;
    public String textStyle;
    private static final String[][] delimiterNames = {new String[]{"lbrace", "rbrace"}, new String[]{"lsqbrack", "rsqbrack"}, new String[]{"lbrack", "rbrack"}, new String[]{"downarrow", "downarrow"}, new String[]{"uparrow", "uparrow"}, new String[]{"updownarrow", "updownarrow"}, new String[]{"Downarrow", "Downarrow"}, new String[]{"Uparrow", "Uparrow"}, new String[]{"Updownarrow", "Updownarrow"}, new String[]{"vert", "vert"}, new String[]{"Vert", "Vert"}};
    public static float PIXELS_PER_POINT = 1.0f;
    public static Map<String, TeXFormula> predefinedTeXFormulas = new HashMap(150);
    public static Map<String, String> predefinedTeXFormulasAsString = new HashMap(150);
    public static String[] symbolMappings = new String[65536];
    public static String[] symbolTextMappings = new String[65536];
    public static String[] symbolFormulaMappings = new String[65536];
    public static Map<Character.UnicodeBlock, FontInfos> externalFontMap = new HashMap();

    static {
        TeXFormulaSettingsParser teXFormulaSettingsParser;
        try {
            teXFormulaSettingsParser = new TeXFormulaSettingsParser();
        } catch (ResourceParseException e) {
            e.printStackTrace();
            teXFormulaSettingsParser = null;
        } catch (IOException e2) {
            e2.printStackTrace();
            teXFormulaSettingsParser = null;
        }
        teXFormulaSettingsParser.parseSymbolMappings(symbolMappings, symbolTextMappings);
        new PredefinedCommands();
        new PredefinedTeXFormulas();
        new PredefMacros();
        teXFormulaSettingsParser.parseSymbolToFormulaMappings(symbolFormulaMappings, symbolTextMappings);
        try {
            DefaultTeXFont.registerAlphabet((AlphabetRegistration) Class.forName("com.tianshaokai.jlatexmath.cyrillic.CyrillicRegistration").newInstance());
            DefaultTeXFont.registerAlphabet((AlphabetRegistration) Class.forName("com.tianshaokai.jlatexmath.greek.GreekRegistration").newInstance());
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        setDefaultDPI();
    }

    public static void addSymbolMappings(String file) throws IOException, ResourceParseException {
        try {
            addSymbolMappings(new FileInputStream(file), file);
        } catch (FileNotFoundException e) {
            throw new ResourceParseException(file, e);
        }
    }

    public static void addSymbolMappings(InputStream in, String name) throws IOException, ResourceParseException {
        TeXFormulaSettingsParser teXFormulaSettingsParser = new TeXFormulaSettingsParser(in, name);
        teXFormulaSettingsParser.parseSymbolMappings(symbolMappings, symbolTextMappings);
        teXFormulaSettingsParser.parseSymbolToFormulaMappings(symbolFormulaMappings, symbolTextMappings);
    }

    public static boolean isRegisteredBlock(Character.UnicodeBlock block) {
        return externalFontMap.get(block) != null;
    }

    public static FontInfos getExternalFont(Character.UnicodeBlock block) {
        FontInfos fontInfos = externalFontMap.get(block);
        if (fontInfos != null) {
            return fontInfos;
        }
        FontInfos fontInfos2 = new FontInfos("SansSerif", "Serif");
        externalFontMap.put(block, fontInfos2);
        return fontInfos2;
    }

    public static void registerExternalFont(Character.UnicodeBlock block, String sansserif, String serif) {
        if (sansserif == null && serif == null) {
            externalFontMap.remove(block);
            return;
        }
        externalFontMap.put(block, new FontInfos(sansserif, serif));
        if (block.equals(Character.UnicodeBlock.BASIC_LATIN)) {
            predefinedTeXFormulas.clear();
        }
    }

    public static void registerExternalFont(Character.UnicodeBlock block, String fontName) {
        registerExternalFont(block, fontName, fontName);
    }

    public static void setDPITarget(float dpi) {
        PIXELS_PER_POINT = dpi / 72.0f;
    }

    public static void setDefaultDPI() {
        setDPITarget(AjLatexMath.getContext().getResources().getDisplayMetrics().xdpi);
    }

    public TeXFormula() {
        this.middle = new LinkedList();
        this.root = null;
        this.textStyle = null;
        this.isColored = false;
        this.parser = new TeXParser("", this, false);
    }

    public TeXFormula(String s, Map<String, String> map) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.jlmXMLMap = map;
        this.textStyle = null;
        TeXParser teXParser = new TeXParser(s, this);
        this.parser = teXParser;
        teXParser.parse();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeXFormula(String s) throws ParseException {
        this(s, (String) null);
    }

    public TeXFormula(String s, boolean firstpass) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = null;
        TeXParser teXParser = new TeXParser(s, this, firstpass);
        this.parser = teXParser;
        teXParser.parse();
    }

    public TeXFormula(String s, String textStyle) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = textStyle;
        TeXParser teXParser = new TeXParser(s, this);
        this.parser = teXParser;
        teXParser.parse();
    }

    public TeXFormula(String s, String textStyle, boolean firstpass, boolean space) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = textStyle;
        TeXParser teXParser = new TeXParser(s, this, firstpass, space);
        this.parser = teXParser;
        teXParser.parse();
    }

    public TeXFormula(TeXFormula f) {
        this.middle = new LinkedList();
        this.root = null;
        this.textStyle = null;
        this.isColored = false;
        if (f != null) {
            addImpl(f);
        }
    }

    protected TeXFormula(TeXParser tp) {
        this.middle = new LinkedList();
        this.root = null;
        this.textStyle = null;
        this.isColored = false;
        this.jlmXMLMap = tp.formula.jlmXMLMap;
        this.parser = new TeXParser(tp.getIsPartial(), "", this, false);
    }

    protected TeXFormula(TeXParser tp, String s) throws ParseException {
        this(tp, s, (String) null);
    }

    protected TeXFormula(TeXParser tp, String s, boolean firstpass) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = null;
        this.jlmXMLMap = tp.formula.jlmXMLMap;
        boolean isPartial = tp.getIsPartial();
        TeXParser teXParser = new TeXParser(isPartial, s, this, firstpass);
        this.parser = teXParser;
        if (isPartial) {
            try {
                teXParser.parse();
            } catch (Exception unused) {
            }
        } else {
            teXParser.parse();
        }
    }

    protected TeXFormula(TeXParser tp, String s, String textStyle) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = textStyle;
        this.jlmXMLMap = tp.formula.jlmXMLMap;
        boolean isPartial = tp.getIsPartial();
        TeXParser teXParser = new TeXParser(isPartial, s, this);
        this.parser = teXParser;
        if (isPartial) {
            try {
                teXParser.parse();
                return;
            } catch (Exception unused) {
                if (this.root == null) {
                    this.root = new EmptyAtom();
                    return;
                }
                return;
            }
        }
        teXParser.parse();
    }

    protected TeXFormula(TeXParser tp, String s, String textStyle, boolean firstpass, boolean space) throws ParseException {
        this.middle = new LinkedList();
        this.root = null;
        this.isColored = false;
        this.textStyle = textStyle;
        this.jlmXMLMap = tp.formula.jlmXMLMap;
        boolean isPartial = tp.getIsPartial();
        TeXParser teXParser = new TeXParser(isPartial, s, this, firstpass, space);
        this.parser = teXParser;
        if (isPartial) {
            try {
                teXParser.parse();
                return;
            } catch (Exception unused) {
                if (this.root == null) {
                    this.root = new EmptyAtom();
                    return;
                }
                return;
            }
        }
        teXParser.parse();
    }

    public static TeXFormula getAsText(String text, int alignment) throws ParseException {
        TeXFormula teXFormula = new TeXFormula();
        if (text == null || "".equals(text)) {
            teXFormula.add(new EmptyAtom());
            return teXFormula;
        }
        String[] strArrSplit = text.split("\n|\\\\\\\\|\\\\cr");
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        for (String str : strArrSplit) {
            arrayOfAtoms.add(new RomanAtom(new TeXFormula(str, "mathnormal", true, false).root));
            arrayOfAtoms.addRow();
        }
        arrayOfAtoms.checkDimensions();
        teXFormula.add(new MatrixAtom(false, arrayOfAtoms, 0, alignment));
        return teXFormula;
    }

    public static TeXFormula getPartialTeXFormula(String formula) {
        TeXFormula teXFormula = new TeXFormula();
        if (formula == null) {
            teXFormula.add(new EmptyAtom());
            return teXFormula;
        }
        try {
            new TeXParser(true, formula, teXFormula).parse();
        } catch (Exception unused) {
            if (teXFormula.root == null) {
                teXFormula.root = new EmptyAtom();
            }
        }
        return teXFormula;
    }

    public static void registerFonts(boolean b) {
        DefaultTeXFontParser.registerFonts(b);
    }

    public void setLaTeX(String ltx) throws ParseException {
        this.parser.reset(ltx);
        if (ltx == null || ltx.length() == 0) {
            return;
        }
        this.parser.parse();
    }

    public TeXFormula add(Atom el) {
        int rightType;
        if (el != null) {
            if (el instanceof MiddleAtom) {
                this.middle.add((MiddleAtom) el);
            }
            Atom atom = this.root;
            if (atom == null) {
                this.root = el;
            } else {
                if (!(atom instanceof RowAtom)) {
                    this.root = new RowAtom(this.root);
                }
                ((RowAtom) this.root).add(el);
                if ((el instanceof TypedAtom) && ((rightType = ((TypedAtom) el).getRightType()) == 2 || rightType == 3)) {
                    ((RowAtom) this.root).add(new BreakMarkAtom());
                }
            }
        }
        return this;
    }

    public TeXFormula add(String s) throws ParseException {
        if (s != null && s.length() != 0) {
            this.textStyle = null;
            add(new TeXFormula(s));
        }
        return this;
    }

    public TeXFormula append(String s) throws ParseException {
        return append(false, s);
    }

    public TeXFormula append(boolean isPartial, String s) throws ParseException {
        if (s != null && s.length() != 0) {
            new TeXParser(isPartial, s, this).parse();
        }
        return this;
    }

    public TeXFormula add(TeXFormula f) {
        addImpl(f);
        return this;
    }

    private void addImpl(TeXFormula f) {
        Atom atom = f.root;
        if (atom != null) {
            if (atom instanceof RowAtom) {
                add(new RowAtom(f.root));
            } else {
                add(atom);
            }
        }
    }

    public void setLookAtLastAtom(boolean b) {
        Atom atom = this.root;
        if (atom instanceof RowAtom) {
            ((RowAtom) atom).lookAtLastAtom = b;
        }
    }

    public boolean getLookAtLastAtom() {
        Atom atom = this.root;
        if (atom instanceof RowAtom) {
            return ((RowAtom) atom).lookAtLastAtom;
        }
        return false;
    }

    public TeXFormula centerOnAxis() {
        this.root = new VCenteredAtom(this.root);
        return this;
    }

    public static void addPredefinedTeXFormula(InputStream xmlFile) throws IOException, ResourceParseException {
        new PredefinedTeXFormulaParser(xmlFile, "TeXFormula").parse(predefinedTeXFormulas);
    }

    public static void addPredefinedCommands(InputStream xmlFile) throws IOException, ResourceParseException {
        new PredefinedTeXFormulaParser(xmlFile, "Command").parse(MacroInfo.Commands);
    }

    public TeXFormula addStrut(int unit, float width, float height, float depth) throws InvalidUnitException {
        return add(new SpaceAtom(unit, width, height, depth));
    }

    public TeXFormula addStrut(int type) throws InvalidUnitException {
        return add(new SpaceAtom(type));
    }

    public TeXFormula addStrut(int widthUnit, float width, int heightUnit, float height, int depthUnit, float depth) throws InvalidUnitException {
        return add(new SpaceAtom(widthUnit, width, heightUnit, height, depthUnit, depth));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Box createBox(TeXEnvironment style) {
        Atom atom = this.root;
        if (atom == null) {
            return new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        }
        return atom.createBox(style);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DefaultTeXFont createFont(float size, int type) {
        DefaultTeXFont defaultTeXFont = new DefaultTeXFont(size);
        if (type == 0) {
            defaultTeXFont.setSs(false);
        }
        if ((type & 8) != 0) {
            defaultTeXFont.setRoman(true);
        }
        if ((type & 16) != 0) {
            defaultTeXFont.setTt(true);
        }
        if ((type & 1) != 0) {
            defaultTeXFont.setSs(true);
        }
        if ((type & 4) != 0) {
            defaultTeXFont.setIt(true);
        }
        if ((type & 2) != 0) {
            defaultTeXFont.setBold(true);
        }
        return defaultTeXFont;
    }

    public class TeXIconBuilder {
        private Integer align;
        private Integer fgcolor;
        private Float interLineSpacing;
        private Integer interLineUnit;
        private Float size;
        private Integer style;
        private Float textWidth;
        private Integer type;
        private Integer widthUnit;
        private boolean trueValues = false;
        private boolean isMaxWidth = false;

        public TeXIconBuilder() {
        }

        public TeXIconBuilder setStyle(final int style) {
            this.style = Integer.valueOf(style);
            return this;
        }

        public TeXIconBuilder setSize(final float size) {
            this.size = Float.valueOf(TypedValue.applyDimension(2, size / TeXFormula.PIXELS_PER_POINT, AjLatexMath.getContext().getResources().getDisplayMetrics()));
            return this;
        }

        public TeXIconBuilder setType(final int type) {
            this.type = Integer.valueOf(type);
            return this;
        }

        public TeXIconBuilder setFGColor(final Integer fgcolor) {
            this.fgcolor = fgcolor;
            return this;
        }

        public TeXIconBuilder setTrueValues(final boolean trueValues) {
            this.trueValues = trueValues;
            return this;
        }

        public TeXIconBuilder setWidth(final int widthUnit, final float textWidth, final int align) {
            this.widthUnit = Integer.valueOf(widthUnit);
            this.textWidth = Float.valueOf(textWidth);
            this.align = Integer.valueOf(align);
            this.trueValues = true;
            return this;
        }

        public TeXIconBuilder setIsMaxWidth(final boolean isMaxWidth) {
            if (this.widthUnit == null) {
                throw new IllegalStateException("Cannot set 'isMaxWidth' without having specified a width!");
            }
            if (isMaxWidth) {
                this.align = 0;
            }
            this.isMaxWidth = isMaxWidth;
            return this;
        }

        public TeXIconBuilder setInterLineSpacing(final int interLineUnit, final float interLineSpacing) {
            if (this.widthUnit == null) {
                throw new IllegalStateException("Cannot set inter line spacing without having specified a width!");
            }
            this.interLineUnit = Integer.valueOf(interLineUnit);
            this.interLineSpacing = Float.valueOf(interLineSpacing);
            return this;
        }

        public TeXIcon build() {
            TeXEnvironment teXEnvironment;
            TeXIcon teXIcon;
            HorizontalBox horizontalBox;
            if (this.style == null) {
                throw new IllegalStateException("A style is required. Use setStyle()");
            }
            Float f = this.size;
            if (f == null) {
                throw new IllegalStateException("A size is required. Use setStyle()");
            }
            DefaultTeXFont defaultTeXFont = this.type == null ? new DefaultTeXFont(this.size.floatValue()) : TeXFormula.this.createFont(f.floatValue(), this.type.intValue());
            if (this.widthUnit != null) {
                teXEnvironment = new TeXEnvironment(this.style.intValue(), defaultTeXFont, this.widthUnit.intValue(), this.textWidth.floatValue());
            } else {
                teXEnvironment = new TeXEnvironment(this.style.intValue(), defaultTeXFont);
            }
            Integer num = this.interLineUnit;
            if (num != null) {
                teXEnvironment.setInterline(num.intValue(), this.interLineSpacing.floatValue());
            }
            Box boxCreateBox = TeXFormula.this.createBox(teXEnvironment);
            if (this.widthUnit != null) {
                if (this.interLineUnit != null) {
                    Box boxSplit = BreakFormula.split(boxCreateBox, teXEnvironment.getTextwidth(), this.interLineSpacing.floatValue() * SpaceAtom.getFactor(this.interLineUnit.intValue(), teXEnvironment));
                    horizontalBox = new HorizontalBox(boxSplit, this.isMaxWidth ? boxSplit.getWidth() : teXEnvironment.getTextwidth(), this.align.intValue());
                } else {
                    horizontalBox = new HorizontalBox(boxCreateBox, this.isMaxWidth ? boxCreateBox.getWidth() : teXEnvironment.getTextwidth(), this.align.intValue());
                }
                teXIcon = new TeXIcon(horizontalBox, this.size.floatValue(), this.trueValues);
            } else {
                teXIcon = new TeXIcon(boxCreateBox, this.size.floatValue(), this.trueValues);
            }
            Integer num2 = this.fgcolor;
            if (num2 != null) {
                teXIcon.setForeground(num2);
            }
            teXIcon.isColored = teXEnvironment.isColored;
            return teXIcon;
        }
    }

    public TeXIcon createTeXIcon(int style, float size) {
        return new TeXIconBuilder().setStyle(style).setSize(size).build();
    }

    public TeXIcon createTeXIcon(int style, float size, int type) {
        return new TeXIconBuilder().setStyle(style).setSize(size).setType(type).build();
    }

    public TeXIcon createTeXIcon(int style, float size, int type, Integer fgcolor) {
        return new TeXIconBuilder().setStyle(style).setSize(size).setType(type).setFGColor(fgcolor).build();
    }

    public TeXIcon createTeXIcon(int style, float size, boolean trueValues) {
        return new TeXIconBuilder().setStyle(style).setSize(size).setTrueValues(trueValues).build();
    }

    public TeXIcon createTeXIcon(int style, float size, int widthUnit, float textwidth, int align) {
        return createTeXIcon(style, size, 0, widthUnit, textwidth, align);
    }

    public TeXIcon createTeXIcon(int style, float size, int type, int widthUnit, float textwidth, int align) {
        return new TeXIconBuilder().setStyle(style).setSize(size).setType(type).setWidth(widthUnit, textwidth, align).build();
    }

    public TeXIcon createTeXIcon(int style, float size, int widthUnit, float textwidth, int align, int interlineUnit, float interline) {
        return createTeXIcon(style, size, 0, widthUnit, textwidth, align, interlineUnit, interline);
    }

    public TeXIcon createTeXIcon(int style, float size, int type, int widthUnit, float textwidth, int align, int interlineUnit, float interline) {
        return new TeXIconBuilder().setStyle(style).setSize(size).setType(type).setWidth(widthUnit, textwidth, align).setInterLineSpacing(interlineUnit, interline).build();
    }

    public void createImage(Bitmap.CompressFormat format, int style, float size, String out, Integer bg, Integer fg, boolean transparency) throws IOException {
        TeXIcon teXIconCreateTeXIcon = createTeXIcon(style, size);
        teXIconCreateTeXIcon.setInsets(new Insets(1, 1, 1, 1));
        int iconWidth = teXIconCreateTeXIcon.getIconWidth();
        int iconHeight = teXIconCreateTeXIcon.getIconHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iconWidth, iconHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (bg != null) {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setColor(bg.intValue());
            canvas.drawRect(0.0f, 0.0f, iconWidth, iconHeight, paint);
        }
        teXIconCreateTeXIcon.setForeground(Integer.valueOf(fg == null ? -16777216 : fg.intValue()));
        teXIconCreateTeXIcon.paintIcon(canvas, 0, 0);
        FileOutputStream fileOutputStream = new FileOutputStream(new File(out));
        bitmapCreateBitmap.compress(format, 90, fileOutputStream);
        fileOutputStream.flush();
        fileOutputStream.close();
    }

    public void createPNG(int style, float size, String out, Integer bg, Integer fg) throws IOException {
        createImage(Bitmap.CompressFormat.PNG, style, size, out, bg, fg, bg == null);
    }

    public void createWEBP(int style, float size, String out, Integer bg, Integer fg) throws IOException {
        createImage(Bitmap.CompressFormat.WEBP, style, size, out, bg, fg, bg == null);
    }

    public void createJPEG(int style, float size, String out, Integer bg, Integer fg) throws IOException {
        createImage(Bitmap.CompressFormat.JPEG, style, size, out, bg, fg, false);
    }

    public static Bitmap createBufferedImage(String formula, int style, float size, Integer fg, Integer bg) throws ParseException {
        TeXIcon teXIconCreateTeXIcon = new TeXFormula(formula).createTeXIcon(style, size);
        teXIconCreateTeXIcon.setInsets(new Insets(2, 2, 2, 2));
        int iconWidth = teXIconCreateTeXIcon.getIconWidth();
        int iconHeight = teXIconCreateTeXIcon.getIconHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iconWidth, iconHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (bg != null) {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setColor(bg.intValue());
            canvas.drawRect(0.0f, 0.0f, iconWidth, iconHeight, paint);
        }
        teXIconCreateTeXIcon.setForeground(Integer.valueOf(fg == null ? -16777216 : fg.intValue()));
        teXIconCreateTeXIcon.paintIcon(canvas, 0, 0);
        return bitmapCreateBitmap;
    }

    public Bitmap createBufferedImage(int style, float size, Integer fg, Integer bg) throws ParseException {
        TeXIcon teXIconCreateTeXIcon = createTeXIcon(style, size);
        teXIconCreateTeXIcon.setInsets(new Insets(2, 2, 2, 2));
        int iconWidth = teXIconCreateTeXIcon.getIconWidth();
        int iconHeight = teXIconCreateTeXIcon.getIconHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iconWidth, iconHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (bg != null) {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setColor(bg.intValue());
            canvas.drawRect(0.0f, 0.0f, iconWidth, iconHeight, paint);
        }
        teXIconCreateTeXIcon.setForeground(Integer.valueOf(fg == null ? -16777216 : fg.intValue()));
        teXIconCreateTeXIcon.paintIcon(canvas, 0, 0);
        return bitmapCreateBitmap;
    }

    public void setDEBUG(boolean b) {
        Box.DEBUG = b;
    }

    public TeXFormula setBackground(Integer c) {
        if (c != null) {
            if (this.root instanceof ColorAtom) {
                this.root = new ColorAtom(c, (Integer) null, (ColorAtom) this.root);
            } else {
                this.root = new ColorAtom(this.root, c, (Integer) null);
            }
        }
        return this;
    }

    public TeXFormula setColor(Integer c) {
        if (c != null) {
            if (this.root instanceof ColorAtom) {
                this.root = new ColorAtom((Integer) null, c, (ColorAtom) this.root);
            } else {
                this.root = new ColorAtom(this.root, (Integer) null, c);
            }
        }
        return this;
    }

    public TeXFormula setFixedTypes(int leftType, int rightType) throws InvalidAtomTypeException {
        this.root = new TypedAtom(leftType, rightType, this.root);
        return this;
    }

    public static TeXFormula get(String name) throws FormulaNotFoundException {
        TeXFormula teXFormula = predefinedTeXFormulas.get(name);
        if (teXFormula == null) {
            String str = predefinedTeXFormulasAsString.get(name);
            if (str == null) {
                throw new FormulaNotFoundException(name);
            }
            TeXFormula teXFormula2 = new TeXFormula(str);
            predefinedTeXFormulas.put(name, teXFormula2);
            return teXFormula2;
        }
        return new TeXFormula(teXFormula);
    }

    static class FontInfos {
        String sansserif;
        String serif;

        FontInfos(String sansserif, String serif) {
            this.sansserif = sansserif;
            this.serif = serif;
        }
    }
}
