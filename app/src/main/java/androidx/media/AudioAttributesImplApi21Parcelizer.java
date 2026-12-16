package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AudioAttributesImplApi21Parcelizer {
    public AudioAttributesImplApi21Parcelizer() {
    }

    public static AudioAttributesImplApi21 read(VersionedParcel r3) {
        AudioAttributesImplApi21 r4 = new AudioAttributesImplApi21();
        r4.mAudioAttributes = (AudioAttributes) r3.readParcelable(r4.mAudioAttributes, 1);
        r4.mLegacyStreamType = r3.readInt(r4.mLegacyStreamType, 2);
        return r4;
    }

    public static void write(AudioAttributesImplApi21 r3, VersionedParcel r4) {
        r4.setSerializationFlags(false, false);
        r4.writeParcelable(r3.mAudioAttributes, 1);
        r4.writeInt(r3.mLegacyStreamType, 2);
    }
}
