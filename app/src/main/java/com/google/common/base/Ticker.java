package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Ticker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Ticker f35839a = null;

    static {
        f35839a = new AnonymousClass1();
    }

    protected Ticker() {
    }

    public static Ticker b() {
        return f35839a;
    }

    public abstract long a();
}
