package android.support.v4.media;

import androidx.annotation.RestrictTo;
import androidx.media.AudioAttributesCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class AudioAttributesCompatParcelizer extends androidx.media.AudioAttributesCompatParcelizer {
    public AudioAttributesCompatParcelizer() {
    }

    public static AudioAttributesCompat read(VersionedParcel r3) {
        return androidx.media.AudioAttributesCompatParcelizer.read(r3);
    }

    public static void write(AudioAttributesCompat r3, VersionedParcel r4) {
        androidx.media.AudioAttributesCompatParcelizer.write(r3, r4);
    }
}
