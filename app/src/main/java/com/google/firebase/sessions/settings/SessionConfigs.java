package com.google.firebase.sessions.settings;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0081\b\u0018\u0000 .2\u00020\u0001:\u0002/.B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b!\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010,\u001a\u0004\b%\u0010-¨\u00060"}, d2 = {"Lcom/google/firebase/sessions/settings/SessionConfigs;", "", "", "sessionsEnabled", "", "sessionSamplingRate", "", "sessionTimeoutSeconds", "cacheDurationSeconds", "", "cacheUpdatedTimeSeconds", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)V", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/google/firebase/sessions/settings/SessionConfigs;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Double;", "c", "()Ljava/lang/Double;", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "Ljava/lang/Long;", "()Ljava/lang/Long;", "Companion", "$serializer", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable
public final class SessionConfigs {

    @NotNull
    public static final Companion Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Boolean f45018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Double f45019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f45020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f45021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f45022e;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/sessions/settings/SessionConfigs$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/sessions/settings/SessionConfigs;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KSerializer<SessionConfigs> serializer() {
            return SessionConfigs$$serializer.f45023a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ SessionConfigs(int r3, Boolean r4, Double r5, Integer r6, Integer r7, Long r8, SerializationConstructorMarker r9) {
        if (31 == (r3 & 31)) goto L5;
        PluginExceptionsKt.a(r3, 31, SessionConfigs$$serializer.f45023a.getDescriptor());
    L5:
        this.f45018a = r4;
        this.f45019b = r5;
        this.f45020c = r6;
        this.f45021d = r7;
        this.f45022e = r8;
    }

    public static final /* synthetic */ void f(SessionConfigs r3, CompositeEncoder r4, SerialDescriptor r5) {
        r4.encodeNullableSerializableElement(r5, 0, BooleanSerializer.f92973a, r3.f45018a);
        r4.encodeNullableSerializableElement(r5, 1, DoubleSerializer.f93002a, r3.f45019b);
        IntSerializer r6 = IntSerializer.f93029a;
        r4.encodeNullableSerializableElement(r5, 2, r6, r3.f45020c);
        r4.encodeNullableSerializableElement(r5, 3, r6, r3.f45021d);
        r4.encodeNullableSerializableElement(r5, 4, LongSerializer.f93042a, r3.f45022e);
    }

    public final Integer a() {
        return this.f45021d;
    }

    public final Long b() {
        return this.f45022e;
    }

    public final Double c() {
        return this.f45019b;
    }

    public final Integer d() {
        return this.f45020c;
    }

    public final Boolean e() {
        return this.f45018a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SessionConfigs) == true) goto L8;
        return false;
    L8:
        SessionConfigs r6 = (SessionConfigs) r5;
        if (Intrinsics.c(this.f45018a, r6.f45018a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f45019b, r6.f45019b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f45020c, r6.f45020c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f45021d, r6.f45021d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f45022e, r6.f45022e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        Boolean r3 = this.f45018a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Double r7 = this.f45019b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        Integer r10 = this.f45020c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        Integer r13 = this.f45021d;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        Long r16 = this.f45022e;
        if (r16 == null) goto L23;
        r4 = r16.hashCode();
    L23:
        return r15 + r4;
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.f45018a + ", sessionSamplingRate=" + this.f45019b + ", sessionTimeoutSeconds=" + this.f45020c + ", cacheDurationSeconds=" + this.f45021d + ", cacheUpdatedTimeSeconds=" + this.f45022e + ')';
    }

    public SessionConfigs(Boolean r3, Double r4, Integer r5, Integer r6, Long r7) {
        this.f45018a = r3;
        this.f45019b = r4;
        this.f45020c = r5;
        this.f45021d = r6;
        this.f45022e = r7;
    }
}
