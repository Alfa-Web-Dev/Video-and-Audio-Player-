package com.google.firebase.sessions;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/google/firebase/sessions/SessionGenerator;", "", "Lcom/google/firebase/sessions/TimeProvider;", "timeProvider", "Lcom/google/firebase/sessions/UuidGenerator;", "uuidGenerator", "<init>", "(Lcom/google/firebase/sessions/TimeProvider;Lcom/google/firebase/sessions/UuidGenerator;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "Lcom/google/firebase/sessions/SessionDetails;", "currentSession", "a", "(Lcom/google/firebase/sessions/SessionDetails;)Lcom/google/firebase/sessions/SessionDetails;", "Lcom/google/firebase/sessions/TimeProvider;", "Lcom/google/firebase/sessions/UuidGenerator;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SessionGenerator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeProvider f44879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UuidGenerator f44880b;

    public SessionGenerator(TimeProvider r3, UuidGenerator r4) {
        Intrinsics.h(r3, "timeProvider");
        Intrinsics.h(r4, "uuidGenerator");
        this.f44879a = r3;
        this.f44880b = r4;
    }

    private final String b() {
        String r3 = this.f44880b.next().toString();
        Intrinsics.g(r3, "toString(...)");
        String r4 = StringsKt.U(r3, "-", "", false, 4, null).toLowerCase(Locale.ROOT);
        Intrinsics.g(r4, "toLowerCase(...)");
        return r4;
    }

    public final SessionDetails a(SessionDetails r7) {
        String r3 = b();
        if (r7 == null) goto L6;
        String r4 = r7.a();
        if (r4 == null) goto L6;
    L7:
        if (r7 == null) goto L10;
        int r8 = r7.c() + 1;
    L9:
        int r5 = r8;
        return new SessionDetails(r3, r4, r5, this.f44879a.a().b());
    L10:
        r8 = 0;
    L6:
        r4 = r3;
        goto L7
    }
}
