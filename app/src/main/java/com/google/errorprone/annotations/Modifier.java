package com.google.errorprone.annotations;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes4.dex */
public final enum Modifier extends Enum<Modifier> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Modifier f41678a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Modifier f41679b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Modifier f41680c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Modifier f41681d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Modifier f41682e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Modifier f41683f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Modifier f41684g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Modifier f41685h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Modifier f41686i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Modifier f41687j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Modifier f41688k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Modifier f41689l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ Modifier[] f41690m = null;

    static {
        f41678a = new Modifier("PUBLIC", 0);
        f41679b = new Modifier("PROTECTED", 1);
        f41680c = new Modifier("PRIVATE", 2);
        f41681d = new Modifier("ABSTRACT", 3);
        f41682e = new Modifier("DEFAULT", 4);
        f41683f = new Modifier("STATIC", 5);
        f41684g = new Modifier("FINAL", 6);
        f41685h = new Modifier("TRANSIENT", 7);
        f41686i = new Modifier("VOLATILE", 8);
        f41687j = new Modifier("SYNCHRONIZED", 9);
        f41688k = new Modifier(SmartPlaylistEntity.ORIGIN_NATIVE, 10);
        f41689l = new Modifier("STRICTFP", 11);
        f41690m = d();
    }

    private Modifier(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ Modifier[] d() {
        return new Modifier[]{f41678a, f41679b, f41680c, f41681d, f41682e, f41683f, f41684g, f41685h, f41686i, f41687j, f41688k, f41689l};
    }

    public static Modifier valueOf(String r3) {
        return (Modifier) Enum.valueOf(Modifier.class, r3);
    }

    public static Modifier[] values() {
        return (Modifier[]) f41690m.clone();
    }
}
