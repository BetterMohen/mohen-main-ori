package com.itextpdf.text;

/* JADX INFO: loaded from: classes.dex */
public class ZapfDingbatsList extends List {

    /* JADX INFO: renamed from: zn */
    protected int f214zn;

    public ZapfDingbatsList(int i) {
        super(true);
        this.f214zn = i;
        this.symbol.setFont(FontFactory.getFont("ZapfDingbats", this.symbol.getFont().getSize(), 0));
        this.postSymbol = " ";
    }

    public ZapfDingbatsList(int i, int i2) {
        super(true, i2);
        this.f214zn = i;
        this.symbol.setFont(FontFactory.getFont("ZapfDingbats", this.symbol.getFont().getSize(), 0));
        this.postSymbol = " ";
    }

    public ZapfDingbatsList(int i, int i2, BaseColor baseColor) {
        super(true, i2);
        this.f214zn = i;
        this.symbol.setFont(FontFactory.getFont("ZapfDingbats", this.symbol.getFont().getSize(), 0, baseColor));
        this.postSymbol = " ";
    }

    public void setDingbatColor(BaseColor baseColor) {
        this.symbol.setFont(FontFactory.getFont("ZapfDingbats", this.symbol.getFont().getSize(), 0, baseColor));
    }

    public void setCharNumber(int i) {
        this.f214zn = i;
    }

    public int getCharNumber() {
        return this.f214zn;
    }

    @Override // com.itextpdf.text.List, com.itextpdf.text.TextElementArray
    public boolean add(Element element) {
        if (element instanceof ListItem) {
            ListItem listItem = (ListItem) element;
            Chunk chunk = new Chunk(this.preSymbol, this.symbol.getFont());
            chunk.setAttributes(this.symbol.getAttributes());
            chunk.append(String.valueOf((char) this.f214zn));
            chunk.append(this.postSymbol);
            listItem.setListSymbol(chunk);
            listItem.setIndentationLeft(this.symbolIndent, this.autoindent);
            listItem.setIndentationRight(0.0f);
            this.list.add(listItem);
            return false;
        }
        if (!(element instanceof List)) {
            return false;
        }
        List list = (List) element;
        list.setIndentationLeft(list.getIndentationLeft() + this.symbolIndent);
        this.first--;
        return this.list.add(list);
    }

    @Override // com.itextpdf.text.List
    public List cloneShallow() {
        ZapfDingbatsList zapfDingbatsList = new ZapfDingbatsList(this.f214zn);
        populateProperties(zapfDingbatsList);
        return zapfDingbatsList;
    }
}
