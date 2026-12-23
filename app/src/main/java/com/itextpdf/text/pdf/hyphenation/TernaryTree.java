package com.itextpdf.text.pdf.hyphenation;

import java.io.Serializable;
import java.util.Enumeration;
import java.util.Stack;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class TernaryTree implements Cloneable, Serializable {
    protected static final int BLOCK_SIZE = 2048;
    private static final long serialVersionUID = 5313366505322983510L;

    /* JADX INFO: renamed from: eq */
    protected char[] f476eq;
    protected char freenode;

    /* JADX INFO: renamed from: hi */
    protected char[] f477hi;

    /* JADX INFO: renamed from: kv */
    protected CharVector f478kv;
    protected int length;

    /* JADX INFO: renamed from: lo */
    protected char[] f479lo;
    protected char root;

    /* JADX INFO: renamed from: sc */
    protected char[] f480sc;

    TernaryTree() {
        init();
    }

    protected void init() {
        this.root = (char) 0;
        this.freenode = (char) 1;
        this.length = 0;
        this.f479lo = new char[2048];
        this.f477hi = new char[2048];
        this.f476eq = new char[2048];
        this.f480sc = new char[2048];
        this.f478kv = new CharVector();
    }

    public void insert(String str, char c) {
        int length = str.length() + 1;
        int i = this.freenode + length;
        char[] cArr = this.f476eq;
        if (i > cArr.length) {
            redimNodeArrays(cArr.length + 2048);
        }
        int i2 = length - 1;
        char[] cArr2 = new char[length];
        str.getChars(0, i2, cArr2, 0);
        cArr2[i2] = 0;
        this.root = insert(this.root, cArr2, 0, c);
    }

    public void insert(char[] cArr, int i, char c) {
        int iStrlen = this.freenode + strlen(cArr) + 1;
        char[] cArr2 = this.f476eq;
        if (iStrlen > cArr2.length) {
            redimNodeArrays(cArr2.length + 2048);
        }
        this.root = insert(this.root, cArr, i, c);
    }

    private char insert(char c, char[] cArr, int i, char c2) {
        int iStrlen = strlen(cArr, i);
        if (c == 0) {
            char c3 = this.freenode;
            this.freenode = (char) (c3 + 1);
            this.f476eq[c3] = c2;
            this.length++;
            this.f477hi[c3] = 0;
            if (iStrlen > 0) {
                this.f480sc[c3] = CharCompanionObject.MAX_VALUE;
                this.f479lo[c3] = (char) this.f478kv.alloc(iStrlen + 1);
                strcpy(this.f478kv.getArray(), this.f479lo[c3], cArr, i);
            } else {
                this.f480sc[c3] = 0;
                this.f479lo[c3] = 0;
            }
            return c3;
        }
        char[] cArr2 = this.f480sc;
        if (cArr2[c] == 65535) {
            char c4 = this.freenode;
            this.freenode = (char) (c4 + 1);
            char[] cArr3 = this.f479lo;
            cArr3[c4] = cArr3[c];
            char[] cArr4 = this.f476eq;
            cArr4[c4] = cArr4[c];
            cArr3[c] = 0;
            if (iStrlen > 0) {
                cArr2[c] = this.f478kv.get(cArr3[c4]);
                this.f476eq[c] = c4;
                char[] cArr5 = this.f479lo;
                cArr5[c4] = (char) (cArr5[c4] + 1);
                if (this.f478kv.get(cArr5[c4]) == 0) {
                    this.f479lo[c4] = 0;
                    this.f480sc[c4] = 0;
                    this.f477hi[c4] = 0;
                } else {
                    this.f480sc[c4] = CharCompanionObject.MAX_VALUE;
                }
            } else {
                cArr2[c4] = CharCompanionObject.MAX_VALUE;
                this.f477hi[c] = c4;
                cArr2[c] = 0;
                cArr4[c] = c2;
                this.length++;
                return c;
            }
        }
        char c5 = cArr[i];
        char[] cArr6 = this.f480sc;
        if (c5 < cArr6[c]) {
            char[] cArr7 = this.f479lo;
            cArr7[c] = insert(cArr7[c], cArr, i, c2);
        } else if (c5 != cArr6[c]) {
            char[] cArr8 = this.f477hi;
            cArr8[c] = insert(cArr8[c], cArr, i, c2);
        } else if (c5 != 0) {
            char[] cArr9 = this.f476eq;
            cArr9[c] = insert(cArr9[c], cArr, i + 1, c2);
        } else {
            this.f476eq[c] = c2;
        }
        return c;
    }

    public static int strcmp(char[] cArr, int i, char[] cArr2, int i2) {
        while (cArr[i] == cArr2[i2]) {
            if (cArr[i] == 0) {
                return 0;
            }
            i++;
            i2++;
        }
        return cArr[i] - cArr2[i2];
    }

    public static int strcmp(String str, char[] cArr, int i) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i + i2;
            int iCharAt = str.charAt(i2) - cArr[i3];
            if (iCharAt != 0 || cArr[i3] == 0) {
                return iCharAt;
            }
            i2++;
        }
        int i4 = i + i2;
        if (cArr[i4] != 0) {
            return -cArr[i4];
        }
        return 0;
    }

    public static void strcpy(char[] cArr, int i, char[] cArr2, int i2) {
        while (cArr2[i2] != 0) {
            cArr[i] = cArr2[i2];
            i++;
            i2++;
        }
        cArr[i] = 0;
    }

    public static int strlen(char[] cArr, int i) {
        int i2 = 0;
        while (i < cArr.length && cArr[i] != 0) {
            i2++;
            i++;
        }
        return i2;
    }

    public static int strlen(char[] cArr) {
        return strlen(cArr, 0);
    }

    public int find(String str) {
        int length = str.length();
        char[] cArr = new char[length + 1];
        str.getChars(0, length, cArr, 0);
        cArr[length] = 0;
        return find(cArr, 0);
    }

    public int find(char[] cArr, int i) {
        char c = this.root;
        while (c != 0) {
            char[] cArr2 = this.f480sc;
            if (cArr2[c] == 65535) {
                if (strcmp(cArr, i, this.f478kv.getArray(), this.f479lo[c]) == 0) {
                    return this.f476eq[c];
                }
                return -1;
            }
            char c2 = cArr[i];
            int i2 = c2 - cArr2[c];
            if (i2 == 0) {
                if (c2 == 0) {
                    return this.f476eq[c];
                }
                i++;
                c = this.f476eq[c];
            } else if (i2 < 0) {
                c = this.f479lo[c];
            } else {
                c = this.f477hi[c];
            }
        }
        return -1;
    }

    public boolean knows(String str) {
        return find(str) >= 0;
    }

    private void redimNodeArrays(int i) {
        char[] cArr = this.f479lo;
        int length = i < cArr.length ? i : cArr.length;
        char[] cArr2 = new char[i];
        System.arraycopy(cArr, 0, cArr2, 0, length);
        this.f479lo = cArr2;
        char[] cArr3 = new char[i];
        System.arraycopy(this.f477hi, 0, cArr3, 0, length);
        this.f477hi = cArr3;
        char[] cArr4 = new char[i];
        System.arraycopy(this.f476eq, 0, cArr4, 0, length);
        this.f476eq = cArr4;
        char[] cArr5 = new char[i];
        System.arraycopy(this.f480sc, 0, cArr5, 0, length);
        this.f480sc = cArr5;
    }

    public int size() {
        return this.length;
    }

    public Object clone() {
        TernaryTree ternaryTree = new TernaryTree();
        ternaryTree.f479lo = (char[]) this.f479lo.clone();
        ternaryTree.f477hi = (char[]) this.f477hi.clone();
        ternaryTree.f476eq = (char[]) this.f476eq.clone();
        ternaryTree.f480sc = (char[]) this.f480sc.clone();
        ternaryTree.f478kv = (CharVector) this.f478kv.clone();
        ternaryTree.root = this.root;
        ternaryTree.freenode = this.freenode;
        ternaryTree.length = this.length;
        return ternaryTree;
    }

    protected void insertBalanced(String[] strArr, char[] cArr, int i, int i2) {
        if (i2 < 1) {
            return;
        }
        int i3 = i2 >> 1;
        int i4 = i3 + i;
        insert(strArr[i4], cArr[i4]);
        insertBalanced(strArr, cArr, i, i3);
        insertBalanced(strArr, cArr, i4 + 1, (i2 - i3) - 1);
    }

    public void balance() {
        int i = this.length;
        String[] strArr = new String[i];
        char[] cArr = new char[i];
        Iterator iterator = new Iterator();
        int i2 = 0;
        while (iterator.hasMoreElements()) {
            cArr[i2] = iterator.getValue();
            strArr[i2] = iterator.nextElement();
            i2++;
        }
        init();
        insertBalanced(strArr, cArr, 0, i);
    }

    public void trimToSize() {
        balance();
        redimNodeArrays(this.freenode);
        CharVector charVector = new CharVector();
        charVector.alloc(1);
        compact(charVector, new TernaryTree(), this.root);
        this.f478kv = charVector;
        charVector.trimToSize();
    }

    private void compact(CharVector charVector, TernaryTree ternaryTree, char c) {
        if (c == 0) {
            return;
        }
        if (this.f480sc[c] == 65535) {
            int iFind = ternaryTree.find(this.f478kv.getArray(), this.f479lo[c]);
            if (iFind < 0) {
                iFind = charVector.alloc(strlen(this.f478kv.getArray(), this.f479lo[c]) + 1);
                strcpy(charVector.getArray(), iFind, this.f478kv.getArray(), this.f479lo[c]);
                ternaryTree.insert(charVector.getArray(), iFind, (char) iFind);
            }
            this.f479lo[c] = (char) iFind;
            return;
        }
        compact(charVector, ternaryTree, this.f479lo[c]);
        if (this.f480sc[c] != 0) {
            compact(charVector, ternaryTree, this.f476eq[c]);
        }
        compact(charVector, ternaryTree, this.f477hi[c]);
    }

    public Enumeration<String> keys() {
        return new Iterator();
    }

    public class Iterator implements Enumeration<String> {
        String curkey;
        int cur = -1;

        /* JADX INFO: renamed from: ns */
        Stack<Item> f482ns = new Stack<>();

        /* JADX INFO: renamed from: ks */
        StringBuffer f481ks = new StringBuffer();

        private class Item implements Cloneable {
            char child;
            char parent;

            public Item() {
                this.parent = (char) 0;
                this.child = (char) 0;
            }

            public Item(char c, char c2) {
                this.parent = c;
                this.child = c2;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
            public Item m412clone() {
                return Iterator.this.new Item(this.parent, this.child);
            }
        }

        public Iterator() {
            rewind();
        }

        public void rewind() {
            this.f482ns.removeAllElements();
            this.f481ks.setLength(0);
            this.cur = TernaryTree.this.root;
            run();
        }

        @Override // java.util.Enumeration
        public String nextElement() {
            String str = this.curkey;
            this.cur = m58up();
            run();
            return str;
        }

        public char getValue() {
            if (this.cur >= 0) {
                return TernaryTree.this.f476eq[this.cur];
            }
            return (char) 0;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.cur != -1;
        }

        /* JADX INFO: renamed from: up */
        private int m58up() {
            new Item();
            if (this.f482ns.empty()) {
                return -1;
            }
            if (this.cur != 0 && TernaryTree.this.f480sc[this.cur] == 0) {
                return TernaryTree.this.f479lo[this.cur];
            }
            char c = 0;
            do {
                for (boolean z = true; z; z = false) {
                    Item itemPop = this.f482ns.pop();
                    itemPop.child = (char) (itemPop.child + 1);
                    char c2 = itemPop.child;
                    if (c2 != 1) {
                        if (c2 == 2) {
                            c = TernaryTree.this.f477hi[itemPop.parent];
                            this.f482ns.push(itemPop.m412clone());
                            if (this.f481ks.length() > 0) {
                                StringBuffer stringBuffer = this.f481ks;
                                stringBuffer.setLength(stringBuffer.length() - 1);
                            }
                        }
                    } else if (TernaryTree.this.f480sc[itemPop.parent] != 0) {
                        c = TernaryTree.this.f476eq[itemPop.parent];
                        this.f482ns.push(itemPop.m412clone());
                        this.f481ks.append(TernaryTree.this.f480sc[itemPop.parent]);
                    } else {
                        itemPop.child = (char) (itemPop.child + 1);
                        this.f482ns.push(itemPop.m412clone());
                        c = TernaryTree.this.f477hi[itemPop.parent];
                    }
                }
                return c;
            } while (!this.f482ns.empty());
            return -1;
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
        private int run() {
            if (this.cur == -1) {
                return -1;
            }
            boolean z = false;
            while (true) {
                if (this.cur != 0) {
                    if (TernaryTree.this.f480sc[this.cur] != 65535) {
                        this.f482ns.push(new Item((char) this.cur, (char) 0));
                        if (TernaryTree.this.f480sc[this.cur] != 0) {
                            this.cur = TernaryTree.this.f479lo[this.cur];
                        }
                    }
                    z = true;
                }
                if (!z) {
                    int iM58up = m58up();
                    this.cur = iM58up;
                    if (iM58up == -1) {
                        return -1;
                    }
                } else {
                    StringBuffer stringBuffer = new StringBuffer(this.f481ks.toString());
                    if (TernaryTree.this.f480sc[this.cur] == 65535) {
                        for (int i = TernaryTree.this.f479lo[this.cur]; TernaryTree.this.f478kv.get(i) != 0; i++) {
                            stringBuffer.append(TernaryTree.this.f478kv.get(i));
                        }
                    }
                    this.curkey = stringBuffer.toString();
                    return 0;
                }
            }
        }
    }

    public void printStats() {
        System.out.println("Number of keys = " + Integer.toString(this.length));
        System.out.println("Node count = " + Integer.toString(this.freenode));
        System.out.println("Key Array length = " + Integer.toString(this.f478kv.length()));
    }
}
