package com.vungle.ads.internal.downloader;

import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements Comparator {
    public r() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        return ComparisonsKt.d((Integer) ((Map.Entry) r4).getValue(), (Integer) ((Map.Entry) r3).getValue());
    }
}
