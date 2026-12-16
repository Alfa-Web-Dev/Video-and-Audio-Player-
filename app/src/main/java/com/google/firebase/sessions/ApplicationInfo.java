package com.google.firebase.sessions;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u0016\u0010 ¨\u0006!"}, d2 = {"Lcom/google/firebase/sessions/ApplicationInfo;", "", "", "appId", "deviceModel", "sessionSdkVersion", "osVersion", "Lcom/google/firebase/sessions/LogEnvironment;", "logEnvironment", "Lcom/google/firebase/sessions/AndroidApplicationInfo;", "androidAppInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/sessions/LogEnvironment;Lcom/google/firebase/sessions/AndroidApplicationInfo;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "f", "d", "e", "Lcom/google/firebase/sessions/LogEnvironment;", "()Lcom/google/firebase/sessions/LogEnvironment;", "Lcom/google/firebase/sessions/AndroidApplicationInfo;", "()Lcom/google/firebase/sessions/AndroidApplicationInfo;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApplicationInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f44697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f44698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LogEnvironment f44699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AndroidApplicationInfo f44700f;

    public ApplicationInfo(String r3, String r4, String r5, String r6, LogEnvironment r7, AndroidApplicationInfo r8) {
        Intrinsics.h(r3, "appId");
        Intrinsics.h(r4, "deviceModel");
        Intrinsics.h(r5, "sessionSdkVersion");
        Intrinsics.h(r6, "osVersion");
        Intrinsics.h(r7, "logEnvironment");
        Intrinsics.h(r8, "androidAppInfo");
        this.f44695a = r3;
        this.f44696b = r4;
        this.f44697c = r5;
        this.f44698d = r6;
        this.f44699e = r7;
        this.f44700f = r8;
    }

    public final AndroidApplicationInfo a() {
        return this.f44700f;
    }

    public final String b() {
        return this.f44695a;
    }

    public final String c() {
        return this.f44696b;
    }

    public final LogEnvironment d() {
        return this.f44699e;
    }

    public final String e() {
        return this.f44698d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ApplicationInfo) == true) goto L8;
        return false;
    L8:
        ApplicationInfo r6 = (ApplicationInfo) r5;
        if (Intrinsics.c(this.f44695a, r6.f44695a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f44696b, r6.f44696b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f44697c, r6.f44697c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f44698d, r6.f44698d) == true) goto L21;
        return false;
    L21:
        if (this.f44699e == r6.f44699e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f44700f, r6.f44700f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final String f() {
        return this.f44697c;
    }

    public int hashCode() {
        return (((((((((this.f44695a.hashCode() * 31) + this.f44696b.hashCode()) * 31) + this.f44697c.hashCode()) * 31) + this.f44698d.hashCode()) * 31) + this.f44699e.hashCode()) * 31) + this.f44700f.hashCode();
    }

    public String toString() {
        return "ApplicationInfo(appId=" + this.f44695a + ", deviceModel=" + this.f44696b + ", sessionSdkVersion=" + this.f44697c + ", osVersion=" + this.f44698d + ", logEnvironment=" + this.f44699e + ", androidAppInfo=" + this.f44700f + ')';
    }
}
