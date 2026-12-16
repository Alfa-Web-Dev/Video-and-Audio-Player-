package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.Image;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class Bj implements Comparator {
    public Bj() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        return ComparisonsKt.d(Integer.valueOf(((Image) r4).getWidth()), Integer.valueOf(((Image) r3).getWidth()));
    }
}
