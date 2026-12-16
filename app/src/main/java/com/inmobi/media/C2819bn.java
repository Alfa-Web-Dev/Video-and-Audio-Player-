package com.inmobi.media;

import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: renamed from: com.inmobi.media.bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2819bn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f47996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RelativeLayout f47997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fg f47998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableSharedFlow f47999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProgressBar f48000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Job f48001f;

    public C2819bn(CoroutineScope r3, RelativeLayout r4, Fg r5, MutableSharedFlow r6) {
        Intrinsics.h(r3, "coroutineScope");
        Intrinsics.h(r4, "experienceLayout");
        Intrinsics.h(r5, "progressConfig");
        Intrinsics.h(r6, "mediaPlayerFlow");
        this.f47996a = r3;
        this.f47997b = r4;
        this.f47998c = r5;
        this.f47999d = r6;
    }
}
