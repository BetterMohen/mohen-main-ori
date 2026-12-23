package com.itextpdf.text.pdf;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.Anchor;
import com.itextpdf.text.Annotation;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.List;
import com.itextpdf.text.ListItem;
import com.itextpdf.text.ListLabel;
import com.itextpdf.text.MarkedObject;
import com.itextpdf.text.MarkedSection;
import com.itextpdf.text.Meta;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.Section;
import com.itextpdf.text.TabSettings;
import com.itextpdf.text.TabStop;
import com.itextpdf.text.Version;
import com.itextpdf.text.api.WriterOperation;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.p006io.TempFileCache;
import com.itextpdf.text.pdf.collection.PdfCollection;
import com.itextpdf.text.pdf.draw.DrawInterface;
import com.itextpdf.text.pdf.interfaces.IAccessibleElement;
import com.itextpdf.text.pdf.internal.PdfAnnotationsImp;
import com.itextpdf.text.pdf.internal.PdfViewerPreferencesImp;
import com.itextpdf.text.xml.xmp.PdfProperties;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class PdfDocument extends Document {
    protected static final DecimalFormat SIXTEEN_DIGITS = new DecimalFormat("0000000000000000");
    static final String hangingPunctuation = ".,;:'";
    protected PdfDictionary additionalActions;
    PdfAnnotationsImp annotationsImp;
    private PdfBody body;
    protected PdfCollection collection;
    protected PdfOutline currentOutline;
    private TempFileCache externalCache;
    protected PdfContentByte graphics;
    int jsCounter;
    protected PdfString language;
    protected float nextMarginBottom;
    protected float nextMarginLeft;
    protected float nextMarginRight;
    protected float nextMarginTop;
    protected PdfAction openActionAction;
    protected String openActionName;
    protected PdfPageLabels pageLabels;
    protected PageResources pageResources;
    protected PdfOutline rootOutline;
    protected TabSettings tabSettings;
    protected PdfContentByte text;
    protected int textEmptySize;
    protected PdfWriter writer;
    private HashMap<AccessibleElementId, PdfStructureElement> structElements = new HashMap<>();
    private HashMap<AccessibleElementId, TempFileCache.ObjectPosition> externallyStoredStructElements = new HashMap<>();
    private HashMap<AccessibleElementId, AccessibleElementId> elementsParents = new HashMap<>();
    private boolean isToUseExternalCache = false;
    protected boolean openMCDocument = false;
    protected HashMap<Object, int[]> structParentIndices = new HashMap<>();
    protected HashMap<Object, Integer> markPoints = new HashMap<>();
    protected float leading = 0.0f;
    protected int alignment = 0;
    protected float currentHeight = 0.0f;
    protected boolean isSectionTitle = false;
    protected PdfAction anchorAction = null;
    private Stack<Float> leadingStack = new Stack<>();
    protected boolean firstPageEvent = true;
    protected PdfLine line = null;
    protected ArrayList<PdfLine> lines = new ArrayList<>();
    protected int lastElementType = -1;
    protected Indentation indentation = new Indentation();
    protected PdfInfo info = new PdfInfo();
    protected PdfViewerPreferencesImp viewerPreferences = new PdfViewerPreferencesImp();
    protected TreeMap<String, Destination> localDestinations = new TreeMap<>();
    protected HashMap<String, PdfObject> documentLevelJS = new HashMap<>();
    protected HashMap<String, PdfObject> documentFileAttachment = new HashMap<>();
    protected Rectangle nextPageSize = null;
    protected HashMap<String, PdfRectangle> thisBoxSize = new HashMap<>();
    protected HashMap<String, PdfRectangle> boxSize = new HashMap<>();
    private boolean pageEmpty = true;
    protected PdfDictionary pageAA = null;
    protected boolean strictImageSequence = false;
    protected float imageEnd = -1.0f;
    protected Image imageWait = null;
    private ArrayList<Element> floatingElements = new ArrayList<>();

    public static class Indentation {
        float indentLeft = 0.0f;
        float sectionIndentLeft = 0.0f;
        float listIndentLeft = 0.0f;
        float imageIndentLeft = 0.0f;
        float indentRight = 0.0f;
        float sectionIndentRight = 0.0f;
        float imageIndentRight = 0.0f;
        float indentTop = 0.0f;
        float indentBottom = 0.0f;
    }

    public static class PdfInfo extends PdfDictionary {
        PdfInfo() {
            addProducer();
            addCreationDate();
        }

        PdfInfo(String str, String str2, String str3) {
            this();
            addTitle(str2);
            addSubject(str3);
            addAuthor(str);
        }

        void addTitle(String str) {
            put(PdfName.TITLE, new PdfString(str, PdfObject.TEXT_UNICODE));
        }

        void addSubject(String str) {
            put(PdfName.SUBJECT, new PdfString(str, PdfObject.TEXT_UNICODE));
        }

        void addKeywords(String str) {
            put(PdfName.KEYWORDS, new PdfString(str, PdfObject.TEXT_UNICODE));
        }

        void addAuthor(String str) {
            put(PdfName.AUTHOR, new PdfString(str, PdfObject.TEXT_UNICODE));
        }

        void addCreator(String str) {
            put(PdfName.CREATOR, new PdfString(str, PdfObject.TEXT_UNICODE));
        }

        void addProducer() {
            put(PdfName.PRODUCER, new PdfString(Version.getInstance().getVersion()));
        }

        void addCreationDate() {
            PdfDate pdfDate = new PdfDate();
            put(PdfName.CREATIONDATE, pdfDate);
            put(PdfName.MODDATE, pdfDate);
        }

        void addkey(String str, String str2) {
            if (str.equals(PdfProperties.PRODUCER) || str.equals("CreationDate")) {
                return;
            }
            put(new PdfName(str), new PdfString(str2, PdfObject.TEXT_UNICODE));
        }
    }

    static class PdfCatalog extends PdfDictionary {
        PdfWriter writer;

        PdfCatalog(PdfIndirectReference pdfIndirectReference, PdfWriter pdfWriter) {
            super(CATALOG);
            this.writer = pdfWriter;
            put(PdfName.PAGES, pdfIndirectReference);
        }

        void addNames(TreeMap<String, Destination> treeMap, HashMap<String, PdfObject> map, HashMap<String, PdfObject> map2, PdfWriter pdfWriter) {
            if (treeMap.isEmpty() && map.isEmpty() && map2.isEmpty()) {
                return;
            }
            try {
                PdfDictionary pdfDictionary = new PdfDictionary();
                if (!treeMap.isEmpty()) {
                    HashMap map3 = new HashMap();
                    for (Map.Entry<String, Destination> entry : treeMap.entrySet()) {
                        String key = entry.getKey();
                        Destination value = entry.getValue();
                        if (value.destination != null) {
                            map3.put(key, value.reference);
                        }
                    }
                    if (map3.size() > 0) {
                        pdfDictionary.put(PdfName.DESTS, pdfWriter.addToBody(PdfNameTree.writeTree(map3, pdfWriter)).getIndirectReference());
                    }
                }
                if (!map.isEmpty()) {
                    pdfDictionary.put(PdfName.JAVASCRIPT, pdfWriter.addToBody(PdfNameTree.writeTree(map, pdfWriter)).getIndirectReference());
                }
                if (!map2.isEmpty()) {
                    pdfDictionary.put(PdfName.EMBEDDEDFILES, pdfWriter.addToBody(PdfNameTree.writeTree(map2, pdfWriter)).getIndirectReference());
                }
                if (pdfDictionary.size() > 0) {
                    put(PdfName.NAMES, pdfWriter.addToBody(pdfDictionary).getIndirectReference());
                }
            } catch (IOException e) {
                throw new ExceptionConverter(e);
            }
        }

        void setOpenAction(PdfAction pdfAction) {
            put(PdfName.OPENACTION, pdfAction);
        }

        void setAdditionalActions(PdfDictionary pdfDictionary) {
            try {
                put(PdfName.f286AA, this.writer.addToBody(pdfDictionary).getIndirectReference());
            } catch (Exception e) {
                throw new ExceptionConverter(e);
            }
        }
    }

    public PdfDocument() {
        addProducer();
        addCreationDate();
    }

    public void addWriter(PdfWriter pdfWriter) throws DocumentException {
        if (this.writer == null) {
            this.writer = pdfWriter;
            this.annotationsImp = new PdfAnnotationsImp(pdfWriter);
            return;
        }
        throw new DocumentException(MessageLocalization.getComposedMessage("you.can.only.add.a.writer.to.a.pdfdocument.once", new Object[0]));
    }

    public float getLeading() {
        return this.leading;
    }

    void setLeading(float f) {
        this.leading = f;
    }

    protected void pushLeading() {
        this.leadingStack.push(Float.valueOf(this.leading));
    }

    protected void popLeading() {
        this.leading = this.leadingStack.pop().floatValue();
        if (this.leadingStack.size() > 0) {
            this.leading = this.leadingStack.peek().floatValue();
        }
    }

    public TabSettings getTabSettings() {
        return this.tabSettings;
    }

    public void setTabSettings(TabSettings tabSettings) {
        this.tabSettings = tabSettings;
    }

    @Override // com.itextpdf.text.Document, com.itextpdf.text.ElementListener
    public boolean add(Element element) throws DocumentException {
        MarkedObject title;
        PdfWriter pdfWriter = this.writer;
        if (pdfWriter != null && pdfWriter.isPaused()) {
            return false;
        }
        try {
            if (element.type() != 37) {
                flushFloatingElements();
            }
            int iType = element.type();
            if (iType == 23) {
                PdfPTable pdfPTable = (PdfPTable) element;
                if (pdfPTable.size() > pdfPTable.getHeaderRows()) {
                    ensureNewLine();
                    flushLines();
                    addPTable(pdfPTable);
                    this.pageEmpty = false;
                    newLine();
                }
            } else if (iType == 50) {
                if ((element instanceof MarkedSection) && (title = ((MarkedSection) element).getTitle()) != null) {
                    title.process(this);
                }
                ((MarkedObject) element).process(this);
            } else if (iType == 55) {
                ((DrawInterface) element).draw(this.graphics, indentLeft(), indentBottom(), indentRight(), indentTop(), (indentTop() - this.currentHeight) - (this.leadingStack.size() > 0 ? this.leading : 0.0f));
                this.pageEmpty = false;
            } else if (iType == 666) {
                PdfWriter pdfWriter2 = this.writer;
                if (pdfWriter2 != null) {
                    ((WriterOperation) element).write(pdfWriter2, this);
                }
            } else if (iType == 29) {
                if (this.line == null) {
                    carriageReturn();
                }
                Annotation annotation = (Annotation) element;
                Rectangle rectangle = new Rectangle(0.0f, 0.0f);
                if (this.line != null) {
                    rectangle = new Rectangle(annotation.llx(indentRight() - this.line.widthLeft()), annotation.ury((indentTop() - this.currentHeight) - 20.0f), annotation.urx((indentRight() - this.line.widthLeft()) + 20.0f), annotation.lly(indentTop() - this.currentHeight));
                }
                this.annotationsImp.addPlainAnnotation(PdfAnnotationsImp.convertAnnotation(this.writer, annotation, rectangle));
                this.pageEmpty = false;
            } else if (iType != 30) {
                switch (iType) {
                    case 0:
                        this.info.addkey(((Meta) element).getName(), ((Meta) element).getContent());
                        break;
                    case 1:
                        this.info.addTitle(((Meta) element).getContent());
                        break;
                    case 2:
                        this.info.addSubject(((Meta) element).getContent());
                        break;
                    case 3:
                        this.info.addKeywords(((Meta) element).getContent());
                        break;
                    case 4:
                        this.info.addAuthor(((Meta) element).getContent());
                        break;
                    case 5:
                        this.info.addProducer();
                        break;
                    case 6:
                        this.info.addCreationDate();
                        break;
                    case 7:
                        this.info.addCreator(((Meta) element).getContent());
                        break;
                    case 8:
                        setLanguage(((Meta) element).getContent());
                        break;
                    default:
                        switch (iType) {
                            case 10:
                                if (this.line == null) {
                                    carriageReturn();
                                }
                                PdfChunk pdfChunk = new PdfChunk((Chunk) element, this.anchorAction, this.tabSettings);
                                while (true) {
                                    PdfChunk pdfChunkAdd = this.line.add(pdfChunk, this.leading);
                                    if (pdfChunkAdd != null) {
                                        carriageReturn();
                                        if (!pdfChunk.isNewlineSplit()) {
                                            pdfChunkAdd.trimFirstSpace();
                                        }
                                        pdfChunk = pdfChunkAdd;
                                    } else {
                                        this.pageEmpty = false;
                                        if (pdfChunk.isAttribute(Chunk.NEWPAGE)) {
                                            newPage();
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 11:
                                TabSettings tabSettings = this.tabSettings;
                                if (((Phrase) element).getTabSettings() != null) {
                                    this.tabSettings = ((Phrase) element).getTabSettings();
                                }
                                this.leading = ((Phrase) element).getTotalLeading();
                                pushLeading();
                                element.process(this);
                                this.tabSettings = tabSettings;
                                popLeading();
                                break;
                            case 12:
                                TabSettings tabSettings2 = this.tabSettings;
                                if (((Phrase) element).getTabSettings() != null) {
                                    this.tabSettings = ((Phrase) element).getTabSettings();
                                }
                                Paragraph paragraph = (Paragraph) element;
                                if (isTagged(this.writer)) {
                                    flushLines();
                                    this.text.openMCBlock(paragraph);
                                }
                                addSpacing(paragraph.getSpacingBefore(), this.leading, paragraph.getFont());
                                this.alignment = paragraph.getAlignment();
                                this.leading = paragraph.getTotalLeading();
                                pushLeading();
                                carriageReturn();
                                if (this.currentHeight + calculateLineHeight() > indentTop() - indentBottom()) {
                                    newPage();
                                }
                                this.indentation.indentLeft += paragraph.getIndentationLeft();
                                this.indentation.indentRight += paragraph.getIndentationRight();
                                carriageReturn();
                                PdfPageEvent pageEvent = this.writer.getPageEvent();
                                if (pageEvent != null && !this.isSectionTitle) {
                                    pageEvent.onParagraph(this.writer, this, indentTop() - this.currentHeight);
                                }
                                if (paragraph.getKeepTogether()) {
                                    carriageReturn();
                                    PdfPTable pdfPTable2 = new PdfPTable(1);
                                    pdfPTable2.setKeepTogether(paragraph.getKeepTogether());
                                    pdfPTable2.setWidthPercentage(100.0f);
                                    PdfPCell pdfPCell = new PdfPCell();
                                    pdfPCell.addElement(paragraph);
                                    pdfPCell.setBorder(0);
                                    pdfPCell.setPadding(0.0f);
                                    pdfPTable2.addCell(pdfPCell);
                                    this.indentation.indentLeft -= paragraph.getIndentationLeft();
                                    this.indentation.indentRight -= paragraph.getIndentationRight();
                                    add(pdfPTable2);
                                    this.indentation.indentLeft += paragraph.getIndentationLeft();
                                    this.indentation.indentRight += paragraph.getIndentationRight();
                                } else {
                                    this.line.setExtraIndent(paragraph.getFirstLineIndent());
                                    element.process(this);
                                    carriageReturn();
                                    addSpacing(paragraph.getSpacingAfter(), paragraph.getTotalLeading(), paragraph.getFont(), true);
                                }
                                if (pageEvent != null && !this.isSectionTitle) {
                                    pageEvent.onParagraphEnd(this.writer, this, indentTop() - this.currentHeight);
                                }
                                this.alignment = 0;
                                ArrayList<Element> arrayList = this.floatingElements;
                                if (arrayList != null && arrayList.size() != 0) {
                                    flushFloatingElements();
                                }
                                this.indentation.indentLeft -= paragraph.getIndentationLeft();
                                this.indentation.indentRight -= paragraph.getIndentationRight();
                                carriageReturn();
                                this.tabSettings = tabSettings2;
                                popLeading();
                                if (isTagged(this.writer)) {
                                    flushLines();
                                    this.text.closeMCBlock(paragraph);
                                }
                                break;
                            case 13:
                            case 16:
                                Section section = (Section) element;
                                PdfPageEvent pageEvent2 = this.writer.getPageEvent();
                                boolean z = section.isNotAddedYet() && section.getTitle() != null;
                                if (section.isTriggerNewPage()) {
                                    newPage();
                                }
                                if (z) {
                                    float fIndentTop = indentTop() - this.currentHeight;
                                    int rotation = this.pageSize.getRotation();
                                    if (rotation == 90 || rotation == 180) {
                                        fIndentTop = this.pageSize.getHeight() - fIndentTop;
                                    }
                                    PdfDestination pdfDestination = new PdfDestination(2, fIndentTop);
                                    while (this.currentOutline.level() >= section.getDepth()) {
                                        this.currentOutline = this.currentOutline.parent();
                                    }
                                    this.currentOutline = new PdfOutline(this.currentOutline, pdfDestination, section.getBookmarkTitle(), section.isBookmarkOpen());
                                }
                                carriageReturn();
                                this.indentation.sectionIndentLeft += section.getIndentationLeft();
                                this.indentation.sectionIndentRight += section.getIndentationRight();
                                if (section.isNotAddedYet() && pageEvent2 != null) {
                                    if (element.type() == 16) {
                                        pageEvent2.onChapter(this.writer, this, indentTop() - this.currentHeight, section.getTitle());
                                    } else {
                                        pageEvent2.onSection(this.writer, this, indentTop() - this.currentHeight, section.getDepth(), section.getTitle());
                                    }
                                }
                                if (z) {
                                    this.isSectionTitle = true;
                                    add(section.getTitle());
                                    this.isSectionTitle = false;
                                }
                                this.indentation.sectionIndentLeft += section.getIndentation();
                                element.process(this);
                                flushLines();
                                this.indentation.sectionIndentLeft -= section.getIndentationLeft() + section.getIndentation();
                                this.indentation.sectionIndentRight -= section.getIndentationRight();
                                if (section.isComplete() && pageEvent2 != null) {
                                    if (element.type() == 16) {
                                        pageEvent2.onChapterEnd(this.writer, this, indentTop() - this.currentHeight);
                                    } else {
                                        pageEvent2.onSectionEnd(this.writer, this, indentTop() - this.currentHeight);
                                    }
                                }
                                break;
                            case 14:
                                List list = (List) element;
                                if (isTagged(this.writer)) {
                                    flushLines();
                                    this.text.openMCBlock(list);
                                }
                                if (list.isAlignindent()) {
                                    list.normalizeIndentation();
                                }
                                this.indentation.listIndentLeft += list.getIndentationLeft();
                                this.indentation.indentRight += list.getIndentationRight();
                                element.process(this);
                                this.indentation.listIndentLeft -= list.getIndentationLeft();
                                this.indentation.indentRight -= list.getIndentationRight();
                                carriageReturn();
                                if (isTagged(this.writer)) {
                                    flushLines();
                                    this.text.closeMCBlock(list);
                                }
                                break;
                            case 15:
                                ListItem listItem = (ListItem) element;
                                if (isTagged(this.writer)) {
                                    flushLines();
                                    this.text.openMCBlock(listItem);
                                }
                                addSpacing(listItem.getSpacingBefore(), this.leading, listItem.getFont());
                                this.alignment = listItem.getAlignment();
                                this.indentation.listIndentLeft += listItem.getIndentationLeft();
                                this.indentation.indentRight += listItem.getIndentationRight();
                                this.leading = listItem.getTotalLeading();
                                pushLeading();
                                carriageReturn();
                                this.line.setListItem(listItem);
                                element.process(this);
                                addSpacing(listItem.getSpacingAfter(), listItem.getTotalLeading(), listItem.getFont(), true);
                                if (this.line.hasToBeJustified()) {
                                    this.line.resetAlignment();
                                }
                                carriageReturn();
                                this.indentation.listIndentLeft -= listItem.getIndentationLeft();
                                this.indentation.indentRight -= listItem.getIndentationRight();
                                popLeading();
                                if (isTagged(this.writer)) {
                                    flushLines();
                                    this.text.closeMCBlock(listItem.getListBody());
                                    this.text.closeMCBlock(listItem);
                                }
                                break;
                            case 17:
                                Anchor anchor = (Anchor) element;
                                String reference = anchor.getReference();
                                this.leading = anchor.getLeading();
                                pushLeading();
                                if (reference != null) {
                                    this.anchorAction = new PdfAction(reference);
                                }
                                element.process(this);
                                this.anchorAction = null;
                                popLeading();
                                break;
                            default:
                                switch (iType) {
                                    case 32:
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                        if (isTagged(this.writer) && !((Image) element).isImgTemplate()) {
                                            flushLines();
                                            this.text.openMCBlock((Image) element);
                                        }
                                        add((Image) element);
                                        if (isTagged(this.writer) && !((Image) element).isImgTemplate()) {
                                            flushLines();
                                            this.text.closeMCBlock((Image) element);
                                        }
                                        break;
                                    case 37:
                                        ensureNewLine();
                                        flushLines();
                                        addDiv((PdfDiv) element);
                                        this.pageEmpty = false;
                                        break;
                                    case 38:
                                        PdfBody pdfBody = (PdfBody) element;
                                        this.body = pdfBody;
                                        this.graphics.rectangle(pdfBody);
                                        return false;
                                    default:
                                        return false;
                                }
                                break;
                        }
                        break;
                }
            } else {
                this.graphics.rectangle((Rectangle) element);
                this.pageEmpty = false;
            }
            this.lastElementType = element.type();
            return true;
        } catch (Exception e) {
            throw new DocumentException(e);
        }
    }

    @Override // com.itextpdf.text.Document, com.itextpdf.text.DocListener
    public void open() {
        if (!this.open) {
            super.open();
            this.writer.open();
            PdfOutline pdfOutline = new PdfOutline(this.writer);
            this.rootOutline = pdfOutline;
            this.currentOutline = pdfOutline;
        }
        try {
            if (isTagged(this.writer)) {
                this.openMCDocument = true;
            }
            initPage();
        } catch (DocumentException e) {
            throw new ExceptionConverter(e);
        }
    }

    @Override // com.itextpdf.text.Document, com.itextpdf.text.DocListener
    public void close() {
        int size;
        if (this.close) {
            return;
        }
        try {
            if (isTagged(this.writer)) {
                flushFloatingElements();
                flushLines();
                this.writer.flushAcroFields();
                this.writer.flushTaggedObjects();
                if (isPageEmpty() && (size = this.writer.pageReferences.size()) > 0 && this.writer.currentPageNumber == size) {
                    this.writer.pageReferences.remove(size - 1);
                }
            } else {
                this.writer.flushAcroFields();
            }
            if (this.imageWait != null) {
                newPage();
            }
            endPage();
            if (isTagged(this.writer)) {
                this.writer.getDirectContent().closeMCBlock(this);
            }
            if (this.annotationsImp.hasUnusedAnnotations()) {
                throw new RuntimeException(MessageLocalization.getComposedMessage("not.all.annotations.could.be.added.to.the.document.the.document.doesn.t.have.enough.pages", new Object[0]));
            }
            PdfPageEvent pageEvent = this.writer.getPageEvent();
            if (pageEvent != null) {
                pageEvent.onCloseDocument(this.writer, this);
            }
            super.close();
            this.writer.addLocalDestinations(this.localDestinations);
            calculateOutlineCount();
            writeOutlines();
            this.writer.close();
        } catch (Exception e) {
            throw ExceptionConverter.convertException(e);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setXmpMetadata(byte[] bArr) throws IOException {
        PdfStream pdfStream = new PdfStream(bArr);
        pdfStream.put(PdfName.TYPE, PdfName.METADATA);
        pdfStream.put(PdfName.SUBTYPE, PdfName.XML);
        PdfEncryption encryption = this.writer.getEncryption();
        if (encryption != null && !encryption.isMetadataEncrypted()) {
            PdfArray pdfArray = new PdfArray();
            pdfArray.add(PdfName.CRYPT);
            pdfStream.put(PdfName.FILTER, pdfArray);
        }
        this.writer.addPageDictEntry(PdfName.METADATA, this.writer.addToBody(pdfStream).getIndirectReference());
    }

    @Override // com.itextpdf.text.Document, com.itextpdf.text.DocListener
    public boolean newPage() {
        if (isPageEmpty()) {
            setNewPageSizeAndMargins();
            return false;
        }
        if (!this.open || this.close) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("the.document.is.not.open", new Object[0]));
        }
        ArrayList<IAccessibleElement> arrayListEndPage = endPage();
        super.newPage();
        this.indentation.imageIndentLeft = 0.0f;
        this.indentation.imageIndentRight = 0.0f;
        try {
            if (isTagged(this.writer)) {
                flushStructureElementsOnNewPage();
                this.writer.getDirectContentUnder().restoreMCBlocks(arrayListEndPage);
            }
            initPage();
            PdfBody pdfBody = this.body;
            if (pdfBody == null || pdfBody.getBackgroundColor() == null) {
                return true;
            }
            this.graphics.rectangle(this.body);
            return true;
        } catch (DocumentException e) {
            throw new ExceptionConverter(e);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected ArrayList<IAccessibleElement> endPage() {
        if (isPageEmpty()) {
            return null;
        }
        try {
            flushFloatingElements();
            this.lastElementType = -1;
            PdfPageEvent pageEvent = this.writer.getPageEvent();
            if (pageEvent != null) {
                pageEvent.onEndPage(this.writer, this);
            }
            try {
                flushLines();
                int rotation = this.pageSize.getRotation();
                if (this.writer.isPdfIso()) {
                    if (this.thisBoxSize.containsKey("art") && this.thisBoxSize.containsKey("trim")) {
                        throw new PdfXConformanceException(MessageLocalization.getComposedMessage("only.one.of.artbox.or.trimbox.can.exist.in.the.page", new Object[0]));
                    }
                    if (!this.thisBoxSize.containsKey("art") && !this.thisBoxSize.containsKey("trim")) {
                        if (this.thisBoxSize.containsKey("crop")) {
                            HashMap<String, PdfRectangle> map = this.thisBoxSize;
                            map.put("trim", map.get("crop"));
                        } else {
                            this.thisBoxSize.put("trim", new PdfRectangle(this.pageSize, this.pageSize.getRotation()));
                        }
                    }
                }
                this.pageResources.addDefaultColorDiff(this.writer.getDefaultColorspace());
                if (this.writer.isRgbTransparencyBlending()) {
                    PdfDictionary pdfDictionary = new PdfDictionary();
                    pdfDictionary.put(PdfName.f306CS, PdfName.DEVICERGB);
                    this.pageResources.addDefaultColorDiff(pdfDictionary);
                }
                PdfPage pdfPage = new PdfPage(new PdfRectangle(this.pageSize, rotation), this.thisBoxSize, this.pageResources.getResources(), rotation);
                if (isTagged(this.writer)) {
                    pdfPage.put(PdfName.TABS, PdfName.f382S);
                } else {
                    pdfPage.put(PdfName.TABS, this.writer.getTabs());
                }
                pdfPage.putAll(this.writer.getPageDictEntries());
                this.writer.resetPageDictEntries();
                if (this.pageAA != null) {
                    pdfPage.put(PdfName.f286AA, this.writer.addToBody(this.pageAA).getIndirectReference());
                    this.pageAA = null;
                }
                if (this.annotationsImp.hasUnusedAnnotations()) {
                    PdfArray pdfArrayRotateAnnotations = this.annotationsImp.rotateAnnotations(this.writer, this.pageSize);
                    if (pdfArrayRotateAnnotations.size() != 0) {
                        pdfPage.put(PdfName.ANNOTS, pdfArrayRotateAnnotations);
                    }
                }
                if (isTagged(this.writer)) {
                    pdfPage.put(PdfName.STRUCTPARENTS, new PdfNumber(getStructParentIndex(this.writer.getCurrentPage())));
                }
                if (this.text.size() > this.textEmptySize || isTagged(this.writer)) {
                    this.text.endText();
                } else {
                    this.text = null;
                }
                ArrayList<IAccessibleElement> arrayListSaveMCBlocks = isTagged(this.writer) ? this.writer.getDirectContent().saveMCBlocks() : null;
                this.writer.add(pdfPage, new PdfContents(this.writer.getDirectContentUnder(), this.graphics, isTagged(this.writer) ? null : this.text, this.writer.getDirectContent(), this.pageSize));
                this.annotationsImp.resetAnnotations();
                this.writer.resetContent();
                return arrayListSaveMCBlocks;
            } catch (DocumentException e) {
                throw new ExceptionConverter(e);
            } catch (IOException e2) {
                throw new ExceptionConverter(e2);
            }
        } catch (DocumentException e3) {
            throw new ExceptionConverter(e3);
        }
    }

    @Override // com.itextpdf.text.Document, com.itextpdf.text.DocListener
    public boolean setPageSize(Rectangle rectangle) {
        PdfWriter pdfWriter = this.writer;
        if (pdfWriter != null && pdfWriter.isPaused()) {
            return false;
        }
        this.nextPageSize = new Rectangle(rectangle);
        return true;
    }

    @Override // com.itextpdf.text.Document, com.itextpdf.text.DocListener
    public boolean setMargins(float f, float f2, float f3, float f4) {
        PdfWriter pdfWriter = this.writer;
        if (pdfWriter != null && pdfWriter.isPaused()) {
            return false;
        }
        this.nextMarginLeft = f;
        this.nextMarginRight = f2;
        this.nextMarginTop = f3;
        this.nextMarginBottom = f4;
        return true;
    }

    @Override // com.itextpdf.text.Document, com.itextpdf.text.DocListener
    public boolean setMarginMirroring(boolean z) {
        PdfWriter pdfWriter = this.writer;
        if (pdfWriter == null || !pdfWriter.isPaused()) {
            return super.setMarginMirroring(z);
        }
        return false;
    }

    @Override // com.itextpdf.text.Document, com.itextpdf.text.DocListener
    public boolean setMarginMirroringTopBottom(boolean z) {
        PdfWriter pdfWriter = this.writer;
        if (pdfWriter == null || !pdfWriter.isPaused()) {
            return super.setMarginMirroringTopBottom(z);
        }
        return false;
    }

    @Override // com.itextpdf.text.Document, com.itextpdf.text.DocListener
    public void setPageCount(int i) {
        PdfWriter pdfWriter = this.writer;
        if (pdfWriter == null || !pdfWriter.isPaused()) {
            super.setPageCount(i);
        }
    }

    @Override // com.itextpdf.text.Document, com.itextpdf.text.DocListener
    public void resetPageCount() {
        PdfWriter pdfWriter = this.writer;
        if (pdfWriter == null || !pdfWriter.isPaused()) {
            super.resetPageCount();
        }
    }

    protected void initPage() throws DocumentException {
        this.pageN++;
        this.pageResources = new PageResources();
        if (isTagged(this.writer)) {
            this.graphics = this.writer.getDirectContentUnder().getDuplicate();
            this.writer.getDirectContent().duplicatedFrom = this.graphics;
        } else {
            this.graphics = new PdfContentByte(this.writer);
        }
        setNewPageSizeAndMargins();
        this.imageEnd = -1.0f;
        this.indentation.imageIndentRight = 0.0f;
        this.indentation.imageIndentLeft = 0.0f;
        this.indentation.indentBottom = 0.0f;
        this.indentation.indentTop = 0.0f;
        this.currentHeight = 0.0f;
        this.thisBoxSize = new HashMap<>(this.boxSize);
        if (this.pageSize.getBackgroundColor() != null || this.pageSize.hasBorders() || this.pageSize.getBorderColor() != null) {
            add(this.pageSize);
        }
        float f = this.leading;
        int i = this.alignment;
        this.pageEmpty = true;
        try {
            Image image = this.imageWait;
            if (image != null) {
                add(image);
                this.imageWait = null;
            }
            this.leading = f;
            this.alignment = i;
            carriageReturn();
            PdfPageEvent pageEvent = this.writer.getPageEvent();
            if (pageEvent != null) {
                if (this.firstPageEvent) {
                    pageEvent.onOpenDocument(this.writer, this);
                }
                pageEvent.onStartPage(this.writer, this);
            }
            this.firstPageEvent = false;
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    protected void newLine() throws DocumentException {
        this.lastElementType = -1;
        carriageReturn();
        ArrayList<PdfLine> arrayList = this.lines;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.lines.add(this.line);
            this.currentHeight += this.line.height();
        }
        this.line = new PdfLine(indentLeft(), indentRight(), this.alignment, this.leading);
    }

    protected float calculateLineHeight() {
        float fHeight = this.line.height();
        float f = this.leading;
        return fHeight != f ? fHeight + f : fHeight;
    }

    protected void carriageReturn() {
        if (this.lines == null) {
            this.lines = new ArrayList<>();
        }
        PdfLine pdfLine = this.line;
        if (pdfLine != null && pdfLine.size() > 0) {
            if (this.currentHeight + calculateLineHeight() > indentTop() - indentBottom() && this.currentHeight != 0.0f) {
                PdfLine pdfLine2 = this.line;
                this.line = null;
                newPage();
                this.line = pdfLine2;
                pdfLine2.left = indentLeft();
            }
            this.currentHeight += this.line.height();
            this.lines.add(this.line);
            this.pageEmpty = false;
        }
        float f = this.imageEnd;
        if (f > -1.0f && this.currentHeight > f) {
            this.imageEnd = -1.0f;
            this.indentation.imageIndentRight = 0.0f;
            this.indentation.imageIndentLeft = 0.0f;
        }
        this.line = new PdfLine(indentLeft(), indentRight(), this.alignment, this.leading);
    }

    public float getVerticalPosition(boolean z) {
        if (z) {
            ensureNewLine();
        }
        return (top() - this.currentHeight) - this.indentation.indentTop;
    }

    protected void ensureNewLine() {
        try {
            int i = this.lastElementType;
            if (i == 11 || i == 10) {
                newLine();
                flushLines();
            }
        } catch (DocumentException e) {
            throw new ExceptionConverter(e);
        }
    }

    protected float flushLines() throws DocumentException {
        ListLabel listLabel;
        if (this.lines == null) {
            return 0.0f;
        }
        PdfLine pdfLine = this.line;
        if (pdfLine != null && pdfLine.size() > 0) {
            this.lines.add(this.line);
            this.line = new PdfLine(indentLeft(), indentRight(), this.alignment, this.leading);
        }
        if (this.lines.isEmpty()) {
            return 0.0f;
        }
        Object[] objArr = new Object[2];
        objArr[1] = new Float(0.0f);
        float fHeight = 0.0f;
        PdfFont pdfFont = null;
        for (PdfLine pdfLine2 : this.lines) {
            float fIndentLeft = (pdfLine2.indentLeft() - indentLeft()) + this.indentation.indentLeft + this.indentation.listIndentLeft + this.indentation.sectionIndentLeft;
            this.text.moveText(fIndentLeft, -pdfLine2.height());
            pdfLine2.flush();
            if (pdfLine2.listSymbol() != null) {
                Chunk chunkListSymbol = pdfLine2.listSymbol();
                if (isTagged(this.writer)) {
                    listLabel = pdfLine2.listItem().getListLabel();
                    this.graphics.openMCBlock(listLabel);
                    Chunk chunk = new Chunk(chunkListSymbol);
                    chunk.setRole(null);
                    chunkListSymbol = chunk;
                } else {
                    listLabel = null;
                }
                ColumnText.showTextAligned(this.graphics, 0, new Phrase(chunkListSymbol), this.text.getXTLM() - pdfLine2.listIndent(), this.text.getYTLM(), 0.0f);
                if (listLabel != null) {
                    this.graphics.closeMCBlock(listLabel);
                }
            }
            objArr[0] = pdfFont;
            if (isTagged(this.writer) && pdfLine2.listItem() != null) {
                this.text.openMCBlock(pdfLine2.listItem().getListBody());
            }
            writeLineToContent(pdfLine2, this.text, this.graphics, objArr, this.writer.getSpaceCharRatio());
            pdfFont = (PdfFont) objArr[0];
            fHeight += pdfLine2.height();
            this.text.moveText(-fIndentLeft, 0.0f);
        }
        this.lines = new ArrayList<>();
        return fHeight;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0328  */
    /* JADX WARN: Code duplicated, block: B:105:0x0334  */
    /* JADX WARN: Code duplicated, block: B:114:0x034f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0353  */
    /* JADX WARN: Code duplicated, block: B:120:0x0361  */
    /* JADX WARN: Code duplicated, block: B:122:0x0375  */
    /* JADX WARN: Code duplicated, block: B:123:0x0378  */
    /* JADX WARN: Code duplicated, block: B:125:0x037c  */
    /* JADX WARN: Code duplicated, block: B:128:0x039d  */
    /* JADX WARN: Code duplicated, block: B:131:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:133:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:140:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:143:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:147:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:149:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:152:0x0401  */
    /* JADX WARN: Code duplicated, block: B:153:0x0431  */
    /* JADX WARN: Code duplicated, block: B:161:0x049d  */
    /* JADX WARN: Code duplicated, block: B:164:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:168:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:170:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:173:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:174:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:177:0x0518  */
    /* JADX WARN: Code duplicated, block: B:181:0x0522  */
    /* JADX WARN: Code duplicated, block: B:183:0x0526  */
    /* JADX WARN: Code duplicated, block: B:187:0x0545  */
    /* JADX WARN: Code duplicated, block: B:188:0x0558  */
    /* JADX WARN: Code duplicated, block: B:191:0x0561  */
    /* JADX WARN: Code duplicated, block: B:195:0x056b  */
    /* JADX WARN: Code duplicated, block: B:197:0x056f  */
    /* JADX WARN: Code duplicated, block: B:200:0x0583  */
    /* JADX WARN: Code duplicated, block: B:203:0x0596  */
    /* JADX WARN: Code duplicated, block: B:207:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:209:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:216:0x05e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:218:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:220:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:221:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:225:0x0609  */
    /* JADX WARN: Code duplicated, block: B:227:0x060f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:230:0x0624  */
    /* JADX WARN: Code duplicated, block: B:231:0x0632  */
    /* JADX WARN: Code duplicated, block: B:234:0x063a  */
    /* JADX WARN: Code duplicated, block: B:235:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:237:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:239:0x070a  */
    /* JADX WARN: Code duplicated, block: B:242:0x0733  */
    /* JADX WARN: Code duplicated, block: B:244:0x073f  */
    /* JADX WARN: Code duplicated, block: B:245:0x074f  */
    /* JADX WARN: Code duplicated, block: B:249:0x0769  */
    /* JADX WARN: Code duplicated, block: B:24:0x0093  */
    /* JADX WARN: Code duplicated, block: B:251:0x0775  */
    /* JADX WARN: Code duplicated, block: B:254:0x077c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:257:0x0784  */
    /* JADX WARN: Code duplicated, block: B:259:0x0792  */
    /* JADX WARN: Code duplicated, block: B:262:0x079b  */
    /* JADX WARN: Code duplicated, block: B:264:0x079f  */
    /* JADX WARN: Code duplicated, block: B:266:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:268:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:269:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:26:0x009d  */
    /* JADX WARN: Code duplicated, block: B:272:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:275:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:278:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:279:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:281:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:282:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:284:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:289:0x0828 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:304:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:306:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:312:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:314:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:316:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:318:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:321:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:324:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:328:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:330:0x0906  */
    /* JADX WARN: Code duplicated, block: B:332:0x090e  */
    /* JADX WARN: Code duplicated, block: B:335:0x0919  */
    /* JADX WARN: Code duplicated, block: B:338:0x0926  */
    /* JADX WARN: Code duplicated, block: B:344:0x0950  */
    /* JADX WARN: Code duplicated, block: B:346:0x095c  */
    /* JADX WARN: Code duplicated, block: B:347:0x095e  */
    /* JADX WARN: Code duplicated, block: B:349:0x0962  */
    /* JADX WARN: Code duplicated, block: B:354:0x092f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x03bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0112  */
    /* JADX WARN: Code duplicated, block: B:45:0x012e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0142  */
    /* JADX WARN: Code duplicated, block: B:49:0x014e  */
    /* JADX WARN: Code duplicated, block: B:52:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0181  */
    /* JADX WARN: Code duplicated, block: B:54:0x0186  */
    /* JADX WARN: Code duplicated, block: B:57:0x0190  */
    /* JADX WARN: Code duplicated, block: B:59:0x019c  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:64:0x020b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0224  */
    /* JADX WARN: Code duplicated, block: B:69:0x022c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0232  */
    /* JADX WARN: Code duplicated, block: B:73:0x023e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0252  */
    /* JADX WARN: Code duplicated, block: B:75:0x0255  */
    /* JADX WARN: Code duplicated, block: B:77:0x027d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0292  */
    /* JADX WARN: Code duplicated, block: B:82:0x029e  */
    /* JADX WARN: Code duplicated, block: B:84:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:94:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:96:0x02cd  */
    float writeLineToContent(PdfLine pdfLine, PdfContentByte pdfContentByte, PdfContentByte pdfContentByte2, Object[] objArr, float f) throws DocumentException {
        float f2;
        float fWidthLeft;
        float f3;
        float fWidthLeft2;
        PdfChunk chunk;
        float f4;
        float f5;
        float f6;
        String string;
        char cCharAt;
        int lastStrokeChunk;
        float xtlm;
        float ytlm;
        float f7;
        float f8;
        boolean z;
        boolean z2;
        float f9;
        PdfFont pdfFont;
        int i;
        float f10;
        boolean z3;
        float size;
        float fontDescriptor;
        float fontDescriptor2;
        String str;
        String str2;
        int i2;
        String str3;
        BaseColor baseColor;
        float f11;
        String str4;
        PdfChunk pdfChunk;
        String str5;
        float f12;
        String str6;
        int i3;
        String str7;
        float f13;
        float f14;
        float f15;
        PdfFont pdfFont2;
        PdfFont pdfFontFont;
        PdfChunk pdfChunk2;
        Object[] objArr2;
        BaseColor baseColor2;
        Float f16;
        boolean z4;
        int iIntValue;
        float f17;
        float fFloatValue;
        BaseColor baseColor3;
        float f18;
        int i4;
        float f19;
        float f20;
        float f21;
        float fFloatValue2;
        BaseColor baseColor4;
        float fWidth;
        PdfChunk chunk2;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        String str8;
        float f27;
        float f28;
        float[] fArr;
        Float f29;
        float f30;
        float f31;
        float fFloatValue3;
        float f32;
        String str9;
        String str10;
        float f33;
        float f34;
        float f35;
        Rectangle rectangle;
        PdfPageEvent pageEvent;
        float f36;
        float f37;
        Object[] objArr3;
        String str11;
        float f38;
        PdfAnnotation pdfAnnotationCreateAnnotation;
        PdfStructureElement structElement;
        boolean inText;
        float f39;
        Object[][] objArr4;
        int i5;
        BaseColor baseColor5;
        BaseColor baseColor6;
        int i6;
        Object[] objArr5;
        boolean inText2;
        float f40;
        DrawInterface drawInterface;
        float fFloatValue4;
        TabStop tabStop;
        Object[] objArr6;
        DrawInterface drawInterface2;
        PdfDocument pdfDocument = this;
        PdfLine pdfLine2 = pdfLine;
        PdfFont pdfFont3 = (PdfFont) objArr[0];
        boolean z5 = true;
        float fFloatValue5 = ((Float) objArr[1]).floatValue();
        float xtlm2 = pdfContentByte.getXTLM() + pdfLine.getOriginalWidth();
        int iNumberOfSpaces = pdfLine.numberOfSpaces();
        int lineLengthUtf32 = pdfLine.getLineLengthUtf32();
        boolean z6 = pdfLine.hasToBeJustified() && (iNumberOfSpaces != 0 || lineLengthUtf32 > 1);
        int separatorCount = pdfLine.getSeparatorCount();
        if (separatorCount > 0) {
            f2 = xtlm2;
            fWidthLeft = pdfLine.widthLeft() / separatorCount;
            f3 = 0.0f;
        } else {
            if (z6 && separatorCount == 0) {
                if (pdfLine.isNewlineSplit()) {
                    float f41 = (((iNumberOfSpaces * f) + lineLengthUtf32) - 1.0f) * fFloatValue5;
                    if (pdfLine.widthLeft() >= f41) {
                        if (pdfLine.isRTL()) {
                            pdfContentByte.moveText(pdfLine.widthLeft() - f41, 0.0f);
                        }
                        f5 = fFloatValue5;
                        fFloatValue5 = f5;
                        f2 = xtlm2;
                        f3 = f * fFloatValue5;
                        fWidthLeft = 0.0f;
                        f6 = 0.0f;
                    } else {
                        fWidthLeft2 = pdfLine.widthLeft();
                        chunk = pdfLine2.getChunk(pdfLine.size() - 1);
                        if (chunk != null) {
                            string = chunk.toString();
                            if (string.length() > 0) {
                                cCharAt = string.charAt(string.length() - 1);
                                if (hangingPunctuation.indexOf(cCharAt) >= 0) {
                                    float fWidth2 = (chunk.font().width(cCharAt) * 0.4f) + fWidthLeft2;
                                    f4 = fWidth2 - fWidthLeft2;
                                    fWidthLeft2 = fWidth2;
                                } else {
                                    f4 = 0.0f;
                                }
                            } else {
                                f4 = 0.0f;
                            }
                        } else {
                            f4 = 0.0f;
                        }
                        float f42 = fWidthLeft2 / (((iNumberOfSpaces * f) + lineLengthUtf32) - 1.0f);
                        f5 = f42;
                        fFloatValue5 = f5;
                        f2 = xtlm2;
                        f3 = f * f42;
                        f6 = f4;
                        fWidthLeft = 0.0f;
                    }
                } else {
                    fWidthLeft2 = pdfLine.widthLeft();
                    chunk = pdfLine2.getChunk(pdfLine.size() - 1);
                    if (chunk != null) {
                        string = chunk.toString();
                        if (string.length() > 0) {
                            cCharAt = string.charAt(string.length() - 1);
                            if (hangingPunctuation.indexOf(cCharAt) >= 0) {
                                float fWidth3 = (chunk.font().width(cCharAt) * 0.4f) + fWidthLeft2;
                                f4 = fWidth3 - fWidthLeft2;
                                fWidthLeft2 = fWidth3;
                            } else {
                                f4 = 0.0f;
                            }
                        } else {
                            f4 = 0.0f;
                        }
                    } else {
                        f4 = 0.0f;
                    }
                    float f43 = fWidthLeft2 / (((iNumberOfSpaces * f) + lineLengthUtf32) - 1.0f);
                    f5 = f43;
                    fFloatValue5 = f5;
                    f2 = xtlm2;
                    f3 = f * f43;
                    f6 = f4;
                    fWidthLeft = 0.0f;
                }
            } else {
                if (pdfLine2.alignment == 0 || pdfLine2.alignment == -1) {
                    xtlm2 -= pdfLine.widthLeft();
                }
                f2 = xtlm2;
                fWidthLeft = 0.0f;
                f3 = 0.0f;
            }
            lastStrokeChunk = pdfLine.getLastStrokeChunk();
            xtlm = pdfContentByte.getXTLM();
            ytlm = pdfContentByte.getYTLM();
            f7 = Float.NaN;
            f8 = 0.0f;
            z = false;
            z2 = false;
            f9 = xtlm;
            pdfFont = pdfFont3;
            i = 0;
            for (PdfChunk pdfChunk3 : pdfLine) {
                if (isTagged(pdfDocument.writer) || pdfChunk3.accessibleElement == null) {
                    z3 = z;
                } else {
                    pdfContentByte.openMCBlock(pdfChunk3.accessibleElement);
                    z3 = z5;
                }
                BaseColor baseColorColor = pdfChunk3.color();
                size = pdfChunk3.font().size();
                if (pdfChunk3.isImage()) {
                    fontDescriptor = pdfChunk3.height();
                    fontDescriptor2 = 0.0f;
                } else {
                    fontDescriptor = pdfChunk3.font().getFont().getFontDescriptor(1, size);
                    fontDescriptor2 = pdfChunk3.font().getFont().getFontDescriptor(3, size);
                }
                str = Chunk.HSCALE;
                str2 = Chunk.SKEW;
                i2 = iNumberOfSpaces;
                str3 = Chunk.WORD_SPACING;
                baseColor = baseColorColor;
                if (i <= lastStrokeChunk) {
                    if (z6) {
                        fWidth = pdfChunk3.getWidthCorrected(f5, f3);
                    } else {
                        fWidth = pdfChunk3.width();
                    }
                    if (pdfChunk3.isStroked()) {
                        chunk2 = pdfLine2.getChunk(i + 1);
                        if (pdfChunk3.isSeparator()) {
                            objArr6 = (Object[]) pdfChunk3.getAttribute(Chunk.SEPARATOR);
                            drawInterface2 = (DrawInterface) objArr6[0];
                            if (((Boolean) objArr6[1]).booleanValue()) {
                                f22 = ytlm;
                                f23 = fWidthLeft;
                                drawInterface2.draw(pdfContentByte2, xtlm, ytlm + fontDescriptor2, xtlm + pdfLine.getOriginalWidth(), fontDescriptor - fontDescriptor2, f22);
                            } else {
                                float f44 = ytlm;
                                f23 = fWidthLeft;
                                f22 = f44;
                                drawInterface2.draw(pdfContentByte2, f9, f44 + fontDescriptor2, f9 + f23, fontDescriptor - fontDescriptor2, f44);
                            }
                            fWidth = f23;
                        } else {
                            str2 = Chunk.SKEW;
                            f22 = ytlm;
                            lastStrokeChunk = lastStrokeChunk;
                            str = Chunk.HSCALE;
                            f3 = f3;
                            f5 = f5;
                            pdfFont = pdfFont;
                            str3 = Chunk.WORD_SPACING;
                            f23 = fWidthLeft;
                        }
                        if (pdfChunk3.isTab()) {
                            if (pdfChunk3.isAttribute(Chunk.TABSETTINGS)) {
                                tabStop = pdfChunk3.getTabStop();
                                if (tabStop != null) {
                                    fFloatValue4 = tabStop.getPosition() + xtlm;
                                    if (tabStop.getLeader() != null) {
                                        float f45 = f22;
                                        tabStop.getLeader().draw(pdfContentByte2, f9, f45 + fontDescriptor2, fFloatValue4, fontDescriptor - fontDescriptor2, f45);
                                    }
                                } else {
                                    fFloatValue4 = f9;
                                }
                            } else {
                                Object[] objArr7 = (Object[]) pdfChunk3.getAttribute(Chunk.TAB);
                                drawInterface = (DrawInterface) objArr7[0];
                                fFloatValue4 = ((Float) objArr7[1]).floatValue() + ((Float) objArr7[3]).floatValue();
                                if (fFloatValue4 > f9) {
                                    float f46 = f22;
                                    drawInterface.draw(pdfContentByte2, f9, f46 + fontDescriptor2, fFloatValue4, fontDescriptor - fontDescriptor2, f46);
                                }
                            }
                            f25 = f9;
                            f24 = fFloatValue4;
                        } else {
                            f24 = f9;
                            f25 = f8;
                        }
                        if (pdfChunk3.isAttribute(Chunk.BACKGROUND)) {
                            objArr5 = (Object[]) pdfChunk3.getAttribute(Chunk.BACKGROUND);
                            if (objArr5[0] != null) {
                                inText2 = pdfContentByte2.getInText();
                                if (inText2 && isTagged(pdfDocument.writer)) {
                                    pdfContentByte2.endText();
                                }
                                pdfContentByte2.saveState();
                                if (chunk2 == null && chunk2.isAttribute(Chunk.BACKGROUND)) {
                                    f40 = 0.0f;
                                } else {
                                    f40 = fFloatValue5;
                                }
                                if (chunk2 == null) {
                                    f40 += f6;
                                }
                                pdfContentByte2.setColorFill((BaseColor) objArr5[0]);
                                float[] fArr2 = (float[]) objArr5[1];
                                f26 = f22;
                                pdfContentByte2.rectangle(f24 - fArr2[0], ((f26 + fontDescriptor2) - fArr2[1]) + pdfChunk3.getTextRise(), (fWidth - f40) + fArr2[0] + fArr2[2], (fontDescriptor - fontDescriptor2) + fArr2[1] + fArr2[3]);
                                pdfContentByte2.fill();
                                pdfContentByte2.setGrayFill(0.0f);
                                pdfContentByte2.restoreState();
                                if (inText2 && isTagged(pdfDocument.writer)) {
                                    pdfContentByte2.beginText(true);
                                }
                            } else {
                                f26 = f22;
                            }
                        } else {
                            f26 = f22;
                        }
                        if (pdfChunk3.isAttribute(Chunk.UNDERLINE)) {
                            inText = pdfContentByte2.getInText();
                            if (inText && isTagged(pdfDocument.writer)) {
                                pdfContentByte2.endText();
                            }
                            if (chunk2 == null && chunk2.isAttribute(Chunk.UNDERLINE)) {
                                f39 = 0.0f;
                            } else {
                                f39 = fFloatValue5;
                            }
                            if (chunk2 == null) {
                                f39 += f6;
                            }
                            objArr4 = (Object[][]) pdfChunk3.getAttribute(Chunk.UNDERLINE);
                            i5 = 0;
                            while (i5 < objArr4.length) {
                                Object[] objArr8 = objArr4[i5];
                                baseColor5 = (BaseColor) objArr8[0];
                                float[] fArr3 = (float[]) objArr8[1];
                                Object[][] objArr9 = objArr4;
                                if (baseColor5 == null) {
                                    baseColor6 = baseColor;
                                } else {
                                    baseColor6 = baseColor5;
                                }
                                if (baseColor6 != null) {
                                    pdfContentByte2.setColorStroke(baseColor6);
                                }
                                float f47 = f23;
                                pdfContentByte2.setLineWidth(fArr3[0] + (fArr3[1] * size));
                                float f48 = fArr3[2] + (fArr3[3] * size);
                                i6 = (int) fArr3[4];
                                if (i6 != 0) {
                                    pdfContentByte2.setLineCap(i6);
                                }
                                float f49 = f26 + f48;
                                pdfContentByte2.moveTo(f24, f49);
                                String str12 = str2;
                                pdfContentByte2.lineTo((f24 + fWidth) - f39, f49);
                                pdfContentByte2.stroke();
                                if (baseColor6 != null) {
                                    pdfContentByte2.resetGrayStroke();
                                }
                                if (i6 != 0) {
                                    pdfContentByte2.setLineCap(0);
                                }
                                i5++;
                                objArr4 = objArr9;
                                str2 = str12;
                                f23 = f47;
                            }
                            str8 = str2;
                            f12 = f23;
                            pdfContentByte2.setLineWidth(1.0f);
                            if (inText && isTagged(pdfDocument.writer)) {
                                pdfContentByte2.beginText(true);
                            }
                        } else {
                            str8 = str2;
                            f12 = f23;
                        }
                        if (pdfChunk3.isAttribute(Chunk.ACTION)) {
                            if (chunk2 == null && chunk2.isAttribute(Chunk.ACTION)) {
                                f38 = 0.0f;
                            } else {
                                f38 = fFloatValue5;
                            }
                            if (chunk2 == null) {
                                f38 += f6;
                            }
                            if (pdfChunk3.isImage()) {
                                f11 = f26;
                                f27 = f24;
                                pdfAnnotationCreateAnnotation = pdfDocument.writer.createAnnotation(f24, pdfChunk3.getImageOffsetY() + f26, (f24 + fWidth) - f38, pdfChunk3.getImageOffsetY() + pdfChunk3.getImageHeight() + f26, (PdfAction) pdfChunk3.getAttribute(Chunk.ACTION), null);
                            } else {
                                f11 = f26;
                                f27 = f24;
                                pdfAnnotationCreateAnnotation = pdfDocument.writer.createAnnotation(f27, f11 + fontDescriptor2 + pdfChunk3.getTextRise(), (f27 + fWidth) - f38, pdfChunk3.getTextRise() + f11 + fontDescriptor, (PdfAction) pdfChunk3.getAttribute(Chunk.ACTION), null);
                            }
                            pdfContentByte.addAnnotation(pdfAnnotationCreateAnnotation, true);
                            if (isTagged(pdfDocument.writer) && pdfChunk3.accessibleElement != null && (structElement = pdfDocument.getStructElement(pdfChunk3.accessibleElement.getId())) != null) {
                                int structParentIndex = pdfDocument.getStructParentIndex(pdfAnnotationCreateAnnotation);
                                pdfAnnotationCreateAnnotation.put(PdfName.STRUCTPARENT, new PdfNumber(structParentIndex));
                                structElement.setAnnotation(pdfAnnotationCreateAnnotation, pdfDocument.writer.getCurrentPage());
                                pdfDocument.writer.getStructureTreeRoot().setAnnotationMark(structParentIndex, structElement.getReference());
                            }
                        } else {
                            f11 = f26;
                            f27 = f24;
                        }
                        if (pdfChunk3.isAttribute(Chunk.REMOTEGOTO)) {
                            if (chunk2 == null && chunk2.isAttribute(Chunk.REMOTEGOTO)) {
                                f37 = 0.0f;
                            } else {
                                f37 = fFloatValue5;
                            }
                            if (chunk2 == null) {
                                f37 += f6;
                            }
                            objArr3 = (Object[]) pdfChunk3.getAttribute(Chunk.REMOTEGOTO);
                            str11 = (String) objArr3[0];
                            if (objArr3[1] instanceof String) {
                                remoteGoto(str11, (String) objArr3[1], f27, pdfChunk3.getTextRise() + f11 + fontDescriptor2, (f27 + fWidth) - f37, f11 + fontDescriptor + pdfChunk3.getTextRise());
                            } else {
                                remoteGoto(str11, ((Integer) objArr3[1]).intValue(), f27, pdfChunk3.getTextRise() + f11 + fontDescriptor2, (f27 + fWidth) - f37, f11 + fontDescriptor + pdfChunk3.getTextRise());
                            }
                        }
                        if (pdfChunk3.isAttribute(Chunk.LOCALGOTO)) {
                            if (chunk2 == null && chunk2.isAttribute(Chunk.LOCALGOTO)) {
                                f36 = 0.0f;
                            } else {
                                f36 = fFloatValue5;
                            }
                            if (chunk2 == null) {
                                f36 += f6;
                            }
                            localGoto((String) pdfChunk3.getAttribute(Chunk.LOCALGOTO), f27, f11, (f27 + fWidth) - f36, f11 + size);
                        }
                        if (pdfChunk3.isAttribute(Chunk.LOCALDESTINATION)) {
                            f28 = 0.0f;
                            pdfDocument.localDestination((String) pdfChunk3.getAttribute(Chunk.LOCALDESTINATION), new PdfDestination(0, f27, f11 + size, 0.0f));
                        } else {
                            f28 = 0.0f;
                        }
                        if (pdfChunk3.isAttribute(Chunk.GENERICTAG)) {
                            if (chunk2 == null && chunk2.isAttribute(Chunk.GENERICTAG)) {
                                f35 = f28;
                            } else {
                                f35 = fFloatValue5;
                            }
                            if (chunk2 == null) {
                                f35 += f6;
                            }
                            rectangle = new Rectangle(f27, f11, (f27 + fWidth) - f35, f11 + size);
                            pageEvent = pdfDocument.writer.getPageEvent();
                            if (pageEvent != null) {
                                pageEvent.onGenericTag(pdfDocument.writer, pdfDocument, rectangle, (String) pdfChunk3.getAttribute(Chunk.GENERICTAG));
                            }
                        }
                        if (pdfChunk3.isAttribute(Chunk.PDFANNOTATION)) {
                            if (chunk2 == null && chunk2.isAttribute(Chunk.PDFANNOTATION)) {
                                f34 = f28;
                            } else {
                                f34 = fFloatValue5;
                            }
                            if (chunk2 == null) {
                                f34 += f6;
                            }
                            PdfAnnotation pdfAnnotationShallowDuplicate = PdfFormField.shallowDuplicate((PdfAnnotation) pdfChunk3.getAttribute(Chunk.PDFANNOTATION));
                            pdfAnnotationShallowDuplicate.put(PdfName.RECT, new PdfRectangle(f27, f11 + fontDescriptor2, (f27 + fWidth) - f34, f11 + fontDescriptor));
                            pdfContentByte.addAnnotation(pdfAnnotationShallowDuplicate, true);
                        }
                        str7 = str8;
                        fArr = (float[]) pdfChunk3.getAttribute(str7);
                        str4 = str;
                        f29 = (Float) pdfChunk3.getAttribute(str4);
                        if (fArr == null || f29 != null) {
                            if (fArr != null) {
                                f30 = fArr[0];
                                f31 = fArr[1];
                            } else {
                                f30 = f28;
                                f31 = f30;
                            }
                            if (f29 != null) {
                                fFloatValue3 = f29.floatValue();
                            } else {
                                fFloatValue3 = 1.0f;
                            }
                            pdfContentByte.setTextMatrix(fFloatValue3, f30, f31, 1.0f, f27, f11);
                            f32 = fFloatValue3;
                        } else {
                            f32 = 1.0f;
                        }
                        str9 = str3;
                        if (z6) {
                            str10 = Chunk.CHAR_SPACING;
                        } else {
                            if (pdfChunk3.isAttribute(str9)) {
                                pdfContentByte.setWordSpacing(((Float) pdfChunk3.getAttribute(str9)).floatValue());
                            }
                            str10 = Chunk.CHAR_SPACING;
                            if (pdfChunk3.isAttribute(str10)) {
                                pdfContentByte.setCharacterSpacing(((Float) pdfChunk3.getAttribute(str10)).floatValue());
                            }
                        }
                        if (pdfChunk3.isImage()) {
                            Image image = pdfChunk3.getImage();
                            fWidth = pdfChunk3.getImageWidth();
                            float[] fArrMatrix = image.matrix(pdfChunk3.getImageScalePercentage());
                            fArrMatrix[4] = (f27 + pdfChunk3.getImageOffsetX()) - fArrMatrix[4];
                            fArrMatrix[5] = (pdfChunk3.getImageOffsetY() + f11) - fArrMatrix[5];
                            f33 = f27;
                            str6 = str10;
                            pdfChunk = pdfChunk3;
                            str5 = str9;
                            i3 = 0;
                            pdfContentByte2.addImage(image, fArrMatrix[0], fArrMatrix[1], fArrMatrix[2], fArrMatrix[3], fArrMatrix[4], fArrMatrix[5], false, z3);
                            f13 = 0.0f;
                            pdfContentByte.moveText(((f33 + fFloatValue5) + pdfChunk.getImageWidth()) - pdfContentByte.getXTLM(), 0.0f);
                        } else {
                            str5 = str9;
                            str6 = str10;
                            f33 = f27;
                            pdfChunk = pdfChunk3;
                            f13 = f28;
                            i3 = 0;
                        }
                        f15 = f32;
                        f9 = f33;
                        f8 = f25;
                    } else {
                        i = i;
                        f11 = ytlm;
                        lastStrokeChunk = lastStrokeChunk;
                        str4 = Chunk.HSCALE;
                        f3 = f3;
                        f5 = f5;
                        pdfChunk = pdfChunk3;
                        str5 = Chunk.WORD_SPACING;
                        pdfFont = pdfFont;
                        f12 = fWidthLeft;
                        baseColor = baseColor;
                        str6 = Chunk.CHAR_SPACING;
                        i3 = 0;
                        str7 = Chunk.SKEW;
                        i2 = i2;
                        f13 = 0.0f;
                        f15 = 1.0f;
                    }
                    i++;
                    f14 = f9 + fWidth;
                } else {
                    f11 = ytlm;
                    lastStrokeChunk = lastStrokeChunk;
                    str4 = Chunk.HSCALE;
                    f3 = f3;
                    f5 = f5;
                    pdfChunk = pdfChunk3;
                    str5 = Chunk.WORD_SPACING;
                    pdfFont = pdfFont;
                    f12 = fWidthLeft;
                    baseColor = baseColor;
                    str6 = Chunk.CHAR_SPACING;
                    i3 = 0;
                    str7 = Chunk.SKEW;
                    i2 = i2;
                    f13 = 0.0f;
                    f14 = f9;
                    f15 = 1.0f;
                }
                if (pdfChunk.isImage()) {
                    pdfFont2 = pdfFont;
                } else {
                    pdfFont2 = pdfFont;
                    if (pdfChunk.font().compareTo(pdfFont2) != 0) {
                        pdfFontFont = pdfChunk.font();
                        pdfContentByte.setFontAndSize(pdfFontFont.getFont(), pdfFontFont.size());
                    }
                    pdfChunk2 = pdfChunk;
                    objArr2 = (Object[]) pdfChunk2.getAttribute(Chunk.TEXTRENDERMODE);
                    baseColor2 = null;
                    f16 = (Float) pdfChunk2.getAttribute(Chunk.SUBSUPSCRIPT);
                    if (objArr2 != null) {
                        iIntValue = ((Integer) objArr2[i3]).intValue() & 3;
                        if (iIntValue != 0) {
                            pdfContentByte.setTextRenderingMode(iIntValue);
                        }
                        z4 = true;
                        if (iIntValue != 1 || iIntValue == 2) {
                            fFloatValue2 = ((Float) objArr2[1]).floatValue();
                            if (fFloatValue2 != 1.0f) {
                                pdfContentByte.setLineWidth(fFloatValue2);
                            }
                            baseColor4 = (BaseColor) objArr2[2];
                            if (baseColor4 == null) {
                                baseColor4 = baseColor;
                            }
                            if (baseColor4 != null) {
                                pdfContentByte.setColorStroke(baseColor4);
                            }
                            f17 = fFloatValue2;
                            baseColor2 = baseColor4;
                        } else {
                            f17 = 1.0f;
                        }
                    } else {
                        z4 = true;
                        iIntValue = i3;
                        f17 = 1.0f;
                    }
                    if (f16 != null) {
                        fFloatValue = f16.floatValue();
                    } else {
                        fFloatValue = f13;
                    }
                    baseColor3 = baseColor;
                    if (baseColor3 != null) {
                        pdfContentByte.setColorFill(baseColor3);
                    }
                    if (fFloatValue != f13) {
                        pdfContentByte.setTextRise(fFloatValue);
                    }
                    if (pdfChunk2.isImage()) {
                        i4 = i;
                        pdfFontFont = pdfFontFont;
                        f19 = f3;
                        f20 = f5;
                        f18 = f12;
                    } else {
                        if (pdfChunk2.isHorizontalSeparator()) {
                            PdfTextArray pdfTextArray = new PdfTextArray();
                            f18 = f12;
                            pdfTextArray.add((((-f18) * 1000.0f) / pdfChunk2.font.size()) / f15);
                            pdfContentByte.showText(pdfTextArray);
                        } else {
                            f18 = f12;
                            if (!pdfChunk2.isTab() && f8 != f14) {
                                PdfTextArray pdfTextArray2 = new PdfTextArray();
                                pdfTextArray2.add((((f8 - f14) * 1000.0f) / pdfChunk2.font.size()) / f15);
                                pdfContentByte.showText(pdfTextArray2);
                            } else {
                                if (!z6 && i2 > 0 && pdfChunk2.isSpecialEncoding()) {
                                    f19 = f3;
                                    if (f15 != f7) {
                                        pdfContentByte.setWordSpacing(f19 / f15);
                                        f20 = f5;
                                        pdfContentByte.setCharacterSpacing((f20 / f15) + pdfContentByte.getCharacterSpacing());
                                        f7 = f15;
                                    } else {
                                        f20 = f5;
                                    }
                                    String string2 = pdfChunk2.toString();
                                    i4 = i;
                                    int iIndexOf = string2.indexOf(32);
                                    if (iIndexOf < 0) {
                                        pdfContentByte.showText(string2);
                                    } else {
                                        float size2 = (((-f19) * 1000.0f) / pdfChunk2.font.size()) / f15;
                                        PdfTextArray pdfTextArray3 = new PdfTextArray(string2.substring(0, iIndexOf));
                                        while (true) {
                                            int iIndexOf2 = string2.indexOf(32, iIndexOf + 1);
                                            if (iIndexOf2 < 0) {
                                                break;
                                            }
                                            pdfTextArray3.add(size2);
                                            pdfTextArray3.add(string2.substring(iIndexOf, iIndexOf2));
                                            iIndexOf = iIndexOf2;
                                        }
                                        pdfTextArray3.add(size2);
                                        pdfTextArray3.add(string2.substring(iIndexOf));
                                        pdfContentByte.showText(pdfTextArray3);
                                    }
                                } else {
                                    i4 = i;
                                    f19 = f3;
                                    f20 = f5;
                                    if (z6 && f15 != f7) {
                                        pdfContentByte.setWordSpacing(f19 / f15);
                                        pdfContentByte.setCharacterSpacing((f20 / f15) + pdfContentByte.getCharacterSpacing());
                                        f7 = f15;
                                    }
                                    pdfContentByte.showText(pdfChunk2.toString());
                                }
                                z4 = z2;
                            }
                        }
                        i4 = i;
                        pdfFontFont = pdfFontFont;
                        f18 = f18;
                        z4 = z2;
                        f19 = f3;
                        f20 = f5;
                    }
                    if (fFloatValue != f13) {
                        pdfContentByte.setTextRise(0.0f);
                    }
                    if (baseColor3 != null) {
                        pdfContentByte.resetRGBColorFill();
                    }
                    if (iIntValue != 0) {
                        pdfContentByte.setTextRenderingMode(0);
                    }
                    if (baseColor2 != null) {
                        pdfContentByte.resetRGBColorStroke();
                    }
                    if (f17 != 1.0f) {
                        pdfContentByte.setLineWidth(1.0f);
                    }
                    if (!pdfChunk2.isAttribute(str7) || pdfChunk2.isAttribute(str4)) {
                        f21 = f11;
                        pdfContentByte.setTextMatrix(f14, f21);
                        z2 = true;
                    } else {
                        z2 = z4;
                        f21 = f11;
                    }
                    if (!z6) {
                        if (pdfChunk2.isAttribute(str6)) {
                            pdfContentByte.setCharacterSpacing(f20);
                        }
                        if (pdfChunk2.isAttribute(str5)) {
                            pdfContentByte.setWordSpacing(f19);
                        }
                    }
                    if (!isTagged(this.writer) && pdfChunk2.accessibleElement != null) {
                        pdfContentByte.closeMCBlock(pdfChunk2.accessibleElement);
                    }
                    pdfLine2 = pdfLine;
                    f5 = f20;
                    pdfDocument = this;
                    f3 = f19;
                    pdfFont = pdfFontFont;
                    fWidthLeft = f18;
                    z = z3;
                    iNumberOfSpaces = i2;
                    z5 = true;
                    i = i4;
                    f9 = f14;
                    ytlm = f21;
                    lastStrokeChunk = lastStrokeChunk;
                }
                pdfFontFont = pdfFont2;
                pdfChunk2 = pdfChunk;
                objArr2 = (Object[]) pdfChunk2.getAttribute(Chunk.TEXTRENDERMODE);
                baseColor2 = null;
                f16 = (Float) pdfChunk2.getAttribute(Chunk.SUBSUPSCRIPT);
                if (objArr2 != null) {
                    iIntValue = ((Integer) objArr2[i3]).intValue() & 3;
                    if (iIntValue != 0) {
                        pdfContentByte.setTextRenderingMode(iIntValue);
                    }
                    z4 = true;
                    if (iIntValue != 1) {
                        fFloatValue2 = ((Float) objArr2[1]).floatValue();
                        if (fFloatValue2 != 1.0f) {
                            pdfContentByte.setLineWidth(fFloatValue2);
                        }
                        baseColor4 = (BaseColor) objArr2[2];
                        if (baseColor4 == null) {
                            baseColor4 = baseColor;
                        }
                        if (baseColor4 != null) {
                            pdfContentByte.setColorStroke(baseColor4);
                        }
                        f17 = fFloatValue2;
                        baseColor2 = baseColor4;
                    } else {
                        fFloatValue2 = ((Float) objArr2[1]).floatValue();
                        if (fFloatValue2 != 1.0f) {
                            pdfContentByte.setLineWidth(fFloatValue2);
                        }
                        baseColor4 = (BaseColor) objArr2[2];
                        if (baseColor4 == null) {
                            baseColor4 = baseColor;
                        }
                        if (baseColor4 != null) {
                            pdfContentByte.setColorStroke(baseColor4);
                        }
                        f17 = fFloatValue2;
                        baseColor2 = baseColor4;
                    }
                } else {
                    z4 = true;
                    iIntValue = i3;
                    f17 = 1.0f;
                }
                if (f16 != null) {
                    fFloatValue = f16.floatValue();
                } else {
                    fFloatValue = f13;
                }
                baseColor3 = baseColor;
                if (baseColor3 != null) {
                    pdfContentByte.setColorFill(baseColor3);
                }
                if (fFloatValue != f13) {
                    pdfContentByte.setTextRise(fFloatValue);
                }
                if (pdfChunk2.isImage()) {
                    i4 = i;
                    pdfFontFont = pdfFontFont;
                    f19 = f3;
                    f20 = f5;
                    f18 = f12;
                } else {
                    if (pdfChunk2.isHorizontalSeparator()) {
                        PdfTextArray pdfTextArray4 = new PdfTextArray();
                        f18 = f12;
                        pdfTextArray4.add((((-f18) * 1000.0f) / pdfChunk2.font.size()) / f15);
                        pdfContentByte.showText(pdfTextArray4);
                    } else {
                        f18 = f12;
                        if (!pdfChunk2.isTab()) {
                        }
                        if (!z6) {
                            i4 = i;
                            f19 = f3;
                            f20 = f5;
                            if (z6) {
                                pdfContentByte.setWordSpacing(f19 / f15);
                                pdfContentByte.setCharacterSpacing((f20 / f15) + pdfContentByte.getCharacterSpacing());
                                f7 = f15;
                            }
                            pdfContentByte.showText(pdfChunk2.toString());
                        } else {
                            i4 = i;
                            f19 = f3;
                            f20 = f5;
                            if (z6) {
                                pdfContentByte.setWordSpacing(f19 / f15);
                                pdfContentByte.setCharacterSpacing((f20 / f15) + pdfContentByte.getCharacterSpacing());
                                f7 = f15;
                            }
                            pdfContentByte.showText(pdfChunk2.toString());
                        }
                        z4 = z2;
                    }
                    i4 = i;
                    pdfFontFont = pdfFontFont;
                    f18 = f18;
                    z4 = z2;
                    f19 = f3;
                    f20 = f5;
                }
                if (fFloatValue != f13) {
                    pdfContentByte.setTextRise(0.0f);
                }
                if (baseColor3 != null) {
                    pdfContentByte.resetRGBColorFill();
                }
                if (iIntValue != 0) {
                    pdfContentByte.setTextRenderingMode(0);
                }
                if (baseColor2 != null) {
                    pdfContentByte.resetRGBColorStroke();
                }
                if (f17 != 1.0f) {
                    pdfContentByte.setLineWidth(1.0f);
                }
                if (pdfChunk2.isAttribute(str7)) {
                    f21 = f11;
                    pdfContentByte.setTextMatrix(f14, f21);
                    z2 = true;
                } else {
                    f21 = f11;
                    pdfContentByte.setTextMatrix(f14, f21);
                    z2 = true;
                }
                if (!z6) {
                    if (pdfChunk2.isAttribute(str6)) {
                        pdfContentByte.setCharacterSpacing(f20);
                    }
                    if (pdfChunk2.isAttribute(str5)) {
                        pdfContentByte.setWordSpacing(f19);
                    }
                }
                if (!isTagged(this.writer)) {
                }
                pdfLine2 = pdfLine;
                f5 = f20;
                pdfDocument = this;
                f3 = f19;
                pdfFont = pdfFontFont;
                fWidthLeft = f18;
                z = z3;
                iNumberOfSpaces = i2;
                z5 = true;
                i = i4;
                f9 = f14;
                ytlm = f21;
                lastStrokeChunk = lastStrokeChunk;
            }
            PdfFont pdfFont4 = pdfFont;
            if (z6) {
                pdfContentByte.setWordSpacing(0.0f);
                pdfContentByte.setCharacterSpacing(0.0f);
                if (pdfLine.isNewlineSplit()) {
                    f10 = 0.0f;
                } else {
                    f10 = fFloatValue5;
                }
            } else {
                f10 = fFloatValue5;
            }
            if (z2) {
                pdfContentByte.moveText(xtlm - pdfContentByte.getXTLM(), 0.0f);
            }
            objArr[0] = pdfFont4;
            objArr[1] = new Float(f10);
            return f2;
        }
        f5 = f3;
        f6 = f5;
        lastStrokeChunk = pdfLine.getLastStrokeChunk();
        xtlm = pdfContentByte.getXTLM();
        ytlm = pdfContentByte.getYTLM();
        f7 = Float.NaN;
        f8 = 0.0f;
        z = false;
        z2 = false;
        f9 = xtlm;
        pdfFont = pdfFont3;
        i = 0;
        while (r31.hasNext()) {
            if (isTagged(pdfDocument.writer)) {
                z3 = z;
            } else {
                z3 = z;
            }
            BaseColor baseColorColor2 = pdfChunk3.color();
            size = pdfChunk3.font().size();
            if (pdfChunk3.isImage()) {
                fontDescriptor = pdfChunk3.height();
                fontDescriptor2 = 0.0f;
            } else {
                fontDescriptor = pdfChunk3.font().getFont().getFontDescriptor(1, size);
                fontDescriptor2 = pdfChunk3.font().getFont().getFontDescriptor(3, size);
            }
            str = Chunk.HSCALE;
            str2 = Chunk.SKEW;
            i2 = iNumberOfSpaces;
            str3 = Chunk.WORD_SPACING;
            baseColor = baseColorColor2;
            if (i <= lastStrokeChunk) {
                if (z6) {
                    fWidth = pdfChunk3.getWidthCorrected(f5, f3);
                } else {
                    fWidth = pdfChunk3.width();
                }
                if (pdfChunk3.isStroked()) {
                    chunk2 = pdfLine2.getChunk(i + 1);
                    if (pdfChunk3.isSeparator()) {
                        objArr6 = (Object[]) pdfChunk3.getAttribute(Chunk.SEPARATOR);
                        drawInterface2 = (DrawInterface) objArr6[0];
                        if (((Boolean) objArr6[1]).booleanValue()) {
                            f22 = ytlm;
                            f23 = fWidthLeft;
                            drawInterface2.draw(pdfContentByte2, xtlm, ytlm + fontDescriptor2, xtlm + pdfLine.getOriginalWidth(), fontDescriptor - fontDescriptor2, f22);
                        } else {
                            float f410 = ytlm;
                            f23 = fWidthLeft;
                            f22 = f410;
                            drawInterface2.draw(pdfContentByte2, f9, f410 + fontDescriptor2, f9 + f23, fontDescriptor - fontDescriptor2, f410);
                        }
                        fWidth = f23;
                    } else {
                        str2 = Chunk.SKEW;
                        f22 = ytlm;
                        lastStrokeChunk = lastStrokeChunk;
                        str = Chunk.HSCALE;
                        f3 = f3;
                        f5 = f5;
                        pdfFont = pdfFont;
                        str3 = Chunk.WORD_SPACING;
                        f23 = fWidthLeft;
                    }
                    if (pdfChunk3.isTab()) {
                        if (pdfChunk3.isAttribute(Chunk.TABSETTINGS)) {
                            tabStop = pdfChunk3.getTabStop();
                            if (tabStop != null) {
                                fFloatValue4 = tabStop.getPosition() + xtlm;
                                if (tabStop.getLeader() != null) {
                                    float f411 = f22;
                                    tabStop.getLeader().draw(pdfContentByte2, f9, f411 + fontDescriptor2, fFloatValue4, fontDescriptor - fontDescriptor2, f411);
                                }
                            } else {
                                fFloatValue4 = f9;
                            }
                        } else {
                            Object[] objArr10 = (Object[]) pdfChunk3.getAttribute(Chunk.TAB);
                            drawInterface = (DrawInterface) objArr10[0];
                            fFloatValue4 = ((Float) objArr10[1]).floatValue() + ((Float) objArr10[3]).floatValue();
                            if (fFloatValue4 > f9) {
                                float f412 = f22;
                                drawInterface.draw(pdfContentByte2, f9, f412 + fontDescriptor2, fFloatValue4, fontDescriptor - fontDescriptor2, f412);
                            }
                        }
                        f25 = f9;
                        f24 = fFloatValue4;
                    } else {
                        f24 = f9;
                        f25 = f8;
                    }
                    if (pdfChunk3.isAttribute(Chunk.BACKGROUND)) {
                        objArr5 = (Object[]) pdfChunk3.getAttribute(Chunk.BACKGROUND);
                        if (objArr5[0] != null) {
                            inText2 = pdfContentByte2.getInText();
                            if (inText2) {
                                pdfContentByte2.endText();
                            }
                            pdfContentByte2.saveState();
                            if (chunk2 == null) {
                                f40 = fFloatValue5;
                            } else {
                                f40 = fFloatValue5;
                            }
                            if (chunk2 == null) {
                                f40 += f6;
                            }
                            pdfContentByte2.setColorFill((BaseColor) objArr5[0]);
                            float[] fArr4 = (float[]) objArr5[1];
                            f26 = f22;
                            pdfContentByte2.rectangle(f24 - fArr4[0], ((f26 + fontDescriptor2) - fArr4[1]) + pdfChunk3.getTextRise(), (fWidth - f40) + fArr4[0] + fArr4[2], (fontDescriptor - fontDescriptor2) + fArr4[1] + fArr4[3]);
                            pdfContentByte2.fill();
                            pdfContentByte2.setGrayFill(0.0f);
                            pdfContentByte2.restoreState();
                            if (inText2) {
                                pdfContentByte2.beginText(true);
                            }
                        } else {
                            f26 = f22;
                        }
                    } else {
                        f26 = f22;
                    }
                    if (pdfChunk3.isAttribute(Chunk.UNDERLINE)) {
                        inText = pdfContentByte2.getInText();
                        if (inText) {
                            pdfContentByte2.endText();
                        }
                        if (chunk2 == null) {
                            f39 = fFloatValue5;
                        } else {
                            f39 = fFloatValue5;
                        }
                        if (chunk2 == null) {
                            f39 += f6;
                        }
                        objArr4 = (Object[][]) pdfChunk3.getAttribute(Chunk.UNDERLINE);
                        i5 = 0;
                        while (i5 < objArr4.length) {
                            Object[] objArr11 = objArr4[i5];
                            baseColor5 = (BaseColor) objArr11[0];
                            float[] fArr5 = (float[]) objArr11[1];
                            Object[][] objArr12 = objArr4;
                            if (baseColor5 == null) {
                                baseColor6 = baseColor;
                            } else {
                                baseColor6 = baseColor5;
                            }
                            if (baseColor6 != null) {
                                pdfContentByte2.setColorStroke(baseColor6);
                            }
                            float f413 = f23;
                            pdfContentByte2.setLineWidth(fArr5[0] + (fArr5[1] * size));
                            float f414 = fArr5[2] + (fArr5[3] * size);
                            i6 = (int) fArr5[4];
                            if (i6 != 0) {
                                pdfContentByte2.setLineCap(i6);
                            }
                            float f415 = f26 + f414;
                            pdfContentByte2.moveTo(f24, f415);
                            String str13 = str2;
                            pdfContentByte2.lineTo((f24 + fWidth) - f39, f415);
                            pdfContentByte2.stroke();
                            if (baseColor6 != null) {
                                pdfContentByte2.resetGrayStroke();
                            }
                            if (i6 != 0) {
                                pdfContentByte2.setLineCap(0);
                            }
                            i5++;
                            objArr4 = objArr12;
                            str2 = str13;
                            f23 = f413;
                        }
                        str8 = str2;
                        f12 = f23;
                        pdfContentByte2.setLineWidth(1.0f);
                        if (inText) {
                            pdfContentByte2.beginText(true);
                        }
                    } else {
                        str8 = str2;
                        f12 = f23;
                    }
                    if (pdfChunk3.isAttribute(Chunk.ACTION)) {
                        if (chunk2 == null) {
                            f38 = fFloatValue5;
                        } else {
                            f38 = fFloatValue5;
                        }
                        if (chunk2 == null) {
                            f38 += f6;
                        }
                        if (pdfChunk3.isImage()) {
                            f11 = f26;
                            f27 = f24;
                            pdfAnnotationCreateAnnotation = pdfDocument.writer.createAnnotation(f24, pdfChunk3.getImageOffsetY() + f26, (f24 + fWidth) - f38, pdfChunk3.getImageOffsetY() + pdfChunk3.getImageHeight() + f26, (PdfAction) pdfChunk3.getAttribute(Chunk.ACTION), null);
                        } else {
                            f11 = f26;
                            f27 = f24;
                            pdfAnnotationCreateAnnotation = pdfDocument.writer.createAnnotation(f27, f11 + fontDescriptor2 + pdfChunk3.getTextRise(), (f27 + fWidth) - f38, pdfChunk3.getTextRise() + f11 + fontDescriptor, (PdfAction) pdfChunk3.getAttribute(Chunk.ACTION), null);
                        }
                        pdfContentByte.addAnnotation(pdfAnnotationCreateAnnotation, true);
                        if (isTagged(pdfDocument.writer)) {
                            int structParentIndex2 = pdfDocument.getStructParentIndex(pdfAnnotationCreateAnnotation);
                            pdfAnnotationCreateAnnotation.put(PdfName.STRUCTPARENT, new PdfNumber(structParentIndex2));
                            structElement.setAnnotation(pdfAnnotationCreateAnnotation, pdfDocument.writer.getCurrentPage());
                            pdfDocument.writer.getStructureTreeRoot().setAnnotationMark(structParentIndex2, structElement.getReference());
                        }
                    } else {
                        f11 = f26;
                        f27 = f24;
                    }
                    if (pdfChunk3.isAttribute(Chunk.REMOTEGOTO)) {
                        if (chunk2 == null) {
                            f37 = fFloatValue5;
                        } else {
                            f37 = fFloatValue5;
                        }
                        if (chunk2 == null) {
                            f37 += f6;
                        }
                        objArr3 = (Object[]) pdfChunk3.getAttribute(Chunk.REMOTEGOTO);
                        str11 = (String) objArr3[0];
                        if (objArr3[1] instanceof String) {
                            remoteGoto(str11, (String) objArr3[1], f27, pdfChunk3.getTextRise() + f11 + fontDescriptor2, (f27 + fWidth) - f37, f11 + fontDescriptor + pdfChunk3.getTextRise());
                        } else {
                            remoteGoto(str11, ((Integer) objArr3[1]).intValue(), f27, pdfChunk3.getTextRise() + f11 + fontDescriptor2, (f27 + fWidth) - f37, f11 + fontDescriptor + pdfChunk3.getTextRise());
                        }
                    }
                    if (pdfChunk3.isAttribute(Chunk.LOCALGOTO)) {
                        if (chunk2 == null) {
                            f36 = fFloatValue5;
                        } else {
                            f36 = fFloatValue5;
                        }
                        if (chunk2 == null) {
                            f36 += f6;
                        }
                        localGoto((String) pdfChunk3.getAttribute(Chunk.LOCALGOTO), f27, f11, (f27 + fWidth) - f36, f11 + size);
                    }
                    if (pdfChunk3.isAttribute(Chunk.LOCALDESTINATION)) {
                        f28 = 0.0f;
                        pdfDocument.localDestination((String) pdfChunk3.getAttribute(Chunk.LOCALDESTINATION), new PdfDestination(0, f27, f11 + size, 0.0f));
                    } else {
                        f28 = 0.0f;
                    }
                    if (pdfChunk3.isAttribute(Chunk.GENERICTAG)) {
                        if (chunk2 == null) {
                            f35 = fFloatValue5;
                        } else {
                            f35 = fFloatValue5;
                        }
                        if (chunk2 == null) {
                            f35 += f6;
                        }
                        rectangle = new Rectangle(f27, f11, (f27 + fWidth) - f35, f11 + size);
                        pageEvent = pdfDocument.writer.getPageEvent();
                        if (pageEvent != null) {
                            pageEvent.onGenericTag(pdfDocument.writer, pdfDocument, rectangle, (String) pdfChunk3.getAttribute(Chunk.GENERICTAG));
                        }
                    }
                    if (pdfChunk3.isAttribute(Chunk.PDFANNOTATION)) {
                        if (chunk2 == null) {
                            f34 = fFloatValue5;
                        } else {
                            f34 = fFloatValue5;
                        }
                        if (chunk2 == null) {
                            f34 += f6;
                        }
                        PdfAnnotation pdfAnnotationShallowDuplicate2 = PdfFormField.shallowDuplicate((PdfAnnotation) pdfChunk3.getAttribute(Chunk.PDFANNOTATION));
                        pdfAnnotationShallowDuplicate2.put(PdfName.RECT, new PdfRectangle(f27, f11 + fontDescriptor2, (f27 + fWidth) - f34, f11 + fontDescriptor));
                        pdfContentByte.addAnnotation(pdfAnnotationShallowDuplicate2, true);
                    }
                    str7 = str8;
                    fArr = (float[]) pdfChunk3.getAttribute(str7);
                    str4 = str;
                    f29 = (Float) pdfChunk3.getAttribute(str4);
                    if (fArr == null) {
                        if (fArr != null) {
                            f30 = fArr[0];
                            f31 = fArr[1];
                        } else {
                            f30 = f28;
                            f31 = f30;
                        }
                        if (f29 != null) {
                            fFloatValue3 = f29.floatValue();
                        } else {
                            fFloatValue3 = 1.0f;
                        }
                        pdfContentByte.setTextMatrix(fFloatValue3, f30, f31, 1.0f, f27, f11);
                        f32 = fFloatValue3;
                    } else {
                        if (fArr != null) {
                            f30 = fArr[0];
                            f31 = fArr[1];
                        } else {
                            f30 = f28;
                            f31 = f30;
                        }
                        if (f29 != null) {
                            fFloatValue3 = f29.floatValue();
                        } else {
                            fFloatValue3 = 1.0f;
                        }
                        pdfContentByte.setTextMatrix(fFloatValue3, f30, f31, 1.0f, f27, f11);
                        f32 = fFloatValue3;
                    }
                    str9 = str3;
                    if (z6) {
                        if (pdfChunk3.isAttribute(str9)) {
                            pdfContentByte.setWordSpacing(((Float) pdfChunk3.getAttribute(str9)).floatValue());
                        }
                        str10 = Chunk.CHAR_SPACING;
                        if (pdfChunk3.isAttribute(str10)) {
                            pdfContentByte.setCharacterSpacing(((Float) pdfChunk3.getAttribute(str10)).floatValue());
                        }
                    } else {
                        str10 = Chunk.CHAR_SPACING;
                    }
                    if (pdfChunk3.isImage()) {
                        Image image2 = pdfChunk3.getImage();
                        fWidth = pdfChunk3.getImageWidth();
                        float[] fArrMatrix2 = image2.matrix(pdfChunk3.getImageScalePercentage());
                        fArrMatrix2[4] = (f27 + pdfChunk3.getImageOffsetX()) - fArrMatrix2[4];
                        fArrMatrix2[5] = (pdfChunk3.getImageOffsetY() + f11) - fArrMatrix2[5];
                        f33 = f27;
                        str6 = str10;
                        pdfChunk = pdfChunk3;
                        str5 = str9;
                        i3 = 0;
                        pdfContentByte2.addImage(image2, fArrMatrix2[0], fArrMatrix2[1], fArrMatrix2[2], fArrMatrix2[3], fArrMatrix2[4], fArrMatrix2[5], false, z3);
                        f13 = 0.0f;
                        pdfContentByte.moveText(((f33 + fFloatValue5) + pdfChunk.getImageWidth()) - pdfContentByte.getXTLM(), 0.0f);
                    } else {
                        str5 = str9;
                        str6 = str10;
                        f33 = f27;
                        pdfChunk = pdfChunk3;
                        f13 = f28;
                        i3 = 0;
                    }
                    f15 = f32;
                    f9 = f33;
                    f8 = f25;
                } else {
                    i = i;
                    f11 = ytlm;
                    lastStrokeChunk = lastStrokeChunk;
                    str4 = Chunk.HSCALE;
                    f3 = f3;
                    f5 = f5;
                    pdfChunk = pdfChunk3;
                    str5 = Chunk.WORD_SPACING;
                    pdfFont = pdfFont;
                    f12 = fWidthLeft;
                    baseColor = baseColor;
                    str6 = Chunk.CHAR_SPACING;
                    i3 = 0;
                    str7 = Chunk.SKEW;
                    i2 = i2;
                    f13 = 0.0f;
                    f15 = 1.0f;
                }
                i++;
                f14 = f9 + fWidth;
            } else {
                f11 = ytlm;
                lastStrokeChunk = lastStrokeChunk;
                str4 = Chunk.HSCALE;
                f3 = f3;
                f5 = f5;
                pdfChunk = pdfChunk3;
                str5 = Chunk.WORD_SPACING;
                pdfFont = pdfFont;
                f12 = fWidthLeft;
                baseColor = baseColor;
                str6 = Chunk.CHAR_SPACING;
                i3 = 0;
                str7 = Chunk.SKEW;
                i2 = i2;
                f13 = 0.0f;
                f14 = f9;
                f15 = 1.0f;
            }
            if (pdfChunk.isImage()) {
                pdfFont2 = pdfFont;
                if (pdfChunk.font().compareTo(pdfFont2) != 0) {
                    pdfFontFont = pdfChunk.font();
                    pdfContentByte.setFontAndSize(pdfFontFont.getFont(), pdfFontFont.size());
                }
                pdfChunk2 = pdfChunk;
                objArr2 = (Object[]) pdfChunk2.getAttribute(Chunk.TEXTRENDERMODE);
                baseColor2 = null;
                f16 = (Float) pdfChunk2.getAttribute(Chunk.SUBSUPSCRIPT);
                if (objArr2 != null) {
                    iIntValue = ((Integer) objArr2[i3]).intValue() & 3;
                    if (iIntValue != 0) {
                        pdfContentByte.setTextRenderingMode(iIntValue);
                    }
                    z4 = true;
                    if (iIntValue != 1) {
                        fFloatValue2 = ((Float) objArr2[1]).floatValue();
                        if (fFloatValue2 != 1.0f) {
                            pdfContentByte.setLineWidth(fFloatValue2);
                        }
                        baseColor4 = (BaseColor) objArr2[2];
                        if (baseColor4 == null) {
                            baseColor4 = baseColor;
                        }
                        if (baseColor4 != null) {
                            pdfContentByte.setColorStroke(baseColor4);
                        }
                        f17 = fFloatValue2;
                        baseColor2 = baseColor4;
                    } else {
                        fFloatValue2 = ((Float) objArr2[1]).floatValue();
                        if (fFloatValue2 != 1.0f) {
                            pdfContentByte.setLineWidth(fFloatValue2);
                        }
                        baseColor4 = (BaseColor) objArr2[2];
                        if (baseColor4 == null) {
                            baseColor4 = baseColor;
                        }
                        if (baseColor4 != null) {
                            pdfContentByte.setColorStroke(baseColor4);
                        }
                        f17 = fFloatValue2;
                        baseColor2 = baseColor4;
                    }
                } else {
                    z4 = true;
                    iIntValue = i3;
                    f17 = 1.0f;
                }
                if (f16 != null) {
                    fFloatValue = f16.floatValue();
                } else {
                    fFloatValue = f13;
                }
                baseColor3 = baseColor;
                if (baseColor3 != null) {
                    pdfContentByte.setColorFill(baseColor3);
                }
                if (fFloatValue != f13) {
                    pdfContentByte.setTextRise(fFloatValue);
                }
                if (pdfChunk2.isImage()) {
                    i4 = i;
                    pdfFontFont = pdfFontFont;
                    f19 = f3;
                    f20 = f5;
                    f18 = f12;
                } else {
                    if (pdfChunk2.isHorizontalSeparator()) {
                        PdfTextArray pdfTextArray5 = new PdfTextArray();
                        f18 = f12;
                        pdfTextArray5.add((((-f18) * 1000.0f) / pdfChunk2.font.size()) / f15);
                        pdfContentByte.showText(pdfTextArray5);
                    } else {
                        f18 = f12;
                        if (!pdfChunk2.isTab()) {
                        }
                        if (!z6) {
                            i4 = i;
                            f19 = f3;
                            f20 = f5;
                            if (z6) {
                                pdfContentByte.setWordSpacing(f19 / f15);
                                pdfContentByte.setCharacterSpacing((f20 / f15) + pdfContentByte.getCharacterSpacing());
                                f7 = f15;
                            }
                            pdfContentByte.showText(pdfChunk2.toString());
                        } else {
                            i4 = i;
                            f19 = f3;
                            f20 = f5;
                            if (z6) {
                                pdfContentByte.setWordSpacing(f19 / f15);
                                pdfContentByte.setCharacterSpacing((f20 / f15) + pdfContentByte.getCharacterSpacing());
                                f7 = f15;
                            }
                            pdfContentByte.showText(pdfChunk2.toString());
                        }
                        z4 = z2;
                    }
                    i4 = i;
                    pdfFontFont = pdfFontFont;
                    f18 = f18;
                    z4 = z2;
                    f19 = f3;
                    f20 = f5;
                }
                if (fFloatValue != f13) {
                    pdfContentByte.setTextRise(0.0f);
                }
                if (baseColor3 != null) {
                    pdfContentByte.resetRGBColorFill();
                }
                if (iIntValue != 0) {
                    pdfContentByte.setTextRenderingMode(0);
                }
                if (baseColor2 != null) {
                    pdfContentByte.resetRGBColorStroke();
                }
                if (f17 != 1.0f) {
                    pdfContentByte.setLineWidth(1.0f);
                }
                if (pdfChunk2.isAttribute(str7)) {
                    f21 = f11;
                    pdfContentByte.setTextMatrix(f14, f21);
                    z2 = true;
                } else {
                    f21 = f11;
                    pdfContentByte.setTextMatrix(f14, f21);
                    z2 = true;
                }
                if (!z6) {
                    if (pdfChunk2.isAttribute(str6)) {
                        pdfContentByte.setCharacterSpacing(f20);
                    }
                    if (pdfChunk2.isAttribute(str5)) {
                        pdfContentByte.setWordSpacing(f19);
                    }
                }
                if (!isTagged(this.writer)) {
                }
                pdfLine2 = pdfLine;
                f5 = f20;
                pdfDocument = this;
                f3 = f19;
                pdfFont = pdfFontFont;
                fWidthLeft = f18;
                z = z3;
                iNumberOfSpaces = i2;
                z5 = true;
                i = i4;
                f9 = f14;
                ytlm = f21;
                lastStrokeChunk = lastStrokeChunk;
            } else {
                pdfFont2 = pdfFont;
            }
            pdfFontFont = pdfFont2;
            pdfChunk2 = pdfChunk;
            objArr2 = (Object[]) pdfChunk2.getAttribute(Chunk.TEXTRENDERMODE);
            baseColor2 = null;
            f16 = (Float) pdfChunk2.getAttribute(Chunk.SUBSUPSCRIPT);
            if (objArr2 != null) {
                iIntValue = ((Integer) objArr2[i3]).intValue() & 3;
                if (iIntValue != 0) {
                    pdfContentByte.setTextRenderingMode(iIntValue);
                }
                z4 = true;
                if (iIntValue != 1) {
                    fFloatValue2 = ((Float) objArr2[1]).floatValue();
                    if (fFloatValue2 != 1.0f) {
                        pdfContentByte.setLineWidth(fFloatValue2);
                    }
                    baseColor4 = (BaseColor) objArr2[2];
                    if (baseColor4 == null) {
                        baseColor4 = baseColor;
                    }
                    if (baseColor4 != null) {
                        pdfContentByte.setColorStroke(baseColor4);
                    }
                    f17 = fFloatValue2;
                    baseColor2 = baseColor4;
                } else {
                    fFloatValue2 = ((Float) objArr2[1]).floatValue();
                    if (fFloatValue2 != 1.0f) {
                        pdfContentByte.setLineWidth(fFloatValue2);
                    }
                    baseColor4 = (BaseColor) objArr2[2];
                    if (baseColor4 == null) {
                        baseColor4 = baseColor;
                    }
                    if (baseColor4 != null) {
                        pdfContentByte.setColorStroke(baseColor4);
                    }
                    f17 = fFloatValue2;
                    baseColor2 = baseColor4;
                }
            } else {
                z4 = true;
                iIntValue = i3;
                f17 = 1.0f;
            }
            if (f16 != null) {
                fFloatValue = f16.floatValue();
            } else {
                fFloatValue = f13;
            }
            baseColor3 = baseColor;
            if (baseColor3 != null) {
                pdfContentByte.setColorFill(baseColor3);
            }
            if (fFloatValue != f13) {
                pdfContentByte.setTextRise(fFloatValue);
            }
            if (pdfChunk2.isImage()) {
                i4 = i;
                pdfFontFont = pdfFontFont;
                f19 = f3;
                f20 = f5;
                f18 = f12;
            } else {
                if (pdfChunk2.isHorizontalSeparator()) {
                    PdfTextArray pdfTextArray6 = new PdfTextArray();
                    f18 = f12;
                    pdfTextArray6.add((((-f18) * 1000.0f) / pdfChunk2.font.size()) / f15);
                    pdfContentByte.showText(pdfTextArray6);
                } else {
                    f18 = f12;
                    if (!pdfChunk2.isTab()) {
                    }
                    if (!z6) {
                        i4 = i;
                        f19 = f3;
                        f20 = f5;
                        if (z6) {
                            pdfContentByte.setWordSpacing(f19 / f15);
                            pdfContentByte.setCharacterSpacing((f20 / f15) + pdfContentByte.getCharacterSpacing());
                            f7 = f15;
                        }
                        pdfContentByte.showText(pdfChunk2.toString());
                    } else {
                        i4 = i;
                        f19 = f3;
                        f20 = f5;
                        if (z6) {
                            pdfContentByte.setWordSpacing(f19 / f15);
                            pdfContentByte.setCharacterSpacing((f20 / f15) + pdfContentByte.getCharacterSpacing());
                            f7 = f15;
                        }
                        pdfContentByte.showText(pdfChunk2.toString());
                    }
                    z4 = z2;
                }
                i4 = i;
                pdfFontFont = pdfFontFont;
                f18 = f18;
                z4 = z2;
                f19 = f3;
                f20 = f5;
            }
            if (fFloatValue != f13) {
                pdfContentByte.setTextRise(0.0f);
            }
            if (baseColor3 != null) {
                pdfContentByte.resetRGBColorFill();
            }
            if (iIntValue != 0) {
                pdfContentByte.setTextRenderingMode(0);
            }
            if (baseColor2 != null) {
                pdfContentByte.resetRGBColorStroke();
            }
            if (f17 != 1.0f) {
                pdfContentByte.setLineWidth(1.0f);
            }
            if (pdfChunk2.isAttribute(str7)) {
                f21 = f11;
                pdfContentByte.setTextMatrix(f14, f21);
                z2 = true;
            } else {
                f21 = f11;
                pdfContentByte.setTextMatrix(f14, f21);
                z2 = true;
            }
            if (!z6) {
                if (pdfChunk2.isAttribute(str6)) {
                    pdfContentByte.setCharacterSpacing(f20);
                }
                if (pdfChunk2.isAttribute(str5)) {
                    pdfContentByte.setWordSpacing(f19);
                }
            }
            if (!isTagged(this.writer)) {
            }
            pdfLine2 = pdfLine;
            f5 = f20;
            pdfDocument = this;
            f3 = f19;
            pdfFont = pdfFontFont;
            fWidthLeft = f18;
            z = z3;
            iNumberOfSpaces = i2;
            z5 = true;
            i = i4;
            f9 = f14;
            ytlm = f21;
            lastStrokeChunk = lastStrokeChunk;
        }
        PdfFont pdfFont5 = pdfFont;
        if (z6) {
            pdfContentByte.setWordSpacing(0.0f);
            pdfContentByte.setCharacterSpacing(0.0f);
            if (pdfLine.isNewlineSplit()) {
                f10 = 0.0f;
            } else {
                f10 = fFloatValue5;
            }
        } else {
            f10 = fFloatValue5;
        }
        if (z2) {
            pdfContentByte.moveText(xtlm - pdfContentByte.getXTLM(), 0.0f);
        }
        objArr[0] = pdfFont5;
        objArr[1] = new Float(f10);
        return f2;
    }

    protected float indentLeft() {
        return left(this.indentation.indentLeft + this.indentation.listIndentLeft + this.indentation.imageIndentLeft + this.indentation.sectionIndentLeft);
    }

    protected float indentRight() {
        return right(this.indentation.indentRight + this.indentation.sectionIndentRight + this.indentation.imageIndentRight);
    }

    protected float indentTop() {
        return top(this.indentation.indentTop);
    }

    float indentBottom() {
        return bottom(this.indentation.indentBottom);
    }

    protected void addSpacing(float f, float f2, Font font) {
        addSpacing(f, f2, font, false);
    }

    protected void addSpacing(float f, float f2, Font font, boolean z) {
        boolean z2;
        if (f == 0.0f || (z2 = this.pageEmpty)) {
            return;
        }
        if (z && !z2 && this.lines.size() == 0 && this.line.size() == 0) {
            return;
        }
        if (this.currentHeight + (z ? f : calculateLineHeight()) > indentTop() - indentBottom()) {
            newPage();
            return;
        }
        this.leading = f;
        carriageReturn();
        if (font.isUnderlined() || font.isStrikethru()) {
            Font font2 = new Font(font);
            font2.setStyle(font2.getStyle() & (-5) & (-9));
            font = font2;
        }
        Chunk chunk = new Chunk(" ", font);
        if (z && this.pageEmpty) {
            chunk = new Chunk("", font);
        }
        chunk.process(this);
        carriageReturn();
        this.leading = f2;
    }

    PdfInfo getInfo() {
        return this.info;
    }

    PdfCatalog getCatalog(PdfIndirectReference pdfIndirectReference) {
        PdfCatalog pdfCatalog = new PdfCatalog(pdfIndirectReference, this.writer);
        if (this.rootOutline.getKids().size() > 0) {
            pdfCatalog.put(PdfName.PAGEMODE, PdfName.USEOUTLINES);
            pdfCatalog.put(PdfName.OUTLINES, this.rootOutline.indirectReference());
        }
        this.writer.getPdfVersion().addToCatalog(pdfCatalog);
        this.viewerPreferences.addToCatalog(pdfCatalog);
        if (this.pageLabels != null) {
            pdfCatalog.put(PdfName.PAGELABELS, this.pageLabels.getDictionary(this.writer));
        }
        pdfCatalog.addNames(this.localDestinations, getDocumentLevelJS(), this.documentFileAttachment, this.writer);
        String str = this.openActionName;
        if (str != null) {
            pdfCatalog.setOpenAction(getLocalGotoAction(str));
        } else {
            PdfAction pdfAction = this.openActionAction;
            if (pdfAction != null) {
                pdfCatalog.setOpenAction(pdfAction);
            }
        }
        PdfDictionary pdfDictionary = this.additionalActions;
        if (pdfDictionary != null) {
            pdfCatalog.setAdditionalActions(pdfDictionary);
        }
        if (this.collection != null) {
            pdfCatalog.put(PdfName.COLLECTION, this.collection);
        }
        if (this.annotationsImp.hasValidAcroForm()) {
            try {
                pdfCatalog.put(PdfName.ACROFORM, this.writer.addToBody(this.annotationsImp.getAcroForm()).getIndirectReference());
            } catch (IOException e) {
                throw new ExceptionConverter(e);
            }
        }
        if (this.language != null) {
            pdfCatalog.put(PdfName.LANG, this.language);
        }
        return pdfCatalog;
    }

    void addOutline(PdfOutline pdfOutline, String str) {
        localDestination(str, pdfOutline.getPdfDestination());
    }

    public PdfOutline getRootOutline() {
        return this.rootOutline;
    }

    void calculateOutlineCount() {
        if (this.rootOutline.getKids().size() == 0) {
            return;
        }
        traverseOutlineCount(this.rootOutline);
    }

    void traverseOutlineCount(PdfOutline pdfOutline) {
        ArrayList<PdfOutline> kids = pdfOutline.getKids();
        PdfOutline pdfOutlineParent = pdfOutline.parent();
        if (kids.isEmpty()) {
            if (pdfOutlineParent != null) {
                pdfOutlineParent.setCount(pdfOutlineParent.getCount() + 1);
                return;
            }
            return;
        }
        for (int i = 0; i < kids.size(); i++) {
            traverseOutlineCount(kids.get(i));
        }
        if (pdfOutlineParent != null) {
            if (pdfOutline.isOpen()) {
                pdfOutlineParent.setCount(pdfOutline.getCount() + pdfOutlineParent.getCount() + 1);
            } else {
                pdfOutlineParent.setCount(pdfOutlineParent.getCount() + 1);
                pdfOutline.setCount(-pdfOutline.getCount());
            }
        }
    }

    void writeOutlines() throws IOException {
        if (this.rootOutline.getKids().size() == 0) {
            return;
        }
        outlineTree(this.rootOutline);
        PdfWriter pdfWriter = this.writer;
        PdfOutline pdfOutline = this.rootOutline;
        pdfWriter.addToBody(pdfOutline, pdfOutline.indirectReference());
    }

    void outlineTree(PdfOutline pdfOutline) throws IOException {
        pdfOutline.setIndirectReference(this.writer.getPdfIndirectReference());
        if (pdfOutline.parent() != null) {
            pdfOutline.put(PdfName.PARENT, pdfOutline.parent().indirectReference());
        }
        ArrayList<PdfOutline> kids = pdfOutline.getKids();
        int size = kids.size();
        for (int i = 0; i < size; i++) {
            outlineTree(kids.get(i));
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                kids.get(i2).put(PdfName.PREV, kids.get(i2 - 1).indirectReference());
            }
            if (i2 < size - 1) {
                kids.get(i2).put(PdfName.NEXT, kids.get(i2 + 1).indirectReference());
            }
        }
        if (size > 0) {
            pdfOutline.put(PdfName.FIRST, kids.get(0).indirectReference());
            pdfOutline.put(PdfName.LAST, kids.get(size - 1).indirectReference());
        }
        for (int i3 = 0; i3 < size; i3++) {
            PdfOutline pdfOutline2 = kids.get(i3);
            this.writer.addToBody(pdfOutline2, pdfOutline2.indirectReference());
        }
    }

    void setViewerPreferences(int i) {
        this.viewerPreferences.setViewerPreferences(i);
    }

    void addViewerPreference(PdfName pdfName, PdfObject pdfObject) {
        this.viewerPreferences.addViewerPreference(pdfName, pdfObject);
    }

    void setPageLabels(PdfPageLabels pdfPageLabels) {
        this.pageLabels = pdfPageLabels;
    }

    public PdfPageLabels getPageLabels() {
        return this.pageLabels;
    }

    void localGoto(String str, float f, float f2, float f3, float f4) {
        this.annotationsImp.addPlainAnnotation(this.writer.createAnnotation(f, f2, f3, f4, getLocalGotoAction(str), null));
    }

    void remoteGoto(String str, String str2, float f, float f2, float f3, float f4) {
        this.annotationsImp.addPlainAnnotation(this.writer.createAnnotation(f, f2, f3, f4, new PdfAction(str, str2), null));
    }

    void remoteGoto(String str, int i, float f, float f2, float f3, float f4) {
        addAnnotation(this.writer.createAnnotation(f, f2, f3, f4, new PdfAction(str, i), null));
    }

    void setAction(PdfAction pdfAction, float f, float f2, float f3, float f4) {
        addAnnotation(this.writer.createAnnotation(f, f2, f3, f4, pdfAction, null));
    }

    PdfAction getLocalGotoAction(String str) {
        Destination destination = this.localDestinations.get(str);
        if (destination == null) {
            destination = new Destination();
        }
        if (destination.action == null) {
            if (destination.reference == null) {
                destination.reference = this.writer.getPdfIndirectReference();
            }
            PdfAction pdfAction = new PdfAction(destination.reference);
            destination.action = pdfAction;
            this.localDestinations.put(str, destination);
            return pdfAction;
        }
        return destination.action;
    }

    boolean localDestination(String str, PdfDestination pdfDestination) {
        Destination destination = this.localDestinations.get(str);
        if (destination == null) {
            destination = new Destination();
        }
        if (destination.destination != null) {
            return false;
        }
        destination.destination = pdfDestination;
        this.localDestinations.put(str, destination);
        if (pdfDestination.hasPage()) {
            return true;
        }
        pdfDestination.addPage(this.writer.getCurrentPage());
        return true;
    }

    void addJavaScript(PdfAction pdfAction) {
        if (pdfAction.get(PdfName.f344JS) == null) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("only.javascript.actions.are.allowed", new Object[0]));
        }
        try {
            HashMap<String, PdfObject> map = this.documentLevelJS;
            DecimalFormat decimalFormat = SIXTEEN_DIGITS;
            int i = this.jsCounter;
            this.jsCounter = i + 1;
            map.put(decimalFormat.format(i), this.writer.addToBody(pdfAction).getIndirectReference());
        } catch (IOException e) {
            throw new ExceptionConverter(e);
        }
    }

    void addJavaScript(String str, PdfAction pdfAction) {
        if (pdfAction.get(PdfName.f344JS) == null) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("only.javascript.actions.are.allowed", new Object[0]));
        }
        try {
            this.documentLevelJS.put(str, this.writer.addToBody(pdfAction).getIndirectReference());
        } catch (IOException e) {
            throw new ExceptionConverter(e);
        }
    }

    HashMap<String, PdfObject> getDocumentLevelJS() {
        return this.documentLevelJS;
    }

    void addFileAttachment(String str, PdfFileSpecification pdfFileSpecification) throws IOException {
        if (str == null) {
            PdfString pdfString = (PdfString) pdfFileSpecification.get(PdfName.DESC);
            str = pdfString == null ? "" : PdfEncodings.convertToString(pdfString.getBytes(), null);
        }
        pdfFileSpecification.addDescription(str, true);
        if (str.length() == 0) {
            str = "Unnamed";
        }
        String strConvertToString = PdfEncodings.convertToString(new PdfString(str, PdfObject.TEXT_UNICODE).getBytes(), null);
        int i = 0;
        while (this.documentFileAttachment.containsKey(strConvertToString)) {
            i++;
            strConvertToString = PdfEncodings.convertToString(new PdfString(str + " " + i, PdfObject.TEXT_UNICODE).getBytes(), null);
        }
        this.documentFileAttachment.put(strConvertToString, pdfFileSpecification.getReference());
    }

    HashMap<String, PdfObject> getDocumentFileAttachment() {
        return this.documentFileAttachment;
    }

    void setOpenAction(String str) {
        this.openActionName = str;
        this.openActionAction = null;
    }

    void setOpenAction(PdfAction pdfAction) {
        this.openActionAction = pdfAction;
        this.openActionName = null;
    }

    void addAdditionalAction(PdfName pdfName, PdfAction pdfAction) {
        if (this.additionalActions == null) {
            this.additionalActions = new PdfDictionary();
        }
        if (pdfAction == null) {
            this.additionalActions.remove(pdfName);
        } else {
            this.additionalActions.put(pdfName, pdfAction);
        }
        if (this.additionalActions.size() == 0) {
            this.additionalActions = null;
        }
    }

    public void setCollection(PdfCollection pdfCollection) {
        this.collection = pdfCollection;
    }

    PdfAcroForm getAcroForm() {
        return this.annotationsImp.getAcroForm();
    }

    void setSigFlags(int i) {
        this.annotationsImp.setSigFlags(i);
    }

    void addCalculationOrder(PdfFormField pdfFormField) {
        this.annotationsImp.addCalculationOrder(pdfFormField);
    }

    void addAnnotation(PdfAnnotation pdfAnnotation) {
        this.pageEmpty = false;
        this.annotationsImp.addAnnotation(pdfAnnotation);
    }

    void setLanguage(String str) {
        this.language = new PdfString(str);
    }

    void setCropBoxSize(Rectangle rectangle) {
        setBoxSize("crop", rectangle);
    }

    void setBoxSize(String str, Rectangle rectangle) {
        if (rectangle == null) {
            this.boxSize.remove(str);
        } else {
            this.boxSize.put(str, new PdfRectangle(rectangle));
        }
    }

    protected void setNewPageSizeAndMargins() {
        this.pageSize = this.nextPageSize;
        if (this.marginMirroring && (getPageNumber() & 1) == 0) {
            this.marginRight = this.nextMarginLeft;
            this.marginLeft = this.nextMarginRight;
        } else {
            this.marginLeft = this.nextMarginLeft;
            this.marginRight = this.nextMarginRight;
        }
        if (this.marginMirroringTopBottom && (getPageNumber() & 1) == 0) {
            this.marginTop = this.nextMarginBottom;
            this.marginBottom = this.nextMarginTop;
        } else {
            this.marginTop = this.nextMarginTop;
            this.marginBottom = this.nextMarginBottom;
        }
        if (!isTagged(this.writer)) {
            PdfContentByte pdfContentByte = new PdfContentByte(this.writer);
            this.text = pdfContentByte;
            pdfContentByte.reset();
        } else {
            this.text = this.graphics;
        }
        this.text.beginText();
        this.text.moveText(left(), top());
        if (isTagged(this.writer)) {
            this.textEmptySize = this.text.size();
        }
    }

    Rectangle getBoxSize(String str) {
        PdfRectangle pdfRectangle = this.thisBoxSize.get(str);
        if (pdfRectangle != null) {
            return pdfRectangle.getRectangle();
        }
        return null;
    }

    void setPageEmpty(boolean z) {
        this.pageEmpty = z;
    }

    boolean isPageEmpty() {
        if (isTagged(this.writer)) {
            PdfWriter pdfWriter = this.writer;
            if (pdfWriter != null) {
                return pdfWriter.getDirectContent().size(false) == 0 && this.writer.getDirectContentUnder().size(false) == 0 && this.text.size(false) - this.textEmptySize == 0 && (this.pageEmpty || this.writer.isPaused());
            }
            return true;
        }
        PdfWriter pdfWriter2 = this.writer;
        if (pdfWriter2 != null) {
            return pdfWriter2.getDirectContent().size() == 0 && this.writer.getDirectContentUnder().size() == 0 && (this.pageEmpty || this.writer.isPaused());
        }
        return true;
    }

    void setDuration(int i) {
        if (i > 0) {
            this.writer.addPageDictEntry(PdfName.DUR, new PdfNumber(i));
        }
    }

    void setTransition(PdfTransition pdfTransition) {
        this.writer.addPageDictEntry(PdfName.TRANS, pdfTransition.getTransitionDictionary());
    }

    void setPageAction(PdfName pdfName, PdfAction pdfAction) {
        if (this.pageAA == null) {
            this.pageAA = new PdfDictionary();
        }
        this.pageAA.put(pdfName, pdfAction);
    }

    void setThumbnail(Image image) throws DocumentException {
        PdfWriter pdfWriter = this.writer;
        PdfName pdfName = PdfName.THUMB;
        PdfWriter pdfWriter2 = this.writer;
        pdfWriter.addPageDictEntry(pdfName, pdfWriter2.getImageReference(pdfWriter2.addDirectImageSimple(image)));
    }

    PageResources getPageResources() {
        return this.pageResources;
    }

    boolean isStrictImageSequence() {
        return this.strictImageSequence;
    }

    void setStrictImageSequence(boolean z) {
        this.strictImageSequence = z;
    }

    public void clearTextWrap() {
        float fHeight = this.imageEnd - this.currentHeight;
        PdfLine pdfLine = this.line;
        if (pdfLine != null) {
            fHeight += pdfLine.height();
        }
        if (this.imageEnd <= -1.0f || fHeight <= 0.0f) {
            return;
        }
        carriageReturn();
        this.currentHeight += fHeight;
    }

    public int getStructParentIndex(Object obj) {
        int[] iArr = this.structParentIndices.get(obj);
        if (iArr == null) {
            iArr = new int[]{this.structParentIndices.size(), 0};
            this.structParentIndices.put(obj, iArr);
        }
        return iArr[0];
    }

    public int getNextMarkPoint(Object obj) {
        int[] iArr = this.structParentIndices.get(obj);
        if (iArr == null) {
            iArr = new int[]{this.structParentIndices.size(), 0};
            this.structParentIndices.put(obj, iArr);
        }
        int i = iArr[1];
        iArr[1] = iArr[1] + 1;
        return i;
    }

    public int[] getStructParentIndexAndNextMarkPoint(Object obj) {
        int[] iArr = this.structParentIndices.get(obj);
        if (iArr == null) {
            iArr = new int[]{this.structParentIndices.size(), 0};
            this.structParentIndices.put(obj, iArr);
        }
        int i = iArr[1];
        iArr[1] = iArr[1] + 1;
        return new int[]{iArr[0], i};
    }

    protected void add(Image image) throws DocumentException {
        if (image.hasAbsoluteY()) {
            this.graphics.addImage(image);
            this.pageEmpty = false;
            return;
        }
        if (this.currentHeight != 0.0f && (indentTop() - this.currentHeight) - image.getScaledHeight() < indentBottom()) {
            if (!this.strictImageSequence && this.imageWait == null) {
                this.imageWait = image;
                return;
            }
            newPage();
            if (this.currentHeight != 0.0f && (indentTop() - this.currentHeight) - image.getScaledHeight() < indentBottom()) {
                this.imageWait = image;
                return;
            }
        }
        this.pageEmpty = false;
        if (image == this.imageWait) {
            this.imageWait = null;
        }
        boolean z = (image.getAlignment() & 4) == 4 && (image.getAlignment() & 1) != 1;
        boolean z2 = (image.getAlignment() & 8) == 8;
        float f = this.leading;
        float f2 = f / 2.0f;
        if (z) {
            f2 += f;
        }
        float f3 = f2;
        float fIndentTop = ((indentTop() - this.currentHeight) - image.getScaledHeight()) - f3;
        float[] fArrMatrix = image.matrix();
        float fIndentLeft = indentLeft() - fArrMatrix[4];
        if ((image.getAlignment() & 2) == 2) {
            fIndentLeft = (indentRight() - image.getScaledWidth()) - fArrMatrix[4];
        }
        if ((image.getAlignment() & 1) == 1) {
            fIndentLeft = (indentLeft() + (((indentRight() - indentLeft()) - image.getScaledWidth()) / 2.0f)) - fArrMatrix[4];
        }
        if (image.hasAbsoluteX()) {
            fIndentLeft = image.getAbsoluteX();
        }
        if (z) {
            float f4 = this.imageEnd;
            if (f4 < 0.0f || f4 < this.currentHeight + image.getScaledHeight() + f3) {
                this.imageEnd = this.currentHeight + image.getScaledHeight() + f3;
            }
            if ((image.getAlignment() & 2) == 2) {
                this.indentation.imageIndentRight += image.getScaledWidth() + image.getIndentationLeft();
            } else {
                this.indentation.imageIndentLeft += image.getScaledWidth() + image.getIndentationRight();
            }
        } else if ((image.getAlignment() & 2) == 2) {
            fIndentLeft -= image.getIndentationRight();
        } else {
            fIndentLeft += (image.getAlignment() & 1) == 1 ? image.getIndentationLeft() - image.getIndentationRight() : image.getIndentationLeft();
        }
        this.graphics.addImage(image, fArrMatrix[0], fArrMatrix[1], fArrMatrix[2], fArrMatrix[3], fIndentLeft, fIndentTop - fArrMatrix[5]);
        if (z || z2) {
            return;
        }
        this.currentHeight += image.getScaledHeight() + f3;
        flushLines();
        this.text.moveText(0.0f, -(image.getScaledHeight() + f3));
        newLine();
    }

    void addPTable(PdfPTable pdfPTable) throws DocumentException {
        ColumnText columnText = new ColumnText(isTagged(this.writer) ? this.text : this.writer.getDirectContent());
        columnText.setRunDirection(pdfPTable.getRunDirection());
        if (pdfPTable.getKeepTogether() && !fitsPage(pdfPTable, 0.0f) && this.currentHeight > 0.0f) {
            newPage();
            if (isTagged(this.writer)) {
                columnText.setCanvas(this.text);
            }
        }
        if (this.currentHeight == 0.0f) {
            columnText.setAdjustFirstLine(false);
        }
        columnText.addElement(pdfPTable);
        boolean zIsHeadersInEvent = pdfPTable.isHeadersInEvent();
        pdfPTable.setHeadersInEvent(true);
        int i = 0;
        while (true) {
            columnText.setSimpleColumn(indentLeft(), indentBottom(), indentRight(), indentTop() - this.currentHeight);
            if ((columnText.m53go() & 1) != 0) {
                if (isTagged(this.writer)) {
                    this.text.setTextMatrix(indentLeft(), columnText.getYLine());
                } else {
                    this.text.moveText(0.0f, (columnText.getYLine() - indentTop()) + this.currentHeight);
                }
                this.currentHeight = indentTop() - columnText.getYLine();
                pdfPTable.setHeadersInEvent(zIsHeadersInEvent);
                return;
            }
            i = indentTop() - this.currentHeight == columnText.getYLine() ? i + 1 : 0;
            if (i == 3) {
                throw new DocumentException(MessageLocalization.getComposedMessage("infinite.table.loop", new Object[0]));
            }
            this.currentHeight = indentTop() - columnText.getYLine();
            newPage();
            if (isTagged(this.writer)) {
                columnText.setCanvas(this.text);
            }
        }
    }

    private void addDiv(PdfDiv pdfDiv) throws DocumentException {
        if (this.floatingElements == null) {
            this.floatingElements = new ArrayList<>();
        }
        this.floatingElements.add(pdfDiv);
    }

    private void flushFloatingElements() throws DocumentException {
        ArrayList<Element> arrayList = this.floatingElements;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList<Element> arrayList2 = this.floatingElements;
        this.floatingElements = null;
        FloatLayout floatLayout = new FloatLayout(arrayList2, false);
        int i = 0;
        while (true) {
            indentLeft();
            floatLayout.setSimpleColumn(indentLeft(), indentBottom(), indentRight(), indentTop() - this.currentHeight);
            try {
                if ((floatLayout.layout(isTagged(this.writer) ? this.text : this.writer.getDirectContent(), false) & 1) != 0) {
                    if (isTagged(this.writer)) {
                        this.text.setTextMatrix(indentLeft(), floatLayout.getYLine());
                    } else {
                        this.text.moveText(0.0f, (floatLayout.getYLine() - indentTop()) + this.currentHeight);
                    }
                    this.currentHeight = indentTop() - floatLayout.getYLine();
                    return;
                }
                i = (indentTop() - this.currentHeight == floatLayout.getYLine() || isPageEmpty()) ? i + 1 : 0;
                if (i == 2) {
                    return;
                } else {
                    newPage();
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    boolean fitsPage(PdfPTable pdfPTable, float f) {
        if (!pdfPTable.isLockedWidth()) {
            pdfPTable.setTotalWidth(((indentRight() - indentLeft()) * pdfPTable.getWidthPercentage()) / 100.0f);
        }
        ensureNewLine();
        return Float.valueOf(pdfPTable.isSkipFirstHeader() ? pdfPTable.getTotalHeight() - pdfPTable.getHeaderHeight() : pdfPTable.getTotalHeight()).floatValue() + (this.currentHeight > 0.0f ? pdfPTable.spacingBefore() : 0.0f) <= ((indentTop() - this.currentHeight) - indentBottom()) - f;
    }

    private static boolean isTagged(PdfWriter pdfWriter) {
        return pdfWriter != null && pdfWriter.isTagged();
    }

    private PdfLine getLastLine() {
        if (this.lines.size() <= 0) {
            return null;
        }
        ArrayList<PdfLine> arrayList = this.lines;
        return arrayList.get(arrayList.size() - 1);
    }

    public class Destination {
        public PdfAction action;
        public PdfDestination destination;
        public PdfIndirectReference reference;

        public Destination() {
        }
    }

    protected void useExternalCache(TempFileCache tempFileCache) {
        this.isToUseExternalCache = true;
        this.externalCache = tempFileCache;
    }

    protected void saveStructElement(AccessibleElementId accessibleElementId, PdfStructureElement pdfStructureElement) {
        this.structElements.put(accessibleElementId, pdfStructureElement);
    }

    protected PdfStructureElement getStructElement(AccessibleElementId accessibleElementId) {
        return getStructElement(accessibleElementId, true);
    }

    protected PdfStructureElement getStructElement(AccessibleElementId accessibleElementId, boolean z) {
        TempFileCache.ObjectPosition objectPosition;
        PdfStructureElement pdfStructureElement = this.structElements.get(accessibleElementId);
        if (this.isToUseExternalCache && pdfStructureElement == null && (objectPosition = this.externallyStoredStructElements.get(accessibleElementId)) != null) {
            try {
                pdfStructureElement = (PdfStructureElement) this.externalCache.get(objectPosition);
                pdfStructureElement.setStructureTreeRoot(this.writer.getStructureTreeRoot());
                pdfStructureElement.setStructureElementParent(getStructElement(this.elementsParents.get(pdfStructureElement.getElementId()), z));
                if (z) {
                    this.externallyStoredStructElements.remove(accessibleElementId);
                    this.structElements.put(accessibleElementId, pdfStructureElement);
                }
            } catch (IOException e) {
                throw new ExceptionConverter(e);
            } catch (ClassNotFoundException e2) {
                throw new ExceptionConverter(e2);
            }
        }
        return pdfStructureElement;
    }

    protected void flushStructureElementsOnNewPage() {
        if (this.isToUseExternalCache) {
            Iterator<Map.Entry<AccessibleElementId, PdfStructureElement>> it = this.structElements.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<AccessibleElementId, PdfStructureElement> next = it.next();
                if (!next.getValue().getStructureType().equals(PdfName.DOCUMENT)) {
                    try {
                        PdfStructureElement value = next.getValue();
                        PdfDictionary parent = value.getParent();
                        PdfStructureElement pdfStructureElement = parent instanceof PdfStructureElement ? (PdfStructureElement) parent : null;
                        if (pdfStructureElement != null) {
                            this.elementsParents.put(next.getKey(), pdfStructureElement.getElementId());
                        }
                        this.externallyStoredStructElements.put(next.getKey(), this.externalCache.put(value));
                        it.remove();
                    } catch (IOException e) {
                        throw new ExceptionConverter(e);
                    }
                }
            }
        }
    }

    public Set<AccessibleElementId> getStructElements() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.externallyStoredStructElements.keySet());
        hashSet.addAll(this.structElements.keySet());
        return hashSet;
    }
}
