package androidx.constraintlayout.core.parser;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CLKey extends CLContainer {
    private static ArrayList<String> sSections;

    static {
        ArrayList<String> r3 = new ArrayList();
        sSections = r3;
        r3.add("ConstraintSets");
        sSections.add("Variables");
        sSections.add("Generate");
        sSections.add(TypedValues.TransitionType.NAME);
        sSections.add("KeyFrames");
        sSections.add(TypedValues.AttributesType.NAME);
        sSections.add("KeyPositions");
        sSections.add("KeyCycles");
    }

    public CLKey(char[] r3) {
        super(r3);
    }

    public static CLElement allocate(char[] r3) {
        return new CLKey(r3);
    }

    @Override // androidx.constraintlayout.core.parser.CLContainer, androidx.constraintlayout.core.parser.CLElement
    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof CLKey) == false) goto L12;
        if (Objects.equals(getName(), ((CLKey) r3).getName()) == true) goto L12;
        return false;
    L12:
        return super.equals(r3);
    }

    public String getName() {
        return content();
    }

    public CLElement getValue() {
        if (this.mElements.size() > 0) goto L5;
        return null;
    L5:
        return this.mElements.get(0);
    }

    @Override // androidx.constraintlayout.core.parser.CLContainer, androidx.constraintlayout.core.parser.CLElement
    public int hashCode() {
        return super.hashCode();
    }

    public void set(CLElement r3) {
        if (this.mElements.size() <= 0) goto L6;
        this.mElements.set(0, r3);
        return;
    L6:
        this.mElements.add(r3);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toFormattedJSON(int r6, int r7) {
        StringBuilder r3 = new StringBuilder(getDebugName());
        addIndent(r3, r6);
        String r4 = content();
        if (this.mElements.size() <= 0) goto L17;
        r3.append(r4);
        r3.append(": ");
        if (sSections.contains(r4) == false) goto L8;
        r7 = 3;
    L8:
        if (r7 <= 0) goto L10;
        r3.append(this.mElements.get(0).toFormattedJSON(r6, r7 - 1));
    L15:
        return r3.toString();
    L10:
        String r5 = this.mElements.get(0).toJSON();
        if ((r5.length() + r6) >= CLElement.sMaxLine) goto L13;
        r3.append(r5);
        goto L15
    L13:
        r3.append(this.mElements.get(0).toFormattedJSON(r6, r7 - 1));
        goto L15
    L17:
        return r4 + ": <> ";
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toJSON() {
        if (this.mElements.size() <= 0) goto L7;
        return getDebugName() + content() + ": " + this.mElements.get(0).toJSON();
    L7:
        return getDebugName() + content() + ": <> ";
    }

    public static CLElement allocate(String r3, CLElement r4) {
        CLKey r5 = new CLKey(r3.toCharArray());
        r5.setStart(0);
        r5.setEnd(r3.length() - 1);
        r5.set(r4);
        return r5;
    }
}
