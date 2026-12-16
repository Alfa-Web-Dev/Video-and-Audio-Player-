package com.rocks.photosgallery.model;

import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class AlbumModelDateComparator implements Comparator<AlbumModel> {
    public AlbumModelDateComparator() {
    }

    public int a(AlbumModel r3, AlbumModel r4) {
        if (r4 == null) goto L6;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r4.f72777f.compareTo(r3.f72777f);
    L6:
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(AlbumModel r3, AlbumModel r4) {
        return a(r3, r4);
    }
}
