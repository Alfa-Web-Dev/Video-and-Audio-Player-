package android.support.v4.media;

import androidx.annotation.RestrictTo;
import androidx.media.AudioAttributesImplBase;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class AudioAttributesImplBaseParcelizer extends androidx.media.AudioAttributesImplBaseParcelizer {
    public AudioAttributesImplBaseParcelizer() {
    }

    public static AudioAttributesImplBase read(VersionedParcel r3) {
        return androidx.media.AudioAttributesImplBaseParcelizer.read(r3);
    }

    public static void write(AudioAttributesImplBase r3, VersionedParcel r4) {
        androidx.media.AudioAttributesImplBaseParcelizer.write(r3, r4);
    }
}
