package com.google.android.gms.common.data;

import android.content.ContentValues;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class zab extends DataHolder.Builder {
    zab(String[] r3, String r4) {
        super(r3, null, null);
    }

    @Override // com.google.android.gms.common.data.DataHolder.Builder
    public final DataHolder.Builder withRow(ContentValues r3) {
        throw new UnsupportedOperationException("Cannot add data to empty builder");
    }

    @Override // com.google.android.gms.common.data.DataHolder.Builder
    public final DataHolder.Builder zaa(HashMap r3) {
        throw new UnsupportedOperationException("Cannot add data to empty builder");
    }
}
