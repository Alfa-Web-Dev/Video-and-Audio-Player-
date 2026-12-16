package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.VideoExperience;
import com.inmobi.media.core.config.models.AdConfig;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f46557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f46558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f46559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f46560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f46561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f46562f;

    public Fg(VideoExperience r3, boolean r4, AdConfig.VideoPlayerProgressConfig r5) {
        Intrinsics.h(r3, "videoExperience");
        Intrinsics.h(r5, "progressConfig");
        Boolean r6 = r3.getProgress().getShowProgress();
        if (r6 == null) goto L5;
        boolean r7 = r6.booleanValue();
    L6:
        this.f46557a = r7;
        Boolean r8 = r3.getLoopVideoOnComplete();
        if (r8 == null) goto L9;
        r4 = r8.booleanValue();
    L9:
        this.f46558b = !r4;
        int[] r9 = r3.getProgress().getColor();
        if (r9 != null) goto L12;
        r9 = CollectionsKt.i1(r5.getForegroundColor());
    L12:
        this.f46559c = r9;
        this.f46560d = CollectionsKt.i1(r5.getBackgroundColor());
        Integer r10 = r3.getProgress().getHeight();
        if (r10 == null) goto L15;
        int r11 = r10.intValue();
    L16:
        this.f46561e = r11;
        this.f46562f = r5.getProgressPolling();
        return;
    L15:
        r11 = r5.getHeight();
        goto L16
    L5:
        r7 = r5.getShowProgress();
        goto L6
    }
}
