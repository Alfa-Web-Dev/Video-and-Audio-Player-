package ads_mobile_sdk;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class km2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8762b;

    public km2(String r3, String r4) {
        this.f8761a = r3;
        this.f8762b = r4;
    }

    public static km2 a(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == true) goto L11;
        if (TextUtils.isEmpty(r4) == true) goto L9;
        return new km2(r3, r4);
    L9:
        throw new IllegalArgumentException("Version is null or empty");
    L11:
        throw new IllegalArgumentException("Name is null or empty");
    }
}
