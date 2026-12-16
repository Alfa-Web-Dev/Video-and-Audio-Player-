package com.google.android.datatransport;

/* JADX INFO: loaded from: classes3.dex */
public final class Encoding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32812a;

    private Encoding(String r3) {
        if (r3 == null) goto L7;
        this.f32812a = r3;
        return;
    L7:
        throw new NullPointerException("name is null");
    }

    public static Encoding b(String r3) {
        return new Encoding(r3);
    }

    public String a() {
        return this.f32812a;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof Encoding) == true) goto L10;
        return false;
    L10:
        return this.f32812a.equals(((Encoding) r3).f32812a);
    }

    public int hashCode() {
        return this.f32812a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f32812a + "\"}";
    }
}
