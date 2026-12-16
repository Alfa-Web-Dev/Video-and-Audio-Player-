package com.vungle.ads.internal.privacy;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/vungle/ads/internal/privacy/PrivacyConsent;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "UNKNOWN", "OPT_IN", "OPT_OUT", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final enum PrivacyConsent extends Enum<PrivacyConsent> {
    private static final /* synthetic */ PrivacyConsent[] $VALUES = null;
    public static final PrivacyConsent OPT_IN = null;
    public static final PrivacyConsent OPT_OUT = null;
    public static final PrivacyConsent UNKNOWN = null;

    @NotNull
    private final String value;

    private static final /* synthetic */ PrivacyConsent[] $values() {
        return new PrivacyConsent[]{UNKNOWN, OPT_IN, OPT_OUT};
    }

    static {
        UNKNOWN = new PrivacyConsent("UNKNOWN", 0, "unknown");
        OPT_IN = new PrivacyConsent("OPT_IN", 1, "opted_in");
        OPT_OUT = new PrivacyConsent("OPT_OUT", 2, "opted_out");
        $VALUES = $values();
    }

    private PrivacyConsent(String r3, int r4, String r5) {
        super(r3, r4);
        this.value = r5;
    }

    public static PrivacyConsent valueOf(String r3) {
        return (PrivacyConsent) Enum.valueOf(PrivacyConsent.class, r3);
    }

    public static PrivacyConsent[] values() {
        return (PrivacyConsent[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
