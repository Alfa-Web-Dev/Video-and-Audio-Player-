package com.google.android.play.core.hsdp.service;

import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzbl implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzbm f34471a;

    zzbl(zzbm r3) {
        Objects.requireNonNull(r3);
        this.f34471a = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        this.f34471a.b();
    }
}
