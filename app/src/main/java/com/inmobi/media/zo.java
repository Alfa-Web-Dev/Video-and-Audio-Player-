package com.inmobi.media;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes5.dex */
public final class zo implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProducerScope f49782a;

    public zo(ProducerScope r3) {
        this.f49782a = r3;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r3) {
        Intrinsics.h(r3, "v");
        this.f49782a.mo3trySendJP2dKIU(Boolean.TRUE);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r3) {
        Intrinsics.h(r3, "v");
        this.f49782a.mo3trySendJP2dKIU(Boolean.FALSE);
    }
}
