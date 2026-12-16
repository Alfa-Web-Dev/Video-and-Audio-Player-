package androidx.constraintlayout.core.parser;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class CLString extends CLElement {
    public CLString(char[] r3) {
        super(r3);
    }

    public static CLElement allocate(char[] r3) {
        return new CLString(r3);
    }

    @NonNull
    public static CLString from(@NonNull String r3) {
        CLString r4 = new CLString(r3.toCharArray());
        r4.setStart(0);
        r4.setEnd(r3.length() - 1);
        return r4;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof CLString) == false) goto L11;
        if (content().equals(((CLString) r4).content()) == false) goto L11;
        return true;
    L11:
        return super.equals(r4);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public int hashCode() {
        return super.hashCode();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toFormattedJSON(int r3, int r4) {
        StringBuilder r5 = new StringBuilder();
        addIndent(r5, r3);
        r5.append("'");
        r5.append(content());
        r5.append("'");
        return r5.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toJSON() {
        return "'" + content() + "'";
    }
}
