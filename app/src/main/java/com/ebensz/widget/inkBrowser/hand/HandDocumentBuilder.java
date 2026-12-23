package com.ebensz.widget.inkBrowser.hand;

import android.util.Log;
import com.ebensz.widget.inkBrowser.dom.ByteArrayValue;
import com.ebensz.widget.inkBrowser.dom.CharArrayValue;
import com.ebensz.widget.inkBrowser.dom.Document;
import com.ebensz.widget.inkBrowser.dom.DocumentBuilder;
import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.FloatArrayValue;
import com.ebensz.widget.inkBrowser.dom.FloatValue;
import com.ebensz.widget.inkBrowser.dom.IntArrayValue;
import com.ebensz.widget.inkBrowser.dom.IntValue;
import com.ebensz.widget.inkBrowser.dom.Node;
import com.ebensz.widget.inkBrowser.dom.Value;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.Map;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class HandDocumentBuilder extends DocumentBuilder {
    public static final boolean DEBUG = false;
    public static final String TAG = "HandDocumentBuilder";
    public static final boolean WRITE_IMAGE_TO_LOCAL = false;
    private int __ImgeCnt = 0;
    private Document mOldDocument;
    private HandParser mParser;
    private HandSerializer mSerializer;

    static {
        System.loadLibrary("handparser");
    }

    public static void printArribute(int i, Value value) {
        String str;
        int valueType;
        switch (i) {
            case 1:
                str = "ATTRIBUTE_TRANSFORM";
                break;
            case 2:
            default:
                str = LatexConstant.Bracket_Left + i + LatexConstant.Bracket_Right;
                break;
            case 3:
                str = "ATTRIBUTE_SVG_RECT";
                break;
            case 4:
                str = "ATTRIBUTE_STROKE_WIDTH";
                break;
            case 5:
                str = "ATTRIBUTE_STROKE_COLOR";
                break;
            case 6:
                str = "ATTRIBUTE_PAINT_STYLE";
                break;
            case 7:
                str = "ATTRIBUTE_PATH_DATA";
                break;
            case 8:
                str = "ATTRIBUTE_STROKE_DATA";
                break;
            case 9:
                str = "ATTRIBUTE_STROKE_STYLE";
                break;
            case 10:
                str = "ATTRIBUTE_IMAGE_SOURCE";
                break;
            case 11:
                str = "ATTRIBUTE_TEXT_RECT";
                break;
            case 12:
                str = "ATTRIBUTE_FONT_NAME";
                break;
            case 13:
                str = "ATTRIBUTE_FONT_SIZE";
                break;
            case 14:
                str = "ATTRIBUTE_FONT_STYLE";
                break;
            case 15:
                str = "ATTRIBUTE_TEXT_SPACE_MULT";
                break;
            case 16:
                str = "ATTRIBUTE_TEXT_SPACE_ADD";
                break;
            case 17:
                str = "ATTRIBUTE_TEXT_LINES_OFFSET";
                break;
            case 18:
                str = "ATTRIBUTE_TEXT_LINES_LBOTTOM";
                break;
            case 19:
                str = "ATTRIBUTE_TEXT_SOURCE";
                break;
        }
        String str2 = null;
        String str3 = "";
        if (value != null && (valueType = value.getValueType()) != 0) {
            if (valueType == 14) {
                float[] floatArrayValue = value.getFloatArrayValue();
                if (floatArrayValue != null) {
                    for (float f : floatArrayValue) {
                        str3 = String.valueOf(str3) + f + LatexConstant.COMMA;
                    }
                }
            } else if (valueType != 9) {
                str2 = valueType != 10 ? str3 : new String(value.getCharArrayValue());
            } else {
                str2 = "byte len: " + value.getByteArrayValue().length;
            }
        }
        Log.d(TAG, "      attribute name= " + str + ", value=[" + str2 + LatexConstant.Bracket_Right);
    }

    @Override // com.ebensz.widget.inkBrowser.dom.DocumentBuilder
    public Document newDocument() {
        return new HandDocumentImpl();
    }

    @Override // com.ebensz.widget.inkBrowser.dom.DocumentBuilder
    public Document parse(byte[] bArr) throws SAXException {
        HandParser handParser = this.mParser;
        if (handParser == null) {
            handParser = new HandParser();
            this.mParser = handParser;
        }
        Document documentNewDocument = newDocument();
        handParser.setInput(bArr);
        this.__ImgeCnt = 0;
        int eventType = handParser.getEventType();
        Element elementCreateElement = null;
        while (eventType != 2 && eventType != 6) {
            if (eventType == 3) {
                int name = handParser.getName();
                if (elementCreateElement == null) {
                    elementCreateElement = documentNewDocument.createElement(name);
                    documentNewDocument.appendChild(elementCreateElement);
                } else {
                    Element elementCreateElement2 = documentNewDocument.createElement(name);
                    elementCreateElement.appendChild(elementCreateElement2);
                    elementCreateElement = elementCreateElement2;
                }
            } else if (eventType == 5) {
                int name2 = handParser.getName();
                switch (name2) {
                    case 1:
                    case 3:
                    case 11:
                    case 18:
                        FloatArrayValue floatArrayValue = new FloatArrayValue();
                        floatArrayValue.setFloatArrayValue(handParser.getFloatArrayValue());
                        elementCreateElement.setAttribute(name2, floatArrayValue);
                        break;
                    case 2:
                    case 12:
                        Log.i(TAG, "Unknown attribute " + name2);
                        break;
                    case 4:
                    case 13:
                    case 15:
                    case 16:
                        FloatValue floatValue = new FloatValue();
                        floatValue.setFloatValue(handParser.getFloatValue());
                        elementCreateElement.setAttribute(name2, floatValue);
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 14:
                        IntValue intValue = new IntValue();
                        intValue.setIntValue(handParser.getIntValue());
                        elementCreateElement.setAttribute(name2, intValue);
                        break;
                    case 10:
                        ByteArrayValue byteArrayValue = new ByteArrayValue();
                        byteArrayValue.setByteArrayValue(handParser.getByteArrayValue());
                        elementCreateElement.setAttribute(name2, byteArrayValue);
                        break;
                    case 17:
                        IntArrayValue intArrayValue = new IntArrayValue();
                        intArrayValue.setIntArrayValue(handParser.getIntArrayValue());
                        elementCreateElement.setAttribute(name2, intArrayValue);
                        break;
                    case 19:
                        CharArrayValue charArrayValue = new CharArrayValue();
                        short[] shortArrayValue = handParser.getShortArrayValue();
                        int length = shortArrayValue.length;
                        char[] cArr = new char[length];
                        for (int i = 0; i < length; i++) {
                            cArr[i] = (char) shortArrayValue[i];
                        }
                        charArrayValue.setCharArrayValue(cArr);
                        elementCreateElement.setAttribute(name2, charArrayValue);
                        break;
                    default:
                        throw new SAXException("Unknown attribute " + name2);
                }
            } else if (eventType != 4) {
                continue;
            } else {
                int name3 = handParser.getName();
                if (name3 != elementCreateElement.getLocalName()) {
                    throw new SAXException("Unmatched tag " + name3 + LatexConstant.Parenthesis_Left + elementCreateElement.getLocalName() + "expected)");
                }
                try {
                    ((HandElementImpl) elementCreateElement).setStorageIndex(this.mParser.getStorageIndex());
                    elementCreateElement = (Element) elementCreateElement.getParentNode();
                } catch (ClassCastException unused) {
                    elementCreateElement = null;
                }
            }
            eventType = handParser.next();
        }
        if (eventType != 2) {
            throw new SAXException("Unknown error");
        }
        this.mOldDocument = documentNewDocument;
        return documentNewDocument;
    }

    public void setImageBuffer(byte[] bArr) {
        HandParser handParser = this.mParser;
        if (handParser == null) {
            handParser = new HandParser();
            this.mParser = handParser;
        }
        if (bArr != null) {
            handParser.setImageBuffer(bArr);
        }
    }

    public void setTextBuffer(String str) {
        HandParser handParser = this.mParser;
        if (handParser == null) {
            handParser = new HandParser();
            this.mParser = handParser;
        }
        if (str != null) {
            handParser.setText(str);
        }
    }

    public static void printDocument(Document document) {
        Log.i(TAG, "start print Document");
        printNode(document.getFirstChild(), "  ");
        Log.i(TAG, "end  print Document");
    }

    private static void printNode(Node node, String str) {
        if (node instanceof HandElementImpl) {
            HandElementImpl handElementImpl = (HandElementImpl) node;
            Log.i(TAG, String.valueOf(str) + "name=" + handElementImpl.getLocalName() + ",index=" + handElementImpl.getStorageIndex());
            for (Node firstChild = handElementImpl.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                printNode(firstChild, String.valueOf(str) + "   ");
            }
        }
    }

    @Override // com.ebensz.widget.inkBrowser.dom.DocumentBuilder
    public byte[] write(Document document) {
        HandSerializer handSerializer = this.mSerializer;
        if (handSerializer == null) {
            this.mSerializer = new HandSerializer(this.mParser);
        } else if (document != this.mOldDocument) {
            handSerializer.reset();
        }
        this.mOldDocument = document;
        this.mSerializer.startDocument();
        this.__ImgeCnt = 0;
        writeNode(document.getDocumentElement());
        this.mSerializer.endDocument();
        return this.mSerializer.getBuffer();
    }

    public byte[] getImageBuffer() {
        return this.mSerializer.getImageBuffer();
    }

    public String getTextBuffer() {
        return this.mSerializer.getText();
    }

    public void writeNode(Node node) {
        if (node instanceof HandElementImpl) {
            HandElementImpl handElementImpl = (HandElementImpl) node;
            int localName = handElementImpl.getLocalName();
            int storageIndex = handElementImpl.getStorageIndex();
            if (storageIndex != -1) {
                this.mSerializer.copyNode(storageIndex);
                return;
            }
            this.mSerializer.startTag(localName);
            for (Map.Entry<Integer, Value> entry : handElementImpl.getAttributes().entrySet()) {
                int iIntValue = entry.getKey().intValue();
                Value value = entry.getValue();
                switch (iIntValue) {
                    case 1:
                    case 3:
                    case 11:
                    case 18:
                        this.mSerializer.attribute(iIntValue, value.getFloatArrayValue());
                        break;
                    case 2:
                    case 12:
                        Log.i(TAG, "Unknown attribute " + iIntValue);
                        break;
                    case 4:
                    case 13:
                    case 15:
                    case 16:
                        this.mSerializer.attribute(iIntValue, value.getFloatValue());
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 14:
                        this.mSerializer.attribute(iIntValue, value.getIntValue());
                        break;
                    case 10:
                        this.mSerializer.attribute(iIntValue, value.getByteArrayValue());
                        break;
                    case 17:
                        this.mSerializer.attribute(iIntValue, value.getIntArrayValue());
                        break;
                    case 19:
                        char[] charArrayValue = value.getCharArrayValue();
                        int length = charArrayValue.length;
                        short[] sArr = new short[length];
                        for (int i = 0; i < length; i++) {
                            sArr[i] = (short) charArrayValue[i];
                        }
                        this.mSerializer.attribute(iIntValue, sArr);
                        break;
                    default:
                        Log.e(TAG, "Unknown attribute " + iIntValue);
                        break;
                }
            }
            for (Node firstChild = handElementImpl.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                writeNode(firstChild);
            }
            handElementImpl.setStorageIndex(this.mSerializer.getStorageIndex());
            this.mSerializer.endTag(localName);
        }
    }
}
