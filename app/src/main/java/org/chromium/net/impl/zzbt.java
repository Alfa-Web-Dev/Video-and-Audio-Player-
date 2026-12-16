package org.chromium.net.impl;

/* JADX INFO: loaded from: classes7.dex */
final class zzbt implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ VersionSafeCallbacks$UrlRequestStatusListener f98067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f98068b;

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f98068b) {
            case 0: goto L20;
            case 1: goto L19;
            case 2: goto L18;
            case 3: goto L17;
            case 4: goto L16;
            case 5: goto L5;
            case 6: goto L15;
            case 7: goto L14;
            case 8: goto L13;
            case 9: goto L12;
            case 10: goto L11;
            case 11: goto L10;
            case 12: goto L9;
            case 13: goto L8;
            case 14: goto L7;
            case 15: goto L6;
            default: goto L5;
        };
    L6:
        int r3 = 14;
    L21:
        this.f98067a.onStatus(r3);
        return;
    L7:
        r3 = 13;
        goto L21
    L8:
        r3 = 12;
        goto L21
    L9:
        r3 = 11;
        goto L21
    L10:
        r3 = 10;
        goto L21
    L11:
        r3 = 9;
        goto L21
    L12:
        r3 = 8;
        goto L21
    L13:
        r3 = 7;
        goto L21
    L14:
        r3 = 6;
        goto L21
    L15:
        r3 = 5;
        goto L21
    L16:
        r3 = 4;
        goto L21
    L17:
        r3 = 3;
        goto L21
    L18:
        r3 = 2;
        goto L21
    L19:
        r3 = 1;
        goto L21
    L20:
        r3 = 0;
        goto L21
    L5:
        throw new IllegalArgumentException("No request status found.");
    }
}
