package com.afollestad.materialdialogs;

/* JADX INFO: loaded from: classes2.dex */
public final enum Theme extends Enum<Theme> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Theme f22297a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Theme f22298b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ Theme[] f22299c = null;

    static {
        Theme r3 = new Theme("LIGHT", 0);
        f22297a = r3;
        Theme r4 = new Theme("DARK", 1);
        f22298b = r4;
        f22299c = new Theme[]{r3, r4};
    }

    private Theme(String r3, int r4) {
        super(r3, r4);
    }

    public static Theme valueOf(String r3) {
        return (Theme) Enum.valueOf(Theme.class, r3);
    }

    public static Theme[] values() {
        return (Theme[]) f22299c.clone();
    }
}
