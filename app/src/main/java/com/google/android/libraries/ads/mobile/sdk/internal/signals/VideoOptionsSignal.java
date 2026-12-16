package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0016\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/signals/VideoOptionsSignal;", "", "", "startMuted", "Z", "clickToExpandRequested", "customControlsRequested", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class VideoOptionsSignal {

    @SerializedName("clickToExpandRequested")
    @JvmField
    public boolean clickToExpandRequested;

    @SerializedName("customControlsRequested")
    @JvmField
    public boolean customControlsRequested;

    @SerializedName("startMuted")
    @JvmField
    public boolean startMuted;

    public VideoOptionsSignal() {
        this(0);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof VideoOptionsSignal) == true) goto L8;
        return false;
    L8:
        VideoOptionsSignal r6 = (VideoOptionsSignal) r5;
        if (this.startMuted == r6.startMuted) goto L12;
        return false;
    L12:
        if (this.clickToExpandRequested == r6.clickToExpandRequested) goto L15;
        return false;
    L15:
        if (this.customControlsRequested == r6.customControlsRequested) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        boolean r3 = this.startMuted;
        ?? r4 = 1;
        ?? r5 = r3;
        if (r3 == false) goto L5;
        r5 = 1;
    L5:
        int r6 = r5 * 31;
        boolean r7 = this.clickToExpandRequested;
        ?? r8 = r7;
        if (r7 == false) goto L8;
        r8 = 1;
    L8:
        int r9 = (r6 + r8) * 31;
        boolean r10 = this.customControlsRequested;
        if (r10 == true) goto L13;
        r4 = r10;
    L13:
        return r9 + r4;
    }

    public final String toString() {
        return "VideoOptionsSignal(startMuted=" + this.startMuted + ", clickToExpandRequested=" + this.clickToExpandRequested + ", customControlsRequested=" + this.customControlsRequested + ")";
    }

    public VideoOptionsSignal(boolean r3, boolean r4, boolean r5) {
        this.startMuted = r3;
        this.clickToExpandRequested = r4;
        this.customControlsRequested = r5;
    }

    public /* synthetic */ VideoOptionsSignal(int r3) {
        this(true, false, false);
    }
}
