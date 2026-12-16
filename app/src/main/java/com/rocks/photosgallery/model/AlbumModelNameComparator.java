package com.rocks.photosgallery.model;

import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class AlbumModelNameComparator implements Comparator<AlbumModel> {
    public AlbumModelNameComparator() {
    }

    public int a(AlbumModel r3, AlbumModel r4) {
        return r4.d().compareToIgnoreCase(r3.d());
    L4:
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(AlbumModel r3, AlbumModel r4) {
        return a(r3, r4);
    }
}
