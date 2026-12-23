package com.tianshaokai.jlatexmath.core;

import java.io.IOException;
import java.io.InputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes2.dex */
public class TeXFormulaSettingsParser {
    public static final String CHARTODEL_MAPPING_EL = "Map";
    public static final String RESOURCE_NAME = "TeXFormulaSettings.xml";
    private Element root;

    public TeXFormulaSettingsParser() throws IOException, ResourceParseException {
        this(AjLatexMath.getAssetManager().open(RESOURCE_NAME), RESOURCE_NAME);
    }

    public TeXFormulaSettingsParser(InputStream file, String name) throws IOException, ResourceParseException {
        try {
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setIgnoringElementContentWhitespace(true);
            documentBuilderFactoryNewInstance.setIgnoringComments(true);
            this.root = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(file).getDocumentElement();
            file.close();
        } catch (Exception e) {
            throw new XMLResourceParseException(name, e);
        }
    }

    public void parseSymbolToFormulaMappings(String[] mappings, String[] textMappings) throws ResourceParseException {
        Element element = (Element) this.root.getElementsByTagName("CharacterToFormulaMappings").item(0);
        if (element != null) {
            addFormulaToMap(element.getElementsByTagName(CHARTODEL_MAPPING_EL), mappings, textMappings);
        }
    }

    public void parseSymbolMappings(String[] mappings, String[] textMappings) throws ResourceParseException {
        Element element = (Element) this.root.getElementsByTagName("CharacterToSymbolMappings").item(0);
        if (element != null) {
            addToMap(element.getElementsByTagName(CHARTODEL_MAPPING_EL), mappings, textMappings);
        }
    }

    private static void addToMap(NodeList mapList, String[] tableMath, String[] tableText) throws ResourceParseException {
        for (int i = 0; i < mapList.getLength(); i++) {
            Element element = (Element) mapList.item(i);
            String attribute = element.getAttribute("char");
            String attribute2 = element.getAttribute("symbol");
            String attribute3 = element.getAttribute("text");
            if (attribute.equals("")) {
                throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), "char", null);
            }
            if (attribute2.equals("")) {
                throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), "symbol", null);
            }
            if (attribute.length() == 1) {
                tableMath[attribute.charAt(0)] = attribute2;
                if (tableText != null && !attribute3.equals("")) {
                    tableText[attribute.charAt(0)] = attribute3;
                }
            } else {
                throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), "char", "must have a value that contains exactly 1 character!");
            }
        }
    }

    private static void addFormulaToMap(NodeList mapList, String[] tableMath, String[] tableText) throws ResourceParseException {
        for (int i = 0; i < mapList.getLength(); i++) {
            Element element = (Element) mapList.item(i);
            String attribute = element.getAttribute("char");
            String attribute2 = element.getAttribute("formula");
            String attribute3 = element.getAttribute("text");
            if (attribute.equals("")) {
                throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), "char", null);
            }
            if (attribute2.equals("")) {
                throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), "formula", null);
            }
            if (attribute.length() == 1) {
                tableMath[attribute.charAt(0)] = attribute2;
                if (tableText != null && !attribute3.equals("")) {
                    tableText[attribute.charAt(0)] = attribute3;
                }
            } else {
                throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), "char", "must have a value that contains exactly 1 character!");
            }
        }
    }
}
