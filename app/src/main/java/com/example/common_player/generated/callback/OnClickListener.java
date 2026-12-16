package com.example.common_player.generated.callback;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Listener f29627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f29628b;

    public interface Listener {
        void a(int r3, View r4);
    }

    public OnClickListener(Listener r3, int r4) {
        this.f29627a = r3;
        this.f29628b = r4;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        this.f29627a.a(this.f29628b, r3);
    }
}
