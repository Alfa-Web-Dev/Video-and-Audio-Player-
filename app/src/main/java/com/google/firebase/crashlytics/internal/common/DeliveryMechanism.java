package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: loaded from: classes4.dex */
public final enum DeliveryMechanism extends Enum<DeliveryMechanism> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DeliveryMechanism f42130b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DeliveryMechanism f42131c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DeliveryMechanism f42132d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DeliveryMechanism f42133e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ DeliveryMechanism[] f42134f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42135a;

    static {
        f42130b = new DeliveryMechanism("DEVELOPER", 0, 1);
        f42131c = new DeliveryMechanism("USER_SIDELOAD", 1, 2);
        f42132d = new DeliveryMechanism("TEST_DISTRIBUTION", 2, 3);
        f42133e = new DeliveryMechanism("APP_STORE", 3, 4);
        f42134f = d();
    }

    private DeliveryMechanism(String r3, int r4, int r5) {
        super(r3, r4);
        this.f42135a = r5;
    }

    private static /* synthetic */ DeliveryMechanism[] d() {
        return new DeliveryMechanism[]{f42130b, f42131c, f42132d, f42133e};
    }

    public static DeliveryMechanism f(String r3) {
        if (r3 == null) goto L6;
        return f42133e;
    L6:
        return f42130b;
    }

    public static DeliveryMechanism valueOf(String r3) {
        return (DeliveryMechanism) Enum.valueOf(DeliveryMechanism.class, r3);
    }

    public static DeliveryMechanism[] values() {
        return (DeliveryMechanism[]) f42134f.clone();
    }

    public int h() {
        return this.f42135a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f42135a);
    }
}
