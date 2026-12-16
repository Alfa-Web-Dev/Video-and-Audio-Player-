package com.airbnb.lottie.model;

import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MutablePair<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f22829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f22830b;

    public MutablePair() {
    }

    private static boolean a(Object r3, Object r4) {
        if (r3 == r4) goto L9;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.equals(r4) == true) goto L12;
        return false;
    L12:
        return true;
    L9:
        return true;
    }

    public void b(Object r3, Object r4) {
        this.f22829a = r3;
        this.f22830b = r4;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof Pair) == true) goto L5;
        return false;
    L5:
        Pair r5 = (Pair) r4;
        if (a(r5.first, this.f22829a) == true) goto L8;
    L11:
        return false;
    L8:
        if (a(r5.second, this.f22830b) == false) goto L11;
        return true;
    }

    public int hashCode() {
        Object r3 = this.f22829a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        Object r6 = this.f22830b;
        if (r6 == null) goto L11;
        r4 = r6.hashCode();
    L11:
        return r5 ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "Pair{" + this.f22829a + " " + this.f22830b + "}";
    }
}
