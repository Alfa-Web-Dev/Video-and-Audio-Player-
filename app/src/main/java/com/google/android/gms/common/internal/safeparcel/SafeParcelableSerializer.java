package com.google.android.gms.common.internal.safeparcel;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.internal.common.zzah;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class SafeParcelableSerializer {
    private SafeParcelableSerializer() {
    }

    @NonNull
    @KeepForSdk
    public static <T extends SafeParcelable> T deserializeFromBytes(@NonNull byte[] r3, @NonNull Parcelable.Creator<T> r4) {
        Preconditions.checkNotNull(r4);
        Parcel r5 = Parcel.obtain();
        r5.unmarshall(r3, 0, r3.length);
        r5.setDataPosition(0);
        T r6 = r4.createFromParcel(r5);
        r5.recycle();
        return r6;
    }

    @Nullable
    @KeepForSdk
    public static <T extends SafeParcelable> T deserializeFromIntentExtra(@NonNull Intent r3, @NonNull String r4, @NonNull Parcelable.Creator<T> r5) {
        byte[] r6 = r3.getByteArrayExtra(r4);
        if (r6 != null) goto L7;
        return null;
    L7:
        return (T) deserializeFromBytes(r6, r5);
    }

    @NonNull
    @KeepForSdk
    public static <T extends SafeParcelable> T deserializeFromString(@NonNull String r3, @NonNull Parcelable.Creator<T> r4) {
        return (T) deserializeFromBytes(Base64Utils.decodeUrlSafe(r3), r4);
    }

    @Nullable
    @Deprecated
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBundle(@NonNull Bundle r3, @NonNull String r4, @NonNull Parcelable.Creator<T> r5) {
        ArrayList r6 = (ArrayList) r3.getSerializable(r4);
        if (r6 != null) goto L6;
        return null;
    L6:
        Elements r7 = (ArrayList<T>) new ArrayList(r6.size());
        int r8 = r6.size();
        int r9 = 0;
    L7:
        if (r9 >= r8) goto L9;
        r7.add(deserializeFromBytes((byte[]) r6.get(r9), r5));
        r9 = r9 + 1;
        goto L7
    L9:
        return r7;
    }

    @Nullable
    @KeepForSdk
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBundleSafe(@NonNull Bundle r3, @NonNull String r4, @NonNull Parcelable.Creator<T> r5) {
        return deserializeIterableFromBytes(r3.getByteArray(r4), r5);
    }

    @Nullable
    @KeepForSdk
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBytes(@Nullable byte[] r3, @NonNull Parcelable.Creator<T> r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Parcel r5 = Parcel.obtain();
        r5.unmarshall(r3, 0, r3.length);
        r5.setDataPosition(0);
        ArrayList<T> r6 = new ArrayList();     // Catch: Throwable -> L9
        r5.readTypedList(r6, r4);     // Catch: Throwable -> L9
        r5.recycle();
        return r6;
    L9:
        th = move-exception;
        r5.recycle();
        throw th;
    }

    @Nullable
    @KeepForSdk
    @Deprecated
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromIntentExtra(@NonNull Intent r3, @NonNull String r4, @NonNull Parcelable.Creator<T> r5) {
        ArrayList r6 = (ArrayList) r3.getSerializableExtra(r4);
        if (r6 != null) goto L6;
        return null;
    L6:
        Elements r7 = (ArrayList<T>) new ArrayList(r6.size());
        int r8 = r6.size();
        int r9 = 0;
    L7:
        if (r9 >= r8) goto L9;
        r7.add(deserializeFromBytes((byte[]) r6.get(r9), r5));
        r9 = r9 + 1;
        goto L7
    L9:
        return r7;
    }

    @Nullable
    @KeepForSdk
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromIntentExtraSafe(@NonNull Intent r3, @NonNull String r4, @NonNull Parcelable.Creator<T> r5) {
        return deserializeIterableFromBytes(r3.getByteArrayExtra(r4), r5);
    }

    @Deprecated
    public static <T extends SafeParcelable> void serializeIterableToBundle(@NonNull Iterable<T> r3, @NonNull Bundle r4, @NonNull String r5) {
        ArrayList r6 = new ArrayList();
        Iterator<T> r7 = r3.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r6.add(serializeToBytes(r7.next()));
        goto L4
    L6:
        r4.putSerializable(r5, r6);
    }

    @KeepForSdk
    public static <T extends SafeParcelable> void serializeIterableToBundleSafe(@NonNull Iterable<T> r3, @NonNull Bundle r4, @NonNull String r5) {
        r4.putByteArray(r5, serializeIterableToBytes(r3));
    }

    @NonNull
    @KeepForSdk
    public static <T extends SafeParcelable> byte[] serializeIterableToBytes(@NonNull Iterable<T> r3) {
        Parcel r4 = Parcel.obtain();
        r4.writeTypedList(zzah.zzo(r3));     // Catch: Throwable -> L6
        byte[] r5 = r4.marshall();     // Catch: Throwable -> L6
        r4.recycle();
        return r5;
    L6:
        th = move-exception;
        r4.recycle();
        throw th;
    }

    @KeepForSdk
    @Deprecated
    public static <T extends SafeParcelable> void serializeIterableToIntentExtra(@NonNull Iterable<T> r3, @NonNull Intent r4, @NonNull String r5) {
        ArrayList r6 = new ArrayList();
        Iterator<T> r7 = r3.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r6.add(serializeToBytes(r7.next()));
        goto L4
    L6:
        r4.putExtra(r5, r6);
    }

    @KeepForSdk
    public static <T extends SafeParcelable> void serializeIterableToIntentExtraSafe(@NonNull Iterable<T> r3, @NonNull Intent r4, @NonNull String r5) {
        r4.putExtra(r5, serializeIterableToBytes(r3));
    }

    @NonNull
    @KeepForSdk
    public static <T extends SafeParcelable> byte[] serializeToBytes(@NonNull T r3) {
        Parcel r4 = Parcel.obtain();
        r3.writeToParcel(r4, 0);
        byte[] r5 = r4.marshall();
        r4.recycle();
        return r5;
    }

    @KeepForSdk
    public static <T extends SafeParcelable> void serializeToIntentExtra(@NonNull T r3, @NonNull Intent r4, @NonNull String r5) {
        r4.putExtra(r5, serializeToBytes(r3));
    }

    @NonNull
    @KeepForSdk
    public static <T extends SafeParcelable> String serializeToString(@NonNull T r3) {
        return Base64Utils.encodeUrlSafe(serializeToBytes(r3));
    }
}
