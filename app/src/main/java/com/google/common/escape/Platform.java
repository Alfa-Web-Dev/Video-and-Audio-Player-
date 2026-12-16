package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Platform {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f37270a = null;

    static {
        f37270a = new AnonymousClass1();
    }

    static char[] a() {
        return (char[]) f37270a.get();
    }
}
