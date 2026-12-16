package androidx.core.service.quicksettings;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.TileService;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public class TileServiceCompat {
    private static TileServiceWrapper sTileServiceWrapper;

    @RequiresApi(24)
    private static class Api24Impl {
        private Api24Impl() {
        }

        static void startActivityAndCollapse(TileService r3, Intent r4) {
            r3.startActivityAndCollapse(r4);
        }
    }

    @RequiresApi(34)
    private static class Api34Impl {
        private Api34Impl() {
        }

        static void startActivityAndCollapse(TileService r3, PendingIntent r4) {
            r3.startActivityAndCollapse(r4);
        }
    }

    interface TileServiceWrapper {
        void startActivityAndCollapse(PendingIntent r3);

        void startActivityAndCollapse(Intent r3);
    }

    private TileServiceCompat() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void clearTileServiceWrapper() {
        sTileServiceWrapper = null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void setTileServiceWrapper(@NonNull TileServiceWrapper r3) {
        sTileServiceWrapper = r3;
    }

    public static void startActivityAndCollapse(@NonNull TileService r3, @NonNull PendingIntentActivityWrapper r4) {
        if (Build.VERSION.SDK_INT < 34) goto L10;
        TileServiceWrapper r5 = sTileServiceWrapper;
        if (r5 == null) goto L8;
        r5.startActivityAndCollapse(r4.getPendingIntent());
        return;
    L8:
        Api34Impl.startActivityAndCollapse(r3, r4.getPendingIntent());
        return;
    L10:
        TileServiceWrapper r6 = sTileServiceWrapper;
        if (r6 == null) goto L14;
        r6.startActivityAndCollapse(r4.getIntent());
        return;
    L14:
        Api24Impl.startActivityAndCollapse(r3, r4.getIntent());
    }
}
