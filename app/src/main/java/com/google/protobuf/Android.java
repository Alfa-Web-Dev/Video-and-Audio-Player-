package com.google.protobuf;

/* JADX INFO: loaded from: classes5.dex */
final class Android {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f45082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f45083b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f45084c = false;

    static {
        f45083b = a("libcore.io.Memory");
        if (f45082a == false) goto L5;
    L7:
        boolean r3 = false;
    L8:
        f45084c = r3;
        return;
    L5:
        if (a("org.robolectric.Robolectric") == null) goto L7;
        r3 = true;
        goto L8
    }

    private static Class a(String r3) {
        return Class.forName(r3);
    L4:
        return null;
    }

    static Class b() {
        return f45083b;
    }

    static boolean c() {
        if (f45082a == false) goto L5;
        return true;
    L5:
        if (f45083b != null) goto L7;
        return false;
    L7:
        if (f45084c == false) goto L14;
        return false;
    L14:
        return true;
    }
}
