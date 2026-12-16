package com.unity3d.ads.core.data.model;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat;", "", "<init>", "(Ljava/lang/String;I)V", "BANNER", "MREC", "INTERSTITIAL", "REWARDED", SmartPlaylistEntity.ORIGIN_NATIVE, "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AdRevenueAdFormat extends Enum<AdRevenueAdFormat> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ AdRevenueAdFormat[] $VALUES = null;
    public static final AdRevenueAdFormat BANNER = null;

    @NotNull
    public static final Companion Companion = null;
    public static final AdRevenueAdFormat INTERSTITIAL = null;
    public static final AdRevenueAdFormat MREC = null;
    public static final AdRevenueAdFormat NATIVE = null;
    public static final AdRevenueAdFormat REWARDED = null;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat$Companion;", "", "<init>", "()V", "fromString", "Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat;", "value", "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @Nullable
        public final AdRevenueAdFormat fromString(@Nullable String r3) {
            Object r4 = null;
            if (r3 != null) goto L15;
            return null;
        L15:
            Result.Companion r5 = Result.f86128b;     // Catch: Throwable -> L7
            String r6 = r3.toUpperCase(Locale.ROOT);     // Catch: Throwable -> L7
            Intrinsics.g(r6, "toUpperCase(...)");     // Catch: Throwable -> L7
            Object r7 = Result.b(AdRevenueAdFormat.valueOf(r6));     // Catch: Throwable -> L7
        L10:
            if (Result.h(r7) == true) goto L14;
            r4 = r7;
        L14:
            return (AdRevenueAdFormat) r4;
        L7:
            th = move-exception;
            Result.Companion r8 = Result.f86128b;
            r7 = Result.b(ResultKt.a(th));
            goto L10
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ AdRevenueAdFormat[] $values() {
        return new AdRevenueAdFormat[]{BANNER, MREC, INTERSTITIAL, REWARDED, NATIVE};
    }

    static {
        BANNER = new AdRevenueAdFormat("BANNER", 0);
        MREC = new AdRevenueAdFormat("MREC", 1);
        INTERSTITIAL = new AdRevenueAdFormat("INTERSTITIAL", 2);
        REWARDED = new AdRevenueAdFormat("REWARDED", 3);
        NATIVE = new AdRevenueAdFormat(SmartPlaylistEntity.ORIGIN_NATIVE, 4);
        AdRevenueAdFormat[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
        Companion = new Companion(null);
    }

    private AdRevenueAdFormat(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<AdRevenueAdFormat> getEntries() {
        return $ENTRIES;
    }

    public static AdRevenueAdFormat valueOf(String r3) {
        return (AdRevenueAdFormat) Enum.valueOf(AdRevenueAdFormat.class, r3);
    }

    public static AdRevenueAdFormat[] values() {
        return (AdRevenueAdFormat[]) $VALUES.clone();
    }
}
