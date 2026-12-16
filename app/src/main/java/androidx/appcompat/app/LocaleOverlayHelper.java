package androidx.appcompat.app;

import android.os.LocaleList;
import androidx.annotation.RequiresApi;
import androidx.core.os.LocaleListCompat;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(24)
final class LocaleOverlayHelper {
    private LocaleOverlayHelper() {
    }

    private static LocaleListCompat combineLocales(LocaleListCompat r4, LocaleListCompat r5) {
        LinkedHashSet r3 = new LinkedHashSet();
        int r6 = 0;
    L4:
        if (r6 >= (r4.size() + r5.size())) goto L13;
        if (r6 >= r4.size()) goto L8;
        Locale r7 = r4.get(r6);
    L9:
        if (r7 == null) goto L11;
        r3.add(r7);
    L11:
        r6 = r6 + 1;
        goto L4
    L8:
        r7 = r5.get(r6 - r4.size());
        goto L9
    L13:
        return LocaleListCompat.create((Locale[]) r3.toArray(new Locale[r3.size()]));
    }

    static LocaleListCompat combineLocalesIfOverlayExists(LocaleListCompat r3, LocaleListCompat r4) {
        if (r3 == null) goto L9;
        if (r3.isEmpty() == true) goto L9;
        return combineLocales(r3, r4);
    L9:
        return LocaleListCompat.getEmptyLocaleList();
    }

    static LocaleListCompat combineLocalesIfOverlayExists(LocaleList r3, LocaleList r4) {
        if (r3 == null) goto L9;
        if (r3.isEmpty() == true) goto L9;
        return combineLocales(LocaleListCompat.wrap(r3), LocaleListCompat.wrap(r4));
    L9:
        return LocaleListCompat.getEmptyLocaleList();
    }
}
