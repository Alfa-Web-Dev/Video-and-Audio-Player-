package com.unity3d.services.core.cache;

/* JADX INFO: loaded from: classes6.dex */
public final enum CacheDirectoryType extends Enum<CacheDirectoryType> {
    private static final /* synthetic */ CacheDirectoryType[] $VALUES = null;
    public static final CacheDirectoryType EXTERNAL = null;
    public static final CacheDirectoryType INTERNAL = null;

    private static /* synthetic */ CacheDirectoryType[] $values() {
        return new CacheDirectoryType[]{EXTERNAL, INTERNAL};
    }

    static {
        EXTERNAL = new CacheDirectoryType("EXTERNAL", 0);
        INTERNAL = new CacheDirectoryType("INTERNAL", 1);
        $VALUES = $values();
    }

    private CacheDirectoryType(String r3, int r4) {
        super(r3, r4);
    }

    public static CacheDirectoryType valueOf(String r3) {
        return (CacheDirectoryType) Enum.valueOf(CacheDirectoryType.class, r3);
    }

    public static CacheDirectoryType[] values() {
        return (CacheDirectoryType[]) $VALUES.clone();
    }
}
