package androidx.media;

import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MediaBrowserCompatUtils {
    private MediaBrowserCompatUtils() {
    }

    public static boolean areSameOptions(Bundle r6, Bundle r7) {
        if (r6 != r7) goto L6;
        return true;
    L6:
        if (r6 == null) goto L8;
        if (r7 != null) goto L21;
        if (r6.getInt(MediaBrowserCompat.EXTRA_PAGE, -1) == (-1)) goto L17;
    L19:
        return false;
    L17:
        if (r6.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) != (-1)) goto L19;
        return true;
    L21:
        if (r6.getInt(MediaBrowserCompat.EXTRA_PAGE, -1) == r7.getInt(MediaBrowserCompat.EXTRA_PAGE, -1)) goto L23;
    L25:
        return false;
    L23:
        if (r6.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) != r7.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1)) goto L25;
        return true;
    L8:
        if (r7.getInt(MediaBrowserCompat.EXTRA_PAGE, -1) == (-1)) goto L10;
    L12:
        return false;
    L10:
        if (r7.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) != (-1)) goto L12;
        return true;
    }

    public static boolean hasDuplicatedItems(Bundle r6, Bundle r7) {
        if (r6 != null) goto L5;
        int r3 = -1;
    L6:
        if (r7 != null) goto L8;
        int r4 = -1;
    L10:
        if (r6 != null) goto L12;
        int r8 = -1;
    L13:
        if (r7 != null) goto L15;
        int r9 = -1;
    L16:
        int r5 = Integer.MAX_VALUE;
        if (r3 == (-1)) goto L21;
        if (r8 == (-1)) goto L21;
        int r10 = r3 * r8;
        int r11 = (r8 + r10) - 1;
    L22:
        if (r4 == (-1)) goto L26;
        if (r9 == (-1)) goto L26;
        int r12 = r4 * r9;
        r5 = (r9 + r12) - 1;
    L27:
        if (r11 < r12) goto L30;
        if (r5 < r10) goto L30;
        return true;
    L30:
        return false;
    L26:
        r12 = 0;
    L21:
        r11 = Integer.MAX_VALUE;
        r10 = 0;
        goto L22
    L15:
        r9 = r7.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
        goto L16
    L12:
        r8 = r6.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
        goto L13
    L8:
        r4 = r7.getInt(MediaBrowserCompat.EXTRA_PAGE, -1);
        goto L10
    L5:
        r3 = r6.getInt(MediaBrowserCompat.EXTRA_PAGE, -1);
        goto L6
    }
}
