package com.malmstein.fenster.services;

/* JADX INFO: loaded from: classes5.dex */
public final enum ItemType extends Enum<ItemType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ItemType f50994a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ItemType f50995b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ItemType f50996c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ ItemType[] f50997d = null;

    static {
        f50994a = new ItemType("YOUTUBE_MEDIA_NONE", 0);
        f50995b = new ItemType("YOUTUBE_MEDIA_TYPE_VIDEO", 1);
        f50996c = new ItemType("YOUTUBE_MEDIA_TYPE_PLAYLIST", 2);
        f50997d = d();
    }

    private ItemType(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ ItemType[] d() {
        return new ItemType[]{f50994a, f50995b, f50996c};
    }

    public static ItemType valueOf(String r3) {
        return (ItemType) Enum.valueOf(ItemType.class, r3);
    }

    public static ItemType[] values() {
        return (ItemType[]) f50997d.clone();
    }
}
