package com.unity3d.ads.core.data.datasource;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidKnownStore;", "", "packageName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "GOOGLE", "GOOGLE_MARKET", "AMAZON", "SAMSUNG", "XIAOMI", "HUAWEI", "OPPO", "VIVO", "UNKNOWN", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AndroidKnownStore extends Enum<AndroidKnownStore> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ AndroidKnownStore[] $VALUES = null;
    public static final AndroidKnownStore AMAZON = null;
    public static final AndroidKnownStore GOOGLE = null;
    public static final AndroidKnownStore GOOGLE_MARKET = null;
    public static final AndroidKnownStore HUAWEI = null;
    public static final AndroidKnownStore OPPO = null;
    public static final AndroidKnownStore SAMSUNG = null;
    public static final AndroidKnownStore UNKNOWN = null;
    public static final AndroidKnownStore VIVO = null;
    public static final AndroidKnownStore XIAOMI = null;

    @NotNull
    private final String packageName;

    private static final /* synthetic */ AndroidKnownStore[] $values() {
        return new AndroidKnownStore[]{GOOGLE, GOOGLE_MARKET, AMAZON, SAMSUNG, XIAOMI, HUAWEI, OPPO, VIVO, UNKNOWN};
    }

    static {
        GOOGLE = new AndroidKnownStore("GOOGLE", 0, "com.android.vending");
        GOOGLE_MARKET = new AndroidKnownStore("GOOGLE_MARKET", 1, "com.google.market");
        AMAZON = new AndroidKnownStore("AMAZON", 2, "com.amazon.venezia");
        SAMSUNG = new AndroidKnownStore("SAMSUNG", 3, "com.sec.android.app.samsungapps");
        XIAOMI = new AndroidKnownStore("XIAOMI", 4, "com.xiaomi.market");
        HUAWEI = new AndroidKnownStore("HUAWEI", 5, "com.huawei.appmarket");
        OPPO = new AndroidKnownStore("OPPO", 6, "com.oppo.market");
        VIVO = new AndroidKnownStore("VIVO", 7, "com.bbk.appstore");
        UNKNOWN = new AndroidKnownStore("UNKNOWN", 8, "unknown");
        AndroidKnownStore[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private AndroidKnownStore(String r3, int r4, String r5) {
        super(r3, r4);
        this.packageName = r5;
    }

    @NotNull
    public static EnumEntries<AndroidKnownStore> getEntries() {
        return $ENTRIES;
    }

    public static AndroidKnownStore valueOf(String r3) {
        return (AndroidKnownStore) Enum.valueOf(AndroidKnownStore.class, r3);
    }

    public static AndroidKnownStore[] values() {
        return (AndroidKnownStore[]) $VALUES.clone();
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }
}
