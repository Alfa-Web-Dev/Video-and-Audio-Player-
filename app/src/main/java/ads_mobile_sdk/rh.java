package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum rh extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final rh f13691b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final rh f13692c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ rh[] f13693d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13694a;

    static {
        rh r3 = new rh("ERROR_ENCODE_SIZE_FAIL", 0, 1);
        rh r4 = new rh("ERROR_UNKNOWN", 1, 3);
        rh r5 = new rh("ERROR_NO_SIGNALS", 2, 5);
        rh r6 = new rh("ERROR_ENCRYPTION", 3, 7);
        rh r7 = new rh("ERROR_MEMORY", 4, 9);
        rh r8 = new rh("ERROR_SIMULATOR", 5, 11);
        rh r9 = new rh("ERROR_SERVICE", 6, 13);
        rh r11 = new rh("ERROR_THREAD", 7, 15);
        rh r10 = new rh("ERROR_COLLECTION_TIMEOUT", 8, 17);
        rh r13 = new rh("ERROR_FALLBACK_SIGNALS", 9, 19);
        rh r12 = new rh("PSN_WEB64_FAIL", 10, 2);
        rh r14 = new rh("PSN_DECRYPT_SIZE_FAIL", 11, 4);
        rh r15 = new rh("PSN_MD5_CHECK_FAIL", 12, 8);
        rh r16 = new rh("PSN_MD5_SIZE_FAIL", 13, 16);
        rh r17 = new rh("PSN_MD5_FAIL", 14, 32);
        rh r18 = new rh("PSN_DECODE_FAIL", 15, 64);
        rh r19 = new rh("PSN_SALT_FAIL", 16, 128);
        rh r20 = new rh("PSN_BITSLICER_FAIL", 17, 256);
        rh r21 = new rh("PSN_REQUEST_TYPE_FAIL", 18, 512);
        rh r22 = new rh("PSN_INVALID_ERROR_CODE", 19, 1024);
        rh r23 = new rh("PSN_TIMESTAMP_EXPIRED", 20, 2048);
        rh r24 = new rh("PSN_ENCODE_SIZE_FAIL", 21, 4096);
        f13691b = r24;
        rh r25 = new rh("PSN_BLANK_VALUE", 22, 8192);
        rh r26 = new rh("PSN_INITIALIZATION_FAIL", 23, 16384);
        f13692c = r26;
        f13693d = new rh[]{r3, r4, r5, r6, r7, r8, r9, r11, r10, r13, r12, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, new rh("PSN_GASS_CLIENT_FAIL", 24, 32768), new rh("PSN_SIGNALS_TIMEOUT", 25, 65536), new rh("PSN_TINK_FAIL", 26, 131072)};
    }

    public rh(String r3, int r4, int r5) {
        super(r3, r4);
        this.f13694a = r5;
    }

    public static rh[] values() {
        return (rh[]) f13693d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f13694a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(rh.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f13694a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
