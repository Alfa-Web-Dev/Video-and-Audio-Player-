package com.google.android.play.core.install;

/* JADX INFO: loaded from: classes4.dex */
final class NativeInstallStateUpdateListener implements InstallStateUpdatedListener {
    @Override // com.google.android.play.core.listener.StateUpdatedListener
    public final /* bridge */ /* synthetic */ void a(Object r3) {
        onStateUpdate((InstallState) r3);
    }

    public native void onStateUpdate(InstallState r3);
}
