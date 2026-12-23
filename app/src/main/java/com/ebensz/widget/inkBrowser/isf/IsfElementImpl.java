package com.ebensz.widget.inkBrowser.isf;

import android.graphics.Path;
import android.graphics.Stroke;
import com.ebensz.widget.inkBrowser.bridge.SVGUtilities;
import com.ebensz.widget.inkBrowser.dom.FloatArrayValue;
import com.ebensz.widget.inkBrowser.dom.FloatValue;
import com.ebensz.widget.inkBrowser.dom.IntValue;
import com.ebensz.widget.inkBrowser.dom.Value;
import com.ebensz.widget.inkBrowser.domImpl.DocumentImpl;
import com.ebensz.widget.inkBrowser.domImpl.ElementImpl;
import com.ebensz.widget.inkBrowser.domImpl.Parser;
import org.w3c.dom.DOMException;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class IsfElementImpl extends ElementImpl {
    private static ISFParser mParser;
    private static ISFSerializer mSerializer;
    private boolean mDirty;
    private int mPathData;
    private int mStrokeData;
    private Strokes mStrokes;

    public IsfElementImpl(DocumentImpl documentImpl, int i) {
        super(documentImpl, i);
    }

    public void setStrokes(Strokes strokes) throws SAXException {
        this.mStrokes = strokes;
        if (strokes.mColor != -16777216) {
            setAttribute(5, SVGUtilities.convertInt(strokes.mColor));
        }
        if (strokes.mOutlinePath != null) {
            if (this.mPathData == 0) {
                this.mPathData = Stroke.newPathData();
            }
            Stroke.getPathData(strokes.mOutlinePath, this.mPathData);
            setAttribute(7, SVGUtilities.convertInt(this.mPathData));
        } else if (strokes.mISFData == null) {
            throw new RuntimeException("null stroke");
        }
        if (strokes.mISFData != null) {
            setISFData(strokes.mISFData);
            int i = this.mStrokeData;
            if (i != 0) {
                Parser.releasePathData(i);
            }
            this.mStrokeData = SVGUtilities.convertInt(getAttribute(8), 0);
        }
        this.mDirty = false;
    }

    public Strokes getStrokes() {
        if (this.mDirty) {
            if (this.mStrokes == null) {
                this.mStrokes = new Strokes();
            }
            if (this.mStrokes.mOutlinePath == null) {
                this.mStrokes.mOutlinePath = new Path();
            }
            this.mStrokes.mColor = SVGUtilities.convertInt(getAttribute(5), -16777216);
            int iConvertInt = SVGUtilities.convertInt(getAttribute(7), 0);
            if (iConvertInt != 0) {
                Stroke.setPathData(this.mStrokes.mOutlinePath, iConvertInt);
            }
            this.mStrokes.mISFData = getISFData();
        }
        return this.mStrokes;
    }

    private byte[] getISFData() {
        ISFSerializer iSFSerializer = mSerializer;
        if (iSFSerializer == null) {
            mSerializer = new ISFSerializer();
        } else {
            iSFSerializer.reset();
        }
        mSerializer.startDocument();
        mSerializer.startTag(33);
        mSerializer.attribute(4, SVGUtilities.convertFloat(getAttribute(4), 1.0f));
        Value attribute = getAttribute(1);
        if (attribute != null) {
            mSerializer.attribute(1, attribute.getFloatArrayValue());
        }
        int iConvertInt = SVGUtilities.convertInt(getAttribute(8), 0);
        if (iConvertInt != 0) {
            mSerializer.attribute(8, iConvertInt);
        }
        mSerializer.endTag(33);
        mSerializer.endDocument();
        return mSerializer.getBuffer();
    }

    private void setISFData(byte[] bArr) throws SAXException {
        ISFParser iSFParser = mParser;
        if (iSFParser == null) {
            mParser = new ISFParser();
        } else {
            iSFParser.reset();
        }
        mParser.setInput(bArr);
        for (int eventType = mParser.getEventType(); eventType != 2 && eventType != 6; eventType = mParser.next()) {
            if (eventType == 5) {
                int name = mParser.getName();
                if (name == 1) {
                    FloatArrayValue floatArrayValue = new FloatArrayValue();
                    floatArrayValue.setFloatArrayValue(mParser.getFloatArrayValue());
                    setAttribute(name, floatArrayValue);
                } else if (name == 8) {
                    IntValue intValue = new IntValue();
                    intValue.setIntValue(mParser.getIntValue());
                    setAttribute(name, intValue);
                } else if (name == 4) {
                    FloatValue floatValue = new FloatValue();
                    floatValue.setFloatValue(mParser.getFloatValue());
                    setAttribute(name, floatValue);
                } else {
                    if (name != 5) {
                        throw new SAXException("Unknown attribute " + name);
                    }
                    IntValue intValue2 = new IntValue();
                    intValue2.setIntValue(mParser.getIntValue());
                    setAttribute(name, intValue2);
                }
            }
        }
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.ElementImpl, com.ebensz.widget.inkBrowser.dom.Element
    public void setAttribute(int i, Value value) throws DOMException {
        super.setAttribute(i, value);
        this.mDirty = true;
    }

    protected void finalize() throws Throwable {
        int i = this.mPathData;
        if (i != 0) {
            Stroke.releasePathData(i);
        }
        int i2 = this.mStrokeData;
        if (i2 != 0) {
            Parser.releasePathData(i2);
        }
    }
}
