package com.google.firebase.sessions.settings;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\u001bB\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0019R\u0011\u0010\r\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/google/firebase/sessions/settings/SessionsSettings;", "", "Lcom/google/firebase/sessions/settings/SettingsProvider;", "localOverrideSettings", "remoteSettings", "<init>", "(Lcom/google/firebase/sessions/settings/SettingsProvider;Lcom/google/firebase/sessions/settings/SettingsProvider;)V", "", "samplingRate", "", "d", "(D)Z", "Lkotlin/time/Duration;", "sessionRestartTimeout", "e", "(J)Z", "", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/google/firebase/sessions/settings/SettingsProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "()Z", "sessionsEnabled", "()D", "()J", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SessionsSettings {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f45026c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SettingsProvider f45027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SettingsProvider f45028b;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/firebase/sessions/settings/SessionsSettings$Companion;", "", "<init>", "()V", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f45026c = new Companion(null);
    }

    public SessionsSettings(SettingsProvider r3, SettingsProvider r4) {
        Intrinsics.h(r3, "localOverrideSettings");
        Intrinsics.h(r4, "remoteSettings");
        this.f45027a = r3;
        this.f45028b = r4;
    }

    private final boolean d(double r5) {
        if (0.0d <= r5) goto L5;
    L8:
        return false;
    L5:
        if (r5 > 1.0d) goto L8;
        return true;
    }

    private final boolean e(long r3) {
        if (Duration.R(r3) == true) goto L5;
        return false;
    L5:
        if (Duration.L(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final double a() {
        Double r3 = this.f45027a.a();
        if (r3 == null) goto L7;
        double r4 = r3.doubleValue();
        if (d(r4) == false) goto L7;
        return r4;
    L7:
        Double r5 = this.f45028b.a();
        if (r5 == null) goto L12;
        double r6 = r5.doubleValue();
        if (d(r6) == false) goto L14;
        return r6;
    L14:
        return 1.0d;
    L12:
        return 1.0d;
    }

    public final long b() {
        Duration r3 = this.f45027a.d();
        if (r3 == null) goto L7;
        long r4 = r3.d0();
        if (e(r4) == false) goto L7;
        return r4;
    L7:
        Duration r5 = this.f45028b.d();
        if (r5 == null) goto L12;
        long r6 = r5.d0();
        if (e(r6) == false) goto L12;
        return r6;
    L12:
        Duration.Companion r7 = Duration.f90994b;
        return DurationKt.s(30, DurationUnit.f91005f);
    }

    public final boolean c() {
        Boolean r3 = this.f45027a.c();
        if (r3 != null) goto L5;
        Boolean r4 = this.f45028b.c();
        if (r4 != null) goto L9;
        return true;
    L9:
        return r4.booleanValue();
    L5:
        return r3.booleanValue();
    }

    public final Object f(Continuation r6) {
        if ((r6 instanceof SessionsSettings$updateSettings$1) == false) goto L7;
        SessionsSettings$updateSettings$1 r3 = (SessionsSettings$updateSettings$1) r6;
        int r4 = r3.f45032w;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f45032w = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f45030u;
        Object r5 = IntrinsicsKt.g();
        int r8 = r3.f45032w;
        if (r8 == 0) goto L16;
        if (r8 == 1) goto L15;
        if (r8 != 2) goto L14;
        ResultKt.b(r7);
    L24:
        return Unit.f86163a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        SessionsSettings r9 = (SessionsSettings) r3.f45029t;
        ResultKt.b(r7);
    L20:
        SettingsProvider r10 = r9.f45028b;
        r3.f45029t = null;
        r3.f45032w = 2;
        if (r10.b(r3) != r5) goto L24;
    L22:
        return r5;
    L16:
        ResultKt.b(r7);
        SettingsProvider r11 = this.f45027a;
        r3.f45029t = this;
        r3.f45032w = 1;
        if (r11.b(r3) == r5) goto L22;
        r9 = this;
    L7:
        r3 = new SessionsSettings$updateSettings$1(this, r6);
        goto L8
    }
}
