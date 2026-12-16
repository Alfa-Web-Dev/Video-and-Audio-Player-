package com.google.android.play.core.splitcompat;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class zzb extends zzt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f34655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34656b;

    zzb(File r3, String r4) {
        if (r3 == null) goto L11;
        this.f34655a = r3;
        if (r4 == null) goto L9;
        this.f34656b = r4;
        return;
    L9:
        throw new NullPointerException("Null splitId");
    L11:
        throw new NullPointerException("Null splitFile");
    }

    @Override // com.google.android.play.core.splitcompat.zzt
    final File a() {
        return this.f34655a;
    }

    @Override // com.google.android.play.core.splitcompat.zzt
    final String b() {
        return this.f34656b;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzt) == false) goto L12;
        zzt r6 = (zzt) r5;
        if (this.f34655a.equals(r6.a()) == false) goto L12;
        if (this.f34656b.equals(r6.b()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r3 = this.f34655a.hashCode() ^ 1000003;
        int r4 = r3 * 1000003;
        return r4 ^ this.f34656b.hashCode();
    }

    public final String toString() {
        return "SplitFileInfo{splitFile=" + this.f34655a.toString() + ", splitId=" + this.f34656b + "}";
    }
}
