package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: renamed from: com.inmobi.media.sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnAttachStateChangeListenerC3246sn implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProducerScope f49262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f49263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f49264c;

    public ViewOnAttachStateChangeListenerC3246sn(ProducerScope r3, View r4, ViewGroup r5) {
        this.f49262a = r3;
        this.f49263b = r4;
        this.f49264c = r5;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r3) {
        Intrinsics.h(r3, "v");
        this.f49262a.mo3trySendJP2dKIU(Boolean.valueOf(AbstractC3321vn.a(this.f49263b, this.f49264c)));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r3) {
        Intrinsics.h(r3, "v");
        this.f49262a.mo3trySendJP2dKIU(Boolean.FALSE);
    }
}
