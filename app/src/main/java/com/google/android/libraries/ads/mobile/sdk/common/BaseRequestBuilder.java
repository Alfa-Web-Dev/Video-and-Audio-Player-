package com.google.android.libraries.ads.mobile.sdk.common;

import ads_mobile_sdk.j21;
import android.os.Build;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002J\u0015\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\u0006J\u001b\u0010\u000f\u001a\u00028\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0006J\u0015\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/BaseRequestBuilder;", "T", "", "", "keyword", "c", "(Ljava/lang/String;)Lcom/google/android/libraries/ads/mobile/sdk/common/BaseRequestBuilder;", "key", "value", "o", "(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/libraries/ads/mobile/sdk/common/BaseRequestBuilder;", "contentUrl", CampaignEx.JSON_KEY_AD_Q, "", "neighboringContentUrls", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/Set;)Lcom/google/android/libraries/ads/mobile/sdk/common/BaseRequestBuilder;", "categoryExclusion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/os/Bundle;", "extraBundle", "r", "(Landroid/os/Bundle;)Lcom/google/android/libraries/ads/mobile/sdk/common/BaseRequestBuilder;", "publisherProvidedId", "t", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension
public abstract class BaseRequestBuilder<T extends BaseRequestBuilder<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f33683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet f33684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f33685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashMap f33686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bundle f33687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet f33688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashSet f33689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final LinkedHashMap f33690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f33691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f33692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f33693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f33694l;

    protected BaseRequestBuilder(String r3) {
        this.f33683a = r3;
        this.f33684b = new LinkedHashSet();
        this.f33686d = new LinkedHashMap();
        this.f33687e = new Bundle();
        this.f33688f = new HashSet();
        this.f33689g = new HashSet();
        this.f33690h = new LinkedHashMap();
    }

    protected final LinkedHashMap a() {
        return this.f33690h;
    }

    public final BaseRequestBuilder b(String r3) {
        Intrinsics.h(r3, "categoryExclusion");
        this.f33684b.add(r3);
        return p();
    }

    public final BaseRequestBuilder c(String r3) {
        Intrinsics.h(r3, "keyword");
        this.f33688f.add(r3);
        return p();
    }

    protected final String d() {
        return this.f33683a;
    }

    protected final LinkedHashSet e() {
        return this.f33684b;
    }

    protected final String f() {
        return this.f33685c;
    }

    protected final LinkedHashMap g() {
        return this.f33686d;
    }

    protected final Bundle h() {
        return this.f33687e;
    }

    protected final HashSet i() {
        return this.f33688f;
    }

    protected final HashSet j() {
        return this.f33689g;
    }

    protected final long k() {
        return this.f33693k;
    }

    protected final String l() {
        return this.f33691i;
    }

    protected final String m() {
        return this.f33692j;
    }

    protected final boolean n() {
        return this.f33694l;
    }

    public final BaseRequestBuilder o(String r3, String r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "value");
        this.f33686d.put(r3, r4);
        return p();
    }

    protected abstract BaseRequestBuilder p();

    public final BaseRequestBuilder q(String r3) {
        Intrinsics.h(r3, "contentUrl");
        if (r3.length() <= 0) goto L7;
        this.f33685c = r3;
        return p();
    L7:
        throw new IllegalArgumentException("Content URL must be non-empty.");
    }

    public final BaseRequestBuilder r(Bundle r3) {
        Intrinsics.h(r3, "extraBundle");
        if (Build.VERSION.SDK_INT < 26) goto L5;
        r3 = a0.a.a(r3);
        Intrinsics.e(r3);
    L5:
        this.f33687e = r3;
        return p();
    }

    public final BaseRequestBuilder s(Set r3) {
        Intrinsics.h(r3, "neighboringContentUrls");
        this.f33689g.clear();
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        String r5 = (String) r4.next();
        if (r5.length() == 0) goto L7;
        this.f33689g.add(r5);
        goto L4
    L7:
        j21.c("Neighboring content URL should not be empty.", null);
        goto L4
    L10:
        return p();
    }

    public final BaseRequestBuilder t(String r3) {
        Intrinsics.h(r3, "publisherProvidedId");
        this.f33691i = r3;
        return p();
    }
}
