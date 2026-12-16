package com.vungle.ads.fpd;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/vungle/ads/fpd/AgeRange;", "", "", "a", "I", "getId", "()I", "id", "Lkotlin/ranges/IntRange;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/ranges/IntRange;", "getRange", "()Lkotlin/ranges/IntRange;", "range", "Companion", "AGE_18_20", "AGE_21_30", "AGE_31_40", "AGE_41_50", "AGE_51_60", "AGE_61_70", "AGE_71_75", "OTHERS", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final enum AgeRange extends Enum<AgeRange> {
    public static final AgeRange AGE_18_20 = null;
    public static final AgeRange AGE_21_30 = null;
    public static final AgeRange AGE_31_40 = null;
    public static final AgeRange AGE_41_50 = null;
    public static final AgeRange AGE_51_60 = null;
    public static final AgeRange AGE_61_70 = null;
    public static final AgeRange AGE_71_75 = null;

    @NotNull
    public static final Companion Companion = null;
    public static final AgeRange OTHERS = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AgeRange[] f80349c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IntRange f80351b;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/vungle/ads/fpd/AgeRange$Companion;", "", "", "age", "Lcom/vungle/ads/fpd/AgeRange;", "fromAge$vungle_ads_release", "(I)Lcom/vungle/ads/fpd/AgeRange;", "fromAge", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @NotNull
        public final AgeRange fromAge$vungle_ads_release(int r7) {
            AgeRange[] r3 = AgeRange.values();
            int r4 = r3.length;
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L9;
            AgeRange r6 = r3[r5];
            IntRange r8 = r6.getRange();
            int r9 = r8.e();
            if (r7 > r8.f()) goto L8;
            if (r9 > r7) goto L8;
        L10:
            if (r6 == null) goto L12;
            return r6;
        L12:
            return AgeRange.OTHERS;
        L8:
            r5 = r5 + 1;
            goto L3
        L9:
            r6 = null;
            goto L10
        }

        public Companion() {
        }
    }

    static {
        AgeRange r3 = new AgeRange("AGE_18_20", 0, 1, new IntRange(18, 20));
        AGE_18_20 = r3;
        AgeRange r4 = new AgeRange("AGE_21_30", 1, 2, new IntRange(21, 30));
        AGE_21_30 = r4;
        AgeRange r5 = new AgeRange("AGE_31_40", 2, 3, new IntRange(31, 40));
        AGE_31_40 = r5;
        AgeRange r6 = new AgeRange("AGE_41_50", 3, 4, new IntRange(41, 50));
        AGE_41_50 = r6;
        AgeRange r7 = new AgeRange("AGE_51_60", 4, 5, new IntRange(51, 60));
        AGE_51_60 = r7;
        AgeRange r8 = new AgeRange("AGE_61_70", 5, 6, new IntRange(61, 70));
        AGE_61_70 = r8;
        AgeRange r9 = new AgeRange("AGE_71_75", 6, 7, new IntRange(71, 75));
        AGE_71_75 = r9;
        AgeRange r10 = new AgeRange("OTHERS", 7, 0, new IntRange(Integer.MIN_VALUE, Integer.MAX_VALUE));
        OTHERS = r10;
        f80349c = new AgeRange[]{r3, r4, r5, r6, r7, r8, r9, r10};
        Companion = new Companion(null);
    }

    public AgeRange(String r3, int r4, int r5, IntRange r6) {
        super(r3, r4);
        this.f80350a = r5;
        this.f80351b = r6;
    }

    public static AgeRange valueOf(String r3) {
        return (AgeRange) Enum.valueOf(AgeRange.class, r3);
    }

    public static AgeRange[] values() {
        return (AgeRange[]) f80349c.clone();
    }

    public final int getId() {
        return this.f80350a;
    }

    @NotNull
    public final IntRange getRange() {
        return this.f80351b;
    }
}
