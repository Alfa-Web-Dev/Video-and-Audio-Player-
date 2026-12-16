package org.chromium.base;

/* JADX INFO: loaded from: classes7.dex */
final class zzb implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (ApplicationStatus.b() == null) goto L5;
        return;
    L5:
        ApplicationStatus.c(new zza(this));
        ApplicationStatus.d(ApplicationStatus.b());
    }
}
