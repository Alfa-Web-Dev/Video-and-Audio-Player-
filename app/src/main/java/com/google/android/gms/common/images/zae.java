package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.base.zai;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zae extends zag {
    private final WeakReference zac;

    public zae(ImageView r3, int r4) {
        super(Uri.EMPTY, r4);
        Asserts.checkNotNull(r3);
        this.zac = new WeakReference(r3);
    }

    public final boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof zae) == true) goto L8;
        return false;
    L8:
        ImageView r3 = (ImageView) this.zac.get();
        ImageView r5 = (ImageView) ((zae) r4).zac.get();
        if (r5 == null) goto L14;
        if (r3 == null) goto L14;
        if (Objects.equal(r5, r3) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // com.google.android.gms.common.images.zag
    protected final void zaa(@Nullable Drawable r3, boolean r4, boolean r5, boolean r6) {
        ImageView r7 = (ImageView) this.zac.get();
        if (r7 != null) goto L5;
        return;
    L5:
        if (r5 == true) goto L12;
        if (r6 == true) goto L12;
        if ((r7 instanceof zai) == false) goto L12;
        zai r8 = (zai) r7;
        throw null;
    L12:
        boolean r9 = false;
        if (r5 == true) goto L17;
        if (r4 == true) goto L17;
        r9 = true;
    L17:
        if (r9 == false) goto L25;
        Drawable r10 = r7.getDrawable();
        if (r10 != null) goto L21;
        r10 = null;
    L24:
        r3 = new com.google.android.gms.internal.base.zah(r10, r3);
        goto L25
    L21:
        if ((r10 instanceof com.google.android.gms.internal.base.zah) == false) goto L24;
        r10 = ((com.google.android.gms.internal.base.zah) r10).zab();
    L25:
        r7.setImageDrawable(r3);
        if ((r7 instanceof zai) == true) goto L31;
        if (r3 == null) goto L34;
        if (r9 == false) goto L35;
        ((com.google.android.gms.internal.base.zah) r3).zac(250);
        return;
    L35:
        return;
    L34:
        return;
    L31:
        zai r11 = (zai) r7;
        throw null;
    }

    public zae(ImageView r3, Uri r4) {
        super(r4, 0);
        Asserts.checkNotNull(r3);
        this.zac = new WeakReference(r3);
    }
}
