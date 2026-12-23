package com.tianshaokai.jlatexmath.core;

import android.graphics.Color;
import com.itextpdf.text.html.HtmlTags;
import com.itextpdf.text.pdf.Barcode128;
import com.tianshaokai.jlatexmath.dynamic.DynamicAtom;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public class PredefMacros {
    static {
        NewEnvironmentMacro.addNewEnvironment("array", "\\array@@env{#1}{", "}", 1);
        NewEnvironmentMacro.addNewEnvironment("tabular", "\\array@@env{#1}{", "}", 1);
        NewEnvironmentMacro.addNewEnvironment("matrix", "\\matrix@@env{", "}", 0);
        NewEnvironmentMacro.addNewEnvironment("smallmatrix", "\\smallmatrix@@env{", "}", 0);
        NewEnvironmentMacro.addNewEnvironment("pmatrix", "\\left(\\begin{matrix}", "\\end{matrix}\\right)", 0);
        NewEnvironmentMacro.addNewEnvironment("bmatrix", "\\left[\\begin{matrix}", "\\end{matrix}\\right]", 0);
        NewEnvironmentMacro.addNewEnvironment("Bmatrix", "\\left\\{\\begin{matrix}", "\\end{matrix}\\right\\}", 0);
        NewEnvironmentMacro.addNewEnvironment("vmatrix", "\\left|\\begin{matrix}", "\\end{matrix}\\right|", 0);
        NewEnvironmentMacro.addNewEnvironment("Vmatrix", "\\left\\|\\begin{matrix}", "\\end{matrix}\\right\\|", 0);
        NewEnvironmentMacro.addNewEnvironment("eqnarray", "\\begin{array}{rcl}", "\\end{array}", 0);
        NewEnvironmentMacro.addNewEnvironment(HtmlTags.ALIGN, "\\align@@env{", "}", 0);
        NewEnvironmentMacro.addNewEnvironment("flalign", "\\flalign@@env{", "}", 0);
        NewEnvironmentMacro.addNewEnvironment("alignat", "\\alignat@@env{#1}{", "}", 1);
        NewEnvironmentMacro.addNewEnvironment("aligned", "\\aligned@@env{", "}", 0);
        NewEnvironmentMacro.addNewEnvironment("alignedat", "\\alignedat@@env{#1}{", "}", 1);
        NewEnvironmentMacro.addNewEnvironment("multline", "\\multline@@env{", "}", 0);
        NewEnvironmentMacro.addNewEnvironment("cases", "\\left\\{\\begin{array}{l@{\\!}l}", "\\end{array}\\right.", 0);
        NewEnvironmentMacro.addNewEnvironment("split", "\\begin{array}{rl}", "\\end{array}", 0);
        NewEnvironmentMacro.addNewEnvironment("gather", "\\gather@@env{", "}", 0);
        NewEnvironmentMacro.addNewEnvironment("gathered", "\\gathered@@env{", "}", 0);
        NewEnvironmentMacro.addNewEnvironment("math", "\\(", "\\)", 0);
        NewEnvironmentMacro.addNewEnvironment("displaymath", "\\[", "\\]", 0);
        NewCommandMacro.addNewCommand("operatorname", "\\mathop{\\mathrm{#1}}\\nolimits ", 1);
        NewCommandMacro.addNewCommand("DeclareMathOperator", "\\newcommand{#1}{\\mathop{\\mathrm{#2}}\\nolimits}", 2);
        NewCommandMacro.addNewCommand("substack", "{\\scriptstyle\\begin{array}{c}#1\\end{array}}", 1);
        NewCommandMacro.addNewCommand("dfrac", "\\genfrac{}{}{}{}{#1}{#2}", 2);
        NewCommandMacro.addNewCommand("tfrac", "\\genfrac{}{}{}{1}{#1}{#2}", 2);
        NewCommandMacro.addNewCommand("dbinom", "\\genfrac{(}{)}{0pt}{}{#1}{#2}", 2);
        NewCommandMacro.addNewCommand("tbinom", "\\genfrac{(}{)}{0pt}{1}{#1}{#2}", 2);
        NewCommandMacro.addNewCommand("pmod", "\\qquad\\mathbin{(\\mathrm{mod}\\ #1)}", 1);
        NewCommandMacro.addNewCommand("mod", "\\qquad\\mathbin{\\mathrm{mod}\\ #1}", 1);
        NewCommandMacro.addNewCommand("pod", "\\qquad\\mathbin{(#1)}", 1);
        NewCommandMacro.addNewCommand("dddot", "\\mathop{#1}\\limits^{...}", 1);
        NewCommandMacro.addNewCommand("ddddot", "\\mathop{#1}\\limits^{....}", 1);
        NewCommandMacro.addNewCommand("spdddot", "^{\\mathrm{...}}", 0);
        NewCommandMacro.addNewCommand("spbreve", "^{\\makeatletter\\sp@breve\\makeatother}", 0);
        NewCommandMacro.addNewCommand("sphat", "^{\\makeatletter\\sp@hat\\makeatother}", 0);
        NewCommandMacro.addNewCommand("spddot", "^{\\displaystyle..}", 0);
        NewCommandMacro.addNewCommand("spcheck", "^{\\vee}", 0);
        NewCommandMacro.addNewCommand("sptilde", "^{\\sim}", 0);
        NewCommandMacro.addNewCommand("spdot", "^{\\displaystyle.}", 0);
        NewCommandMacro.addNewCommand("d", "\\underaccent{\\dot}{#1}", 1);
        NewCommandMacro.addNewCommand(HtmlTags.f216B, "\\underaccent{\\bar}{#1}", 1);
        NewCommandMacro.addNewCommand("Bra", "\\left\\langle{#1}\\right\\vert", 1);
        NewCommandMacro.addNewCommand("Ket", "\\left\\vert{#1}\\right\\rangle", 1);
        NewCommandMacro.addNewCommand("textsuperscript", "{}^{\\text{#1}}", 1);
        NewCommandMacro.addNewCommand("textsubscript", "{}_{\\text{#1}}", 1);
        NewCommandMacro.addNewCommand("textit", "\\mathit{\\text{#1}}", 1);
        NewCommandMacro.addNewCommand("textbf", "\\mathbf{\\text{#1}}", 1);
        NewCommandMacro.addNewCommand("textsf", "\\mathsf{\\text{#1}}", 1);
        NewCommandMacro.addNewCommand("texttt", "\\mathtt{\\text{#1}}", 1);
        NewCommandMacro.addNewCommand("textrm", "\\text{#1}", 1);
        NewCommandMacro.addNewCommand("degree", "^\\circ", 0);
        NewCommandMacro.addNewCommand("with", "\\mathbin{\\&}", 0);
        NewCommandMacro.addNewCommand("parr", "\\mathbin{\\rotatebox[origin=c]{180}{\\&}}", 0);
        NewCommandMacro.addNewCommand("copyright", "\\textcircled{\\raisebox{0.2ex}{c}}", 0);
        NewCommandMacro.addNewCommand("L", "\\mathrm{\\polishlcross L}", 0);
        NewCommandMacro.addNewCommand("l", "\\mathrm{\\polishlcross l}", 0);
        NewCommandMacro.addNewCommand("Join", "\\mathop{\\rlap{\\ltimes}\\rtimes}", 0);
    }

    public static final Atom fcscore_macro(final TeXParser tp, final String[] args) throws ParseException {
        int i = Integer.parseInt(args[1]);
        if (i > 5) {
            int i2 = i / 5;
            int i3 = i % 5;
            RowAtom rowAtom = new RowAtom();
            for (int i4 = 0; i4 < i2; i4++) {
                rowAtom.add(new FcscoreAtom(5));
            }
            rowAtom.add(new FcscoreAtom(i3));
            return rowAtom;
        }
        return new FcscoreAtom(i);
    }

    public static final Atom st_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new StrikeThroughAtom(new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom Braket_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TeXFormula(tp, "\\left\\langle " + args[1].replaceAll("\\|", "\\\\middle\\\\vert ") + "\\right\\rangle").root;
    }

    public static final Atom Set_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TeXFormula(tp, "\\left\\{" + args[1].replaceFirst("\\|", "\\\\middle\\\\vert ") + "\\right\\}").root;
    }

    public static final Atom spATbreve_macro(final TeXParser tp, final String[] args) throws ParseException {
        VRowAtom vRowAtom = new VRowAtom(new TeXFormula("\\displaystyle\\!\\breve{}").root);
        vRowAtom.setRaise(1, 0.6f);
        return new SmashedAtom(vRowAtom, null);
    }

    public static final Atom spAThat_macro(final TeXParser tp, final String[] args) throws ParseException {
        VRowAtom vRowAtom = new VRowAtom(new TeXFormula("\\displaystyle\\widehat{}").root);
        vRowAtom.setRaise(1, 0.6f);
        return new SmashedAtom(vRowAtom, null);
    }

    public static final Atom hvspace_macro(final TeXParser tp, final String[] args) throws ParseException {
        int i = 0;
        while (i < args[1].length() && !Character.isLetter(args[1].charAt(i))) {
            i++;
        }
        try {
            float f = Float.parseFloat(args[1].substring(0, i));
            int unit = i != args[1].length() ? SpaceAtom.getUnit(args[1].substring(i).toLowerCase()) : 3;
            if (unit != -1) {
                return args[0].charAt(0) == 'h' ? new SpaceAtom(unit, f, 0.0f, 0.0f) : new SpaceAtom(unit, 0.0f, f, 0.0f);
            }
            throw new ParseException("Unknown unit \"" + args[1].substring(i) + "\" !");
        } catch (NumberFormatException e) {
            throw new ParseException(e.toString());
        }
    }

    public static final Atom clrlap_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new LapedAtom(new TeXFormula(tp, args[1]).root, args[0].charAt(0));
    }

    public static final Atom mathclrlap_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new LapedAtom(new TeXFormula(tp, args[1]).root, args[0].charAt(4));
    }

    public static final Atom includegraphics_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new GraphicsAtom(args[1], args[2]);
    }

    public static final Atom rule_macro(final TeXParser tp, final String[] args) throws ParseException {
        float[] length = SpaceAtom.getLength(args[1]);
        if (length.length == 1) {
            throw new ParseException("Error in getting width in \\rule command !");
        }
        float[] length2 = SpaceAtom.getLength(args[2]);
        if (length2.length == 1) {
            throw new ParseException("Error in getting height in \\rule command !");
        }
        float[] length3 = SpaceAtom.getLength(args[3]);
        if (length3.length == 1) {
            throw new ParseException("Error in getting raise in \\rule command !");
        }
        return new RuleAtom((int) length[0], length[1], (int) length2[0], length2[1], (int) length3[0], -length3[1]);
    }

    public static final Atom cfrac_macro(final TeXParser tp, final String[] args) throws ParseException {
        int i;
        if ("r".equals(args[3])) {
            i = 1;
        } else {
            i = "l".equals(args[3]) ? 0 : 2;
        }
        TeXFormula teXFormula = new TeXFormula(tp, args[1], false);
        TeXFormula teXFormula2 = new TeXFormula(tp, args[2], false);
        if (teXFormula.root == null || teXFormula2.root == null) {
            throw new ParseException("Both numerator and denominator of a fraction can't be empty!");
        }
        FractionAtom fractionAtom = new FractionAtom(teXFormula.root, teXFormula2.root, true, i, 2);
        RowAtom rowAtom = new RowAtom();
        rowAtom.add(new StyleAtom(0, fractionAtom));
        return rowAtom;
    }

    public static final Atom frac_macro(final TeXParser tp, final String[] args) throws ParseException {
        TeXFormula teXFormula = new TeXFormula(tp, args[1], false);
        TeXFormula teXFormula2 = new TeXFormula(tp, args[2], false);
        if (teXFormula.root == null || teXFormula2.root == null) {
            throw new ParseException("Both numerator and denominator of a fraction can't be empty!");
        }
        return new FractionAtom(teXFormula.root, teXFormula2.root, true);
    }

    public static final Atom sfrac_macro(TeXParser teXParser, String[] strArr) throws ParseException {
        double d;
        double d2;
        Atom atom;
        TeXFormula teXFormula = new TeXFormula(teXParser, strArr[1], false);
        TeXFormula teXFormula2 = new TeXFormula(teXParser, strArr[2], false);
        if (teXFormula.root == null || teXFormula2.root == null) {
            throw new ParseException("Both numerator and denominator of a fraction can't be empty!");
        }
        float f = 0.45f;
        float f2 = -0.13f;
        float f3 = -0.065f;
        SymbolAtom symbolAtom = SymbolAtom.get("slash");
        if (teXParser.isMathMode()) {
            d = 0.75d;
            d2 = 0.75d;
            atom = symbolAtom;
        } else {
            VRowAtom vRowAtom = new VRowAtom(new ScaleAtom(SymbolAtom.get("textfractionsolidus"), 1.25d, 0.65d));
            vRowAtom.setRaise(1, 0.4f);
            d2 = 0.5d;
            f2 = -0.24f;
            f3 = -0.24f;
            d = 0.6d;
            f = 0.75f;
            atom = vRowAtom;
        }
        double d3 = d;
        double d4 = d2;
        VRowAtom vRowAtom2 = new VRowAtom(new ScaleAtom(teXFormula.root, d3, d4));
        vRowAtom2.setRaise(1, f);
        RowAtom rowAtom = new RowAtom(vRowAtom2);
        rowAtom.add(new SpaceAtom(0, f2, 0.0f, 0.0f));
        rowAtom.add(atom);
        rowAtom.add(new SpaceAtom(0, f3, 0.0f, 0.0f));
        rowAtom.add(new ScaleAtom(teXFormula2.root, d3, d4));
        return rowAtom;
    }

    public static final Atom genfrac_macro(final TeXParser tp, final String[] args) throws ParseException {
        boolean z;
        TeXFormula teXFormula = new TeXFormula(tp, args[1], false);
        SymbolAtom symbolAtom = teXFormula.root instanceof SymbolAtom ? (SymbolAtom) teXFormula.root : null;
        TeXFormula teXFormula2 = new TeXFormula(tp, args[2], false);
        SymbolAtom symbolAtom2 = teXFormula2.root instanceof SymbolAtom ? (SymbolAtom) teXFormula2.root : null;
        float[] length = SpaceAtom.getLength(args[3]);
        if (args[3] == null || args[3].length() == 0 || length.length == 1) {
            length = new float[]{0.0f, 0.0f};
            z = false;
        } else {
            z = true;
        }
        int i = args[4].length() != 0 ? Integer.parseInt(args[4]) : 0;
        TeXFormula teXFormula3 = new TeXFormula(tp, args[5], false);
        TeXFormula teXFormula4 = new TeXFormula(tp, args[6], false);
        if (teXFormula3.root == null || teXFormula4.root == null) {
            throw new ParseException("Both numerator and denominator of a fraction can't be empty!");
        }
        FractionAtom fractionAtom = new FractionAtom(teXFormula3.root, teXFormula4.root, z, (int) length[0], length[1]);
        RowAtom rowAtom = new RowAtom();
        rowAtom.add(new StyleAtom(i * 2, new FencedAtom(fractionAtom, symbolAtom, symbolAtom2)));
        return rowAtom;
    }

    public static final Atom over_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom formulaAtom = tp.getFormulaAtom();
        Atom atom = new TeXFormula(tp, tp.getOverArgument(), false).root;
        if (formulaAtom == null || atom == null) {
            throw new ParseException("Both numerator and denominator of a fraction can't be empty!");
        }
        return new FractionAtom(formulaAtom, atom, true);
    }

    public static final Atom overwithdelims_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom formulaAtom = tp.getFormulaAtom();
        Atom atom = new TeXFormula(tp, tp.getOverArgument(), false).root;
        if (formulaAtom == null || atom == null) {
            throw new ParseException("Both numerator and denominator of a fraction can't be empty!");
        }
        Atom atom2 = new TeXFormula(tp, args[1], false).root;
        if (atom2 instanceof BigDelimiterAtom) {
            atom2 = ((BigDelimiterAtom) atom2).delim;
        }
        Atom atom3 = new TeXFormula(tp, args[2], false).root;
        if (atom3 instanceof BigDelimiterAtom) {
            atom3 = ((BigDelimiterAtom) atom3).delim;
        }
        if ((atom2 instanceof SymbolAtom) && (atom3 instanceof SymbolAtom)) {
            return new FencedAtom(new FractionAtom(formulaAtom, atom, true), (SymbolAtom) atom2, (SymbolAtom) atom3);
        }
        RowAtom rowAtom = new RowAtom();
        rowAtom.add(atom2);
        rowAtom.add(new FractionAtom(formulaAtom, atom, true));
        rowAtom.add(atom3);
        return rowAtom;
    }

    public static final Atom atop_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom formulaAtom = tp.getFormulaAtom();
        Atom atom = new TeXFormula(tp, tp.getOverArgument(), false).root;
        if (formulaAtom == null || atom == null) {
            throw new ParseException("Both numerator and denominator of a fraction can't be empty!");
        }
        return new FractionAtom(formulaAtom, atom, false);
    }

    public static final Atom atopwithdelims_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom formulaAtom = tp.getFormulaAtom();
        Atom atom = new TeXFormula(tp, tp.getOverArgument(), false).root;
        if (formulaAtom == null || atom == null) {
            throw new ParseException("Both numerator and denominator of a fraction can't be empty!");
        }
        Atom atom2 = new TeXFormula(tp, args[1], false).root;
        if (atom2 instanceof BigDelimiterAtom) {
            atom2 = ((BigDelimiterAtom) atom2).delim;
        }
        Atom atom3 = new TeXFormula(tp, args[2], false).root;
        if (atom3 instanceof BigDelimiterAtom) {
            atom3 = ((BigDelimiterAtom) atom3).delim;
        }
        if ((atom2 instanceof SymbolAtom) && (atom3 instanceof SymbolAtom)) {
            return new FencedAtom(new FractionAtom(formulaAtom, atom, false), (SymbolAtom) atom2, (SymbolAtom) atom3);
        }
        RowAtom rowAtom = new RowAtom();
        rowAtom.add(atom2);
        rowAtom.add(new FractionAtom(formulaAtom, atom, false));
        rowAtom.add(atom3);
        return rowAtom;
    }

    public static final Atom choose_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom formulaAtom = tp.getFormulaAtom();
        Atom atom = new TeXFormula(tp, tp.getOverArgument(), false).root;
        if (formulaAtom == null || atom == null) {
            throw new ParseException("Both numerator and denominator of choose can't be empty!");
        }
        return new FencedAtom(new FractionAtom(formulaAtom, atom, false), new SymbolAtom("lbrack", 4, true), new SymbolAtom("rbrack", 5, true));
    }

    public static final Atom binom_macro(final TeXParser tp, final String[] args) throws ParseException {
        TeXFormula teXFormula = new TeXFormula(tp, args[1], false);
        TeXFormula teXFormula2 = new TeXFormula(tp, args[2], false);
        if (teXFormula.root == null || teXFormula2.root == null) {
            throw new ParseException("Both binomial coefficients must be not empty !!");
        }
        return new FencedAtom(new FractionAtom(teXFormula.root, teXFormula2.root, false), new SymbolAtom("lbrack", 4, true), new SymbolAtom("rbrack", 5, true));
    }

    public static final Atom above_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom formulaAtom = tp.getFormulaAtom();
        float[] length = tp.getLength();
        Atom atom = new TeXFormula(tp, tp.getOverArgument(), false).root;
        if (length == null || length.length != 2) {
            throw new ParseException("Invalid length in above macro");
        }
        if (formulaAtom == null || atom == null) {
            throw new ParseException("Both numerator and denominator of a fraction can't be empty!");
        }
        return new FractionAtom(formulaAtom, atom, (int) length[0], length[1]);
    }

    public static final Atom abovewithdelims_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom formulaAtom = tp.getFormulaAtom();
        float[] length = tp.getLength();
        Atom atom = new TeXFormula(tp, tp.getOverArgument(), false).root;
        if (length == null || length.length != 2) {
            throw new ParseException("Invalid length in above macro");
        }
        if (formulaAtom == null || atom == null) {
            throw new ParseException("Both numerator and denominator of a fraction can't be empty!");
        }
        Atom atom2 = new TeXFormula(tp, args[1], false).root;
        if (atom2 instanceof BigDelimiterAtom) {
            atom2 = ((BigDelimiterAtom) atom2).delim;
        }
        Atom atom3 = new TeXFormula(tp, args[2], false).root;
        if (atom3 instanceof BigDelimiterAtom) {
            atom3 = ((BigDelimiterAtom) atom3).delim;
        }
        if ((atom2 instanceof SymbolAtom) && (atom3 instanceof SymbolAtom)) {
            return new FencedAtom(new FractionAtom(formulaAtom, atom, (int) length[0], length[1]), (SymbolAtom) atom2, (SymbolAtom) atom3);
        }
        RowAtom rowAtom = new RowAtom();
        rowAtom.add(atom2);
        rowAtom.add(new FractionAtom(formulaAtom, atom, true));
        rowAtom.add(atom3);
        return rowAtom;
    }

    public static final Atom textstyle_macros(final TeXParser tp, final String[] args) throws ParseException {
        String str = args[0];
        if ("frak".equals(args[0])) {
            str = "mathfrak";
        } else if ("Bbb".equals(args[0])) {
            str = "mathbb";
        } else {
            if ("bold".equals(args[0])) {
                return new BoldAtom(new TeXFormula(tp, args[1], false).root);
            }
            if ("cal".equals(args[0])) {
                str = "mathcal";
            }
        }
        TeXFormula.FontInfos fontInfos = TeXFormula.externalFontMap.get(Character.UnicodeBlock.BASIC_LATIN);
        if (fontInfos != null) {
            TeXFormula.externalFontMap.put(Character.UnicodeBlock.BASIC_LATIN, null);
        }
        Atom atom = new TeXFormula(tp, args[1], false).root;
        if (fontInfos != null) {
            TeXFormula.externalFontMap.put(Character.UnicodeBlock.BASIC_LATIN, fontInfos);
        }
        return new TextStyleAtom(atom, str);
    }

    public static final Atom mbox_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new StyleAtom(2, new RomanAtom(new TeXFormula(tp, args[1], "mathnormal", false, false).root));
    }

    public static final Atom text_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new RomanAtom(new TeXFormula(tp, args[1], "mathnormal", false, false).root);
    }

    public static final Atom underscore_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new UnderscoreAtom();
    }

    public static final Atom accent_macros(final TeXParser tp, final String[] args) throws ParseException {
        return new AccentedAtom(new TeXFormula(tp, args[1], false).root, args[0]);
    }

    public static final Atom grkaccent_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new AccentedAtom(new TeXFormula(tp, args[2], false).root, new TeXFormula(tp, args[1], false).root, false);
    }

    public static final Atom accent_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new AccentedAtom(new TeXFormula(tp, args[2], false).root, new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom accentbis_macros(final TeXParser tp, final String[] args) throws ParseException {
        String str;
        char cCharAt = args[0].charAt(0);
        if (cCharAt == '\"') {
            str = "ddot";
        } else if (cCharAt == '\'') {
            str = "acute";
        } else if (cCharAt == '.') {
            str = "dot";
        } else if (cCharAt == '=') {
            str = "bar";
        } else if (cCharAt == 'H') {
            str = "doubleacute";
        } else if (cCharAt == 'U') {
            str = "cyrbreve";
        } else if (cCharAt == '^') {
            str = "hat";
        } else if (cCharAt == '`') {
            str = "grave";
        } else if (cCharAt == 'r') {
            str = "mathring";
        } else if (cCharAt != '~') {
            switch (cCharAt) {
                case 't':
                    str = "tie";
                    break;
                case 'u':
                    str = "breve";
                    break;
                case 'v':
                    str = "check";
                    break;
                default:
                    str = "";
                    break;
            }
        } else {
            str = "tilde";
        }
        return new AccentedAtom(new TeXFormula(tp, args[1], false).root, str);
    }

    public static final Atom cedilla_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new CedillaAtom(new TeXFormula(tp, args[1]).root);
    }

    public static final Atom IJ_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new IJAtom(args[0].charAt(0) == 'I');
    }

    public static final Atom TStroke_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TStrokeAtom(args[0].charAt(0) == 'T');
    }

    public static final Atom LCaron_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new LCaronAtom(args[0].charAt(0) == 'L');
    }

    public static final Atom tcaron_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new tcaronAtom();
    }

    public static final Atom ogonek_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new OgonekAtom(new TeXFormula(tp, args[1]).root);
    }

    public static final Atom nbsp_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new SpaceAtom();
    }

    public static final Atom sqrt_macro(final TeXParser tp, final String[] args) throws ParseException {
        if (args[2] == null) {
            return new NthRoot(new TeXFormula(tp, args[1], false).root, null);
        }
        return new NthRoot(new TeXFormula(tp, args[1], false).root, new TeXFormula(tp, args[2], false).root);
    }

    public static final Atom overrightarrow_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new UnderOverArrowAtom(new TeXFormula(tp, args[1], false).root, false, true);
    }

    public static final Atom overleftarrow_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new UnderOverArrowAtom(new TeXFormula(tp, args[1], false).root, true, true);
    }

    public static final Atom overleftrightarrow_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new UnderOverArrowAtom(new TeXFormula(tp, args[1], false).root, true);
    }

    public static final Atom underrightarrow_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new UnderOverArrowAtom(new TeXFormula(tp, args[1], false).root, false, false);
    }

    public static final Atom underleftarrow_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new UnderOverArrowAtom(new TeXFormula(tp, args[1], false).root, true, false);
    }

    public static final Atom underleftrightarrow_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new UnderOverArrowAtom(new TeXFormula(tp, args[1], false).root, false);
    }

    public static final Atom xleftarrow_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new XArrowAtom(new TeXFormula(tp, args[1], false).root, new TeXFormula(tp, args[2]).root, true);
    }

    public static final Atom xrightarrow_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new XArrowAtom(new TeXFormula(tp, args[1], false).root, new TeXFormula(tp, args[2]).root, false);
    }

    public static final Atom sideset_macro(final TeXParser tp, final String[] args) throws ParseException {
        TeXFormula teXFormula = new TeXFormula();
        teXFormula.add(new PhantomAtom(new TeXFormula(tp, args[3]).root, false, true, true));
        teXFormula.append(tp.getIsPartial(), args[1]);
        teXFormula.add(new SpaceAtom(5, -0.3f, 0.0f, 0.0f));
        teXFormula.append(tp.getIsPartial(), args[3] + "\\nolimits" + args[2]);
        return new TypedAtom(0, 0, teXFormula.root);
    }

    public static final Atom prescript_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[3]).root;
        tp.addAtom(new ScriptsAtom(new PhantomAtom(atom, false, true, true), new TeXFormula(tp, args[2]).root, new TeXFormula(tp, args[1]).root, false));
        tp.addAtom(new SpaceAtom(5, -0.3f, 0.0f, 0.0f));
        return new TypedAtom(0, 0, atom);
    }

    public static final Atom underbrace_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new OverUnderDelimiter(new TeXFormula(tp, args[1], false).root, null, SymbolAtom.get("rbrace"), 1, 0.0f, false);
    }

    public static final Atom overbrace_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new OverUnderDelimiter(new TeXFormula(tp, args[1], false).root, null, SymbolAtom.get("lbrace"), 1, 0.0f, true);
    }

    public static final Atom underbrack_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new OverUnderDelimiter(new TeXFormula(tp, args[1], false).root, null, SymbolAtom.get("rsqbrack"), 1, 0.0f, false);
    }

    public static final Atom overbrack_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new OverUnderDelimiter(new TeXFormula(tp, args[1], false).root, null, SymbolAtom.get("lsqbrack"), 1, 0.0f, true);
    }

    public static final Atom underparen_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new OverUnderDelimiter(new TeXFormula(tp, args[1], false).root, null, SymbolAtom.get("rbrack"), 1, 0.0f, false);
    }

    public static final Atom overparen_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new OverUnderDelimiter(new TeXFormula(tp, args[1], false).root, null, SymbolAtom.get("lbrack"), 1, 0.0f, true);
    }

    public static final Atom overline_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new OverlinedAtom(new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom underline_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new UnderlinedAtom(new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom mathop_macro(final TeXParser tp, final String[] args) throws ParseException {
        TypedAtom typedAtom = new TypedAtom(1, 1, new TeXFormula(tp, args[1], false).root);
        typedAtom.type_limits = 0;
        return typedAtom;
    }

    public static final Atom mathpunct_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(6, 6, new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom mathord_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(0, 0, new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom mathrel_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(3, 3, new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom mathinner_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(7, 7, new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom mathbin_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(2, 2, new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom mathopen_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(4, 4, new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom mathclose_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(5, 5, new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom joinrel_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(3, 3, new SpaceAtom(5, -2.6f, 0.0f, 0.0f));
    }

    public static final Atom smash_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new SmashedAtom(new TeXFormula(tp, args[1], false).root, args[2]);
    }

    public static final Atom vdots_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new VdotsAtom();
    }

    public static final Atom ddots_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(7, 7, new DdotsAtom());
    }

    public static final Atom iddots_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(7, 7, new IddotsAtom());
    }

    public static final Atom nolimits_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom lastAtom = tp.getLastAtom();
        lastAtom.type_limits = 1;
        return lastAtom.m421clone();
    }

    public static final Atom limits_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom lastAtom = tp.getLastAtom();
        lastAtom.type_limits = 2;
        return lastAtom.m421clone();
    }

    public static final Atom normal_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom lastAtom = tp.getLastAtom();
        lastAtom.type_limits = 0;
        return lastAtom.m421clone();
    }

    public static final Atom left_macro(final TeXParser tp, final String[] args) throws ParseException {
        String group = tp.getGroup("\\left", "\\right");
        Atom atom = new TeXFormula(tp, args[1], false).root;
        if (atom instanceof BigDelimiterAtom) {
            atom = ((BigDelimiterAtom) atom).delim;
        }
        Atom argument = tp.getArgument();
        if (argument instanceof BigDelimiterAtom) {
            argument = ((BigDelimiterAtom) argument).delim;
        }
        if ((atom instanceof SymbolAtom) && (argument instanceof SymbolAtom)) {
            TeXFormula teXFormula = new TeXFormula(tp, group, false);
            return new FencedAtom(teXFormula.root, (SymbolAtom) atom, teXFormula.middle, (SymbolAtom) argument);
        }
        RowAtom rowAtom = new RowAtom();
        rowAtom.add(atom);
        rowAtom.add(new TeXFormula(tp, group, false).root);
        rowAtom.add(argument);
        return rowAtom;
    }

    public static final Atom leftparenthesis_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new MathAtom(new TeXFormula(tp, tp.getGroup("\\(", "\\)"), false).root, 2);
    }

    public static final Atom leftbracket_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new MathAtom(new TeXFormula(tp, tp.getGroup("\\[", "\\]"), false).root, 0);
    }

    public static final Atom middle_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new MiddleAtom(new TeXFormula(tp, args[1]).root);
    }

    public static final Atom cr_macro(final TeXParser tp, final String[] args) throws ParseException {
        if (tp.isArrayMode()) {
            tp.addRow();
            return null;
        }
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        arrayOfAtoms.add(tp.formula.root);
        arrayOfAtoms.addRow();
        new TeXParser(tp.getIsPartial(), tp.getStringFromCurrentPos(), arrayOfAtoms, false, tp.isIgnoreWhiteSpace()).parse();
        arrayOfAtoms.checkDimensions();
        tp.finish();
        tp.formula.root = arrayOfAtoms.getAsVRow();
        return null;
    }

    public static final Atom backslashcr_macro(final TeXParser tp, final String[] args) throws ParseException {
        return cr_macro(tp, args);
    }

    public static final Atom intertext_macro(final TeXParser tp, final String[] args) throws ParseException {
        if (!tp.isArrayMode()) {
            throw new ParseException("Bad environment for \\intertext command !");
        }
        RomanAtom romanAtom = new RomanAtom(new TeXFormula(tp, args[1].replaceAll("\\^\\{\\\\prime\\}", "'").replaceAll("\\^\\{\\\\prime\\\\prime\\}", "''"), "mathnormal", false, false).root);
        romanAtom.type = 11;
        tp.addAtom(romanAtom);
        tp.addRow();
        return null;
    }

    public static final Atom smallmatrixATATenv_macro(final TeXParser tp, final String[] args) throws ParseException {
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        new TeXParser(tp.getIsPartial(), args[1], arrayOfAtoms, false).parse();
        arrayOfAtoms.checkDimensions();
        return new MatrixAtom(tp.getIsPartial(), arrayOfAtoms, 5);
    }

    public static final Atom matrixATATenv_macro(final TeXParser tp, final String[] args) throws ParseException {
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        new TeXParser(tp.getIsPartial(), args[1], arrayOfAtoms, false).parse();
        arrayOfAtoms.checkDimensions();
        return new MatrixAtom(tp.getIsPartial(), arrayOfAtoms, 1);
    }

    public static final Atom multicolumn_macro(final TeXParser tp, final String[] args) throws ParseException {
        int i = Integer.parseInt(args[1]);
        tp.addAtom(new MulticolumnAtom(i, args[2], new TeXFormula(tp, args[3]).root));
        ((ArrayOfAtoms) tp.formula).addCol(i);
        return null;
    }

    public static final Atom hdotsfor_macro(final TeXParser tp, final String[] args) throws ParseException {
        int i = Integer.parseInt(args[1]);
        tp.addAtom(new HdotsforAtom(i, args[2] != null ? Float.parseFloat(args[2]) : 1.0f));
        ((ArrayOfAtoms) tp.formula).addCol(i);
        return null;
    }

    public static final Atom arrayATATenv_macro(final TeXParser tp, final String[] args) throws ParseException {
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        new TeXParser(tp.getIsPartial(), args[2], arrayOfAtoms, false).parse();
        arrayOfAtoms.checkDimensions();
        return new MatrixAtom(tp.getIsPartial(), arrayOfAtoms, args[1], true);
    }

    public static final Atom alignATATenv_macro(final TeXParser tp, final String[] args) throws ParseException {
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        new TeXParser(tp.getIsPartial(), args[1], arrayOfAtoms, false).parse();
        arrayOfAtoms.checkDimensions();
        return new MatrixAtom(tp.getIsPartial(), arrayOfAtoms, 2);
    }

    public static final Atom flalignATATenv_macro(final TeXParser tp, final String[] args) throws ParseException {
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        new TeXParser(tp.getIsPartial(), args[1], arrayOfAtoms, false).parse();
        arrayOfAtoms.checkDimensions();
        return new MatrixAtom(tp.getIsPartial(), arrayOfAtoms, 4);
    }

    public static final Atom alignatATATenv_macro(final TeXParser tp, final String[] args) throws ParseException {
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        new TeXParser(tp.getIsPartial(), args[2], arrayOfAtoms, false).parse();
        arrayOfAtoms.checkDimensions();
        if (arrayOfAtoms.col != Integer.parseInt(args[1]) * 2) {
            throw new ParseException("Bad number of equations in alignat environment !");
        }
        return new MatrixAtom(tp.getIsPartial(), arrayOfAtoms, 3);
    }

    public static final Atom alignedATATenv_macro(final TeXParser tp, final String[] args) throws ParseException {
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        new TeXParser(tp.getIsPartial(), args[1], arrayOfAtoms, false).parse();
        arrayOfAtoms.checkDimensions();
        return new MatrixAtom(tp.getIsPartial(), arrayOfAtoms, 6);
    }

    public static final Atom alignedatATATenv_macro(final TeXParser tp, final String[] args) throws ParseException {
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        new TeXParser(tp.getIsPartial(), args[2], arrayOfAtoms, false).parse();
        arrayOfAtoms.checkDimensions();
        if (arrayOfAtoms.col != Integer.parseInt(args[1]) * 2) {
            throw new ParseException("Bad number of equations in alignedat environment !");
        }
        return new MatrixAtom(tp.getIsPartial(), arrayOfAtoms, 7);
    }

    public static final Atom multlineATATenv_macro(final TeXParser tp, final String[] args) throws ParseException {
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        new TeXParser(tp.getIsPartial(), args[1], arrayOfAtoms, false).parse();
        arrayOfAtoms.checkDimensions();
        if (arrayOfAtoms.col > 1) {
            throw new ParseException("Character '&' is only available in array mode !");
        }
        if (arrayOfAtoms.col == 0) {
            return null;
        }
        return new MultlineAtom(tp.getIsPartial(), arrayOfAtoms, 0);
    }

    public static final Atom gatherATATenv_macro(final TeXParser tp, final String[] args) throws ParseException {
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        new TeXParser(tp.getIsPartial(), args[1], arrayOfAtoms, false).parse();
        arrayOfAtoms.checkDimensions();
        if (arrayOfAtoms.col > 1) {
            throw new ParseException("Character '&' is only available in array mode !");
        }
        if (arrayOfAtoms.col == 0) {
            return null;
        }
        return new MultlineAtom(tp.getIsPartial(), arrayOfAtoms, 1);
    }

    public static final Atom gatheredATATenv_macro(final TeXParser tp, final String[] args) throws ParseException {
        ArrayOfAtoms arrayOfAtoms = new ArrayOfAtoms();
        new TeXParser(tp.getIsPartial(), args[1], arrayOfAtoms, false).parse();
        arrayOfAtoms.checkDimensions();
        if (arrayOfAtoms.col > 1) {
            throw new ParseException("Character '&' is only available in array mode !");
        }
        if (arrayOfAtoms.col == 0) {
            return null;
        }
        return new MultlineAtom(tp.getIsPartial(), arrayOfAtoms, 2);
    }

    public static final Atom shoveright_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1]).root;
        atom.alignment = 1;
        return atom;
    }

    public static final Atom shoveleft_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1]).root;
        atom.alignment = 0;
        return atom;
    }

    public static final Atom newcommand_macro(final TeXParser tp, final String[] args) throws ParseException {
        Integer numValueOf;
        String str = args[1];
        if (!tp.isValidName(str)) {
            throw new ParseException("Invalid name for the command :" + str);
        }
        if (args[3] == null) {
            numValueOf = new Integer(0);
        } else {
            numValueOf = Integer.valueOf(Integer.parseInt(args[3]));
        }
        if (numValueOf == null) {
            throw new ParseException("The optional argument should be an integer !");
        }
        if (args[4] == null) {
            NewCommandMacro.addNewCommand(str.substring(1), args[2], numValueOf.intValue());
            return null;
        }
        NewCommandMacro.addNewCommand(str.substring(1), args[2], numValueOf.intValue(), args[4]);
        return null;
    }

    public static final Atom renewcommand_macro(final TeXParser tp, final String[] args) throws ParseException {
        Integer numValueOf;
        String str = args[1];
        if (!tp.isValidName(str)) {
            throw new ParseException("Invalid name for the command :" + str);
        }
        if (args[3] == null) {
            numValueOf = new Integer(0);
        } else {
            numValueOf = Integer.valueOf(Integer.parseInt(args[3]));
        }
        if (numValueOf == null) {
            throw new ParseException("The optional argument should be an integer !");
        }
        NewCommandMacro.addReNewCommand(str.substring(1), args[2], numValueOf.intValue());
        return null;
    }

    public static final Atom makeatletter_macro(final TeXParser tp, final String[] args) throws ParseException {
        tp.makeAtLetter();
        return null;
    }

    public static final Atom makeatother_macro(final TeXParser tp, final String[] args) throws ParseException {
        tp.makeAtOther();
        return null;
    }

    public static final Atom newenvironment_macro(final TeXParser tp, final String[] args) throws ParseException {
        Integer numValueOf = Integer.valueOf(args[4] == null ? 0 : Integer.parseInt(args[4]));
        if (numValueOf == null) {
            throw new ParseException("The optional argument should be an integer !");
        }
        NewEnvironmentMacro.addNewEnvironment(args[1], args[2], args[3], numValueOf.intValue());
        return null;
    }

    public static final Atom renewenvironment_macro(final TeXParser tp, final String[] args) throws ParseException {
        Integer numValueOf = Integer.valueOf(args[4] == null ? 0 : Integer.parseInt(args[4]));
        if (numValueOf == null) {
            throw new ParseException("The optional argument should be an integer !");
        }
        NewEnvironmentMacro.addReNewEnvironment(args[1], args[2], args[3], numValueOf.intValue());
        return null;
    }

    public static final Atom fbox_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new FBoxAtom(new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom stackrel_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(3, 3, new UnderOverAtom(new TeXFormula(tp, args[2], false).root, new TeXFormula(tp, args[3], false).root, 5, 0.5f, true, new TeXFormula(tp, args[1], false).root, 5, 2.5f, true));
    }

    public static final Atom stackbin_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(2, 2, new UnderOverAtom(new TeXFormula(tp, args[2], false).root, new TeXFormula(tp, args[3], false).root, 5, 0.5f, true, new TeXFormula(tp, args[1], false).root, 5, 2.5f, true));
    }

    public static final Atom overset_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(3, 3, new UnderOverAtom(new TeXFormula(tp, args[2], false).root, new TeXFormula(tp, args[1], false).root, 5, 2.5f, true, true));
    }

    public static final Atom underset_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(3, 3, new UnderOverAtom(new TeXFormula(tp, args[2], false).root, new TeXFormula(tp, args[1], false).root, 5, 0.5f, true, false));
    }

    public static final Atom accentset_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new AccentedAtom(new TeXFormula(tp, args[2], false).root, new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom underaccent_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new UnderOverAtom(new TeXFormula(tp, args[2], false).root, new TeXFormula(tp, args[1], false).root, 5, 0.3f, true, false);
    }

    public static final Atom undertilde_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        return new UnderOverAtom(atom, new AccentedAtom(new PhantomAtom(atom, true, false, false), "widetilde"), 5, 0.3f, true, false);
    }

    public static final Atom boldsymbol_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new BoldAtom(new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom mathrm_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new RomanAtom(new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom rm_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new RomanAtom(new TeXFormula(tp, tp.getOverArgument(), null, false, tp.isIgnoreWhiteSpace()).root);
    }

    public static final Atom mathbf_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new BoldAtom(new RomanAtom(new TeXFormula(tp, args[1], false).root));
    }

    public static final Atom bf_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new BoldAtom(new RomanAtom(new TeXFormula(tp, tp.getOverArgument(), null, false, tp.isIgnoreWhiteSpace()).root));
    }

    public static final Atom mathtt_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TtAtom(new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom tt_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TtAtom(new TeXFormula(tp, tp.getOverArgument(), null, false, tp.isIgnoreWhiteSpace()).root);
    }

    public static final Atom mathit_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new ItAtom(new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom it_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new ItAtom(new TeXFormula(tp, tp.getOverArgument(), null, false, tp.isIgnoreWhiteSpace()).root);
    }

    public static final Atom mathsf_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new SsAtom(new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom sf_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new SsAtom(new TeXFormula(tp, tp.getOverArgument(), null, false, tp.isIgnoreWhiteSpace()).root);
    }

    public static final Atom LaTeX_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new LaTeXAtom();
    }

    public static final Atom GeoGebra_macro(final TeXParser tp, final String[] args) throws ParseException {
        TeXFormula teXFormula = new TeXFormula("\\mathbb{G}\\mathsf{e}");
        teXFormula.add(new GeoGebraLogoAtom());
        teXFormula.add("\\mathsf{Gebra}");
        return new ColorAtom(teXFormula.root, (Integer) null, Integer.valueOf(Color.argb(255, 102, 102, 102)));
    }

    public static final Atom hphantom_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new PhantomAtom(new TeXFormula(tp, args[1], false).root, true, false, false);
    }

    public static final Atom vphantom_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new PhantomAtom(new TeXFormula(tp, args[1], false).root, false, true, true);
    }

    public static final Atom phantom_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new PhantomAtom(new TeXFormula(tp, args[1], false).root, true, true, true);
    }

    public static final Atom big_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        return !(atom instanceof SymbolAtom) ? atom : new BigDelimiterAtom((SymbolAtom) atom, 1);
    }

    public static final Atom Big_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        return !(atom instanceof SymbolAtom) ? atom : new BigDelimiterAtom((SymbolAtom) atom, 2);
    }

    public static final Atom bigg_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        return !(atom instanceof SymbolAtom) ? atom : new BigDelimiterAtom((SymbolAtom) atom, 3);
    }

    public static final Atom Bigg_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        return !(atom instanceof SymbolAtom) ? atom : new BigDelimiterAtom((SymbolAtom) atom, 4);
    }

    public static final Atom bigl_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        if (!(atom instanceof SymbolAtom)) {
            return atom;
        }
        BigDelimiterAtom bigDelimiterAtom = new BigDelimiterAtom((SymbolAtom) atom, 1);
        bigDelimiterAtom.type = 4;
        return bigDelimiterAtom;
    }

    public static final Atom Bigl_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        if (!(atom instanceof SymbolAtom)) {
            return atom;
        }
        BigDelimiterAtom bigDelimiterAtom = new BigDelimiterAtom((SymbolAtom) atom, 2);
        bigDelimiterAtom.type = 4;
        return bigDelimiterAtom;
    }

    public static final Atom biggl_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        if (!(atom instanceof SymbolAtom)) {
            return atom;
        }
        BigDelimiterAtom bigDelimiterAtom = new BigDelimiterAtom((SymbolAtom) atom, 3);
        bigDelimiterAtom.type = 4;
        return bigDelimiterAtom;
    }

    public static final Atom Biggl_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        if (!(atom instanceof SymbolAtom)) {
            return atom;
        }
        BigDelimiterAtom bigDelimiterAtom = new BigDelimiterAtom((SymbolAtom) atom, 4);
        bigDelimiterAtom.type = 4;
        return bigDelimiterAtom;
    }

    public static final Atom bigr_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        if (!(atom instanceof SymbolAtom)) {
            return atom;
        }
        BigDelimiterAtom bigDelimiterAtom = new BigDelimiterAtom((SymbolAtom) atom, 1);
        bigDelimiterAtom.type = 5;
        return bigDelimiterAtom;
    }

    public static final Atom Bigr_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        if (!(atom instanceof SymbolAtom)) {
            return atom;
        }
        BigDelimiterAtom bigDelimiterAtom = new BigDelimiterAtom((SymbolAtom) atom, 2);
        bigDelimiterAtom.type = 5;
        return bigDelimiterAtom;
    }

    public static final Atom biggr_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        if (!(atom instanceof SymbolAtom)) {
            return atom;
        }
        BigDelimiterAtom bigDelimiterAtom = new BigDelimiterAtom((SymbolAtom) atom, 3);
        bigDelimiterAtom.type = 5;
        return bigDelimiterAtom;
    }

    public static final Atom Biggr_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[1], false).root;
        if (!(atom instanceof SymbolAtom)) {
            return atom;
        }
        BigDelimiterAtom bigDelimiterAtom = new BigDelimiterAtom((SymbolAtom) atom, 4);
        bigDelimiterAtom.type = 5;
        return bigDelimiterAtom;
    }

    public static final Atom displaystyle_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new StyleAtom(0, new TeXFormula(tp, tp.getOverArgument(), false).root);
    }

    public static final Atom scriptstyle_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new StyleAtom(4, new TeXFormula(tp, tp.getOverArgument(), false).root);
    }

    public static final Atom textstyle_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new StyleAtom(2, new TeXFormula(tp, tp.getOverArgument(), false).root);
    }

    public static final Atom scriptscriptstyle_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new StyleAtom(6, new TeXFormula(tp, tp.getOverArgument(), false).root);
    }

    public static final Atom rotatebox_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new RotateAtom(new TeXFormula(tp, args[2]).root, args[1] == null ? 0.0d : Double.parseDouble(args[1]), args[3]);
    }

    public static final Atom reflectbox_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new ReflectAtom(new TeXFormula(tp, args[1]).root);
    }

    public static final Atom scalebox_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new ScaleAtom(new TeXFormula(tp, args[2]).root, Double.parseDouble(args[1]), args[3] == null ? Double.parseDouble(args[1]) : Double.parseDouble(args[3]));
    }

    public static final Atom resizebox_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atom = new TeXFormula(tp, args[3]).root;
        boolean z = true;
        String str = args[1];
        String str2 = args[2];
        if (!args[1].equals("!") && !args[2].equals("!")) {
            z = false;
        }
        return new ResizeAtom(atom, str, str2, z);
    }

    public static final Atom raisebox_macro(final TeXParser tp, final String[] args) throws ParseException {
        float[] length = SpaceAtom.getLength(args[1]);
        if (length.length == 1) {
            throw new ParseException("Error in getting raise in \\raisebox command !");
        }
        float[] length2 = SpaceAtom.getLength(args[3]);
        float[] length3 = SpaceAtom.getLength(args[4]);
        if (length2.length == 1 || length2[1] == 0.0f) {
            length2 = new float[]{-1.0f, 0.0f};
        }
        if (length3.length == 1 || length3[1] == 0.0f) {
            length3 = new float[]{-1.0f, 0.0f};
        }
        return new RaiseAtom(new TeXFormula(tp, args[2]).root, (int) length[0], length[1], (int) length2[0], length2[1], (int) length3[0], length3[1]);
    }

    public static final Atom shadowbox_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new ShadowAtom(new TeXFormula(tp, args[1]).root);
    }

    public static final Atom ovalbox_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new OvalAtom(new TeXFormula(tp, args[1]).root);
    }

    public static final Atom doublebox_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new DoubleFramedAtom(new TeXFormula(tp, args[1]).root);
    }

    public static final Atom definecolor_macro(final TeXParser tp, final String[] args) throws ParseException {
        int iRgb;
        if ("gray".equals(args[2])) {
            int i = (int) (Float.parseFloat(args[3]) * 255.0f);
            iRgb = Color.rgb(i, i, i);
        } else if ("rgb".equals(args[2])) {
            StringTokenizer stringTokenizer = new StringTokenizer(args[3], ";,");
            if (stringTokenizer.countTokens() != 3) {
                throw new ParseException("The color definition must have three components !");
            }
            iRgb = Color.rgb((int) (Float.parseFloat(stringTokenizer.nextToken().trim()) * 255.0f), (int) (Float.parseFloat(stringTokenizer.nextToken().trim()) * 255.0f), (int) (Float.parseFloat(stringTokenizer.nextToken().trim()) * 255.0f));
        } else if ("cmyk".equals(args[2])) {
            StringTokenizer stringTokenizer2 = new StringTokenizer(args[3], ",;");
            if (stringTokenizer2.countTokens() != 4) {
                throw new ParseException("The color definition must have four components !");
            }
            float[] fArr = new float[4];
            for (int i2 = 0; i2 < 4; i2++) {
                fArr[i2] = Float.parseFloat(stringTokenizer2.nextToken().trim());
            }
            float f = (1.0f - fArr[3]) * 255.0f;
            iRgb = Color.rgb((int) ((1.0f - fArr[0]) * f), (int) ((1.0f - fArr[1]) * f), (int) (f * (1.0f - fArr[2])));
        } else {
            throw new ParseException("The color model is incorrect !");
        }
        ColorAtom.Colors.put(args[1], Integer.valueOf(iRgb));
        return null;
    }

    public static final Atom fgcolor_macro(final TeXParser tp, final String[] args) throws ParseException {
        try {
            return new ColorAtom(new TeXFormula(tp, args[2]).root, (Integer) null, Integer.valueOf(ColorAtom.getColor(args[1])));
        } catch (NumberFormatException e) {
            throw new ParseException(e.toString());
        }
    }

    public static final Atom bgcolor_macro(final TeXParser tp, final String[] args) throws ParseException {
        try {
            return new ColorAtom(new TeXFormula(tp, args[2]).root, Integer.valueOf(ColorAtom.getColor(args[1])), (Integer) null);
        } catch (NumberFormatException e) {
            throw new ParseException(e.toString());
        }
    }

    public static final Atom textcolor_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new ColorAtom(new TeXFormula(tp, args[2]).root, (Integer) null, Integer.valueOf(ColorAtom.getColor(args[1])));
    }

    public static final Atom colorbox_macro(final TeXParser tp, final String[] args) throws ParseException {
        Integer numValueOf = Integer.valueOf(ColorAtom.getColor(args[1]));
        return new FBoxAtom(new TeXFormula(tp, args[2]).root, numValueOf, numValueOf);
    }

    public static final Atom fcolorbox_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new FBoxAtom(new TeXFormula(tp, args[3]).root, Integer.valueOf(ColorAtom.getColor(args[2])), Integer.valueOf(ColorAtom.getColor(args[1])));
    }

    public static final Atom cong_macro(final TeXParser tp, final String[] args) throws ParseException {
        VRowAtom vRowAtom = new VRowAtom(SymbolAtom.get("equals"));
        vRowAtom.add(new SpaceAtom(5, 0.0f, 1.5f, 0.0f));
        vRowAtom.add(SymbolAtom.get(LatexConstant._Sim));
        vRowAtom.setRaise(5, -1.0f);
        return new TypedAtom(3, 3, vRowAtom);
    }

    public static final Atom doteq_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(3, 3, new UnderOverAtom(SymbolAtom.get("equals"), SymbolAtom.get("ldotp"), 5, 3.7f, false, true));
    }

    public static final Atom jlmDynamic_macro(final TeXParser tp, final String[] args) throws ParseException {
        if (DynamicAtom.hasAnExternalConverterFactory()) {
            return new DynamicAtom(args[1], args[2]);
        }
        throw new ParseException("No ExternalConverterFactory set !");
    }

    public static final Atom jlmExternalFont_macro(final TeXParser tp, final String[] args) throws ParseException {
        JavaFontRenderingBox.setFont(args[1]);
        return null;
    }

    public static final Atom jlmText_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new JavaFontRenderingAtom(args[1], 0);
    }

    public static final Atom jlmTextit_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new JavaFontRenderingAtom(args[1], 2);
    }

    public static final Atom jlmTextbf_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new JavaFontRenderingAtom(args[1], 1);
    }

    public static final Atom jlmTextitbf_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new JavaFontRenderingAtom(args[1], 3);
    }

    public static final Atom DeclareMathSizes_macro(final TeXParser tp, final String[] args) throws ParseException {
        DefaultTeXFont.setMathSizes(Float.parseFloat(args[1]), Float.parseFloat(args[2]), Float.parseFloat(args[3]), Float.parseFloat(args[4]));
        return null;
    }

    public static final Atom magnification_macro(final TeXParser tp, final String[] args) throws ParseException {
        DefaultTeXFont.setMagnification(Float.parseFloat(args[1]));
        return null;
    }

    public static final Atom hline_macro(final TeXParser tp, final String[] args) throws ParseException {
        if (!tp.isArrayMode()) {
            throw new ParseException("The macro \\hline is only available in array mode !");
        }
        return new HlineAtom();
    }

    public static final Atom size_macros(final TeXParser tp, final String[] args) throws ParseException {
        float f = 1.0f;
        if ("tiny".equals(args[0])) {
            f = 0.5f;
        } else if ("scriptsize".equals(args[0])) {
            f = 0.7f;
        } else if ("footnotesize".equals(args[0])) {
            f = 0.8f;
        } else if ("small".equals(args[0])) {
            f = 0.9f;
        } else if (!"normalsize".equals(args[0])) {
            if ("large".equals(args[0])) {
                f = 1.2f;
            } else if ("Large".equals(args[0])) {
                f = 1.4f;
            } else if ("LARGE".equals(args[0])) {
                f = 1.8f;
            } else if ("huge".equals(args[0])) {
                f = 2.0f;
            } else if ("Huge".equals(args[0])) {
                f = 2.5f;
            }
        }
        return new MonoScaleAtom(new TeXFormula(tp, tp.getOverArgument(), null, false, tp.isIgnoreWhiteSpace()).root, f);
    }

    public static final Atom jlatexmathcumsup_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new CumulativeScriptsAtom(tp.getLastAtom(), null, new TeXFormula(tp, args[1]).root);
    }

    public static final Atom jlatexmathcumsub_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new CumulativeScriptsAtom(tp.getLastAtom(), new TeXFormula(tp, args[1]).root, null);
    }

    public static final Atom dotminus_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(2, 2, new UnderOverAtom(SymbolAtom.get("minus"), SymbolAtom.get("normaldot"), 5, -3.3f, false, true));
    }

    public static final Atom ratio_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(3, 3, new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true));
    }

    public static final Atom geoprop_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(SymbolAtom.get("normaldot"));
        rowAtom.add(new SpaceAtom(5, 4.0f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get("normaldot"));
        return new TypedAtom(3, 3, new UnderOverAtom(SymbolAtom.get("minus"), rowAtom, 5, -3.4f, false, rowAtom, 5, -3.4f, false));
    }

    public static final Atom minuscolon_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(SymbolAtom.get("minus"));
        rowAtom.add(new SpaceAtom(0, -0.095f, 0.0f, 0.0f));
        rowAtom.add(new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom minuscoloncolon_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(SymbolAtom.get("minus"));
        rowAtom.add(new SpaceAtom(0, -0.095f, 0.0f, 0.0f));
        UnderOverAtom underOverAtom = new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true);
        rowAtom.add(underOverAtom);
        rowAtom.add(underOverAtom);
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom simcolon_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(SymbolAtom.get(LatexConstant._Sim));
        rowAtom.add(new SpaceAtom(0, -0.095f, 0.0f, 0.0f));
        rowAtom.add(new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom simcoloncolon_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(SymbolAtom.get(LatexConstant._Sim));
        rowAtom.add(new SpaceAtom(0, -0.095f, 0.0f, 0.0f));
        UnderOverAtom underOverAtom = new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true);
        rowAtom.add(underOverAtom);
        rowAtom.add(underOverAtom);
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom approxcolon_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(SymbolAtom.get(LatexConstant._Approx));
        rowAtom.add(new SpaceAtom(0, -0.095f, 0.0f, 0.0f));
        rowAtom.add(new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom approxcoloncolon_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(SymbolAtom.get(LatexConstant._Approx));
        rowAtom.add(new SpaceAtom(0, -0.095f, 0.0f, 0.0f));
        UnderOverAtom underOverAtom = new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true);
        rowAtom.add(underOverAtom);
        rowAtom.add(underOverAtom);
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom equalscolon_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(SymbolAtom.get("equals"));
        rowAtom.add(new SpaceAtom(0, -0.095f, 0.0f, 0.0f));
        rowAtom.add(new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom equalscoloncolon_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(SymbolAtom.get("equals"));
        rowAtom.add(new SpaceAtom(0, -0.095f, 0.0f, 0.0f));
        UnderOverAtom underOverAtom = new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true);
        rowAtom.add(underOverAtom);
        rowAtom.add(underOverAtom);
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom colonminus_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true));
        rowAtom.add(new SpaceAtom(0, -0.32f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get("minus"));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom coloncolonminus_macro(final TeXParser tp, final String[] args) throws ParseException {
        UnderOverAtom underOverAtom = new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true);
        RowAtom rowAtom = new RowAtom(underOverAtom);
        rowAtom.add(underOverAtom);
        rowAtom.add(new SpaceAtom(0, -0.32f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get("minus"));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom colonequals_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true));
        rowAtom.add(new SpaceAtom(0, -0.32f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get("equals"));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom coloncolonequals_macro(final TeXParser tp, final String[] args) throws ParseException {
        UnderOverAtom underOverAtom = new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true);
        RowAtom rowAtom = new RowAtom(underOverAtom);
        rowAtom.add(underOverAtom);
        rowAtom.add(new SpaceAtom(0, -0.32f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get("equals"));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom coloncolon_macro(final TeXParser tp, final String[] args) throws ParseException {
        UnderOverAtom underOverAtom = new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true);
        RowAtom rowAtom = new RowAtom(underOverAtom);
        rowAtom.add(underOverAtom);
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom colonsim_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true));
        rowAtom.add(new SpaceAtom(0, -0.32f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get(LatexConstant._Sim));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom coloncolonsim_macro(final TeXParser tp, final String[] args) throws ParseException {
        UnderOverAtom underOverAtom = new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true);
        RowAtom rowAtom = new RowAtom(underOverAtom);
        rowAtom.add(underOverAtom);
        rowAtom.add(new SpaceAtom(0, -0.32f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get(LatexConstant._Sim));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom colonapprox_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true));
        rowAtom.add(new SpaceAtom(0, -0.32f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get(LatexConstant._Approx));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom coloncolonapprox_macro(final TeXParser tp, final String[] args) throws ParseException {
        UnderOverAtom underOverAtom = new UnderOverAtom(SymbolAtom.get("normaldot"), SymbolAtom.get("normaldot"), 5, 5.2f, false, true);
        RowAtom rowAtom = new RowAtom(underOverAtom);
        rowAtom.add(underOverAtom);
        rowAtom.add(new SpaceAtom(0, -0.32f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get(LatexConstant._Approx));
        return new TypedAtom(3, 3, rowAtom);
    }

    public static final Atom smallfrowneq_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TypedAtom(3, 3, new UnderOverAtom(SymbolAtom.get("equals"), SymbolAtom.get("smallfrown"), 5, -2.0f, true, true));
    }

    public static final Atom hstrok_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(new SpaceAtom(1, -0.1f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get("bar"));
        VRowAtom vRowAtom = new VRowAtom(new LapedAtom(rowAtom, 'r'));
        vRowAtom.setRaise(1, -0.1f);
        RowAtom rowAtom2 = new RowAtom(vRowAtom);
        rowAtom2.add(new RomanAtom(new CharAtom(Barcode128.START_B, tp.formula.textStyle)));
        return rowAtom2;
    }

    public static final Atom Hstrok_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(new SpaceAtom(1, 0.28f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get("textendash"));
        VRowAtom vRowAtom = new VRowAtom(new LapedAtom(rowAtom, 'r'));
        vRowAtom.setRaise(1, 0.55f);
        RowAtom rowAtom2 = new RowAtom(vRowAtom);
        rowAtom2.add(new RomanAtom(new CharAtom('H', tp.formula.textStyle)));
        return rowAtom2;
    }

    public static final Atom dstrok_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(new SpaceAtom(1, 0.25f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get("bar"));
        VRowAtom vRowAtom = new VRowAtom(new LapedAtom(rowAtom, 'r'));
        vRowAtom.setRaise(1, -0.1f);
        RowAtom rowAtom2 = new RowAtom(vRowAtom);
        rowAtom2.add(new RomanAtom(new CharAtom(Barcode128.CODE_AC_TO_B, tp.formula.textStyle)));
        return rowAtom2;
    }

    public static final Atom Dstrok_macro(final TeXParser tp, final String[] args) throws ParseException {
        RowAtom rowAtom = new RowAtom(new SpaceAtom(1, -0.1f, 0.0f, 0.0f));
        rowAtom.add(SymbolAtom.get("bar"));
        VRowAtom vRowAtom = new VRowAtom(new LapedAtom(rowAtom, 'r'));
        vRowAtom.setRaise(1, -0.55f);
        RowAtom rowAtom2 = new RowAtom(vRowAtom);
        rowAtom2.add(new RomanAtom(new CharAtom('D', tp.formula.textStyle)));
        return rowAtom2;
    }

    public static final Atom kern_macro(final TeXParser tp, final String[] args) throws ParseException {
        float[] length = SpaceAtom.getLength(args[1]);
        if (length.length == 1) {
            throw new ParseException("Error in getting kern in \\kern command !");
        }
        return new SpaceAtom((int) length[0], length[1], 0.0f, 0.0f);
    }

    public static final Atom char_macro(final TeXParser tp, final String[] args) throws ParseException {
        String strSubstring = args[1];
        int i = 16;
        if (strSubstring.startsWith("0x") || strSubstring.startsWith("0X")) {
            strSubstring = strSubstring.substring(2);
        } else if (strSubstring.startsWith("x") || strSubstring.startsWith("X")) {
            strSubstring = strSubstring.substring(1);
        } else if (strSubstring.startsWith(LatexConstant.Num_0)) {
            strSubstring = strSubstring.substring(1);
            i = 8;
        } else {
            i = 10;
        }
        return tp.convertCharacter((char) Integer.parseInt(strSubstring, i), true);
    }

    public static final Atom T_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new RotateAtom(new TeXFormula(tp, args[1]).root, 180.0d, "origin=cc");
    }

    public static final Atom romannumeral_macro(final TeXParser tp, final String[] args) throws ParseException {
        int[] iArr = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] strArr = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        int i = Integer.parseInt(args[1].trim());
        String lowerCase = "";
        for (int i2 = 0; i2 < 13; i2++) {
            while (i >= iArr[i2]) {
                lowerCase = lowerCase + strArr[i2];
                i -= iArr[i2];
            }
        }
        if (args[0].charAt(0) == 'r') {
            lowerCase = lowerCase.toLowerCase();
        }
        return new TeXFormula(lowerCase, false).root;
    }

    public static final Atom textcircled_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new TextCircledAtom(new RomanAtom(new TeXFormula(tp, args[1]).root));
    }

    public static final Atom textsc_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new SmallCapAtom(new TeXFormula(tp, args[1], false).root);
    }

    public static final Atom sc_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new SmallCapAtom(new TeXFormula(tp, tp.getOverArgument(), null, false, tp.isIgnoreWhiteSpace()).root);
    }

    public static final Atom quad_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new SpaceAtom(0, 1.0f, 0.0f, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:4:0x000f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Atom muskip_macros(final TeXParser tp, final String[] args) throws ParseException {
        int i = 0;
        if (args[0].equals(LatexConstant.COMMA)) {
            i = 1;
        } else if (args[0].equals(LatexConstant.Colon)) {
            i = 2;
        } else if (args[0].equals(";")) {
            i = 3;
        } else if (args[0].equals("thinspace")) {
            i = 1;
        } else if (args[0].equals("medspace")) {
            i = 2;
        } else if (args[0].equals("thickspace")) {
            i = 3;
        } else if (args[0].equals("!") || args[0].equals("negthinspace")) {
            i = -1;
        } else if (args[0].equals("negmedspace")) {
            i = -2;
        } else if (args[0].equals("negthickspace")) {
            i = -3;
        }
        return new SpaceAtom(i);
    }

    public static final Atom surd_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new VCenteredAtom(SymbolAtom.get("surdsign"));
    }

    public static final Atom int_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atomClone = SymbolAtom.get("int").m421clone();
        atomClone.type_limits = 1;
        return atomClone;
    }

    public static final Atom oint_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atomClone = SymbolAtom.get("oint").m421clone();
        atomClone.type_limits = 1;
        return atomClone;
    }

    public static final Atom iint_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atomClone = SymbolAtom.get("int").m421clone();
        atomClone.type_limits = 1;
        RowAtom rowAtom = new RowAtom(atomClone);
        rowAtom.add(new SpaceAtom(5, -6.0f, 0.0f, 0.0f));
        rowAtom.add(atomClone);
        rowAtom.lookAtLastAtom = true;
        return new TypedAtom(1, 1, rowAtom);
    }

    public static final Atom iiint_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atomClone = SymbolAtom.get("int").m421clone();
        atomClone.type_limits = 1;
        RowAtom rowAtom = new RowAtom(atomClone);
        rowAtom.add(new SpaceAtom(5, -6.0f, 0.0f, 0.0f));
        rowAtom.add(atomClone);
        rowAtom.add(new SpaceAtom(5, -6.0f, 0.0f, 0.0f));
        rowAtom.add(atomClone);
        rowAtom.lookAtLastAtom = true;
        return new TypedAtom(1, 1, rowAtom);
    }

    public static final Atom iiiint_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atomClone = SymbolAtom.get("int").m421clone();
        atomClone.type_limits = 1;
        RowAtom rowAtom = new RowAtom(atomClone);
        rowAtom.add(new SpaceAtom(5, -6.0f, 0.0f, 0.0f));
        rowAtom.add(atomClone);
        rowAtom.add(new SpaceAtom(5, -6.0f, 0.0f, 0.0f));
        rowAtom.add(atomClone);
        rowAtom.add(new SpaceAtom(5, -6.0f, 0.0f, 0.0f));
        rowAtom.add(atomClone);
        rowAtom.lookAtLastAtom = true;
        return new TypedAtom(1, 1, rowAtom);
    }

    public static final Atom idotsint_macro(final TeXParser tp, final String[] args) throws ParseException {
        Atom atomClone = SymbolAtom.get("int").m421clone();
        atomClone.type_limits = 1;
        RowAtom rowAtom = new RowAtom(atomClone);
        rowAtom.add(new SpaceAtom(5, -1.0f, 0.0f, 0.0f));
        SymbolAtom symbolAtom = SymbolAtom.get("cdotp");
        RowAtom rowAtom2 = new RowAtom(symbolAtom);
        rowAtom2.add(symbolAtom);
        rowAtom2.add(symbolAtom);
        rowAtom.add(new TypedAtom(7, 7, rowAtom2));
        rowAtom.add(new SpaceAtom(5, -1.0f, 0.0f, 0.0f));
        rowAtom.add(atomClone);
        rowAtom.lookAtLastAtom = true;
        return new TypedAtom(1, 1, rowAtom);
    }

    public static final Atom lmoustache_macro(final TeXParser tp, final String[] args) throws ParseException {
        BigDelimiterAtom bigDelimiterAtom = new BigDelimiterAtom((SymbolAtom) SymbolAtom.get("lmoustache").m421clone(), 1);
        bigDelimiterAtom.type = 4;
        return bigDelimiterAtom;
    }

    public static final Atom rmoustache_macro(final TeXParser tp, final String[] args) throws ParseException {
        BigDelimiterAtom bigDelimiterAtom = new BigDelimiterAtom((SymbolAtom) SymbolAtom.get("rmoustache").m421clone(), 1);
        bigDelimiterAtom.type = 5;
        return bigDelimiterAtom;
    }

    public static final Atom insertBreakMark_macro(final TeXParser tp, final String[] args) throws ParseException {
        return new BreakMarkAtom();
    }

    public static final Atom jlmXML_macro(final TeXParser tp, final String[] args) throws ParseException {
        Map<String, String> map = tp.formula.jlmXMLMap;
        String strSubstring = args[1];
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int iIndexOf = strSubstring.indexOf("$");
            if (iIndexOf != -1) {
                if (iIndexOf < strSubstring.length() - 1) {
                    int i = iIndexOf;
                    do {
                        i++;
                        if (i >= strSubstring.length()) {
                            break;
                        }
                    } while (Character.isLetter(strSubstring.charAt(i)));
                    String str = map.get(strSubstring.substring(iIndexOf + 1, i));
                    if (str != null) {
                        stringBuffer.append(strSubstring.substring(0, iIndexOf));
                        stringBuffer.append(str);
                    } else {
                        stringBuffer.append(strSubstring.substring(0, i));
                    }
                    strSubstring = strSubstring.substring(i);
                } else {
                    stringBuffer.append(strSubstring);
                    strSubstring = "";
                }
            } else {
                stringBuffer.append(strSubstring);
                return new TeXFormula(tp, stringBuffer.toString()).root;
            }
        }
    }
}
