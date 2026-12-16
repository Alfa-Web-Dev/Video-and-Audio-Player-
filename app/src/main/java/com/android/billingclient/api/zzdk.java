package com.android.billingclient.api;

/* JADX INFO: loaded from: classes2.dex */
final enum zzdk extends Enum {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final zzdk f23753c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final zzdk f23754d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final zzdk f23755e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final zzdk f23756f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ zzdk[] f23757g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23759b;

    static {
        zzdk r3 = new zzdk("GET_BILLING_CONFIG", 0, "getBillingConfig", 29);
        f23753c = r3;
        zzdk r4 = new zzdk("IS_BILLING_PROGRAM_AVAILABLE_ASYNC", 1, "isIndirectBillingProgramAvailable", 33);
        f23754d = r4;
        zzdk r5 = new zzdk("CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC", 2, "createIndirectBillingReportingDetails", 35);
        f23755e = r5;
        zzdk r6 = new zzdk("GET_BILLING_CHOICE_INFO_ASYNC", 3, "getBillingChoiceInfo", 40);
        f23756f = r6;
        f23757g = new zzdk[]{r3, r4, r5, r6};
    }

    private zzdk(String r3, int r4, String r5, int r6) {
        super(r3, r4);
        this.f23758a = r5;
        this.f23759b = r6;
    }

    public static zzdk[] values() {
        return (zzdk[]) f23757g.clone();
    }

    final String d() {
        return this.f23758a;
    }

    final int h() {
        return this.f23759b;
    }
}
