package androidx.core.app;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.LocaleListCompat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class LocaleManagerCompat {

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static String toLanguageTag(Locale r3) {
            return r3.toLanguageTag();
        }
    }

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static LocaleListCompat getLocales(Configuration r3) {
            return LocaleListCompat.forLanguageTags(r3.getLocales().toLanguageTags());
        }
    }

    @RequiresApi(33)
    static class Api33Impl {
        private Api33Impl() {
        }

        static LocaleList localeManagerGetApplicationLocales(Object r3) {
            return ((LocaleManager) r3).getApplicationLocales();
        }

        static LocaleList localeManagerGetSystemLocales(Object r3) {
            return ((LocaleManager) r3).getSystemLocales();
        }
    }

    private LocaleManagerCompat() {
    }

    @NonNull
    @AnyThread
    public static LocaleListCompat getApplicationLocales(@NonNull Context r3) {
        if (Build.VERSION.SDK_INT < 33) goto L11;
        Object r4 = getLocaleManagerForApplication(r3);
        if (r4 == null) goto L9;
        return LocaleListCompat.wrap(Api33Impl.localeManagerGetApplicationLocales(r4));
    L9:
        return LocaleListCompat.getEmptyLocaleList();
    L11:
        return LocaleListCompat.forLanguageTags(AppLocalesStorageHelper.readLocales(r3));
    }

    @VisibleForTesting
    static LocaleListCompat getConfigurationLocales(Configuration r3) {
        return Api24Impl.getLocales(r3);
    }

    @RequiresApi(33)
    private static Object getLocaleManagerForApplication(Context r3) {
        return r3.getSystemService("locale");
    }

    @NonNull
    @AnyThread
    public static LocaleListCompat getSystemLocales(@NonNull Context r3) {
        LocaleListCompat r4 = LocaleListCompat.getEmptyLocaleList();
        if (Build.VERSION.SDK_INT < 33) goto L10;
        Object r5 = getLocaleManagerForApplication(r3);
        if (r5 != null) goto L7;
        return r4;
    L7:
        return LocaleListCompat.wrap(Api33Impl.localeManagerGetSystemLocales(r5));
    L10:
        return getConfigurationLocales(Resources.getSystem().getConfiguration());
    }
}
