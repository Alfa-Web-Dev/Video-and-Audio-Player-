package com.google.android.gms.common.images;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zad {
    public final Uri zaa;

    public zad(Uri r3) {
        this.zaa = r3;
    }

    public final boolean equals(@Nullable Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zad) == true) goto L10;
        return false;
    L10:
        return Objects.equal(((zad) r3).zaa, this.zaa);
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zaa});
    }
}
