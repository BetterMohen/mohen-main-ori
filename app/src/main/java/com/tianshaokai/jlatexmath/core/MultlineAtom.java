package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class MultlineAtom extends Atom {
    public static final int GATHER = 1;
    public static final int GATHERED = 2;
    public static final int MULTLINE = 0;
    public static SpaceAtom vsep_in = new SpaceAtom(1, 0.0f, 1.0f, 0.0f);
    private ArrayOfAtoms column;
    private boolean isPartial;
    private int type;

    public MultlineAtom(boolean isPartial, ArrayOfAtoms column, int type) {
        this.isPartial = isPartial;
        this.column = column;
        this.type = type;
    }

    public MultlineAtom(ArrayOfAtoms column, int type) {
        this(false, column, type);
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        float textwidth = env.getTextwidth();
        if (textwidth != Float.POSITIVE_INFINITY) {
            if (this.type != 2) {
                VerticalBox verticalBox = new VerticalBox();
                Atom atom = this.column.array.get(0).get(0);
                int i = this.type == 1 ? 2 : 0;
                if (atom.alignment != -1) {
                    i = atom.alignment;
                }
                verticalBox.add(new HorizontalBox(atom.createBox(env), textwidth, i));
                Box boxCreateBox = vsep_in.createBox(env);
                for (int i2 = 1; i2 < this.column.row - 1; i2++) {
                    Atom atom2 = this.column.array.get(i2).get(0);
                    int i3 = atom2.alignment != -1 ? atom2.alignment : 2;
                    verticalBox.add(boxCreateBox);
                    verticalBox.add(new HorizontalBox(atom2.createBox(env), textwidth, i3));
                }
                if (this.column.row > 1) {
                    Atom atom3 = this.column.array.get(this.column.row - 1).get(0);
                    int i4 = this.type != 1 ? 1 : 2;
                    if (atom3.alignment != -1) {
                        i4 = atom3.alignment;
                    }
                    verticalBox.add(boxCreateBox);
                    verticalBox.add(new HorizontalBox(atom3.createBox(env), textwidth, i4));
                }
                float height = (verticalBox.getHeight() + verticalBox.getDepth()) / 2.0f;
                verticalBox.setHeight(height);
                verticalBox.setDepth(height);
                return verticalBox;
            }
        }
        return new MatrixAtom(this.isPartial, this.column, "").createBox(env);
    }
}
