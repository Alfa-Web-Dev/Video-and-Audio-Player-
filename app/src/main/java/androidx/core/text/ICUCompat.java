package androidx.core.text;

import android.annotation.SuppressLint;
import android.icu.util.ULocale;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ICUCompat {
    private static final String TAG = "ICUCompat";
    private static Method sAddLikelySubtagsMethod;
    private static Method sGetScriptMethod;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static String getScript(Locale r3) {
            return r3.getScript();
        }
    }

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static ULocale addLikelySubtags(Object r3) {
            return ULocale.addLikelySubtags((ULocale) r3);
        }

        static ULocale forLocale(Locale r3) {
            return ULocale.forLocale(r3);
        }

        static String getScript(Object r3) {
            return ((ULocale) r3).getScript();
        }
    }

    static {
    }

    private ICUCompat() {
    }

    @SuppressLint({"BanUncheckedReflection"})
    private static String addLikelySubtagsBelowApi21(Locale r4) {
        String r5 = r4.toString();
        Method r3 = sAddLikelySubtagsMethod;     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L9
        if (r3 == null) goto L13;
        return (String) r3.invoke(null, new Object[]{r5});
    L13:
        return r5;
    L9:
        e = move-exception;
        Log.w(TAG, e);
    L7:
        e = move-exception;
        Log.w(TAG, e);
        goto L13
    }

    @SuppressLint({"BanUncheckedReflection"})
    private static String getScriptBelowApi21(String r3) {
        Method r4 = sGetScriptMethod;     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L9
        if (r4 == null) goto L13;
        return (String) r4.invoke(null, new Object[]{r3});
    L13:
        return null;
    L9:
        e = move-exception;
        Log.w(TAG, e);
    L7:
        e = move-exception;
        Log.w(TAG, e);
        goto L13
    }

    @Nullable
    public static String maximizeAndGetScript(@NonNull Locale r3) {
        return Api24Impl.getScript(Api24Impl.addLikelySubtags(Api24Impl.forLocale(r3)));
    }
}
