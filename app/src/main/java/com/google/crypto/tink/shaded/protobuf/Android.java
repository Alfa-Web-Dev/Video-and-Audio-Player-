package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class Android {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f39997a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f39998b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class f39999c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f40000d = false;

    static {
        f39999c = a("libcore.io.Memory");
        if (f39997a == false) goto L5;
    L7:
        boolean r3 = false;
    L8:
        f40000d = r3;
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
        return f39999c;
    }

    static boolean c() {
        if (f39997a == false) goto L5;
        return true;
    L5:
        if (f39999c != null) goto L7;
        return false;
    L7:
        if (f40000d == false) goto L14;
        return false;
    L14:
        return true;
    }
}
