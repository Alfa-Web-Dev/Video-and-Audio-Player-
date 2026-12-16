package com.vungle.ads;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001)J\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u001e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R%\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/vungle/ads/VungleCSBData;", "Ljava/io/Serializable;", "", "other", "", "equals", "", "hashCode", "", "a", "D", "getBidFloor", "()D", "bidFloor", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getAuctionId", "()Ljava/lang/String;", "auctionId", "c", "getCreativeId", "creativeId", "d", "getAdUnitId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "e", "I", "getPhase", "()I", TypedValues.CycleType.S_WAVE_PHASE, "f", "Z", "isVXWinner", "()Z", "", "g", "Ljava/util/Map;", "getExtras", "()Ljava/util/Map;", "extras", "Builder", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class VungleCSBData implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f80330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f80334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f80335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f80336g;

    @Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006J\u001c\u0010\u000b\u001a\u00020\u00002\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tJ\u0006\u0010\r\u001a\u00020\f¨\u0006\u0012"}, d2 = {"Lcom/vungle/ads/VungleCSBData$Builder;", "", "", "auctionId", "creativeId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "isPriorityAccess", "isVXWinner", "", "extras", "putExtras", "Lcom/vungle/ads/VungleCSBData;", InAppPurchaseConstants.METHOD_BUILD, "", "bidFloor", "<init>", "(D)V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final double f80337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f80338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f80339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f80340d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f80341e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f80342f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Map f80343g;

        public Builder(double r3) {
            this.f80337a = r3;
        }

        @NotNull
        public final Builder adUnitId(@Nullable String r3) {
            this.f80340d = r3;
            return this;
        }

        @NotNull
        public final Builder auctionId(@Nullable String r3) {
            this.f80338b = r3;
            return this;
        }

        @NotNull
        public final VungleCSBData build() {
            double r3 = this.f80337a;
            String r4 = this.f80338b;
            String r5 = "";
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            String r6 = this.f80339c;
            if (r6 != null) goto L8;
            r6 = "";
        L8:
            String r7 = this.f80340d;
            if (r7 == null) goto L13;
            r5 = r7;
        L13:
            if (this.f80342f == false) goto L15;
            int r8 = 2;
        L16:
            String r10 = r6;
            String r9 = r5;
            return new VungleCSBData(r3, r4, r10, r9, r8, this.f80341e, this.f80343g, null);
        L15:
            r8 = 1;
            goto L16
        }

        @NotNull
        public final Builder creativeId(@Nullable String r3) {
            this.f80339c = r3;
            return this;
        }

        @NotNull
        public final Builder isPriorityAccess(boolean r3) {
            this.f80342f = r3;
            return this;
        }

        @NotNull
        public final Builder isVXWinner(boolean r3) {
            this.f80341e = r3;
            return this;
        }

        @NotNull
        public final Builder putExtras(@Nullable Map<String, String> r3) {
            this.f80343g = r3;
            return this;
        }
    }

    public /* synthetic */ VungleCSBData(double r3, String r4, String r5, String r6, int r7, boolean r8, Map r9, DefaultConstructorMarker r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof VungleCSBData) == true) goto L8;
        return false;
    L8:
        VungleCSBData r9 = (VungleCSBData) r8;
        if (Double.compare(this.f80330a, r9.f80330a) == 0) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80331b, r9.f80331b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f80332c, r9.f80332c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f80333d, r9.f80333d) == true) goto L21;
        return false;
    L21:
        if (this.f80334e == r9.f80334e) goto L24;
        return false;
    L24:
        if (this.f80335f == r9.f80335f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f80336g, r9.f80336g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final String getAdUnitId() {
        return this.f80333d;
    }

    @NotNull
    public final String getAuctionId() {
        return this.f80331b;
    }

    public final double getBidFloor() {
        return this.f80330a;
    }

    @NotNull
    public final String getCreativeId() {
        return this.f80332c;
    }

    @Nullable
    public final Map<String, String> getExtras() {
        return this.f80336g;
    }

    public final int getPhase() {
        return this.f80334e;
    }

    public int hashCode() {
        int r3 = Double.hashCode(this.f80330a) * 31;
        int r4 = (this.f80331b.hashCode() + r3) * 31;
        int r5 = (this.f80332c.hashCode() + r4) * 31;
        int r6 = (((this.f80333d.hashCode() + r5) * 31) + this.f80334e) * 31;
        int r7 = (Boolean.hashCode(this.f80335f) + r6) * 31;
        Map r8 = this.f80336g;
        if (r8 == null) goto L5;
        int r9 = r8.hashCode();
    L7:
        return r7 + r9;
    L5:
        r9 = 0;
        goto L7
    }

    public final boolean isVXWinner() {
        return this.f80335f;
    }

    public VungleCSBData(double r3, String r4, String r5, String r6, int r7, boolean r8, Map r9) {
        this.f80330a = r3;
        this.f80331b = r4;
        this.f80332c = r5;
        this.f80333d = r6;
        this.f80334e = r7;
        this.f80335f = r8;
        this.f80336g = r9;
    }
}
