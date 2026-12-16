package androidx.core.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class Pair<F, S> {
    public final F first;
    public final S second;

    public Pair(F r3, S r4) {
        this.first = r3;
        this.second = r4;
    }

    @NonNull
    public static <A, B> Pair<A, B> create(A r3, B r4) {
        return new Pair(r3, r4);
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof Pair) == true) goto L5;
        return false;
    L5:
        Pair r5 = (Pair) r4;
        if (ObjectsCompat.equals(r5.first, this.first) == true) goto L8;
    L11:
        return false;
    L8:
        if (ObjectsCompat.equals(r5.second, this.second) == false) goto L11;
        return true;
    }

    public int hashCode() {
        F r3 = this.first;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        S r6 = this.second;
        if (r6 == null) goto L11;
        r4 = r6.hashCode();
    L11:
        return r5 ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @NonNull
    public String toString() {
        return "Pair{" + this.first + " " + this.second + "}";
    }
}
