package com.google.firebase.platforminfo;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_LibraryVersion extends LibraryVersion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44436b;

    AutoValue_LibraryVersion(String r3, String r4) {
        if (r3 == null) goto L11;
        this.f44435a = r3;
        if (r4 == null) goto L9;
        this.f44436b = r4;
        return;
    L9:
        throw new NullPointerException("Null version");
    L11:
        throw new NullPointerException("Null libraryName");
    }

    @Override // com.google.firebase.platforminfo.LibraryVersion
    public String b() {
        return this.f44435a;
    }

    @Override // com.google.firebase.platforminfo.LibraryVersion
    public String c() {
        return this.f44436b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LibraryVersion) == false) goto L12;
        LibraryVersion r6 = (LibraryVersion) r5;
        if (this.f44435a.equals(r6.b()) == false) goto L12;
        if (this.f44436b.equals(r6.c()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return ((this.f44435a.hashCode() ^ 1000003) * 1000003) ^ this.f44436b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f44435a + ", version=" + this.f44436b + "}";
    }
}
