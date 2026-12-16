package com.rocks.photosgallery.photo;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes6.dex */
public final enum FILE_MIME_TYPE extends Enum<FILE_MIME_TYPE> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FILE_MIME_TYPE f72815a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FILE_MIME_TYPE f72816b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FILE_MIME_TYPE f72817c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ FILE_MIME_TYPE[] f72818d = null;

    static {
        f72815a = new FILE_MIME_TYPE(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 0);
        f72816b = new FILE_MIME_TYPE("IMAGE", 1);
        f72817c = new FILE_MIME_TYPE("AUDIO", 2);
        f72818d = d();
    }

    private FILE_MIME_TYPE(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ FILE_MIME_TYPE[] d() {
        return new FILE_MIME_TYPE[]{f72815a, f72816b, f72817c};
    }

    public static FILE_MIME_TYPE valueOf(String r3) {
        return (FILE_MIME_TYPE) Enum.valueOf(FILE_MIME_TYPE.class, r3);
    }

    public static FILE_MIME_TYPE[] values() {
        return (FILE_MIME_TYPE[]) f72818d.clone();
    }
}
