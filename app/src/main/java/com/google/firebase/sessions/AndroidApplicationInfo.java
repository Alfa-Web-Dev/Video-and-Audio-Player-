package com.google.firebase.sessions;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001b\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u0019\u0010 ¨\u0006!"}, d2 = {"Lcom/google/firebase/sessions/AndroidApplicationInfo;", "", "", "packageName", "versionName", "appBuildVersion", "deviceManufacturer", "Lcom/google/firebase/sessions/ProcessDetails;", "currentProcessDetails", "", "appProcessDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/sessions/ProcessDetails;Ljava/util/List;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "c", "d", "Lcom/google/firebase/sessions/ProcessDetails;", "()Lcom/google/firebase/sessions/ProcessDetails;", "Ljava/util/List;", "()Ljava/util/List;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AndroidApplicationInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f44691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f44692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ProcessDetails f44693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f44694f;

    public AndroidApplicationInfo(String r3, String r4, String r5, String r6, ProcessDetails r7, List r8) {
        Intrinsics.h(r3, "packageName");
        Intrinsics.h(r4, "versionName");
        Intrinsics.h(r5, "appBuildVersion");
        Intrinsics.h(r6, "deviceManufacturer");
        Intrinsics.h(r7, "currentProcessDetails");
        Intrinsics.h(r8, "appProcessDetails");
        this.f44689a = r3;
        this.f44690b = r4;
        this.f44691c = r5;
        this.f44692d = r6;
        this.f44693e = r7;
        this.f44694f = r8;
    }

    public final String a() {
        return this.f44691c;
    }

    public final List b() {
        return this.f44694f;
    }

    public final ProcessDetails c() {
        return this.f44693e;
    }

    public final String d() {
        return this.f44692d;
    }

    public final String e() {
        return this.f44689a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AndroidApplicationInfo) == true) goto L8;
        return false;
    L8:
        AndroidApplicationInfo r6 = (AndroidApplicationInfo) r5;
        if (Intrinsics.c(this.f44689a, r6.f44689a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f44690b, r6.f44690b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f44691c, r6.f44691c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f44692d, r6.f44692d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f44693e, r6.f44693e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f44694f, r6.f44694f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final String f() {
        return this.f44690b;
    }

    public int hashCode() {
        return (((((((((this.f44689a.hashCode() * 31) + this.f44690b.hashCode()) * 31) + this.f44691c.hashCode()) * 31) + this.f44692d.hashCode()) * 31) + this.f44693e.hashCode()) * 31) + this.f44694f.hashCode();
    }

    public String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f44689a + ", versionName=" + this.f44690b + ", appBuildVersion=" + this.f44691c + ", deviceManufacturer=" + this.f44692d + ", currentProcessDetails=" + this.f44693e + ", appProcessDetails=" + this.f44694f + ')';
    }
}
