package com.vungle.ads;

import androidx.exifinterface.media.ExifInterface;
import com.google.ads.mediation.vungle.VungleConstants;
import com.mbridge.msdk.MBridgeConstans;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0003\u0018\u0019\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0016\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/vungle/ads/AdConfig;", "", "", "isBackButtonImmediatelyEnabled", "", "setBackButtonImmediatelyEnabled", "", "getSettings", "", MBridgeConstans.EXTRA_KEY_WM, "setWatermark", "getWatermark$vungle_ads_release", "()Ljava/lang/String;", "getWatermark", "c", "I", "getAdOrientation", "()I", "setAdOrientation", "(I)V", "getAdOrientation$annotations", "()V", VungleConstants.KEY_ORIENTATION, "<init>", "Companion", ExifInterface.TAG_ORIENTATION, "Settings", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public class AdConfig {
    public static final int AUTO_ROTATE = 2;

    @NotNull
    public static final Companion Companion = null;
    public static final int IMMEDIATE_BACK = 2;
    public static final int LANDSCAPE = 1;
    public static final int PORTRAIT = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f80207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f80208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f80209c;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/vungle/ads/AdConfig$Companion;", "", "", "AUTO_ROTATE", "I", "IMMEDIATE_BACK", "LANDSCAPE", "PORTRAIT", "", "WATERMARK", "Ljava/lang/String;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public Companion() {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/vungle/ads/AdConfig$Orientation;", "", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public @interface Orientation {
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/vungle/ads/AdConfig$Settings;", "", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public @interface Settings {
    }

    static {
        Companion = new Companion(null);
    }

    public AdConfig() {
        this.f80207a = new LinkedHashMap();
        this.f80209c = 2;
    }

    @Orientation
    public static /* synthetic */ void getAdOrientation$annotations() {
    }

    public final int getAdOrientation() {
        return this.f80209c;
    }

    public final int getSettings() {
        return this.f80208b;
    }

    @Nullable
    public final String getWatermark$vungle_ads_release() {
        return (String) this.f80207a.get("WATERMARK");
    }

    public final void setAdOrientation(int r3) {
        this.f80209c = r3;
    }

    public final void setBackButtonImmediatelyEnabled(boolean r3) {
        if (r3 == false) goto L4;
        int r4 = this.f80208b | 2;
    L5:
        this.f80208b = r4;
        return;
    L4:
        r4 = this.f80208b & (-3);
        goto L5
    }

    public final void setWatermark(@NotNull String r3) {
        Intrinsics.h(r3, MBridgeConstans.EXTRA_KEY_WM);
        this.f80207a.put("WATERMARK", r3);
    }
}
