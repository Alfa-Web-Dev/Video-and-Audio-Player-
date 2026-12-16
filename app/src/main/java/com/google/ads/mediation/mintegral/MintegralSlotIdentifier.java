package com.google.ads.mediation.mintegral;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/google/ads/mediation/mintegral/MintegralSlotIdentifier;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAdUnitId", "()Ljava/lang/String;", "getPlacementId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MintegralSlotIdentifier {

    @NotNull
    private final String adUnitId;

    @NotNull
    private final String placementId;

    public MintegralSlotIdentifier(@NotNull String r3, @NotNull String r4) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
        Intrinsics.h(r4, HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID);
        this.adUnitId = r3;
        this.placementId = r4;
    }

    public static /* synthetic */ MintegralSlotIdentifier copy$default(MintegralSlotIdentifier r3, String r4, String r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = r3.adUnitId;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.placementId;
    L9:
        return r3.copy(r4, r5);
    }

    @NotNull
    public final String component1() {
        return this.adUnitId;
    }

    @NotNull
    public final String component2() {
        return this.placementId;
    }

    @NotNull
    public final MintegralSlotIdentifier copy(@NotNull String r3, @NotNull String r4) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
        Intrinsics.h(r4, HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID);
        return new MintegralSlotIdentifier(r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof MintegralSlotIdentifier) == true) goto L8;
        return false;
    L8:
        MintegralSlotIdentifier r6 = (MintegralSlotIdentifier) r5;
        if (Intrinsics.c(this.adUnitId, r6.adUnitId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.placementId, r6.placementId) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    public int hashCode() {
        return (this.adUnitId.hashCode() * 31) + this.placementId.hashCode();
    }

    @NotNull
    public String toString() {
        return "MintegralSlotIdentifier(adUnitId=" + this.adUnitId + ", placementId=" + this.placementId + ")";
    }
}
