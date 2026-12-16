package com.rocks.music.ytube.homepage;

import com.google.api.services.youtube.model.I18nRegion;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class CountryNameComparator implements Comparator<I18nRegion> {
    public CountryNameComparator() {
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(I18nRegion r3, I18nRegion r4) {
        return compare2(r3, r4);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(I18nRegion r3, I18nRegion r4) {
        if (r4 == null) goto L6;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.getSnippet().getName().compareTo(r4.getSnippet().getName());
    L6:
        return 0;
    }
}
