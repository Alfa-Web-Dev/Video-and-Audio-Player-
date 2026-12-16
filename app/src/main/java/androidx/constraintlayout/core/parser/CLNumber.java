package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLNumber extends CLElement {
    float mValue;

    public CLNumber(char[] r3) {
        super(r3);
        this.mValue = Float.NaN;
    }

    public static CLElement allocate(char[] r3) {
        return new CLNumber(r3);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CLNumber) == false) goto L15;
        float r3 = getFloat();
        float r6 = ((CLNumber) r5).getFloat();
        if (Float.isNaN(r3) == false) goto L13;
        if (Float.isNaN(r6) == false) goto L13;
        return true;
    L13:
        if (r3 != r6) goto L15;
        return true;
    L15:
        return false;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public float getFloat() {
        if (Float.isNaN(this.mValue) == false) goto L8;
        if (hasContent() == false) goto L8;
        this.mValue = Float.parseFloat(content());
    L8:
        return this.mValue;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public int getInt() {
        if (Float.isNaN(this.mValue) == false) goto L8;
        if (hasContent() == false) goto L8;
        this.mValue = Integer.parseInt(content());
    L8:
        return (int) this.mValue;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public int hashCode() {
        int r3 = super.hashCode() * 31;
        float r4 = this.mValue;
        if (r4 == 0.0f) goto L5;
        int r5 = Float.floatToIntBits(r4);
    L7:
        return r3 + r5;
    L5:
        r5 = 0;
        goto L7
    }

    public boolean isInt() {
        float r3 = getFloat();
        if (((int) r3) != r3) goto L6;
        return true;
    L6:
        return false;
    }

    public void putValue(float r3) {
        this.mValue = r3;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toFormattedJSON(int r3, int r4) {
        StringBuilder r5 = new StringBuilder();
        addIndent(r5, r3);
        float r6 = getFloat();
        int r7 = (int) r6;
        if (r7 != r6) goto L5;
        r5.append(r7);
    L7:
        return r5.toString();
    L5:
        r5.append(r6);
        goto L7
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toJSON() {
        float r3 = getFloat();
        int r4 = (int) r3;
        if (r4 != r3) goto L7;
        return "" + r4;
    L7:
        return "" + r3;
    }

    public CLNumber(float r3) {
        super(null);
        this.mValue = r3;
    }
}
