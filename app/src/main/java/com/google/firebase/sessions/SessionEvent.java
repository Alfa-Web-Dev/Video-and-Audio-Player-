package com.google.firebase.sessions;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.encoders.annotations.Encodable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/google/firebase/sessions/SessionEvent;", "", "Lcom/google/firebase/sessions/EventType;", "eventType", "Lcom/google/firebase/sessions/SessionInfo;", "sessionData", "Lcom/google/firebase/sessions/ApplicationInfo;", "applicationInfo", "<init>", "(Lcom/google/firebase/sessions/EventType;Lcom/google/firebase/sessions/SessionInfo;Lcom/google/firebase/sessions/ApplicationInfo;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/firebase/sessions/EventType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/google/firebase/sessions/EventType;", "Lcom/google/firebase/sessions/SessionInfo;", "c", "()Lcom/google/firebase/sessions/SessionInfo;", "Lcom/google/firebase/sessions/ApplicationInfo;", "()Lcom/google/firebase/sessions/ApplicationInfo;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Encodable
public final class SessionEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EventType f44850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SessionInfo f44851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ApplicationInfo f44852c;

    public SessionEvent(EventType r3, SessionInfo r4, ApplicationInfo r5) {
        Intrinsics.h(r3, "eventType");
        Intrinsics.h(r4, "sessionData");
        Intrinsics.h(r5, "applicationInfo");
        this.f44850a = r3;
        this.f44851b = r4;
        this.f44852c = r5;
    }

    public final ApplicationInfo a() {
        return this.f44852c;
    }

    public final EventType b() {
        return this.f44850a;
    }

    public final SessionInfo c() {
        return this.f44851b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SessionEvent) == true) goto L8;
        return false;
    L8:
        SessionEvent r6 = (SessionEvent) r5;
        if (this.f44850a == r6.f44850a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f44851b, r6.f44851b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f44852c, r6.f44852c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.f44850a.hashCode() * 31) + this.f44851b.hashCode()) * 31) + this.f44852c.hashCode();
    }

    public String toString() {
        return "SessionEvent(eventType=" + this.f44850a + ", sessionData=" + this.f44851b + ", applicationInfo=" + this.f44852c + ')';
    }
}
