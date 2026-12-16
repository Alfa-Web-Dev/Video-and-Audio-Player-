package com.unity3d.ads.gatewayclient;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010)\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006."}, d2 = {"Lcom/unity3d/ads/gatewayclient/RequestPolicy;", "", "maxDuration", "", "retryMaxInterval", "retryWaitBase", "retryJitterPct", "", "retryScalingFactor", "connectTimeout", "readTimeout", "writeTimeout", "overallTimeout", "shouldStoreLocally", "", "<init>", "(IIIFFIIIIZ)V", "getMaxDuration", "()I", "getRetryMaxInterval", "getRetryWaitBase", "getRetryJitterPct", "()F", "getRetryScalingFactor", "getConnectTimeout", "getReadTimeout", "getWriteTimeout", "getOverallTimeout", "getShouldStoreLocally", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RequestPolicy {
    private final int connectTimeout;
    private final int maxDuration;
    private final int overallTimeout;
    private final int readTimeout;
    private final float retryJitterPct;
    private final int retryMaxInterval;
    private final float retryScalingFactor;
    private final int retryWaitBase;
    private final boolean shouldStoreLocally;
    private final int writeTimeout;

    public RequestPolicy(int r3, int r4, int r5, float r6, float r7, int r8, int r9, int r10, int r11, boolean r12) {
        this.maxDuration = r3;
        this.retryMaxInterval = r4;
        this.retryWaitBase = r5;
        this.retryJitterPct = r6;
        this.retryScalingFactor = r7;
        this.connectTimeout = r8;
        this.readTimeout = r9;
        this.writeTimeout = r10;
        this.overallTimeout = r11;
        this.shouldStoreLocally = r12;
    }

    public static /* synthetic */ RequestPolicy copy$default(RequestPolicy r3, int r4, int r5, int r6, float r7, float r8, int r9, int r10, int r11, int r12, boolean r13, int r14, Object r15) {
        if ((r14 & 1) == 0) goto L6;
        r4 = r3.maxDuration;
    L6:
        if ((r14 & 2) == 0) goto L9;
        r5 = r3.retryMaxInterval;
    L9:
        if ((r14 & 4) == 0) goto L12;
        r6 = r3.retryWaitBase;
    L12:
        if ((r14 & 8) == 0) goto L15;
        r7 = r3.retryJitterPct;
    L15:
        if ((r14 & 16) == 0) goto L18;
        r8 = r3.retryScalingFactor;
    L18:
        if ((r14 & 32) == 0) goto L21;
        r9 = r3.connectTimeout;
    L21:
        if ((r14 & 64) == 0) goto L24;
        r10 = r3.readTimeout;
    L24:
        if ((r14 & 128) == 0) goto L27;
        r11 = r3.writeTimeout;
    L27:
        if ((r14 & 256) == 0) goto L30;
        r12 = r3.overallTimeout;
    L30:
        if ((r14 & 512) == 0) goto L32;
        r13 = r3.shouldStoreLocally;
    L32:
        int r16 = r12;
        boolean r17 = r13;
        int r18 = r10;
        int r19 = r11;
        float r20 = r8;
        int r21 = r9;
        int r22 = r6;
        float r23 = r7;
        return r3.copy(r4, r5, r22, r23, r20, r21, r18, r19, r16, r17);
    }

    public final int component1() {
        return this.maxDuration;
    }

    public final boolean component10() {
        return this.shouldStoreLocally;
    }

    public final int component2() {
        return this.retryMaxInterval;
    }

    public final int component3() {
        return this.retryWaitBase;
    }

    public final float component4() {
        return this.retryJitterPct;
    }

    public final float component5() {
        return this.retryScalingFactor;
    }

    public final int component6() {
        return this.connectTimeout;
    }

    public final int component7() {
        return this.readTimeout;
    }

    public final int component8() {
        return this.writeTimeout;
    }

    public final int component9() {
        return this.overallTimeout;
    }

    @NotNull
    public final RequestPolicy copy(int r12, int r13, int r14, float r15, float r16, int r17, int r18, int r19, int r20, boolean r21) {
        return new RequestPolicy(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RequestPolicy) == true) goto L8;
        return false;
    L8:
        RequestPolicy r6 = (RequestPolicy) r5;
        if (this.maxDuration == r6.maxDuration) goto L12;
        return false;
    L12:
        if (this.retryMaxInterval == r6.retryMaxInterval) goto L15;
        return false;
    L15:
        if (this.retryWaitBase == r6.retryWaitBase) goto L18;
        return false;
    L18:
        if (Float.compare(this.retryJitterPct, r6.retryJitterPct) == 0) goto L21;
        return false;
    L21:
        if (Float.compare(this.retryScalingFactor, r6.retryScalingFactor) == 0) goto L24;
        return false;
    L24:
        if (this.connectTimeout == r6.connectTimeout) goto L27;
        return false;
    L27:
        if (this.readTimeout == r6.readTimeout) goto L30;
        return false;
    L30:
        if (this.writeTimeout == r6.writeTimeout) goto L33;
        return false;
    L33:
        if (this.overallTimeout == r6.overallTimeout) goto L36;
        return false;
    L36:
        if (this.shouldStoreLocally == r6.shouldStoreLocally) goto L38;
        return false;
    L38:
        return true;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public final int getMaxDuration() {
        return this.maxDuration;
    }

    public final int getOverallTimeout() {
        return this.overallTimeout;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public final float getRetryJitterPct() {
        return this.retryJitterPct;
    }

    public final int getRetryMaxInterval() {
        return this.retryMaxInterval;
    }

    public final float getRetryScalingFactor() {
        return this.retryScalingFactor;
    }

    public final int getRetryWaitBase() {
        return this.retryWaitBase;
    }

    public final boolean getShouldStoreLocally() {
        return this.shouldStoreLocally;
    }

    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.maxDuration) * 31) + Integer.hashCode(this.retryMaxInterval)) * 31) + Integer.hashCode(this.retryWaitBase)) * 31) + Float.hashCode(this.retryJitterPct)) * 31) + Float.hashCode(this.retryScalingFactor)) * 31) + Integer.hashCode(this.connectTimeout)) * 31) + Integer.hashCode(this.readTimeout)) * 31) + Integer.hashCode(this.writeTimeout)) * 31) + Integer.hashCode(this.overallTimeout)) * 31) + Boolean.hashCode(this.shouldStoreLocally);
    }

    @NotNull
    public String toString() {
        return "RequestPolicy(maxDuration=" + this.maxDuration + ", retryMaxInterval=" + this.retryMaxInterval + ", retryWaitBase=" + this.retryWaitBase + ", retryJitterPct=" + this.retryJitterPct + ", retryScalingFactor=" + this.retryScalingFactor + ", connectTimeout=" + this.connectTimeout + ", readTimeout=" + this.readTimeout + ", writeTimeout=" + this.writeTimeout + ", overallTimeout=" + this.overallTimeout + ", shouldStoreLocally=" + this.shouldStoreLocally + ')';
    }
}
