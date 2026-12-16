package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintSet {
    ArrayList<Constraint> mConstraints;
    ArrayList<Helper> mHelpers;
    private final String mName;

    public ConstraintSet(String r3) {
        this.mConstraints = new ArrayList();
        this.mHelpers = new ArrayList();
        this.mName = r3;
    }

    public void add(Constraint r3) {
        this.mConstraints.add(r3);
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder(this.mName + ":{\n");
        if (this.mConstraints.isEmpty() == true) goto L9;
        Iterator<Constraint> r4 = this.mConstraints.iterator();
    L6:
        if (r4.hasNext() == false) goto L9;
        r3.append(r4.next().toString());
    L9:
        if (this.mHelpers.isEmpty() == true) goto L14;
        Iterator<Helper> r5 = this.mHelpers.iterator();
    L12:
        if (r5.hasNext() == false) goto L14;
        r3.append(r5.next().toString());
    L14:
        r3.append("},\n");
        return r3.toString();
    }

    public void add(Helper r3) {
        this.mHelpers.add(r3);
    }
}
