package androidx.mediarouter.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaTransferReceiver extends BroadcastReceiver {
    public MediaTransferReceiver() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static boolean isDeclared(@NonNull Context r3) {
        Intent r4 = new Intent(r3, MediaTransferReceiver.class);
        r4.setPackage(r3.getPackageName());
        if (r3.getPackageManager().queryBroadcastReceivers(r4, 0).size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context r3, @NonNull Intent r4) {
    }
}
