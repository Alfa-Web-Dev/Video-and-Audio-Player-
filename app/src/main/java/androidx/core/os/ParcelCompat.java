package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ParcelCompat {

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        static <T extends Parcelable> List<T> readParcelableList(@NonNull Parcel r3, @NonNull List<T> r4, @Nullable ClassLoader r5) {
            return r3.readParcelableList(r4, r5);
        }

        static void writeBoolean(@NonNull Parcel r3, boolean r4) {
            r3.writeBoolean(r4);
        }
    }

    @RequiresApi(30)
    static class Api30Impl {
        private Api30Impl() {
        }

        static Parcelable.Creator<?> readParcelableCreator(@NonNull Parcel r3, @Nullable ClassLoader r4) {
            return r3.readParcelableCreator(r4);
        }
    }

    @RequiresApi(33)
    static class Api33Impl {
        private Api33Impl() {
        }

        static <T> T[] readArray(Parcel r3, ClassLoader r4, Class<T> r5) {
            return (T[]) r3.readArray(r4, r5);
        }

        static <T> ArrayList<T> readArrayList(Parcel r3, ClassLoader r4, Class<? extends T> r5) {
            return r3.readArrayList(r4, r5);
        }

        static <V, K> HashMap<K, V> readHashMap(Parcel r3, ClassLoader r4, Class<? extends K> r5, Class<? extends V> r6) {
            return r3.readHashMap(r4, r5, r6);
        }

        static <T> void readList(@NonNull Parcel r3, @NonNull List<? super T> r4, @Nullable ClassLoader r5, @NonNull Class<T> r6) {
            r3.readList(r4, r5, r6);
        }

        static <K, V> void readMap(Parcel r3, Map<? super K, ? super V> r4, ClassLoader r5, Class<K> r6, Class<V> r7) {
            r3.readMap(r4, r5, r6, r7);
        }

        static <T extends Parcelable> T readParcelable(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<T> r5) {
            return (T) r3.readParcelable(r4, r5);
        }

        static <T> T[] readParcelableArray(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<T> r5) {
            return (T[]) r3.readParcelableArray(r4, r5);
        }

        static <T> Parcelable.Creator<T> readParcelableCreator(Parcel r3, ClassLoader r4, Class<T> r5) {
            return r3.readParcelableCreator(r4, r5);
        }

        static <T> List<T> readParcelableList(@NonNull Parcel r3, @NonNull List<T> r4, @Nullable ClassLoader r5, @NonNull Class<T> r6) {
            return r3.readParcelableList(r4, r5, r6);
        }

        static <T extends Serializable> T readSerializable(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<T> r5) {
            return (T) r3.readSerializable(r4, r5);
        }

        static <T> SparseArray<T> readSparseArray(Parcel r3, ClassLoader r4, Class<? extends T> r5) {
            return r3.readSparseArray(r4, r5);
        }
    }

    private ParcelCompat() {
    }

    @Nullable
    @SuppressLint({"ArrayReturn", "NullableCollection"})
    public static <T> Object[] readArray(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<T> r5) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api33Impl.readArray(r3, r4, r5);
    L7:
        return r3.readArray(r4);
    }

    @Nullable
    @SuppressLint({"ConcreteCollection", "NullableCollection"})
    public static <T> ArrayList<T> readArrayList(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<? extends T> r5) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api33Impl.readArrayList(r3, r4, r5);
    L7:
        return r3.readArrayList(r4);
    }

    public static boolean readBoolean(@NonNull Parcel r3) {
        if (r3.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Nullable
    @SuppressLint({"ConcreteCollection", "NullableCollection"})
    public static <K, V> HashMap<K, V> readHashMap(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<? extends K> r5, @NonNull Class<? extends V> r6) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api33Impl.readHashMap(r3, r4, r5, r6);
    L7:
        return r3.readHashMap(r4);
    }

    public static <T> void readList(@NonNull Parcel r3, @NonNull List<? super T> r4, @Nullable ClassLoader r5, @NonNull Class<T> r6) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api33Impl.readList(r3, r4, r5, r6);
        return;
    L6:
        r3.readList(r4, r5);
    }

    public static <K, V> void readMap(@NonNull Parcel r3, @NonNull Map<? super K, ? super V> r4, @Nullable ClassLoader r5, @NonNull Class<K> r6, @NonNull Class<V> r7) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api33Impl.readMap(r3, r4, r5, r6, r7);
        return;
    L6:
        r3.readMap(r4, r5);
    }

    @Nullable
    public static <T extends Parcelable> T readParcelable(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<T> r5) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        T r6 = (T) r3.readParcelable(r4);
        if (r6 != null) goto L9;
    L13:
        return r6;
    L9:
        if (r5.isInstance(r6) == true) goto L13;
        throw new BadParcelableException("Parcelable " + r6.getClass() + " is not a subclass of required class " + r5.getName() + " provided in the parameter");
    L5:
        return (T) Api33Impl.readParcelable(r3, r4, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @SuppressLint({"ArrayReturn", "NullableCollection"})
    @Deprecated
    public static <T> T[] readParcelableArray(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<T> r5) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        T[] r6 = (T[]) r3.readParcelableArray(r4);
        if (r5.isAssignableFrom(Parcelable.class) == false) goto L9;
        return r6;
    L9:
        T[] r7 = (T[]) ((Object[]) Array.newInstance(r5, r6.length));
        int r8 = 0;
    L11:
        if (r8 >= r6.length) goto L16;
        r7[r8] = r5.cast(r6[r8]);     // Catch: ClassCastException -> L14
        r8 = r8 + 1;
    L15:
        throw new BadParcelableException("Parcelable at index " + r8 + " is not a subclass of required class " + r5.getName() + " provided in the parameter");
    L16:
        return r7;
    L5:
        return (T[]) Api33Impl.readParcelableArray(r3, r4, r5);
    }

    @Nullable
    @SuppressLint({"ArrayReturn", "NullableCollection"})
    public static <T> Parcelable[] readParcelableArrayTyped(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<T> r5) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return (Parcelable[]) Api33Impl.readParcelableArray(r3, r4, r5);
    L7:
        return r3.readParcelableArray(r4);
    }

    @Nullable
    @RequiresApi(30)
    public static <T> Parcelable.Creator<T> readParcelableCreator(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<T> r5) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api33Impl.readParcelableCreator(r3, r4, r5);
    L7:
        return (Parcelable.Creator<T>) Api30Impl.readParcelableCreator(r3, r4);
    }

    @NonNull
    @RequiresApi(api = 29)
    public static <T> List<T> readParcelableList(@NonNull Parcel r3, @NonNull List<T> r4, @Nullable ClassLoader r5, @NonNull Class<T> r6) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api33Impl.readParcelableList(r3, r4, r5, r6);
    L7:
        return Api29Impl.readParcelableList(r3, r4, r5);
    }

    @Nullable
    public static <T extends Serializable> T readSerializable(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<T> r5) {
        if (Build.VERSION.SDK_INT < 33) goto L7;
        return (T) Api33Impl.readSerializable(r3, r4, r5);
    L7:
        return (T) r3.readSerializable();
    }

    @Nullable
    public static <T> SparseArray<T> readSparseArray(@NonNull Parcel r3, @Nullable ClassLoader r4, @NonNull Class<? extends T> r5) {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api33Impl.readSparseArray(r3, r4, r5);
    L7:
        return r3.readSparseArray(r4);
    }

    public static void writeBoolean(@NonNull Parcel r3, boolean r4) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        Api29Impl.writeBoolean(r3, r4);
        return;
    L6:
        r3.writeInt(r4 ? 1 : 0);
    }
}
