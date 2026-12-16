package com.google.firebase.sessions.settings;

import android.content.Context;
import android.os.Bundle;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/sessions/settings/LocalOverrideSettings;", "Lcom/google/firebase/sessions/settings/SettingsProvider;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "kotlin.jvm.PlatformType", "a", "Landroid/os/Bundle;", "metadata", "", "c", "()Ljava/lang/Boolean;", "sessionEnabled", "Lkotlin/time/Duration;", "d", "()Lkotlin/time/Duration;", "sessionRestartTimeout", "", "()Ljava/lang/Double;", "samplingRate", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LocalOverrideSettings implements SettingsProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Companion f44981b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f44982a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/google/firebase/sessions/settings/LocalOverrideSettings$Companion;", "", "<init>", "()V", "SESSIONS_ENABLED", "", "SESSION_RESTART_TIMEOUT", "SAMPLING_RATE", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f44981b = new Companion(null);
    }

    public LocalOverrideSettings(Context r3) {
        Intrinsics.h(r3, "appContext");
        Bundle r4 = r3.getPackageManager().getApplicationInfo(r3.getPackageName(), 128).metaData;
        if (r4 != null) goto L5;
        r4 = Bundle.EMPTY;
    L5:
        this.f44982a = r4;
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public Double a() {
        if (this.f44982a.containsKey("firebase_sessions_sampling_rate") == true) goto L5;
        return null;
    L5:
        return Double.valueOf(this.f44982a.getDouble("firebase_sessions_sampling_rate"));
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public Object b(Continuation r3) {
        return SettingsProvider.DefaultImpls.a(this, r3);
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public Boolean c() {
        if (this.f44982a.containsKey("firebase_sessions_enabled") == true) goto L5;
        return null;
    L5:
        return Boolean.valueOf(this.f44982a.getBoolean("firebase_sessions_enabled"));
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public Duration d() {
        if (this.f44982a.containsKey("firebase_sessions_sessions_restart_timeout") == true) goto L5;
        return null;
    L5:
        return Duration.k(DurationKt.s(this.f44982a.getInt("firebase_sessions_sessions_restart_timeout"), DurationUnit.f91004e));
    }
}
