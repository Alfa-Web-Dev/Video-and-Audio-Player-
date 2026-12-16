package org.objectweb.asm;

import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ConstantDynamic {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f99564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f99565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handle f99566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object[] f99567d;

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConstantDynamic) == true) goto L8;
        return false;
    L8:
        ConstantDynamic r6 = (ConstantDynamic) r5;
        if (this.f99564a.equals(r6.f99564a) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.f99565b.equals(r6.f99565b) == false) goto L17;
        if (this.f99566c.equals(r6.f99566c) == false) goto L17;
        if (Arrays.equals(this.f99567d, r6.f99567d) == false) goto L17;
        return true;
    }

    public int hashCode() {
        return ((this.f99564a.hashCode() ^ Integer.rotateLeft(this.f99565b.hashCode(), 8)) ^ Integer.rotateLeft(this.f99566c.hashCode(), 16)) ^ Integer.rotateLeft(Arrays.hashCode(this.f99567d), 24);
    }

    public String toString() {
        return this.f99564a + " : " + this.f99565b + TokenParser.SP + this.f99566c + TokenParser.SP + Arrays.toString(this.f99567d);
    }
}
