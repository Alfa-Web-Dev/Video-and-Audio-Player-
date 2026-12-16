package com.google.api.client.util.escape;

/* JADX INFO: loaded from: classes4.dex */
final class Platform {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f35621a = null;

    static {
        f35621a = new AnonymousClass1();
    }

    static char[] a() {
        return (char[]) f35621a.get();
    }
}
