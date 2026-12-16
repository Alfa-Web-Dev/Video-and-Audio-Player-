package android.support.v4.media;

import androidx.annotation.RestrictTo;
import androidx.media.AudioAttributesImplApi26;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class AudioAttributesImplApi26Parcelizer extends androidx.media.AudioAttributesImplApi26Parcelizer {
    public AudioAttributesImplApi26Parcelizer() {
    }

    public static AudioAttributesImplApi26 read(VersionedParcel r3) {
        return androidx.media.AudioAttributesImplApi26Parcelizer.read(r3);
    }

    public static void write(AudioAttributesImplApi26 r3, VersionedParcel r4) {
        androidx.media.AudioAttributesImplApi26Parcelizer.write(r3, r4);
    }
}
