package com.example.common_player.generated.callback;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class OnLongClickListener implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Listener f29629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f29630b;

    public interface Listener {
        boolean b(int r3, View r4);
    }

    public OnLongClickListener(Listener r3, int r4) {
        this.f29629a = r3;
        this.f29630b = r4;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View r3) {
        return this.f29629a.b(this.f29630b, r3);
    }
}
