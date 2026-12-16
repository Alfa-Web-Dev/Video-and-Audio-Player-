package android.support.v4.app;

import androidx.annotation.RestrictTo;
import androidx.core.app.RemoteActionCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class RemoteActionCompatParcelizer extends androidx.core.app.RemoteActionCompatParcelizer {
    public RemoteActionCompatParcelizer() {
    }

    public static RemoteActionCompat read(VersionedParcel r3) {
        return androidx.core.app.RemoteActionCompatParcelizer.read(r3);
    }

    public static void write(RemoteActionCompat r3, VersionedParcel r4) {
        androidx.core.app.RemoteActionCompatParcelizer.write(r3, r4);
    }
}
