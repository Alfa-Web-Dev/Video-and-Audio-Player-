package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/PersonallyIdentifiableInformation;", "", "", "appSetId", "Ljava/lang/String;", "", "appSetIdScope", "Ljava/lang/Integer;", "perAppIdV1", "", "paidV1CreationTimeMilliseconds", "Ljava/lang/Long;", "paidV1CreationTimeSeconds", "perAppIdV2", "paidV2CreationTimeMilliseconds", "", "paidV2UserOption", "Ljava/lang/Boolean;", "paidV2PubOption", "adId", "isLimitedAdTracking", "idTypeParameter", "adsId", "amazonFireAdId", "isAmazonFireAdIdLimitAdTracking", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class PersonallyIdentifiableInformation {

    @SerializedName("rdid")
    @JvmField
    @Nullable
    public String adId;

    @SerializedName("adsid")
    @JvmField
    @Nullable
    public String adsId;

    @SerializedName("afai")
    @JvmField
    @Nullable
    public String amazonFireAdId;

    @SerializedName("pvid")
    @JvmField
    @Nullable
    public String appSetId;

    @SerializedName("pvid_s")
    @JvmField
    @Nullable
    public Integer appSetIdScope;

    @SerializedName("idtype")
    @JvmField
    @Nullable
    public String idTypeParameter;

    @SerializedName("is_afai_lat")
    @JvmField
    @Nullable
    public Boolean isAmazonFireAdIdLimitAdTracking;

    @SerializedName("is_lat")
    @JvmField
    @Nullable
    public Boolean isLimitedAdTracking;

    @SerializedName("paidv1_creation_time_android")
    @JvmField
    @Nullable
    public Long paidV1CreationTimeMilliseconds;

    @SerializedName("paidv1_creation_time_android_seconds")
    @JvmField
    @Nullable
    public Long paidV1CreationTimeSeconds;

    @SerializedName("paidv2_creation_time_android")
    @JvmField
    @Nullable
    public Long paidV2CreationTimeMilliseconds;

    @SerializedName("paidv2_pub_option_android")
    @JvmField
    @Nullable
    public Boolean paidV2PubOption;

    @SerializedName("paidv2_user_option_android")
    @JvmField
    @Nullable
    public Boolean paidV2UserOption;

    @SerializedName("paidv1_id_android")
    @JvmField
    @Nullable
    public String perAppIdV1;

    @SerializedName("paidv2_id_android")
    @JvmField
    @Nullable
    public String perAppIdV2;

    public PersonallyIdentifiableInformation() {
        this(0);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PersonallyIdentifiableInformation) == true) goto L8;
        return false;
    L8:
        PersonallyIdentifiableInformation r6 = (PersonallyIdentifiableInformation) r5;
        if (Intrinsics.c(this.appSetId, r6.appSetId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.appSetIdScope, r6.appSetIdScope) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.perAppIdV1, r6.perAppIdV1) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.paidV1CreationTimeMilliseconds, r6.paidV1CreationTimeMilliseconds) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.paidV1CreationTimeSeconds, r6.paidV1CreationTimeSeconds) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.perAppIdV2, r6.perAppIdV2) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.paidV2CreationTimeMilliseconds, r6.paidV2CreationTimeMilliseconds) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.paidV2UserOption, r6.paidV2UserOption) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.paidV2PubOption, r6.paidV2PubOption) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.adId, r6.adId) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.isLimitedAdTracking, r6.isLimitedAdTracking) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.idTypeParameter, r6.idTypeParameter) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.adsId, r6.adsId) == true) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.amazonFireAdId, r6.amazonFireAdId) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.isAmazonFireAdIdLimitAdTracking, r6.isAmazonFireAdIdLimitAdTracking) == true) goto L53;
        return false;
    L53:
        return true;
    }

    public final int hashCode() {
        String r3 = this.appSetId;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Integer r7 = this.appSetIdScope;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.perAppIdV1;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        Long r13 = this.paidV1CreationTimeMilliseconds;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        Long r16 = this.paidV1CreationTimeSeconds;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        String r19 = this.perAppIdV2;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 + r20) * 31;
        Long r22 = this.paidV2CreationTimeMilliseconds;
        if (r22 != null) goto L29;
        int r23 = 0;
    L30:
        int r24 = (r21 + r23) * 31;
        Boolean r25 = this.paidV2UserOption;
        if (r25 != null) goto L33;
        int r26 = 0;
    L34:
        int r27 = (r24 + r26) * 31;
        Boolean r28 = this.paidV2PubOption;
        if (r28 != null) goto L37;
        int r29 = 0;
    L38:
        int r30 = (r27 + r29) * 31;
        String r31 = this.adId;
        if (r31 != null) goto L41;
        int r32 = 0;
    L42:
        int r33 = (r30 + r32) * 31;
        Boolean r34 = this.isLimitedAdTracking;
        if (r34 != null) goto L45;
        int r35 = 0;
    L46:
        int r36 = (r33 + r35) * 31;
        String r37 = this.idTypeParameter;
        if (r37 != null) goto L49;
        int r38 = 0;
    L50:
        int r39 = (r36 + r38) * 31;
        String r40 = this.adsId;
        if (r40 != null) goto L53;
        int r41 = 0;
    L54:
        int r42 = (r39 + r41) * 31;
        String r43 = this.amazonFireAdId;
        if (r43 != null) goto L57;
        int r44 = 0;
    L58:
        int r45 = (r42 + r44) * 31;
        Boolean r46 = this.isAmazonFireAdIdLimitAdTracking;
        if (r46 == null) goto L63;
        r4 = r46.hashCode();
    L63:
        return r45 + r4;
    L57:
        r44 = r43.hashCode();
        goto L58
    L53:
        r41 = r40.hashCode();
        goto L54
    L49:
        r38 = r37.hashCode();
        goto L50
    L45:
        r35 = r34.hashCode();
        goto L46
    L41:
        r32 = r31.hashCode();
        goto L42
    L37:
        r29 = r28.hashCode();
        goto L38
    L33:
        r26 = r25.hashCode();
        goto L34
    L29:
        r23 = r22.hashCode();
        goto L30
    L25:
        r20 = r19.hashCode();
        goto L26
    L21:
        r17 = r16.hashCode();
        goto L22
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "PersonallyIdentifiableInformation(appSetId=" + this.appSetId + ", appSetIdScope=" + this.appSetIdScope + ", perAppIdV1=" + this.perAppIdV1 + ", paidV1CreationTimeMilliseconds=" + this.paidV1CreationTimeMilliseconds + ", paidV1CreationTimeSeconds=" + this.paidV1CreationTimeSeconds + ", perAppIdV2=" + this.perAppIdV2 + ", paidV2CreationTimeMilliseconds=" + this.paidV2CreationTimeMilliseconds + ", paidV2UserOption=" + this.paidV2UserOption + ", paidV2PubOption=" + this.paidV2PubOption + ", adId=" + this.adId + ", isLimitedAdTracking=" + this.isLimitedAdTracking + ", idTypeParameter=" + this.idTypeParameter + ", adsId=" + this.adsId + ", amazonFireAdId=" + this.amazonFireAdId + ", isAmazonFireAdIdLimitAdTracking=" + this.isAmazonFireAdIdLimitAdTracking + ")";
    }

    public PersonallyIdentifiableInformation(String r3, Integer r4, String r5, Long r6, Long r7, String r8, Long r9, Boolean r10, Boolean r11, String r12, Boolean r13, String r14, String r15, String r16, Boolean r17) {
        this.appSetId = r3;
        this.appSetIdScope = r4;
        this.perAppIdV1 = r5;
        this.paidV1CreationTimeMilliseconds = r6;
        this.paidV1CreationTimeSeconds = r7;
        this.perAppIdV2 = r8;
        this.paidV2CreationTimeMilliseconds = r9;
        this.paidV2UserOption = r10;
        this.paidV2PubOption = r11;
        this.adId = r12;
        this.isLimitedAdTracking = r13;
        this.idTypeParameter = r14;
        this.adsId = r15;
        this.amazonFireAdId = r16;
        this.isAmazonFireAdIdLimitAdTracking = r17;
    }

    public /* synthetic */ PersonallyIdentifiableInformation(int r17) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
