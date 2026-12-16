package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AudioAttributesImplBaseParcelizer {
    public AudioAttributesImplBaseParcelizer() {
    }

    public static AudioAttributesImplBase read(VersionedParcel r3) {
        AudioAttributesImplBase r4 = new AudioAttributesImplBase();
        r4.mUsage = r3.readInt(r4.mUsage, 1);
        r4.mContentType = r3.readInt(r4.mContentType, 2);
        r4.mFlags = r3.readInt(r4.mFlags, 3);
        r4.mLegacyStream = r3.readInt(r4.mLegacyStream, 4);
        return r4;
    }

    public static void write(AudioAttributesImplBase r3, VersionedParcel r4) {
        r4.setSerializationFlags(false, false);
        r4.writeInt(r3.mUsage, 1);
        r4.writeInt(r3.mContentType, 2);
        r4.writeInt(r3.mFlags, 3);
        r4.writeInt(r3.mLegacyStream, 4);
    }
}
