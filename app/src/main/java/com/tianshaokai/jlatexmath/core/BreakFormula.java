package com.tianshaokai.jlatexmath.core;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public final class BreakFormula {
    public static Box split(Box box, float width, float interline) {
        if (box instanceof HorizontalBox) {
            return split((HorizontalBox) box, width, interline);
        }
        return box instanceof VerticalBox ? split((VerticalBox) box, width, interline) : box;
    }

    public static Box split(HorizontalBox horizontalBox, float f, float f2) {
        VerticalBox verticalBox = new VerticalBox();
        Stack stack = new Stack();
        Box box = null;
        HorizontalBox horizontalBox2 = horizontalBox;
        while (horizontalBox2.width > f && canBreak(stack, horizontalBox2, f) != horizontalBox2.width) {
            Position position = (Position) stack.pop();
            HorizontalBox[] horizontalBoxArrSplit = position.hbox.split(position.index - 1);
            HorizontalBox horizontalBox3 = horizontalBoxArrSplit[0];
            HorizontalBox horizontalBox4 = horizontalBoxArrSplit[1];
            while (!stack.isEmpty()) {
                Position position2 = (Position) stack.pop();
                HorizontalBox[] horizontalBoxArrSplitRemove = position2.hbox.splitRemove(position2.index);
                horizontalBoxArrSplitRemove[0].add(horizontalBox3);
                horizontalBoxArrSplitRemove[1].add(0, horizontalBox4);
                horizontalBox3 = horizontalBoxArrSplitRemove[0];
                horizontalBox4 = horizontalBoxArrSplitRemove[1];
            }
            verticalBox.add(horizontalBox3, f2);
            box = horizontalBox4;
            horizontalBox2 = horizontalBox4;
        }
        if (box == null) {
            return horizontalBox2;
        }
        verticalBox.add(box, f2);
        return verticalBox;
    }

    private static Box split(VerticalBox vbox, float width, float interline) {
        VerticalBox verticalBox = new VerticalBox();
        Iterator<Box> it = vbox.children.iterator();
        while (it.hasNext()) {
            verticalBox.add(split(it.next(), width, interline));
        }
        return verticalBox;
    }

    private static float canBreak(Stack<Position> stack, HorizontalBox hbox, float width) {
        LinkedList<Box> linkedList = hbox.children;
        float[] fArr = new float[linkedList.size() + 1];
        int i = 0;
        fArr[0] = 0.0f;
        while (i < linkedList.size()) {
            Box box = linkedList.get(i);
            int i2 = i + 1;
            fArr[i2] = fArr[i] + box.width;
            if (fArr[i2] > width) {
                int breakPosition = getBreakPosition(hbox, i);
                if (box instanceof HorizontalBox) {
                    Stack stack2 = new Stack();
                    float fCanBreak = canBreak(stack2, (HorizontalBox) box, width - fArr[i]);
                    if (fCanBreak != box.width && (fArr[i] + fCanBreak <= width || breakPosition == -1)) {
                        stack.push(new Position(i - 1, hbox));
                        stack.addAll(stack2);
                        return fArr[i] + fCanBreak;
                    }
                }
                if (breakPosition != -1) {
                    stack.push(new Position(breakPosition, hbox));
                    return fArr[breakPosition];
                }
            }
            i = i2;
        }
        return hbox.width;
    }

    private static int getBreakPosition(HorizontalBox hb, int i) {
        if (hb.breakPositions == null) {
            return -1;
        }
        int i2 = 0;
        if (hb.breakPositions.size() == 1 && hb.breakPositions.get(0).intValue() <= i) {
            return hb.breakPositions.get(0).intValue();
        }
        while (i2 < hb.breakPositions.size()) {
            if (hb.breakPositions.get(i2).intValue() > i) {
                if (i2 == 0) {
                    return -1;
                }
                return hb.breakPositions.get(i2 - 1).intValue();
            }
            i2++;
        }
        return hb.breakPositions.get(i2 - 1).intValue();
    }

    private static class Position {
        HorizontalBox hbox;
        int index;

        Position(int index, HorizontalBox hbox) {
            this.index = index;
            this.hbox = hbox;
        }
    }
}
