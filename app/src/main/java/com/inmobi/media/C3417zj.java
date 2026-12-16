package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.Image;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: renamed from: com.inmobi.media.zj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3417zj implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49771a;

    public C3417zj(int r3) {
        this.f49771a = r3;
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        return ComparisonsKt.d(Integer.valueOf(Math.abs(((Image) r3).getWidth() - this.f49771a)), Integer.valueOf(Math.abs(((Image) r4).getWidth() - this.f49771a)));
    }
}
