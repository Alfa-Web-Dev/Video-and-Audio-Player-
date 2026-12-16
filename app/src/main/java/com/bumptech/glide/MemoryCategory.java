package com.bumptech.glide;

/* JADX INFO: loaded from: classes2.dex */
public final enum MemoryCategory extends Enum<MemoryCategory> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MemoryCategory f24400b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MemoryCategory f24401c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MemoryCategory f24402d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ MemoryCategory[] f24403e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f24404a;

    static {
        f24400b = new MemoryCategory("LOW", 0, 0.5f);
        f24401c = new MemoryCategory("NORMAL", 1, 1.0f);
        f24402d = new MemoryCategory("HIGH", 2, 1.5f);
        f24403e = d();
    }

    private MemoryCategory(String r3, int r4, float r5) {
        super(r3, r4);
        this.f24404a = r5;
    }

    private static /* synthetic */ MemoryCategory[] d() {
        return new MemoryCategory[]{f24400b, f24401c, f24402d};
    }

    public static MemoryCategory valueOf(String r3) {
        return (MemoryCategory) Enum.valueOf(MemoryCategory.class, r3);
    }

    public static MemoryCategory[] values() {
        return (MemoryCategory[]) f24403e.clone();
    }
}
