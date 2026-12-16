package com.google.firebase.sessions;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B3\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b&\u0010%R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010#\u001a\u0004\b\"\u0010%¨\u0006)"}, d2 = {"Lcom/google/firebase/sessions/Time;", "", "", "ms", "<init>", "(J)V", "", "seen0", "us", "seconds", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IJJJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/google/firebase/sessions/Time;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "time", "Lkotlin/time/Duration;", "c", "(Lcom/google/firebase/sessions/Time;)J", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getMs", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "$serializer", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable
public final class Time {

    @NotNull
    public static final Companion Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f44942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f44943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f44944c;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/sessions/Time$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/sessions/Time;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KSerializer<Time> serializer() {
            return Time$$serializer.f44945a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public /* synthetic */ Time(int r3, long r4, long r5, long r7, SerializationConstructorMarker r9) {
        if (1 == (r3 & 1)) goto L5;
        PluginExceptionsKt.a(r3, 1, Time$$serializer.f44945a.getDescriptor());
    L5:
        this.f44942a = r4;
        if ((r3 & 2) != 0) goto L8;
        r5 = ((long) 1000) * r4;
    L8:
        this.f44943b = r5;
        if ((r3 & 4) != 0) goto L12;
        this.f44944c = r4 / ((long) 1000);
        return;
    L12:
        this.f44944c = r7;
    }

    public static final /* synthetic */ void d(Time r9, CompositeEncoder r10, SerialDescriptor r11) {
        r10.encodeLongElement(r11, 0, r9.f44942a);
        if (r10.shouldEncodeElementDefault(r11, 1) == false) goto L6;
    L7:
        r10.encodeLongElement(r11, 1, r9.f44943b);
    L9:
        if (r10.shouldEncodeElementDefault(r11, 2) == false) goto L12;
    L13:
        r10.encodeLongElement(r11, 2, r9.f44944c);
        return;
    L12:
        if (r9.f44944c != (r9.f44942a / ((long) 1000))) goto L13;
        return;
    L6:
        if (r9.f44943b == (r9.f44942a * ((long) 1000))) goto L9;
        goto L7
    }

    public final long a() {
        return this.f44944c;
    }

    public final long b() {
        return this.f44943b;
    }

    public final long c(Time r5) {
        Intrinsics.h(r5, "time");
        Duration.Companion r3 = Duration.f90994b;
        return DurationKt.t(this.f44942a - r5.f44942a, DurationUnit.f91003d);
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Time) == true) goto L9;
        return false;
    L9:
        if (this.f44942a == ((Time) r8).f44942a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return Long.hashCode(this.f44942a);
    }

    public String toString() {
        return "Time(ms=" + this.f44942a + ')';
    }

    public Time(long r5) {
        this.f44942a = r5;
        long r3 = 1000;
        this.f44943b = r5 * r3;
        this.f44944c = r5 / r3;
    }
}
