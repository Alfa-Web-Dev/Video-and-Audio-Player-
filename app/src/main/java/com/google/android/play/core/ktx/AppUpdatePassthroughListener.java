package com.google.android.play.core.ktx;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B(\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R(\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/google/android/play/core/ktx/AppUpdatePassthroughListener;", "Lcom/google/android/play/core/install/InstallStateUpdatedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "disposeAction", "<init>", "(Lcom/google/android/play/core/install/InstallStateUpdatedListener;Lkotlin/jvm/functions/Function1;)V", "Lcom/google/android/play/core/install/InstallState;", "state", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/android/play/core/install/InstallState;)V", "a", "Lcom/google/android/play/core/install/InstallStateUpdatedListener;", "getListener", "()Lcom/google/android/play/core/install/InstallStateUpdatedListener;", "Lkotlin/jvm/functions/Function1;", "getDisposeAction", "()Lkotlin/jvm/functions/Function1;", "java.com.google.android.apps.play.store.sdk.playcore.ktx_playcore_app_update_ktx"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AppUpdatePassthroughListener implements InstallStateUpdatedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InstallStateUpdatedListener f34582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f34583b;

    public AppUpdatePassthroughListener(InstallStateUpdatedListener r3, Function1 r4) {
        Intrinsics.h(r3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intrinsics.h(r4, "disposeAction");
        this.f34582a = r3;
        this.f34583b = r4;
    }

    @Override // com.google.android.play.core.listener.StateUpdatedListener
    public final /* bridge */ /* synthetic */ void a(Object r3) {
        b((InstallState) r3);
    }

    public final void b(InstallState r3) {
        Intrinsics.h(r3, "state");
        this.f34582a.a(r3);
        int r4 = r3.c();
        if (r4 != 0) goto L5;
    L11:
        this.f34583b.invoke(this);
        return;
    L5:
        if (r4 == 11) goto L11;
        if (r4 == 5) goto L11;
        if (r4 == 6) goto L11;
    }
}
