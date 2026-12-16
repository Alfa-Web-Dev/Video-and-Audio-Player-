package androidx.core.os;

import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class ConfigurationCompat {

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static LocaleList getLocales(Configuration r3) {
            return r3.getLocales();
        }

        static void setLocales(@NonNull Configuration r3, @NonNull LocaleListCompat r4) {
            r3.setLocales((LocaleList) r4.unwrap());
        }
    }

    private ConfigurationCompat() {
    }

    @NonNull
    public static LocaleListCompat getLocales(@NonNull Configuration r3) {
        return LocaleListCompat.wrap(Api24Impl.getLocales(r3));
    }

    public static void setLocales(@NonNull Configuration r3, @NonNull LocaleListCompat r4) {
        Api24Impl.setLocales(r3, r4);
    }
}
