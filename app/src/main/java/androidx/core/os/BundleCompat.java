package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class BundleCompat {

    @RequiresApi(33)
    static class Api33Impl {
        private Api33Impl() {
        }

        static <T> T getParcelable(@NonNull Bundle r3, @Nullable String r4, @NonNull Class<T> r5) {
            return (T) r3.getParcelable(r4, r5);
        }

        static <T> T[] getParcelableArray(@NonNull Bundle r3, @Nullable String r4, @NonNull Class<T> r5) {
            return (T[]) r3.getParcelableArray(r4, r5);
        }

        static <T> ArrayList<T> getParcelableArrayList(@NonNull Bundle r3, @Nullable String r4, @NonNull Class<? extends T> r5) {
            return r3.getParcelableArrayList(r4, r5);
        }

        static <T extends Serializable> T getSerializable(@NonNull Bundle r3, @Nullable String r4, @NonNull Class<T> r5) {
            return (T) r3.getSerializable(r4, r5);
        }

        static <T> SparseArray<T> getSparseParcelableArray(@NonNull Bundle r3, @Nullable String r4, @NonNull Class<? extends T> r5) {
            return r3.getSparseParcelableArray(r4, r5);
        }
    }

    private BundleCompat() {
    }

    @Nullable
    @ReplaceWith(expression = "bundle.getBinder(key)")
    @Deprecated
    public static IBinder getBinder(@NonNull Bundle r3, @Nullable String r4) {
        return r3.getBinder(r4);
    }

    @Nullable
    public static <T> T getParcelable(@NonNull Bundle r3, @Nullable String r4, @NonNull Class<T> r5) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        T r6 = (T) r3.getParcelable(r4);
        if (r5.isInstance(r6) == false) goto L9;
        return r6;
    L9:
        return null;
    L5:
        return (T) Api33Impl.getParcelable(r3, r4, r5);
    }

    @Nullable
    @SuppressLint({"ArrayReturn", "NullableCollection"})
    public static Parcelable[] getParcelableArray(@NonNull Bundle r3, @Nullable String r4, @NonNull Class<? extends Parcelable> r5) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return (Parcelable[]) Api33Impl.getParcelableArray(r3, r4, r5);
    L7:
        return r3.getParcelableArray(r4);
    }

    @Nullable
    @SuppressLint({"ConcreteCollection", "NullableCollection"})
    public static <T> ArrayList<T> getParcelableArrayList(@NonNull Bundle r3, @Nullable String r4, @NonNull Class<? extends T> r5) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api33Impl.getParcelableArrayList(r3, r4, r5);
    L7:
        return r3.getParcelableArrayList(r4);
    }

    @Nullable
    public static <T extends Serializable> T getSerializable(@NonNull Bundle r3, @Nullable String r4, @NonNull Class<T> r5) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        T r6 = (T) r3.getSerializable(r4);
        if (r5.isInstance(r6) == false) goto L9;
        return r6;
    L9:
        return null;
    L5:
        return (T) Api33Impl.getSerializable(r3, r4, r5);
    }

    @Nullable
    public static <T> SparseArray<T> getSparseParcelableArray(@NonNull Bundle r3, @Nullable String r4, @NonNull Class<? extends T> r5) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api33Impl.getSparseParcelableArray(r3, r4, r5);
    L7:
        return r3.getSparseParcelableArray(r4);
    }

    @ReplaceWith(expression = "bundle.putBinder(key, binder)")
    @Deprecated
    public static void putBinder(@NonNull Bundle r3, @Nullable String r4, @Nullable IBinder r5) {
        r3.putBinder(r4, r5);
    }
}
