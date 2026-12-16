package com.google.firebase.sessions;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001a\u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\"\u001a\u0004\b\u0017\u0010#R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001c\u0010\u0010¨\u0006$"}, d2 = {"Lcom/google/firebase/sessions/SessionInfo;", "", "", "sessionId", "firstSessionId", "", "sessionIndex", "", "eventTimestampUs", "Lcom/google/firebase/sessions/DataCollectionStatus;", "dataCollectionStatus", "firebaseInstallationId", "firebaseAuthenticationToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJLcom/google/firebase/sessions/DataCollectionStatus;Ljava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "c", "I", "g", "d", "J", "()J", "Lcom/google/firebase/sessions/DataCollectionStatus;", "()Lcom/google/firebase/sessions/DataCollectionStatus;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SessionInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f44886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DataCollectionStatus f44887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f44888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f44889g;

    public SessionInfo(String r3, String r4, int r5, long r6, DataCollectionStatus r7, String r8, String r9) {
        Intrinsics.h(r3, "sessionId");
        Intrinsics.h(r4, "firstSessionId");
        Intrinsics.h(r7, "dataCollectionStatus");
        Intrinsics.h(r8, "firebaseInstallationId");
        Intrinsics.h(r9, "firebaseAuthenticationToken");
        this.f44883a = r3;
        this.f44884b = r4;
        this.f44885c = r5;
        this.f44886d = r6;
        this.f44887e = r7;
        this.f44888f = r8;
        this.f44889g = r9;
    }

    public final DataCollectionStatus a() {
        return this.f44887e;
    }

    public final long b() {
        return this.f44886d;
    }

    public final String c() {
        return this.f44889g;
    }

    public final String d() {
        return this.f44888f;
    }

    public final String e() {
        return this.f44884b;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof SessionInfo) == true) goto L8;
        return false;
    L8:
        SessionInfo r9 = (SessionInfo) r8;
        if (Intrinsics.c(this.f44883a, r9.f44883a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f44884b, r9.f44884b) == true) goto L15;
        return false;
    L15:
        if (this.f44885c == r9.f44885c) goto L18;
        return false;
    L18:
        if (this.f44886d == r9.f44886d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f44887e, r9.f44887e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f44888f, r9.f44888f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f44889g, r9.f44889g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public final String f() {
        return this.f44883a;
    }

    public final int g() {
        return this.f44885c;
    }

    public int hashCode() {
        return (((((((((((this.f44883a.hashCode() * 31) + this.f44884b.hashCode()) * 31) + Integer.hashCode(this.f44885c)) * 31) + Long.hashCode(this.f44886d)) * 31) + this.f44887e.hashCode()) * 31) + this.f44888f.hashCode()) * 31) + this.f44889g.hashCode();
    }

    public String toString() {
        return "SessionInfo(sessionId=" + this.f44883a + ", firstSessionId=" + this.f44884b + ", sessionIndex=" + this.f44885c + ", eventTimestampUs=" + this.f44886d + ", dataCollectionStatus=" + this.f44887e + ", firebaseInstallationId=" + this.f44888f + ", firebaseAuthenticationToken=" + this.f44889g + ')';
    }
}
