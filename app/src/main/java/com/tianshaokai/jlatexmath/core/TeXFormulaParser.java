package com.tianshaokai.jlatexmath.core;

import android.graphics.Color;
import com.itextpdf.text.pdf.PdfBoolean;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes2.dex */
public class TeXFormulaParser {
    private static final String ARG_OBJ_ATTR = "formula";
    private static final String ARG_VAL_ATTR = "value";
    private static final int COMMAND = 0;
    private static final String RETURN_EL = "Return";
    private static final int TEXFORMULA = 1;
    private static Map<String, Class<?>> classMappings;
    private final Map<String, ActionParser> actionParsers;
    private final Map<String, ArgumentValueParser> argValueParsers;
    private final Element formula;
    private final String formulaName;
    private Object result;
    private final Map<String, MacroInfo> tempCommands;
    private final Map<String, TeXFormula> tempFormulas;
    private int type;

    private interface ActionParser {
        void parse(Element el) throws ResourceParseException;
    }

    private interface ArgumentValueParser {
        Object parseValue(String value, String type) throws ResourceParseException;
    }

    private class MethodInvocationParser implements ActionParser {
        MethodInvocationParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ActionParser
        public void parse(Element el) throws ResourceParseException {
            String attrValueAndCheckIfNotNull = TeXFormulaParser.getAttrValueAndCheckIfNotNull("name", el);
            String attrValueAndCheckIfNotNull2 = TeXFormulaParser.getAttrValueAndCheckIfNotNull(TeXFormulaParser.ARG_OBJ_ATTR, el);
            Object obj = TeXFormulaParser.this.tempFormulas.get(attrValueAndCheckIfNotNull2);
            if (obj == null) {
                throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, "Argument", TeXFormulaParser.ARG_OBJ_ATTR, "has an unknown temporary TeXFormula name as value : '" + attrValueAndCheckIfNotNull2 + "'!");
            }
            NodeList elementsByTagName = el.getElementsByTagName("Argument");
            try {
                TeXFormula.class.getMethod(attrValueAndCheckIfNotNull, TeXFormulaParser.getArgumentClasses(elementsByTagName)).invoke((TeXFormula) obj, TeXFormulaParser.this.getArgumentValues(elementsByTagName));
            } catch (Exception e) {
                throw new XMLResourceParseException("Error invoking the method '" + attrValueAndCheckIfNotNull + "' on the temporary TeXFormula '" + attrValueAndCheckIfNotNull2 + "' while constructing the predefined TeXFormula '" + TeXFormulaParser.this.formulaName + "'!\n" + e.toString());
            }
        }
    }

    private class CreateTeXFormulaParser implements ActionParser {
        CreateTeXFormulaParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ActionParser
        public void parse(Element el) throws ResourceParseException {
            String attrValueAndCheckIfNotNull = TeXFormulaParser.getAttrValueAndCheckIfNotNull("name", el);
            NodeList elementsByTagName = el.getElementsByTagName("Argument");
            try {
                TeXFormulaParser.this.tempFormulas.put(attrValueAndCheckIfNotNull, (TeXFormula) TeXFormula.class.getConstructor(TeXFormulaParser.getArgumentClasses(elementsByTagName)).newInstance(TeXFormulaParser.this.getArgumentValues(elementsByTagName)));
            } catch (Exception e) {
                throw new XMLResourceParseException("Error creating the temporary TeXFormula '" + attrValueAndCheckIfNotNull + "' while constructing the predefined TeXFormula '" + TeXFormulaParser.this.formulaName + "'!\n" + e.toString());
            }
        }
    }

    private class CreateCommandParser implements ActionParser {
        CreateCommandParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ActionParser
        public void parse(Element el) throws ResourceParseException {
            String attrValueAndCheckIfNotNull = TeXFormulaParser.getAttrValueAndCheckIfNotNull("name", el);
            NodeList elementsByTagName = el.getElementsByTagName("Argument");
            Class[] argumentClasses = TeXFormulaParser.getArgumentClasses(elementsByTagName);
            Object[] argumentValues = TeXFormulaParser.this.getArgumentValues(elementsByTagName);
            try {
                TeXFormulaParser.this.tempCommands.put(attrValueAndCheckIfNotNull, (MacroInfo) MacroInfo.class.getConstructor(argumentClasses).newInstance(argumentValues));
            } catch (IllegalArgumentException unused) {
                String str = "IllegalArgumentException:\nClassLoader to load this class (TeXFormulaParser): " + getClass().getClassLoader() + StringUtils.f779LF;
                for (Class cls : argumentClasses) {
                    str = str + "Created class: " + cls + " loaded with the ClassLoader: " + cls.getClassLoader() + StringUtils.f779LF;
                }
                for (Object obj : argumentValues) {
                    str = str + "Created object: " + obj + StringUtils.f779LF;
                }
                throw new XMLResourceParseException("Error creating the temporary command '" + attrValueAndCheckIfNotNull + "' while constructing the predefined command '" + TeXFormulaParser.this.formulaName + "'!\n" + str);
            } catch (Exception e) {
                throw new XMLResourceParseException("Error creating the temporary command '" + attrValueAndCheckIfNotNull + "' while constructing the predefined command '" + TeXFormulaParser.this.formulaName + "'!\n" + e.toString());
            }
        }
    }

    private class FloatValueParser implements ArgumentValueParser {
        FloatValueParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ArgumentValueParser
        public Object parseValue(String value, String type) throws ResourceParseException {
            TeXFormulaParser.checkNullValue(value, type);
            try {
                return new Float(Float.parseFloat(value));
            } catch (NumberFormatException e) {
                throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, "Argument", "value", "has an invalid '" + type + "'-value : '" + value + "'!", e);
            }
        }
    }

    private class CharValueParser implements ArgumentValueParser {
        CharValueParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ArgumentValueParser
        public Object parseValue(String value, String type) throws ResourceParseException {
            TeXFormulaParser.checkNullValue(value, type);
            if (value.length() == 1) {
                return new Character(value.charAt(0));
            }
            throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, "Argument", "value", "must have a value that consists of exactly 1 character!");
        }
    }

    private class BooleanValueParser implements ArgumentValueParser {
        BooleanValueParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ArgumentValueParser
        public Object parseValue(String value, String type) throws ResourceParseException {
            TeXFormulaParser.checkNullValue(value, type);
            if (PdfBoolean.TRUE.equals(value)) {
                return Boolean.TRUE;
            }
            if (PdfBoolean.FALSE.equals(value)) {
                return Boolean.FALSE;
            }
            throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, "Argument", "value", "has an invalid '" + type + "'-value : '" + value + "'!");
        }
    }

    private class IntValueParser implements ArgumentValueParser {
        IntValueParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ArgumentValueParser
        public Object parseValue(String value, String type) throws ResourceParseException {
            TeXFormulaParser.checkNullValue(value, type);
            try {
                return new Float(Integer.parseInt(value));
            } catch (NumberFormatException e) {
                throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, "Argument", "value", "has an invalid '" + type + "'-value : '" + value + "'!", e);
            }
        }
    }

    private class ReturnParser implements ActionParser {
        ReturnParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ActionParser
        public void parse(Element el) throws ResourceParseException {
            String attrValueAndCheckIfNotNull = TeXFormulaParser.getAttrValueAndCheckIfNotNull("name", el);
            Object obj = TeXFormulaParser.this.type == 0 ? TeXFormulaParser.this.tempCommands.get(attrValueAndCheckIfNotNull) : TeXFormulaParser.this.tempFormulas.get(attrValueAndCheckIfNotNull);
            if (obj != null) {
                TeXFormulaParser.this.result = obj;
                return;
            }
            throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, TeXFormulaParser.RETURN_EL, "name", "contains an unknown temporary TeXFormula variable name '" + attrValueAndCheckIfNotNull + "' for the predefined TeXFormula '" + TeXFormulaParser.this.formulaName + "'!");
        }
    }

    private class StringValueParser implements ArgumentValueParser {
        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ArgumentValueParser
        public Object parseValue(String value, String type) throws ResourceParseException {
            return value;
        }

        StringValueParser() {
        }
    }

    private class TeXFormulaValueParser implements ArgumentValueParser {
        TeXFormulaValueParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ArgumentValueParser
        public Object parseValue(String value, String type) throws ResourceParseException {
            if (value == null) {
                return null;
            }
            Object obj = TeXFormulaParser.this.tempFormulas.get(value);
            if (obj == null) {
                throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, "Argument", "value", "has an unknown temporary TeXFormula name as value : '" + value + "'!");
            }
            return (TeXFormula) obj;
        }
    }

    private class TeXConstantsValueParser implements ArgumentValueParser {
        TeXConstantsValueParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ArgumentValueParser
        public Object parseValue(String value, String type) throws ResourceParseException {
            TeXFormulaParser.checkNullValue(value, type);
            try {
                return Integer.valueOf(TeXConstants.class.getDeclaredField(value).getInt(null));
            } catch (Exception e) {
                throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, "Argument", "value", "has an unknown constant name as value : '" + value + "'!", e);
            }
        }
    }

    private class ColorConstantValueParser implements ArgumentValueParser {
        ColorConstantValueParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.TeXFormulaParser.ArgumentValueParser
        public Object parseValue(String value, String type) throws ResourceParseException {
            TeXFormulaParser.checkNullValue(value, type);
            try {
                return Color.class.getDeclaredField(value).get(null);
            } catch (Exception e) {
                throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, "Argument", "value", "has an unknown color constant name as value : '" + value + "'!", e);
            }
        }
    }

    static {
        HashMap map = new HashMap();
        classMappings = map;
        map.put("TeXConstants", Integer.TYPE);
        classMappings.put("TeXFormula", TeXFormula.class);
        classMappings.put("String", String.class);
        classMappings.put("float", Float.TYPE);
        classMappings.put("int", Integer.TYPE);
        classMappings.put("boolean", Boolean.TYPE);
        classMappings.put("char", Character.TYPE);
        classMappings.put("ColorConstant", Color.class);
    }

    public TeXFormulaParser(String str, Element element, String str2) {
        HashMap map = new HashMap();
        this.argValueParsers = map;
        HashMap map2 = new HashMap();
        this.actionParsers = map2;
        this.tempFormulas = new HashMap();
        this.tempCommands = new HashMap();
        this.result = new Object();
        this.formulaName = str;
        this.formula = element;
        this.type = !"Command".equals(str2) ? 1 : 0;
        if ("Command".equals(str2)) {
            map2.put("CreateCommand", new CreateCommandParser());
        } else {
            map2.put("CreateTeXFormula", new CreateTeXFormulaParser());
        }
        map2.put("MethodInvocation", new MethodInvocationParser());
        map2.put(RETURN_EL, new ReturnParser());
        map.put("TeXConstants", new TeXConstantsValueParser());
        map.put("TeXFormula", new TeXFormulaValueParser());
        map.put("String", new StringValueParser());
        map.put("float", new FloatValueParser());
        map.put("int", new IntValueParser());
        map.put("boolean", new BooleanValueParser());
        map.put("char", new CharValueParser());
        map.put("ColorConstant", new ColorConstantValueParser());
    }

    public Object parse() throws ResourceParseException {
        NodeList childNodes = this.formula.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() != 3) {
                Element element = (Element) nodeItem;
                ActionParser actionParser = this.actionParsers.get(element.getTagName());
                if (actionParser != null) {
                    actionParser.parse(element);
                }
            }
        }
        return this.result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] getArgumentValues(NodeList args) {
        Object[] objArr = new Object[args.getLength()];
        int i = 0;
        for (int i2 = 0; i2 < args.getLength(); i2++) {
            Element element = (Element) args.item(i2);
            String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("type", element);
            objArr[i] = this.argValueParsers.get(attrValueAndCheckIfNotNull).parseValue(element.getAttribute("value"), attrValueAndCheckIfNotNull);
            i++;
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Class[] getArgumentClasses(NodeList args) throws ResourceParseException {
        Class[] clsArr = new Class[args.getLength()];
        int i = 0;
        for (int i2 = 0; i2 < args.getLength(); i2++) {
            Class<?> cls = classMappings.get(getAttrValueAndCheckIfNotNull("type", (Element) args.item(i2)));
            if (cls == null) {
                throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, "Argument", "type", "has an invalid class name value!");
            }
            clsArr[i] = cls;
            i++;
        }
        return clsArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkNullValue(String value, String type) throws ResourceParseException {
        if (value.equals("")) {
            throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, "Argument", "value", "is required for an argument of type '" + type + "'!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getAttrValueAndCheckIfNotNull(String attrName, Element element) throws ResourceParseException {
        String attribute = element.getAttribute(attrName);
        if (attribute.equals("")) {
            throw new XMLResourceParseException(PredefinedTeXFormulaParser.RESOURCE_NAME, element.getTagName(), attrName, null);
        }
        return attribute;
    }
}
