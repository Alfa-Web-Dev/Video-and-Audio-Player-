package android.support.v4.graphics.drawable;

import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class IconCompatParcelizer extends androidx.core.graphics.drawable.IconCompatParcelizer {
    public IconCompatParcelizer() {
    }

    public static IconCompat read(VersionedParcel r3) {
        return androidx.core.graphics.drawable.IconCompatParcelizer.read(r3);
    }

    public static void write(IconCompat r3, VersionedParcel r4) {
        androidx.core.graphics.drawable.IconCompatParcelizer.write(r3, r4);
    }
}
