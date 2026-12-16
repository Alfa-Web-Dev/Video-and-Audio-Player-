package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum e41 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e41 f3406b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e41 f3407c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e41[] f3408d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3409a;

    static {
        e41 r3 = new e41("TAG_UNKNOWN", 0, 0);
        f3406b = r3;
        e41 r4 = new e41("UNRECOGNIZED", 1, -1);
        f3407c = r4;
        f3408d = new e41[]{r3, r4};
    }

    public e41(String r3, int r4, int r5) {
        super(r3, r4);
        this.f3409a = r5;
    }

    public static e41[] values() {
        return (e41[]) f3408d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f3407c) goto L7;
        return rk1.a();
    L7:
        return this.f3409a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(e41.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f3407c) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
