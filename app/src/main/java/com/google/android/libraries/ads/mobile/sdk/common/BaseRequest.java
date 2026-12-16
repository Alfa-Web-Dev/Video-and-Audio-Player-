package com.google.android.libraries.ads.mobile.sdk.common;

import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\bH\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000fR#\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\"\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0006¢\u0006\f\n\u0004\b#\u0010\u0013\u001a\u0004\b$\u0010\u0015R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0006¢\u0006\f\n\u0004\b&\u0010\u0013\u001a\u0004\b'\u0010\u0015R\u0019\u0010+\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010\r\u001a\u0004\b*\u0010\u000fR\u0019\u0010.\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u0010\r\u001a\u0004\b-\u0010\u000fR\u0017\u00104\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010:\u001a\u0002058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/BaseRequest;", "", "Ljava/lang/Class;", "Lcom/google/android/gms/ads/mediation/MediationExtrasReceiver;", "adapterClass", "Landroid/os/Bundle;", "r", "(Ljava/lang/Class;)Landroid/os/Bundle;", "", "", CmcdData.STREAMING_FORMAT_SS, "()Ljava/util/Map;", "a", "Ljava/lang/String;", "t", "()Ljava/lang/String;", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Set;", "u", "()Ljava/util/Set;", "categoryExclusions", "c", "v", "contentUrl", "d", "Ljava/util/Map;", "w", "customTargeting", "e", "Landroid/os/Bundle;", "x", "()Landroid/os/Bundle;", "googleExtrasBundle", "f", "y", "keywords", "g", "z", "neighboringContentUrls", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "B", "publisherProvidedId", "j", "C", "requestAgent", "", CampaignEx.JSON_KEY_AD_K, "J", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()J", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "", CmcdData.STREAM_TYPE_LIVE, "Z", "D", "()Z", "skipUninitializedAdapters", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public abstract class BaseRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f33672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f33673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f33674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bundle f33675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f33676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f33677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f33678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f33679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f33680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f33681k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f33682l;

    protected BaseRequest(String r3, Set r4, String r5, Map r6, Bundle r7, Set r8, Set r9, Map r10, String r11, String r12, long r13, boolean r14) {
        Intrinsics.h(r4, "categoryExclusions");
        Intrinsics.h(r6, "customTargeting");
        Intrinsics.h(r7, "googleExtrasBundle");
        Intrinsics.h(r8, "keywords");
        Intrinsics.h(r9, "neighboringContentUrls");
        Intrinsics.h(r10, "adSourceExtrasBundles");
        this.f33671a = r3;
        this.f33672b = r4;
        this.f33673c = r5;
        this.f33674d = r6;
        this.f33675e = r7;
        this.f33676f = r8;
        this.f33677g = r9;
        this.f33678h = r10;
        this.f33679i = r11;
        this.f33680j = r12;
        this.f33681k = r13;
        this.f33682l = r14;
    }

    public final long A() {
        return this.f33681k;
    }

    public final String B() {
        return this.f33679i;
    }

    public final String C() {
        return this.f33680j;
    }

    public final boolean D() {
        return this.f33682l;
    }

    public final Bundle r(Class r3) {
        Intrinsics.h(r3, "adapterClass");
        if (Intrinsics.c(r3, AdMobAdapter.class) == false) goto L7;
        return this.f33675e;
    L7:
        return (Bundle) this.f33678h.get(r3.getName());
    }

    public final Map s() {
        return this.f33678h;
    }

    public String t() {
        return this.f33671a;
    }

    public final Set u() {
        return this.f33672b;
    }

    public final String v() {
        return this.f33673c;
    }

    public final Map w() {
        return this.f33674d;
    }

    public final Bundle x() {
        return this.f33675e;
    }

    public final Set y() {
        return this.f33676f;
    }

    public final Set z() {
        return this.f33677g;
    }

    public /* synthetic */ BaseRequest(String r18, Set r19, String r20, Map r21, Bundle r22, Set r23, Set r24, Map r25, String r26, String r27, long r28, boolean r30, int r31, DefaultConstructorMarker r32) {
        if ((r31 & 4) == 0) goto L5;
        String r6 = null;
    L7:
        if ((r31 & 256) == 0) goto L9;
        String r12 = null;
    L11:
        if ((r31 & 512) == 0) goto L13;
        String r13 = null;
    L15:
        if ((r31 & 1024) == 0) goto L17;
        long r14 = 0;
    L19:
        if ((r31 & 2048) == 0) goto L22;
        boolean r16 = false;
    L23:
        this(r18, r19, r6, r21, r22, r23, r24, r25, r12, r13, r14, r16);
        return;
    L22:
        r16 = r30;
        goto L23
    L17:
        r14 = r28;
        goto L19
    L13:
        r13 = r27;
        goto L15
    L9:
        r12 = r26;
        goto L11
    L5:
        r6 = r20;
        goto L7
    }
}
