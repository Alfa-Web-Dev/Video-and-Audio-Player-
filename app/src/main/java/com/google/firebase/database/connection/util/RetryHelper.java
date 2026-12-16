package com.google.firebase.database.connection.util;

import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class RetryHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f43119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LogWrapper f43120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f43121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f43122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f43123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f43124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Random f43125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ScheduledFuture f43126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f43127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f43128j;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ScheduledExecutorService f43131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f43132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f43133c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f43134d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private double f43135e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final LogWrapper f43136f;

        public Builder(ScheduledExecutorService r3, Logger r4, String r5) {
            this.f43132b = 1000;
            this.f43133c = 0.5d;
            this.f43134d = 30000;
            this.f43135e = 1.3d;
            this.f43131a = r3;
            this.f43136f = new LogWrapper(r4, r5);
        }

        public RetryHelper a() {
            return new RetryHelper(this.f43131a, this.f43136f, this.f43132b, this.f43134d, this.f43135e, this.f43133c, null);
        }

        public Builder b(double r4) {
            if (r4 < 0.0d) goto L9;
            if (r4 > 1.0d) goto L9;
            this.f43133c = r4;
            return this;
        L9:
            throw new IllegalArgumentException("Argument out of range: " + r4);
        }

        public Builder c(long r3) {
            this.f43134d = r3;
            return this;
        }

        public Builder d(long r3) {
            this.f43132b = r3;
            return this;
        }

        public Builder e(double r3) {
            this.f43135e = r3;
            return this;
        }
    }

    /* synthetic */ RetryHelper(ScheduledExecutorService r3, LogWrapper r4, long r5, long r6, double r7, double r9, AnonymousClass1 r11) {
        this(r3, r4, r5, r6, r7, r9);
    }

    static /* synthetic */ ScheduledFuture a(RetryHelper r3, ScheduledFuture r4) {
        r3.f43126h = r4;
        return r4;
    }

    public void b() {
        if (this.f43126h == null) goto L5;
        this.f43120b.b("Cancelling existing retry attempt", new Object[0]);
        this.f43126h.cancel(false);
        this.f43126h = null;
    L6:
        this.f43127i = 0;
        return;
    L5:
        this.f43120b.b("No existing retry attempt to cancel", new Object[0]);
        goto L6
    }

    public void c(final Runnable r11) {
        Runnable r3 = new AnonymousClass1(this, r11);
        if (this.f43126h == null) goto L5;
        this.f43120b.b("Cancelling previous scheduled retry", new Object[0]);
        this.f43126h.cancel(false);
        this.f43126h = null;
    L5:
        long r4 = 0;
        if (this.f43128j == true) goto L13;
        long r5 = this.f43127i;
        if (r5 != 0) goto L11;
        this.f43127i = this.f43121c;
    L12:
        double r6 = this.f43123e;
        long r7 = this.f43127i;
        r4 = (long) (((1.0d - r6) * r7) + ((r6 * r7) * this.f43125g.nextDouble()));
        goto L13
    L11:
        this.f43127i = Math.min((long) (r5 * this.f43124f), this.f43122d);
    L13:
        this.f43128j = false;
        this.f43120b.b("Scheduling retry in %dms", new Object[]{Long.valueOf(r4)});
        this.f43126h = this.f43119a.schedule(r3, r4, TimeUnit.MILLISECONDS);
    }

    public void d() {
        this.f43127i = this.f43122d;
    }

    public void e() {
        this.f43128j = true;
        this.f43127i = 0;
    }

    private RetryHelper(ScheduledExecutorService r3, LogWrapper r4, long r5, long r6, double r8, double r10) {
        this.f43125g = new Random();
        this.f43128j = true;
        this.f43119a = r3;
        this.f43120b = r4;
        this.f43121c = r5;
        this.f43122d = r6;
        this.f43124f = r8;
        this.f43123e = r10;
    }
}
