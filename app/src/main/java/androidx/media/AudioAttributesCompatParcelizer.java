package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AudioAttributesCompatParcelizer {
    public AudioAttributesCompatParcelizer() {
    }

    public static AudioAttributesCompat read(VersionedParcel r3) {
        AudioAttributesCompat r4 = new AudioAttributesCompat();
        r4.mImpl = (AudioAttributesImpl) r3.readVersionedParcelable(r4.mImpl, 1);
        return r4;
    }

    public static void write(AudioAttributesCompat r3, VersionedParcel r4) {
        r4.setSerializationFlags(false, false);
        r4.writeVersionedParcelable(r3.mImpl, 1);
    }
}
