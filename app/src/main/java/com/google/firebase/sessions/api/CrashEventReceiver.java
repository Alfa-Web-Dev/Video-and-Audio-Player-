package com.google.firebase.sessions.api;

import com.google.firebase.sessions.SharedSessionRepository;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003R(\u0010\r\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b\u0005\u0010\u0007\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/google/firebase/sessions/api/CrashEventReceiver;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/firebase/sessions/SharedSessionRepository;", "Lcom/google/firebase/sessions/SharedSessionRepository;", "a", "()Lcom/google/firebase/sessions/SharedSessionRepository;", "c", "(Lcom/google/firebase/sessions/SharedSessionRepository;)V", "getSharedSessionRepository$com_google_firebase_firebase_sessions$annotations", "sharedSessionRepository", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CrashEventReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CrashEventReceiver f44949a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SharedSessionRepository f44950b;

    static {
        f44949a = new CrashEventReceiver();
    }

    private CrashEventReceiver() {
    }

    public static final void b() {
        if (f44950b != null) goto L5;
        f44949a.c(SharedSessionRepository.f44893a.a());     // Catch: Exception -> L9
    L5:
        CrashEventReceiver r3 = f44949a;     // Catch: Exception -> L9
        if (r3.a().b() == false) goto L12;
        r3.a().c();     // Catch: Exception -> L9
        return;
    L12:
        return;
    }

    public final SharedSessionRepository a() {
        SharedSessionRepository r3 = f44950b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        Intrinsics.y("sharedSessionRepository");
        return null;
    }

    public final void c(SharedSessionRepository r3) {
        Intrinsics.h(r3, "<set-?>");
        f44950b = r3;
    }
}
