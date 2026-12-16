package com.unity3d.ads.core.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.iab.omid.library.unity3d.adsession.CreativeType;
import com.iab.omid.library.unity3d.adsession.ImpressionType;
import com.iab.omid.library.unity3d.adsession.Owner;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J[\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006)"}, d2 = {"Lcom/unity3d/ads/core/data/model/OmidOptions;", "", "isolateVerificationScripts", "", "impressionOwner", "Lcom/iab/omid/library/unity3d/adsession/Owner;", "videoEventsOwner", "customReferenceData", "", "impressionType", "Lcom/iab/omid/library/unity3d/adsession/ImpressionType;", "creativeType", "Lcom/iab/omid/library/unity3d/adsession/CreativeType;", "mediaEventsOwner", "<init>", "(ZLcom/iab/omid/library/unity3d/adsession/Owner;Lcom/iab/omid/library/unity3d/adsession/Owner;Ljava/lang/String;Lcom/iab/omid/library/unity3d/adsession/ImpressionType;Lcom/iab/omid/library/unity3d/adsession/CreativeType;Lcom/iab/omid/library/unity3d/adsession/Owner;)V", "getIsolateVerificationScripts", "()Z", "getImpressionOwner", "()Lcom/iab/omid/library/unity3d/adsession/Owner;", "getVideoEventsOwner", "getCustomReferenceData", "()Ljava/lang/String;", "getImpressionType", "()Lcom/iab/omid/library/unity3d/adsession/ImpressionType;", "getCreativeType", "()Lcom/iab/omid/library/unity3d/adsession/CreativeType;", "getMediaEventsOwner", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmidOptions {

    @Nullable
    private final CreativeType creativeType;

    @Nullable
    private final String customReferenceData;

    @Nullable
    private final Owner impressionOwner;

    @Nullable
    private final ImpressionType impressionType;
    private final boolean isolateVerificationScripts;

    @Nullable
    private final Owner mediaEventsOwner;

    @Nullable
    private final Owner videoEventsOwner;

    public OmidOptions() {
        boolean r3 = false;
        Owner r4 = null;
        Owner r5 = null;
        String r6 = null;
        ImpressionType r7 = null;
        CreativeType r8 = null;
        Owner r9 = null;
        this(r3, r4, r5, r6, r7, r8, r9, 127, null);
    }

    public static /* synthetic */ OmidOptions copy$default(OmidOptions r3, boolean r4, Owner r5, Owner r6, String r7, ImpressionType r8, CreativeType r9, Owner r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r4 = r3.isolateVerificationScripts;
    L6:
        if ((r11 & 2) == 0) goto L9;
        r5 = r3.impressionOwner;
    L9:
        if ((r11 & 4) == 0) goto L12;
        r6 = r3.videoEventsOwner;
    L12:
        if ((r11 & 8) == 0) goto L15;
        r7 = r3.customReferenceData;
    L15:
        if ((r11 & 16) == 0) goto L18;
        r8 = r3.impressionType;
    L18:
        if ((r11 & 32) == 0) goto L21;
        r9 = r3.creativeType;
    L21:
        if ((r11 & 64) == 0) goto L23;
        r10 = r3.mediaEventsOwner;
    L23:
        CreativeType r13 = r9;
        Owner r14 = r10;
        String r15 = r7;
        ImpressionType r16 = r8;
        Owner r17 = r6;
        boolean r18 = r4;
        return r3.copy(r18, r5, r17, r15, r16, r13, r14);
    }

    public final boolean component1() {
        return this.isolateVerificationScripts;
    }

    @Nullable
    public final Owner component2() {
        return this.impressionOwner;
    }

    @Nullable
    public final Owner component3() {
        return this.videoEventsOwner;
    }

    @Nullable
    public final String component4() {
        return this.customReferenceData;
    }

    @Nullable
    public final ImpressionType component5() {
        return this.impressionType;
    }

    @Nullable
    public final CreativeType component6() {
        return this.creativeType;
    }

    @Nullable
    public final Owner component7() {
        return this.mediaEventsOwner;
    }

    @NotNull
    public final OmidOptions copy(boolean r9, @Nullable Owner r10, @Nullable Owner r11, @Nullable String r12, @Nullable ImpressionType r13, @Nullable CreativeType r14, @Nullable Owner r15) {
        return new OmidOptions(r9, r10, r11, r12, r13, r14, r15);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof OmidOptions) == true) goto L8;
        return false;
    L8:
        OmidOptions r6 = (OmidOptions) r5;
        if (this.isolateVerificationScripts == r6.isolateVerificationScripts) goto L12;
        return false;
    L12:
        if (this.impressionOwner == r6.impressionOwner) goto L15;
        return false;
    L15:
        if (this.videoEventsOwner == r6.videoEventsOwner) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.customReferenceData, r6.customReferenceData) == true) goto L21;
        return false;
    L21:
        if (this.impressionType == r6.impressionType) goto L24;
        return false;
    L24:
        if (this.creativeType == r6.creativeType) goto L27;
        return false;
    L27:
        if (this.mediaEventsOwner == r6.mediaEventsOwner) goto L29;
        return false;
    L29:
        return true;
    }

    @Nullable
    public final CreativeType getCreativeType() {
        return this.creativeType;
    }

    @Nullable
    public final String getCustomReferenceData() {
        return this.customReferenceData;
    }

    @Nullable
    public final Owner getImpressionOwner() {
        return this.impressionOwner;
    }

    @Nullable
    public final ImpressionType getImpressionType() {
        return this.impressionType;
    }

    public final boolean getIsolateVerificationScripts() {
        return this.isolateVerificationScripts;
    }

    @Nullable
    public final Owner getMediaEventsOwner() {
        return this.mediaEventsOwner;
    }

    @Nullable
    public final Owner getVideoEventsOwner() {
        return this.videoEventsOwner;
    }

    public int hashCode() {
        int r3 = Boolean.hashCode(this.isolateVerificationScripts) * 31;
        Owner r4 = this.impressionOwner;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        Owner r8 = this.videoEventsOwner;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.customReferenceData;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        ImpressionType r14 = this.impressionType;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 + r15) * 31;
        CreativeType r17 = this.creativeType;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = (r16 + r18) * 31;
        Owner r20 = this.mediaEventsOwner;
        if (r20 == null) goto L27;
        r5 = r20.hashCode();
    L27:
        return r19 + r5;
    L21:
        r18 = r17.hashCode();
        goto L22
    L17:
        r15 = r14.hashCode();
        goto L18
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "OmidOptions(isolateVerificationScripts=" + this.isolateVerificationScripts + ", impressionOwner=" + this.impressionOwner + ", videoEventsOwner=" + this.videoEventsOwner + ", customReferenceData=" + this.customReferenceData + ", impressionType=" + this.impressionType + ", creativeType=" + this.creativeType + ", mediaEventsOwner=" + this.mediaEventsOwner + ')';
    }

    public OmidOptions(boolean r3, @Nullable Owner r4, @Nullable Owner r5, @Nullable String r6, @Nullable ImpressionType r7, @Nullable CreativeType r8, @Nullable Owner r9) {
        this.isolateVerificationScripts = r3;
        this.impressionOwner = r4;
        this.videoEventsOwner = r5;
        this.customReferenceData = r6;
        this.impressionType = r7;
        this.creativeType = r8;
        this.mediaEventsOwner = r9;
    }

    public /* synthetic */ OmidOptions(boolean r3, Owner r4, Owner r5, String r6, ImpressionType r7, CreativeType r8, Owner r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L6;
        r3 = false;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r4 = null;
    L9:
        if ((r10 & 4) == 0) goto L12;
        r5 = null;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r6 = null;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r7 = null;
    L18:
        if ((r10 & 32) == 0) goto L21;
        r8 = null;
    L21:
        if ((r10 & 64) == 0) goto L23;
        Owner r12 = null;
    L24:
        this(r3, r4, r5, r6, r7, r8, r12);
        return;
    L23:
        r12 = r9;
        goto L24
    }
}
