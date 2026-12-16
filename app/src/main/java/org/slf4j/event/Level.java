package org.slf4j.event;

import com.google.android.gms.cast.MediaError;

/* JADX INFO: loaded from: classes4.dex */
public final enum Level extends Enum<Level> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Level f99678c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Level f99679d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Level f99680e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Level f99681f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Level f99682g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ Level[] f99683h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f99684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f99685b;

    static {
        Level r3 = new Level(MediaError.ERROR_TYPE_ERROR, 0, 40, MediaError.ERROR_TYPE_ERROR);
        f99678c = r3;
        Level r4 = new Level("WARN", 1, 30, "WARN");
        f99679d = r4;
        Level r5 = new Level("INFO", 2, 20, "INFO");
        f99680e = r5;
        Level r6 = new Level("DEBUG", 3, 10, "DEBUG");
        f99681f = r6;
        Level r7 = new Level("TRACE", 4, 0, "TRACE");
        f99682g = r7;
        f99683h = new Level[]{r3, r4, r5, r6, r7};
    }

    private Level(String r3, int r4, int r5, String r6) {
        super(r3, r4);
        this.f99684a = r5;
        this.f99685b = r6;
    }

    public static Level valueOf(String r3) {
        return (Level) Enum.valueOf(Level.class, r3);
    }

    public static Level[] values() {
        return (Level[]) f99683h.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f99685b;
    }
}
