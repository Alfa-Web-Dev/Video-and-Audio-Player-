package cz.msebera.android.httpclient.conn.util;

/* JADX INFO: loaded from: classes6.dex */
public final enum DomainType extends Enum<DomainType> {
    private static final /* synthetic */ DomainType[] $VALUES = null;
    public static final DomainType ICANN = null;
    public static final DomainType PRIVATE = null;
    public static final DomainType UNKNOWN = null;

    static {
        DomainType r3 = new DomainType("UNKNOWN", 0);
        UNKNOWN = r3;
        DomainType r4 = new DomainType("ICANN", 1);
        ICANN = r4;
        DomainType r5 = new DomainType("PRIVATE", 2);
        PRIVATE = r5;
        $VALUES = new DomainType[]{r3, r4, r5};
    }

    private DomainType(String r3, int r4) {
        super(r3, r4);
    }

    public static DomainType valueOf(String r3) {
        return (DomainType) Enum.valueOf(DomainType.class, r3);
    }

    public static DomainType[] values() {
        return (DomainType[]) $VALUES.clone();
    }
}
