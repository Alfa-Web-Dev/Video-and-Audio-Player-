package com.google.android.libraries.ads.mobile.sdk.internal.inspector;

import ads_mobile_sdk.b2;
import ads_mobile_sdk.bc;
import ads_mobile_sdk.c2;
import android.os.Build;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u000bR\u0014\u0010\u001b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u0014\u0010\u001d\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0004R\u0014\u0010 \u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0007R\u0014\u0010!\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u0014\u0010\"\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0007R\u0014\u0010#\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u0014\u0010$\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0007¨\u0006%"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/inspector/InspectorData;", "", "Lcom/google/gson/JsonObject;", "appInfo", "Lcom/google/gson/JsonObject;", "", "sdkVersion", "Ljava/lang/String;", "gesture", "", "isGamRegisteredTestDevice", "Z", "isSimulator", "Lcom/google/gson/JsonArray;", "adapterData", "Lcom/google/gson/JsonArray;", "networkExtras", "serverData", "cldData", "uiStorage", "userStorage", "openAction", "adSlotData", "", "applicationVolume", "F", "applicationMuted", "maxAdContentRating", "", "publisherFirstPartyIdEnabled", "I", "privacy", "plugin", "internalSdkVersion", "decagonVersion", "platform", "osVersion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class InspectorData {

    @SerializedName("adSlots")
    @JvmField
    @NotNull
    public final JsonObject adSlotData;

    @SerializedName("adapters")
    @JvmField
    @NotNull
    public final JsonArray adapterData;

    @SerializedName("appInfo")
    @JvmField
    @NotNull
    public final JsonObject appInfo;

    @SerializedName("applicationMuted")
    @JvmField
    public final boolean applicationMuted;

    @SerializedName("applicationVolume")
    @JvmField
    public final float applicationVolume;

    @SerializedName("cld")
    @JvmField
    @NotNull
    public final JsonObject cldData;

    @SerializedName("decagonVersion")
    @JvmField
    @NotNull
    public final String decagonVersion;

    @SerializedName("gesture")
    @JvmField
    @NotNull
    public final String gesture;

    @SerializedName("internalSdkVersion")
    @JvmField
    @NotNull
    public final String internalSdkVersion;

    @SerializedName("isGamRegisteredTestDevice")
    @JvmField
    public final boolean isGamRegisteredTestDevice;

    @SerializedName("isSimulator")
    @JvmField
    public final boolean isSimulator;

    @SerializedName("maxAdContentRating")
    @JvmField
    @NotNull
    public final String maxAdContentRating;

    @SerializedName("networkExtras")
    @JvmField
    @NotNull
    public final String networkExtras;

    @SerializedName("openAction")
    @JvmField
    @NotNull
    public final String openAction;

    @SerializedName("osVersion")
    @JvmField
    @NotNull
    public final String osVersion;

    @SerializedName("platform")
    @JvmField
    @NotNull
    public final String platform;

    @SerializedName("plugin")
    @JvmField
    @NotNull
    public final String plugin;

    @SerializedName("privacy")
    @JvmField
    @NotNull
    public final JsonObject privacy;

    @SerializedName("publisherFirstPartyIdEnabled")
    @JvmField
    public final int publisherFirstPartyIdEnabled;

    @SerializedName("sdkVersion")
    @JvmField
    @NotNull
    public final String sdkVersion;

    @SerializedName("serverData")
    @JvmField
    @NotNull
    public final JsonObject serverData;

    @SerializedName("uiStorage")
    @JvmField
    @NotNull
    public final JsonObject uiStorage;

    @SerializedName("userDisk")
    @JvmField
    @NotNull
    public final JsonObject userStorage;

    public InspectorData(JsonObject r17, String r18, String r19, boolean r20, boolean r21, JsonArray r22, String r23, JsonObject r24, JsonObject r25, JsonObject r26, JsonObject r27, String r28, JsonObject r29, float r30, boolean r31, String r32, int r33, JsonObject r34, String r35) {
        Intrinsics.h(r17, "appInfo");
        Intrinsics.h(r18, "sdkVersion");
        Intrinsics.h(r19, "gesture");
        Intrinsics.h(r22, "adapterData");
        Intrinsics.h(r23, "networkExtras");
        Intrinsics.h(r24, "serverData");
        Intrinsics.h(r25, "cldData");
        Intrinsics.h(r26, "uiStorage");
        Intrinsics.h(r27, "userStorage");
        Intrinsics.h(r28, "openAction");
        Intrinsics.h(r29, "adSlotData");
        Intrinsics.h(r32, "maxAdContentRating");
        Intrinsics.h(r34, "privacy");
        Intrinsics.h(r35, "plugin");
        this.appInfo = r17;
        this.sdkVersion = r18;
        this.gesture = r19;
        this.isGamRegisteredTestDevice = r20;
        this.isSimulator = r21;
        this.adapterData = r22;
        this.networkExtras = r23;
        this.serverData = r24;
        this.cldData = r25;
        this.uiStorage = r26;
        this.userStorage = r27;
        this.openAction = r28;
        this.adSlotData = r29;
        this.applicationVolume = r30;
        this.applicationMuted = r31;
        this.maxAdContentRating = r32;
        this.publisherFirstPartyIdEnabled = r33;
        this.privacy = r34;
        this.plugin = r35;
        this.internalSdkVersion = r18;
        this.decagonVersion = r18;
        this.platform = "ANDROID";
        String r3 = Build.VERSION.RELEASE;
        Intrinsics.g(r3, "RELEASE");
        this.osVersion = r3;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof InspectorData) == true) goto L8;
        return false;
    L8:
        InspectorData r6 = (InspectorData) r5;
        if (Intrinsics.c(this.appInfo, r6.appInfo) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.sdkVersion, r6.sdkVersion) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.gesture, r6.gesture) == true) goto L18;
        return false;
    L18:
        if (this.isGamRegisteredTestDevice == r6.isGamRegisteredTestDevice) goto L21;
        return false;
    L21:
        if (this.isSimulator == r6.isSimulator) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.adapterData, r6.adapterData) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.networkExtras, r6.networkExtras) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.serverData, r6.serverData) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.cldData, r6.cldData) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.uiStorage, r6.uiStorage) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.userStorage, r6.userStorage) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.openAction, r6.openAction) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.adSlotData, r6.adSlotData) == true) goto L48;
        return false;
    L48:
        if (Float.compare(this.applicationVolume, r6.applicationVolume) == 0) goto L51;
        return false;
    L51:
        if (this.applicationMuted == r6.applicationMuted) goto L54;
        return false;
    L54:
        if (Intrinsics.c(this.maxAdContentRating, r6.maxAdContentRating) == true) goto L57;
        return false;
    L57:
        if (this.publisherFirstPartyIdEnabled == r6.publisherFirstPartyIdEnabled) goto L60;
        return false;
    L60:
        if (Intrinsics.c(this.privacy, r6.privacy) == true) goto L63;
        return false;
    L63:
        if (Intrinsics.c(this.plugin, r6.plugin) == true) goto L65;
        return false;
    L65:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int r3 = bc.a(this.gesture, bc.a(this.sdkVersion, this.appInfo.hashCode() * 31, 31), 31);
        boolean r4 = this.isGamRegisteredTestDevice;
        ?? r5 = 1;
        ?? r6 = r4;
        if (r4 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (r3 + r6) * 31;
        boolean r8 = this.isSimulator;
        ?? r9 = r8;
        if (r8 == false) goto L8;
        r9 = 1;
    L8:
        int r10 = (Float.hashCode(this.applicationVolume) + c2.a(this.adSlotData, bc.a(this.openAction, c2.a(this.userStorage, c2.a(this.uiStorage, c2.a(this.cldData, c2.a(this.serverData, bc.a(this.networkExtras, (this.adapterData.hashCode() + ((r7 + r9) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31)) * 31;
        boolean r11 = this.applicationMuted;
        if (r11 == true) goto L13;
        r5 = r11;
    L13:
        return this.plugin.hashCode() + c2.a(this.privacy, b2.a(this.publisherFirstPartyIdEnabled, bc.a(this.maxAdContentRating, (r10 + r5) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "InspectorData(appInfo=" + this.appInfo + ", sdkVersion=" + this.sdkVersion + ", gesture=" + this.gesture + ", isGamRegisteredTestDevice=" + this.isGamRegisteredTestDevice + ", isSimulator=" + this.isSimulator + ", adapterData=" + this.adapterData + ", networkExtras=" + this.networkExtras + ", serverData=" + this.serverData + ", cldData=" + this.cldData + ", uiStorage=" + this.uiStorage + ", userStorage=" + this.userStorage + ", openAction=" + this.openAction + ", adSlotData=" + this.adSlotData + ", applicationVolume=" + this.applicationVolume + ", applicationMuted=" + this.applicationMuted + ", maxAdContentRating=" + this.maxAdContentRating + ", publisherFirstPartyIdEnabled=" + this.publisherFirstPartyIdEnabled + ", privacy=" + this.privacy + ", plugin=" + this.plugin + ")";
    }
}
