package com.google.firebase.crashlytics.internal.settings;

/* JADX INFO: loaded from: classes4.dex */
final enum SettingsCacheBehavior extends Enum<SettingsCacheBehavior> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SettingsCacheBehavior f42769a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SettingsCacheBehavior f42770b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SettingsCacheBehavior f42771c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ SettingsCacheBehavior[] f42772d = null;

    static {
        f42769a = new SettingsCacheBehavior("USE_CACHE", 0);
        f42770b = new SettingsCacheBehavior("SKIP_CACHE_LOOKUP", 1);
        f42771c = new SettingsCacheBehavior("IGNORE_CACHE_EXPIRATION", 2);
        f42772d = d();
    }

    private SettingsCacheBehavior(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ SettingsCacheBehavior[] d() {
        return new SettingsCacheBehavior[]{f42769a, f42770b, f42771c};
    }

    public static SettingsCacheBehavior valueOf(String r3) {
        return (SettingsCacheBehavior) Enum.valueOf(SettingsCacheBehavior.class, r3);
    }

    public static SettingsCacheBehavior[] values() {
        return (SettingsCacheBehavior[]) f42772d.clone();
    }
}
