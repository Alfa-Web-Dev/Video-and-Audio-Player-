package com.rocks.photosgallery.utils;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final enum PhotoDataHolder extends Enum<PhotoDataHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PhotoDataHolder f73110b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ PhotoDataHolder[] f73111c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f73112a;

    static {
        f73110b = new PhotoDataHolder("INSTANCE", 0);
        f73111c = d();
    }

    private PhotoDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ PhotoDataHolder[] d() {
        return new PhotoDataHolder[]{f73110b};
    }

    public static List h() {
        return f73110b.f73112a;
    }

    public static boolean i() {
        if (f73110b.f73112a == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static void k(List r3) {
        f73110b.f73112a = r3;
    }

    public static PhotoDataHolder valueOf(String r3) {
        return (PhotoDataHolder) Enum.valueOf(PhotoDataHolder.class, r3);
    }

    public static PhotoDataHolder[] values() {
        return (PhotoDataHolder[]) f73111c.clone();
    }
}
