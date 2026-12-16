package com.squareup.picasso;

/* JADX INFO: loaded from: classes6.dex */
public final enum MemoryPolicy extends Enum<MemoryPolicy> {
    private static final /* synthetic */ MemoryPolicy[] $VALUES = null;
    public static final MemoryPolicy NO_CACHE = null;
    public static final MemoryPolicy NO_STORE = null;
    final int index;

    static {
        MemoryPolicy r3 = new MemoryPolicy("NO_CACHE", 0, 1);
        NO_CACHE = r3;
        MemoryPolicy r4 = new MemoryPolicy("NO_STORE", 1, 2);
        NO_STORE = r4;
        $VALUES = new MemoryPolicy[]{r3, r4};
    }

    private MemoryPolicy(String r3, int r4, int r5) {
        super(r3, r4);
        this.index = r5;
    }

    static boolean shouldReadFromMemoryCache(int r3) {
        if ((r3 & NO_CACHE.index) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean shouldWriteToMemoryCache(int r3) {
        if ((r3 & NO_STORE.index) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static MemoryPolicy valueOf(String r3) {
        return (MemoryPolicy) Enum.valueOf(MemoryPolicy.class, r3);
    }

    public static MemoryPolicy[] values() {
        return (MemoryPolicy[]) $VALUES.clone();
    }
}
