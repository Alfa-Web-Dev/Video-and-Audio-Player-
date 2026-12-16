package com.google.common.base;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.common.annotations.GwtCompatible;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Stopwatch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ticker f35814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f35815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f35816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f35817d;

    /* JADX INFO: renamed from: com.google.common.base.Stopwatch$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f35818a = null;

        static {
            int[] r3 = new int[TimeUnit.values().length];
            f35818a = r3;
            r3[TimeUnit.NANOSECONDS.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f35818a[TimeUnit.MICROSECONDS.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f35818a[TimeUnit.MILLISECONDS.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f35818a[TimeUnit.SECONDS.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f35818a[TimeUnit.MINUTES.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f35818a[TimeUnit.HOURS.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f35818a[TimeUnit.DAYS.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    Stopwatch() {
        this.f35814a = Ticker.b();
    }

    private static String a(TimeUnit r3) {
        switch(AnonymousClass1.f35818a[r3.ordinal()]) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        return "d";
    L8:
        return CmcdData.STREAMING_FORMAT_HLS;
    L10:
        return "min";
    L12:
        return CmcdData.STREAMING_FORMAT_SS;
    L14:
        return "ms";
    L16:
        return "μs";
    L18:
        return "ns";
    L5:
        throw new AssertionError();
    }

    private static TimeUnit b(long r6) {
        TimeUnit r3 = TimeUnit.DAYS;
        TimeUnit r4 = TimeUnit.NANOSECONDS;
        if (r3.convert(r6, r4) <= 0) goto L5;
        return r3;
    L5:
        TimeUnit r5 = TimeUnit.HOURS;
        if (r5.convert(r6, r4) <= 0) goto L8;
        return r5;
    L8:
        TimeUnit r7 = TimeUnit.MINUTES;
        if (r7.convert(r6, r4) <= 0) goto L11;
        return r7;
    L11:
        TimeUnit r8 = TimeUnit.SECONDS;
        if (r8.convert(r6, r4) <= 0) goto L14;
        return r8;
    L14:
        TimeUnit r9 = TimeUnit.MILLISECONDS;
        if (r9.convert(r6, r4) <= 0) goto L17;
        return r9;
    L17:
        TimeUnit r10 = TimeUnit.MICROSECONDS;
        if (r10.convert(r6, r4) <= 0) goto L20;
        return r10;
    L20:
        return r4;
    }

    public static Stopwatch c() {
        return new Stopwatch().h();
    }

    public static Stopwatch d() {
        return new Stopwatch();
    }

    private long f() {
        if (this.f35815b == false) goto L7;
        return (this.f35814a.a() - this.f35817d) + this.f35816c;
    L7:
        return this.f35816c;
    }

    public long e(TimeUnit r4) {
        return r4.convert(f(), TimeUnit.NANOSECONDS);
    }

    public boolean g() {
        return this.f35815b;
    }

    public Stopwatch h() {
        Preconditions.A(!this.f35815b, "This stopwatch is already running.");
        this.f35815b = true;
        this.f35817d = this.f35814a.a();
        return this;
    }

    public Stopwatch i() {
        long r3 = this.f35814a.a();
        Preconditions.A(this.f35815b, "This stopwatch is already stopped.");
        this.f35815b = false;
        this.f35816c += r3 - this.f35817d;
        return this;
    }

    public String toString() {
        long r3 = f();
        TimeUnit r4 = b(r3);
        return Platform.c(r3 / TimeUnit.NANOSECONDS.convert(1, r4)) + " " + a(r4);
    }
}
