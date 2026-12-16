package com.vungle.ads.internal.privacy;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/vungle/ads/internal/privacy/COPPA;", "", "value", "", "(Ljava/lang/String;ILjava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getValue", "()Ljava/lang/Boolean;", "COPPA_ENABLED", "COPPA_DISABLED", "COPPA_NOTSET", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final enum COPPA extends Enum<COPPA> {
    private static final /* synthetic */ COPPA[] $VALUES = null;
    public static final COPPA COPPA_DISABLED = null;
    public static final COPPA COPPA_ENABLED = null;
    public static final COPPA COPPA_NOTSET = null;

    @Nullable
    private final Boolean value;

    private static final /* synthetic */ COPPA[] $values() {
        return new COPPA[]{COPPA_ENABLED, COPPA_DISABLED, COPPA_NOTSET};
    }

    static {
        COPPA_ENABLED = new COPPA("COPPA_ENABLED", 0, Boolean.TRUE);
        COPPA_DISABLED = new COPPA("COPPA_DISABLED", 1, Boolean.FALSE);
        COPPA_NOTSET = new COPPA("COPPA_NOTSET", 2, null);
        $VALUES = $values();
    }

    private COPPA(String r3, int r4, Boolean r5) {
        super(r3, r4);
        this.value = r5;
    }

    public static COPPA valueOf(String r3) {
        return (COPPA) Enum.valueOf(COPPA.class, r3);
    }

    public static COPPA[] values() {
        return (COPPA[]) $VALUES.clone();
    }

    @Nullable
    public final Boolean getValue() {
        return this.value;
    }
}
