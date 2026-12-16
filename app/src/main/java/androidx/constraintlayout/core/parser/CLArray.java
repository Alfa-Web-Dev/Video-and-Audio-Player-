package androidx.constraintlayout.core.parser;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class CLArray extends CLContainer {
    public CLArray(char[] r3) {
        super(r3);
    }

    public static CLElement allocate(char[] r3) {
        return new CLArray(r3);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toFormattedJSON(int r8, int r9) {
        StringBuilder r3 = new StringBuilder();
        String r4 = toJSON();
        if (r9 <= 0) goto L5;
    L7:
        r3.append("[\n");
        Iterator<CLElement> r5 = this.mElements.iterator();
        boolean r6 = true;
    L9:
        if (r5.hasNext() == false) goto L15;
        CLElement r7 = r5.next();
        if (r6 == true) goto L13;
        r3.append(",\n");
    L14:
        addIndent(r3, CLElement.sBaseIndent + r8);
        r3.append(r7.toFormattedJSON(CLElement.sBaseIndent + r8, r9 - 1));
        goto L9
    L13:
        r6 = false;
        goto L14
    L15:
        r3.append("\n");
        addIndent(r3, r8);
        r3.append("]");
    L17:
        return r3.toString();
    L5:
        if ((r4.length() + r8) >= CLElement.sMaxLine) goto L7;
        r3.append(r4);
        goto L17
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toJSON() {
        StringBuilder r3 = new StringBuilder(getDebugName() + "[");
        boolean r4 = true;
        int r5 = 0;
    L4:
        if (r5 >= this.mElements.size()) goto L10;
        if (r4 == true) goto L7;
        r3.append(", ");
    L8:
        r3.append(this.mElements.get(r5).toJSON());
        r5 = r5 + 1;
        goto L4
    L7:
        r4 = false;
        goto L8
    L10:
        return r3 + "]";
    }
}
