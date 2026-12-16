package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class ThreadFactoryBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f38335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f38336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f38337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ThreadFactory f38338e;

    public ThreadFactoryBuilder() {
        this.f38334a = null;
        this.f38335b = null;
        this.f38336c = null;
        this.f38337d = null;
        this.f38338e = null;
    }

    static /* synthetic */ String a(String r3, Object[] r4) {
        return d(r3, r4);
    }

    private static ThreadFactory c(ThreadFactoryBuilder r9) {
        final String r3 = r9.f38334a;
        final Boolean r4 = r9.f38335b;
        final Integer r5 = r9.f38336c;
        final Thread.UncaughtExceptionHandler r6 = r9.f38337d;
        ThreadFactory r10 = r9.f38338e;
        if (r10 == null) goto L5;
    L4:
        final ThreadFactory r7 = r10;
        if (r3 == null) goto L9;
        AtomicLong r11 = new AtomicLong(0);
    L8:
        final AtomicLong r8 = r11;
        return new AnonymousClass1(r7, r3, r8, r4, r5, r6);
    L9:
        r11 = null;
        goto L8
    L5:
        r10 = Executors.defaultThreadFactory();
        goto L4
    }

    private static String d(String r3, Object... r4) {
        return String.format(Locale.ROOT, r3, r4);
    }

    public ThreadFactory b() {
        return c(this);
    }

    public ThreadFactoryBuilder e(boolean r3) {
        this.f38335b = Boolean.valueOf(r3);
        return this;
    }

    public ThreadFactoryBuilder f(String r3) {
        d(r3, new Object[]{0});
        this.f38334a = r3;
        return this;
    }
}
