package com.tianshaokai.jlatexmath.core;

import com.mohen.edu.main.note.NoteItem;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import org.apache.commons.text.lookup.StringLookupFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes2.dex */
public class GlueSettingsParser {
    private static final String RESOURCE_NAME = "GlueSettings.xml";
    private Glue[] glueTypes;
    private Element root;
    private final Map<String, Integer> typeMappings = new HashMap();
    private final Map<String, Integer> glueTypeMappings = new HashMap();
    private final Map<String, Integer> styleMappings = new HashMap();

    public GlueSettingsParser() throws ResourceParseException {
        try {
            setTypeMappings();
            setStyleMappings();
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setIgnoringElementContentWhitespace(true);
            documentBuilderFactoryNewInstance.setIgnoringComments(true);
            this.root = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(AjLatexMath.getAssetManager().open(RESOURCE_NAME)).getDocumentElement();
            parseGlueTypes();
        } catch (Exception e) {
            throw new XMLResourceParseException(RESOURCE_NAME, e);
        }
    }

    private void setStyleMappings() {
        this.styleMappings.put("display", 0);
        this.styleMappings.put("text", 1);
        this.styleMappings.put(StringLookupFactory.KEY_SCRIPT, 2);
        this.styleMappings.put("script_script", 3);
    }

    private void parseGlueTypes() throws ResourceParseException {
        int i;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        Element element = (Element) this.root.getElementsByTagName("GlueTypes").item(0);
        int i3 = -1;
        if (element != null) {
            NodeList elementsByTagName = element.getElementsByTagName("GlueType");
            i = 0;
            for (int i4 = 0; i4 < elementsByTagName.getLength(); i4++) {
                Element element2 = (Element) elementsByTagName.item(i4);
                String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("name", element2);
                Glue glueCreateGlue = createGlue(element2, attrValueAndCheckIfNotNull);
                if (attrValueAndCheckIfNotNull.equalsIgnoreCase(NoteItem._NOTE_DEFAULT_NAME)) {
                    i3 = i;
                }
                arrayList.add(glueCreateGlue);
                i++;
            }
        } else {
            i = 0;
        }
        if (i3 < 0) {
            arrayList.add(new Glue(0.0f, 0.0f, 0.0f, NoteItem._NOTE_DEFAULT_NAME));
            i3 = i;
        }
        Glue[] glueArr = (Glue[]) arrayList.toArray(new Glue[arrayList.size()]);
        this.glueTypes = glueArr;
        if (i3 > 0) {
            Glue glue = glueArr[i3];
            glueArr[i3] = glueArr[0];
            glueArr[0] = glue;
        }
        while (true) {
            Glue[] glueArr2 = this.glueTypes;
            if (i2 >= glueArr2.length) {
                return;
            }
            this.glueTypeMappings.put(glueArr2[i2].getName(), Integer.valueOf(i2));
            i2++;
        }
    }

    private Glue createGlue(Element type, String name) throws ResourceParseException {
        String[] strArr = {"space", "stretch", "shrink"};
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            double d = 0.0d;
            String attribute = null;
            try {
                attribute = type.getAttribute(strArr[i]);
                if (!attribute.equals("")) {
                    d = Double.parseDouble(attribute);
                }
                fArr[i] = (float) d;
            } catch (NumberFormatException unused) {
                throw new XMLResourceParseException(RESOURCE_NAME, "GlueType", strArr[i], "has an invalid real value '" + attribute + "'!");
            }
        }
        return new Glue(fArr[0], fArr[1], fArr[2], name);
    }

    private void setTypeMappings() {
        this.typeMappings.put("ord", 0);
        this.typeMappings.put("op", 1);
        this.typeMappings.put("bin", 2);
        this.typeMappings.put("rel", 3);
        this.typeMappings.put(AbstractCircuitBreaker.PROPERTY_NAME, 4);
        this.typeMappings.put("close", 5);
        this.typeMappings.put("punct", 6);
        this.typeMappings.put("inner", 7);
    }

    public Glue[] getGlueTypes() {
        return this.glueTypes;
    }

    public int[][][] createGlueTable() throws ResourceParseException {
        int size = this.typeMappings.size();
        int i = 0;
        int[][][] iArr = (int[][][]) Array.newInstance((Class<?>) int.class, size, size, this.styleMappings.size());
        Element element = (Element) this.root.getElementsByTagName("GlueTable").item(0);
        if (element != null) {
            NodeList elementsByTagName = element.getElementsByTagName("Glue");
            int i2 = 0;
            while (i2 < elementsByTagName.getLength()) {
                Element element2 = (Element) elementsByTagName.item(i2);
                String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("lefttype", element2);
                String attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("righttype", element2);
                String attrValueAndCheckIfNotNull3 = getAttrValueAndCheckIfNotNull("gluetype", element2);
                NodeList elementsByTagName2 = element2.getElementsByTagName("Style");
                int i3 = i;
                while (i3 < elementsByTagName2.getLength()) {
                    String attrValueAndCheckIfNotNull4 = getAttrValueAndCheckIfNotNull("name", (Element) elementsByTagName2.item(i3));
                    NodeList nodeList = elementsByTagName;
                    Integer num = this.typeMappings.get(attrValueAndCheckIfNotNull);
                    NodeList nodeList2 = elementsByTagName2;
                    Integer num2 = this.typeMappings.get(attrValueAndCheckIfNotNull2);
                    int i4 = i2;
                    Integer num3 = this.styleMappings.get(attrValueAndCheckIfNotNull4);
                    int i5 = i3;
                    Integer num4 = this.glueTypeMappings.get(attrValueAndCheckIfNotNull3);
                    checkMapping(num, "Glue", "lefttype", attrValueAndCheckIfNotNull);
                    checkMapping(num2, "Glue", "righttype", attrValueAndCheckIfNotNull2);
                    checkMapping(num4, "Glue", "gluetype", attrValueAndCheckIfNotNull3);
                    checkMapping(num3, "Style", "name", attrValueAndCheckIfNotNull4);
                    iArr[num.intValue()][num2.intValue()][num3.intValue()] = num4.intValue();
                    i3 = i5 + 1;
                    elementsByTagName = nodeList;
                    elementsByTagName2 = nodeList2;
                    i2 = i4;
                }
                i2++;
                i = 0;
            }
        }
        return iArr;
    }

    private static void checkMapping(Object val, String elementName, String attrName, String attrValue) throws ResourceParseException {
        if (val == null) {
            throw new XMLResourceParseException(RESOURCE_NAME, elementName, attrName, "has an unknown value '" + attrValue + "'!");
        }
    }

    private static String getAttrValueAndCheckIfNotNull(String attrName, Element element) throws ResourceParseException {
        String attribute = element.getAttribute(attrName);
        if (attribute.equals("")) {
            throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), attrName, null);
        }
        return attribute;
    }
}
