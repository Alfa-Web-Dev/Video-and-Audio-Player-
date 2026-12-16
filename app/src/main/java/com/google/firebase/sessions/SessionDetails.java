package com.google.firebase.sessions;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0002('B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&¨\u0006)"}, d2 = {"Lcom/google/firebase/sessions/SessionDetails;", "", "", "sessionId", "firstSessionId", "", "sessionIndex", "", "sessionStartTimestampUs", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;IJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "e", "(Lcom/google/firebase/sessions/SessionDetails;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "I", "d", "J", "()J", "Companion", "$serializer", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable
public final class SessionDetails {

    @NotNull
    public static final Companion Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f44848d;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/sessions/SessionDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/sessions/SessionDetails;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KSerializer<SessionDetails> serializer() {
            return SessionDetails$$serializer.f44849a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ SessionDetails(int r3, String r4, String r5, int r6, long r7, SerializationConstructorMarker r8) {
        if (15 == (r3 & 15)) goto L5;
        PluginExceptionsKt.a(r3, 15, SessionDetails$$serializer.f44849a.getDescriptor());
    L5:
        this.f44845a = r4;
        this.f44846b = r5;
        this.f44847c = r6;
        this.f44848d = r7;
    }

    public static final /* synthetic */ void e(SessionDetails r3, CompositeEncoder r4, SerialDescriptor r5) {
        r4.encodeStringElement(r5, 0, r3.f44845a);
        r4.encodeStringElement(r5, 1, r3.f44846b);
        r4.encodeIntElement(r5, 2, r3.f44847c);
        r4.encodeLongElement(r5, 3, r3.f44848d);
    }

    public final String a() {
        return this.f44846b;
    }

    public final String b() {
        return this.f44845a;
    }

    public final int c() {
        return this.f44847c;
    }

    public final long d() {
        return this.f44848d;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof SessionDetails) == true) goto L8;
        return false;
    L8:
        SessionDetails r9 = (SessionDetails) r8;
        if (Intrinsics.c(this.f44845a, r9.f44845a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f44846b, r9.f44846b) == true) goto L15;
        return false;
    L15:
        if (this.f44847c == r9.f44847c) goto L18;
        return false;
    L18:
        if (this.f44848d == r9.f44848d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.f44845a.hashCode() * 31) + this.f44846b.hashCode()) * 31) + Integer.hashCode(this.f44847c)) * 31) + Long.hashCode(this.f44848d);
    }

    public String toString() {
        return "SessionDetails(sessionId=" + this.f44845a + ", firstSessionId=" + this.f44846b + ", sessionIndex=" + this.f44847c + ", sessionStartTimestampUs=" + this.f44848d + ')';
    }

    public SessionDetails(String r3, String r4, int r5, long r6) {
        Intrinsics.h(r3, "sessionId");
        Intrinsics.h(r4, "firstSessionId");
        this.f44845a = r3;
        this.f44846b = r4;
        this.f44847c = r5;
        this.f44848d = r6;
    }
}
