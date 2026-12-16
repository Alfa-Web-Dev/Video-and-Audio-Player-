package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class KeyFrames {
    ArrayList<Keys> mKeys;

    public KeyFrames() {
        this.mKeys = new ArrayList();
    }

    public void add(Keys r3) {
        this.mKeys.add(r3);
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        if (this.mKeys.isEmpty() == true) goto L10;
        r3.append("keyFrames:{\n");
        Iterator<Keys> r4 = this.mKeys.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        r3.append(r4.next().toString());
        goto L6
    L8:
        r3.append("},\n");
    L10:
        return r3.toString();
    }
}
