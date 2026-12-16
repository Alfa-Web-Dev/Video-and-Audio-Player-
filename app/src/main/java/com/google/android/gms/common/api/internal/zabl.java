package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zabl {
    private final ApiKey zaa;
    private final Feature zab;

    /* synthetic */ zabl(ApiKey r3, Feature r4, byte[] r5) {
        this.zaa = r3;
        this.zab = r4;
    }

    public final boolean equals(@Nullable Object r4) {
        if ((r4 instanceof zabl) == false) goto L10;
        zabl r5 = (zabl) r4;
        if (Objects.equal(this.zaa, r5.zaa) == false) goto L10;
        if (Objects.equal(this.zab, r5.zab) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zaa, this.zab});
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("key", this.zaa).add("feature", this.zab).toString();
    }

    final /* synthetic */ ApiKey zaa() {
        return this.zaa;
    }

    final /* synthetic */ Feature zab() {
        return this.zab;
    }
}
