package com.unity3d.ads.core.domain;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/unity3d/ads/core/domain/HttpClientSelection;", "", "<init>", "(Ljava/lang/String;I)V", "CRONET_WITHOUT_QUIC", "CRONET_WITH_QUIC", "LEGACY", "OKHTTP3", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum HttpClientSelection extends Enum<HttpClientSelection> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ HttpClientSelection[] $VALUES = null;
    public static final HttpClientSelection CRONET_WITHOUT_QUIC = null;
    public static final HttpClientSelection CRONET_WITH_QUIC = null;
    public static final HttpClientSelection LEGACY = null;
    public static final HttpClientSelection OKHTTP3 = null;

    private static final /* synthetic */ HttpClientSelection[] $values() {
        return new HttpClientSelection[]{CRONET_WITHOUT_QUIC, CRONET_WITH_QUIC, LEGACY, OKHTTP3};
    }

    static {
        CRONET_WITHOUT_QUIC = new HttpClientSelection("CRONET_WITHOUT_QUIC", 0);
        CRONET_WITH_QUIC = new HttpClientSelection("CRONET_WITH_QUIC", 1);
        LEGACY = new HttpClientSelection("LEGACY", 2);
        OKHTTP3 = new HttpClientSelection("OKHTTP3", 3);
        HttpClientSelection[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private HttpClientSelection(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<HttpClientSelection> getEntries() {
        return $ENTRIES;
    }

    public static HttpClientSelection valueOf(String r3) {
        return (HttpClientSelection) Enum.valueOf(HttpClientSelection.class, r3);
    }

    public static HttpClientSelection[] values() {
        return (HttpClientSelection[]) $VALUES.clone();
    }
}
