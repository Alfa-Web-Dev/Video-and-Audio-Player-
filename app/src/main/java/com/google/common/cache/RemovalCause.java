package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract enum RemovalCause extends Enum<RemovalCause> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RemovalCause f36045a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RemovalCause f36046b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RemovalCause f36047c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final RemovalCause f36048d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final RemovalCause f36049e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ RemovalCause[] f36050f = null;

    static {
        final String r3 = "EXPLICIT";
        final int r4 = 0;
        f36045a = new AnonymousClass1(r3, r4);
        final String r5 = "REPLACED";
        final int r6 = 1;
        f36046b = new AnonymousClass2(r5, r6);
        final String r7 = "COLLECTED";
        final int r8 = 2;
        f36047c = new AnonymousClass3(r7, r8);
        final String r9 = "EXPIRED";
        final int r10 = 3;
        f36048d = new AnonymousClass4(r9, r10);
        final String r11 = "SIZE";
        final int r12 = 4;
        f36049e = new AnonymousClass5(r11, r12);
        f36050f = d();
    }

    private RemovalCause(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ RemovalCause[] d() {
        return new RemovalCause[]{f36045a, f36046b, f36047c, f36048d, f36049e};
    }

    public static RemovalCause valueOf(String r3) {
        return (RemovalCause) Enum.valueOf(RemovalCause.class, r3);
    }

    public static RemovalCause[] values() {
        return (RemovalCause[]) f36050f.clone();
    }

    abstract boolean h();

    /* synthetic */ RemovalCause(String r3, int r4, AnonymousClass1 r5) {
        this(r3, r4);
    }
}
