package com.inmobi.media;

import java.util.TimerTask;

/* JADX INFO: renamed from: com.inmobi.media.nk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3119nk extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3144ok f48816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte f48817b;

    public C3119nk(C3144ok r3, byte r4) {
        this.f48816a = r3;
        this.f48817b = r4;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f48816a.b(this.f48817b);
    }
}
