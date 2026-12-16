package com.bumptech.glide.load;

/* JADX INFO: loaded from: classes2.dex */
public final enum DataSource extends Enum<DataSource> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DataSource f24535a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DataSource f24536b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DataSource f24537c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DataSource f24538d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DataSource f24539e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ DataSource[] f24540f = null;

    static {
        f24535a = new DataSource("LOCAL", 0);
        f24536b = new DataSource("REMOTE", 1);
        f24537c = new DataSource("DATA_DISK_CACHE", 2);
        f24538d = new DataSource("RESOURCE_DISK_CACHE", 3);
        f24539e = new DataSource("MEMORY_CACHE", 4);
        f24540f = d();
    }

    private DataSource(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ DataSource[] d() {
        return new DataSource[]{f24535a, f24536b, f24537c, f24538d, f24539e};
    }

    public static DataSource valueOf(String r3) {
        return (DataSource) Enum.valueOf(DataSource.class, r3);
    }

    public static DataSource[] values() {
        return (DataSource[]) f24540f.clone();
    }
}
