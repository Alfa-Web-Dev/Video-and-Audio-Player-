package androidx.core.app;

import android.app.PendingIntent;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class RemoteActionCompatParcelizer {
    public RemoteActionCompatParcelizer() {
    }

    public static RemoteActionCompat read(VersionedParcel r3) {
        RemoteActionCompat r4 = new RemoteActionCompat();
        r4.mIcon = (IconCompat) r3.readVersionedParcelable(r4.mIcon, 1);
        r4.mTitle = r3.readCharSequence(r4.mTitle, 2);
        r4.mContentDescription = r3.readCharSequence(r4.mContentDescription, 3);
        r4.mActionIntent = (PendingIntent) r3.readParcelable(r4.mActionIntent, 4);
        r4.mEnabled = r3.readBoolean(r4.mEnabled, 5);
        r4.mShouldShowIcon = r3.readBoolean(r4.mShouldShowIcon, 6);
        return r4;
    }

    public static void write(RemoteActionCompat r3, VersionedParcel r4) {
        r4.setSerializationFlags(false, false);
        r4.writeVersionedParcelable(r3.mIcon, 1);
        r4.writeCharSequence(r3.mTitle, 2);
        r4.writeCharSequence(r3.mContentDescription, 3);
        r4.writeParcelable(r3.mActionIntent, 4);
        r4.writeBoolean(r3.mEnabled, 5);
        r4.writeBoolean(r3.mShouldShowIcon, 6);
    }
}
