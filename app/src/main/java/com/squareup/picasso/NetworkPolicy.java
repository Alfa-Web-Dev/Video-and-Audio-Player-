package com.squareup.picasso;

/* JADX INFO: loaded from: classes6.dex */
public final enum NetworkPolicy extends Enum<NetworkPolicy> {
    private static final /* synthetic */ NetworkPolicy[] $VALUES = null;
    public static final NetworkPolicy NO_CACHE = null;
    public static final NetworkPolicy NO_STORE = null;
    public static final NetworkPolicy OFFLINE = null;
    final int index;

    static {
        NetworkPolicy r3 = new NetworkPolicy("NO_CACHE", 0, 1);
        NO_CACHE = r3;
        NetworkPolicy r4 = new NetworkPolicy("NO_STORE", 1, 2);
        NO_STORE = r4;
        NetworkPolicy r5 = new NetworkPolicy("OFFLINE", 2, 4);
        OFFLINE = r5;
        $VALUES = new NetworkPolicy[]{r3, r4, r5};
    }

    private NetworkPolicy(String r3, int r4, int r5) {
        super(r3, r4);
        this.index = r5;
    }

    public static boolean isOfflineOnly(int r3) {
        if ((r3 & OFFLINE.index) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean shouldReadFromDiskCache(int r3) {
        if ((r3 & NO_CACHE.index) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean shouldWriteToDiskCache(int r3) {
        if ((r3 & NO_STORE.index) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static NetworkPolicy valueOf(String r3) {
        return (NetworkPolicy) Enum.valueOf(NetworkPolicy.class, r3);
    }

    public static NetworkPolicy[] values() {
        return (NetworkPolicy[]) $VALUES.clone();
    }
}
