package androidx.constraintlayout.core.parser;

import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class CLObject extends CLContainer implements Iterable<CLKey> {

    private static class CLObjectIterator implements Iterator<CLKey> {
        int mIndex;
        CLObject mObject;

        CLObjectIterator(CLObject r3) {
            this.mIndex = 0;
            this.mObject = r3;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.mIndex >= this.mObject.size()) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ CLKey next() {
            return next();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public CLKey next() {
            CLKey r3 = (CLKey) this.mObject.mElements.get(this.mIndex);
            this.mIndex++;
            return r3;
        }
    }

    public CLObject(char[] r3) {
        super(r3);
    }

    public static CLObject allocate(char[] r3) {
        return new CLObject(r3);
    }

    @Override // androidx.constraintlayout.core.parser.CLContainer, androidx.constraintlayout.core.parser.CLElement
    @NonNull
    public /* bridge */ /* synthetic */ CLContainer clone() {
        return clone();
    }

    @Override // java.lang.Iterable
    public Iterator<CLKey> iterator() {
        return new CLObjectIterator(this);
    }

    public String toFormattedJSON() {
        return toFormattedJSON(0, 0);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toJSON() {
        StringBuilder r3 = new StringBuilder(getDebugName() + "{ ");
        Iterator<CLElement> r4 = this.mElements.iterator();
        boolean r5 = true;
    L4:
        if (r4.hasNext() == false) goto L10;
        CLElement r6 = r4.next();
        if (r5 == true) goto L8;
        r3.append(", ");
    L9:
        r3.append(r6.toJSON());
        goto L4
    L8:
        r5 = false;
        goto L9
    L10:
        r3.append(" }");
        return r3.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLContainer, androidx.constraintlayout.core.parser.CLElement
    @NonNull
    public /* bridge */ /* synthetic */ CLElement clone() {
        return clone();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toFormattedJSON(int r8, int r9) {
        StringBuilder r3 = new StringBuilder(getDebugName());
        r3.append("{\n");
        Iterator<CLElement> r4 = this.mElements.iterator();
        boolean r5 = true;
    L4:
        if (r4.hasNext() == false) goto L10;
        CLElement r6 = r4.next();
        if (r5 == true) goto L8;
        r3.append(",\n");
    L9:
        r3.append(r6.toFormattedJSON(CLElement.sBaseIndent + r8, r9 - 1));
        goto L4
    L8:
        r5 = false;
        goto L9
    L10:
        r3.append("\n");
        addIndent(r3, r8);
        r3.append("}");
        return r3.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLContainer, androidx.constraintlayout.core.parser.CLElement
    @NonNull
    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo40clone() throws CloneNotSupportedException {
        return clone();
    }

    @Override // androidx.constraintlayout.core.parser.CLContainer, androidx.constraintlayout.core.parser.CLElement
    @NonNull
    public CLObject clone() {
        return (CLObject) super.clone();
    }
}
