package com.google.android.gms.common.internal.safeparcel;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SafeParcelWriter {
    private SafeParcelWriter() {
    }

    public static int beginObjectHeader(@NonNull Parcel r3) {
        return zzb(r3, 20293);
    }

    public static void finishObjectHeader(@NonNull Parcel r3, int r4) {
        zzc(r3, r4);
    }

    public static void writeBigDecimal(@NonNull Parcel r3, int r4, @NonNull BigDecimal r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeByteArray(r5.unscaledValue().toByteArray());
        r3.writeInt(r5.scale());
        zzc(r3, r7);
    }

    public static void writeBigDecimalArray(@NonNull Parcel r3, int r4, @NonNull BigDecimal[] r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.length;
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeByteArray(r5[r7].unscaledValue().toByteArray());
        r3.writeInt(r5[r7].scale());
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeBigInteger(@NonNull Parcel r3, int r4, @NonNull BigInteger r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeByteArray(r5.toByteArray());
        zzc(r3, r7);
    }

    public static void writeBigIntegerArray(@NonNull Parcel r3, int r4, @NonNull BigInteger[] r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.length;
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeByteArray(r5[r7].toByteArray());
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeBoolean(@NonNull Parcel r3, int r4, boolean r5) {
        zza(r3, r4, 4);
        r3.writeInt(r5 ? 1 : 0);
    }

    public static void writeBooleanArray(@NonNull Parcel r3, int r4, @NonNull boolean[] r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeBooleanArray(r5);
        zzc(r3, r7);
    }

    public static void writeBooleanList(@NonNull Parcel r3, int r4, @NonNull List<Boolean> r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeInt(r5.get(r7).booleanValue() ? 1 : 0);
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeBooleanObject(@NonNull Parcel r3, int r4, @NonNull Boolean r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        zza(r3, r4, 4);
        r3.writeInt(r5.booleanValue() ? 1 : 0);
    }

    public static void writeBundle(@NonNull Parcel r3, int r4, @NonNull Bundle r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeBundle(r5);
        zzc(r3, r7);
    }

    public static void writeByte(@NonNull Parcel r3, int r4, byte r5) {
        zza(r3, r4, 4);
        r3.writeInt(r5);
    }

    public static void writeByteArray(@NonNull Parcel r3, int r4, @NonNull byte[] r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeByteArray(r5);
        zzc(r3, r7);
    }

    public static void writeByteArrayArray(@NonNull Parcel r3, int r4, @NonNull byte[][] r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.length;
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeByteArray(r5[r7]);
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeByteArraySparseArray(@NonNull Parcel r3, int r4, @NonNull SparseArray<byte[]> r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeInt(r5.keyAt(r7));
        r3.writeByteArray(r5.valueAt(r7));
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeChar(@NonNull Parcel r3, int r4, char r5) {
        zza(r3, r4, 4);
        r3.writeInt(r5);
    }

    public static void writeCharArray(@NonNull Parcel r3, int r4, @NonNull char[] r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeCharArray(r5);
        zzc(r3, r7);
    }

    public static void writeDouble(@NonNull Parcel r3, int r4, double r5) {
        zza(r3, r4, 8);
        r3.writeDouble(r5);
    }

    public static void writeDoubleArray(@NonNull Parcel r3, int r4, @NonNull double[] r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeDoubleArray(r5);
        zzc(r3, r7);
    }

    public static void writeDoubleList(@NonNull Parcel r3, int r4, @NonNull List<Double> r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeDouble(r5.get(r7).doubleValue());
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeDoubleObject(@NonNull Parcel r3, int r4, @NonNull Double r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        zza(r3, r4, 8);
        r3.writeDouble(r5.doubleValue());
    }

    public static void writeDoubleSparseArray(@NonNull Parcel r3, int r4, @NonNull SparseArray<Double> r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeInt(r5.keyAt(r7));
        r3.writeDouble(r5.valueAt(r7).doubleValue());
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeFloat(@NonNull Parcel r3, int r4, float r5) {
        zza(r3, r4, 4);
        r3.writeFloat(r5);
    }

    public static void writeFloatArray(@NonNull Parcel r3, int r4, @NonNull float[] r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeFloatArray(r5);
        zzc(r3, r7);
    }

    public static void writeFloatList(@NonNull Parcel r3, int r4, @NonNull List<Float> r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeFloat(r5.get(r7).floatValue());
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeFloatObject(@NonNull Parcel r3, int r4, @NonNull Float r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        zza(r3, r4, 4);
        r3.writeFloat(r5.floatValue());
    }

    public static void writeFloatSparseArray(@NonNull Parcel r3, int r4, @NonNull SparseArray<Float> r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeInt(r5.keyAt(r7));
        r3.writeFloat(r5.valueAt(r7).floatValue());
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeIBinder(@NonNull Parcel r3, int r4, @NonNull IBinder r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeStrongBinder(r5);
        zzc(r3, r7);
    }

    public static void writeIBinderArray(@NonNull Parcel r3, int r4, @NonNull IBinder[] r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeBinderArray(r5);
        zzc(r3, r7);
    }

    public static void writeIBinderList(@NonNull Parcel r3, int r4, @NonNull List<IBinder> r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeBinderList(r5);
        zzc(r3, r7);
    }

    public static void writeIBinderSparseArray(@NonNull Parcel r3, int r4, @NonNull SparseArray<IBinder> r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeInt(r5.keyAt(r7));
        r3.writeStrongBinder(r5.valueAt(r7));
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeInt(@NonNull Parcel r3, int r4, int r5) {
        zza(r3, r4, 4);
        r3.writeInt(r5);
    }

    public static void writeIntArray(@NonNull Parcel r3, int r4, @NonNull int[] r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeIntArray(r5);
        zzc(r3, r7);
    }

    public static void writeIntegerList(@NonNull Parcel r3, int r4, @NonNull List<Integer> r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeInt(r5.get(r7).intValue());
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeIntegerObject(@NonNull Parcel r3, int r4, @NonNull Integer r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        zza(r3, r4, 4);
        r3.writeInt(r5.intValue());
    }

    public static void writeList(@NonNull Parcel r3, int r4, @NonNull List r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeList(r5);
        zzc(r3, r7);
    }

    public static void writeLong(@NonNull Parcel r3, int r4, long r5) {
        zza(r3, r4, 8);
        r3.writeLong(r5);
    }

    public static void writeLongArray(@NonNull Parcel r3, int r4, @NonNull long[] r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeLongArray(r5);
        zzc(r3, r7);
    }

    public static void writeLongList(@NonNull Parcel r3, int r4, @NonNull List<Long> r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeLong(r5.get(r7).longValue());
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeLongObject(@NonNull Parcel r3, int r4, @NonNull Long r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        zza(r3, r4, 8);
        r3.writeLong(r5.longValue());
    }

    public static void writeParcel(@NonNull Parcel r3, int r4, @NonNull Parcel r5, boolean r6) {
        if (r5 != null) goto L7;
        if (r6 == false) goto L9;
        zza(r3, r4, 0);
        return;
    L9:
        return;
    L7:
        int r7 = zzb(r3, r4);
        r3.appendFrom(r5, 0, r5.dataSize());
        zzc(r3, r7);
    }

    public static void writeParcelArray(@NonNull Parcel r4, int r5, @NonNull Parcel[] r6, boolean r7) {
        if (r6 != null) goto L7;
        if (r7 == false) goto L19;
        zza(r4, r5, 0);
        return;
    L19:
        return;
    L7:
        int r8 = zzb(r4, r5);
        int r9 = r6.length;
        r4.writeInt(r9);
        int r3 = 0;
    L8:
        if (r3 >= r9) goto L14;
        Parcel r10 = r6[r3];
        if (r10 == null) goto L12;
        r4.writeInt(r10.dataSize());
        r4.appendFrom(r10, 0, r10.dataSize());
    L13:
        r3 = r3 + 1;
        goto L8
    L12:
        r4.writeInt(0);
        goto L13
    L14:
        zzc(r4, r8);
    }

    public static void writeParcelList(@NonNull Parcel r4, int r5, @NonNull List<Parcel> r6, boolean r7) {
        if (r6 != null) goto L7;
        if (r7 == false) goto L19;
        zza(r4, r5, 0);
        return;
    L19:
        return;
    L7:
        int r8 = zzb(r4, r5);
        int r9 = r6.size();
        r4.writeInt(r9);
        int r3 = 0;
    L8:
        if (r3 >= r9) goto L14;
        Parcel r10 = r6.get(r3);
        if (r10 == null) goto L12;
        r4.writeInt(r10.dataSize());
        r4.appendFrom(r10, 0, r10.dataSize());
    L13:
        r3 = r3 + 1;
        goto L8
    L12:
        r4.writeInt(0);
        goto L13
    L14:
        zzc(r4, r8);
    }

    public static void writeParcelSparseArray(@NonNull Parcel r4, int r5, @NonNull SparseArray<Parcel> r6, boolean r7) {
        if (r6 != null) goto L7;
        if (r7 == false) goto L19;
        zza(r4, r5, 0);
        return;
    L19:
        return;
    L7:
        int r8 = zzb(r4, r5);
        int r9 = r6.size();
        r4.writeInt(r9);
        int r3 = 0;
    L8:
        if (r3 >= r9) goto L14;
        r4.writeInt(r6.keyAt(r3));
        Parcel r10 = r6.valueAt(r3);
        if (r10 == null) goto L12;
        r4.writeInt(r10.dataSize());
        r4.appendFrom(r10, 0, r10.dataSize());
    L13:
        r3 = r3 + 1;
        goto L8
    L12:
        r4.writeInt(0);
        goto L13
    L14:
        zzc(r4, r8);
    }

    public static void writeParcelable(@NonNull Parcel r3, int r4, @NonNull Parcelable r5, int r6, boolean r7) {
        if (r5 != null) goto L6;
        if (r7 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r8 = zzb(r3, r4);
        r5.writeToParcel(r3, r6);
        zzc(r3, r8);
    }

    public static void writePendingIntent(@NonNull Parcel r3, int r4, @NonNull PendingIntent r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        PendingIntent.writePendingIntentOrNullToParcel(r5, r3);
        zzc(r3, r7);
    }

    public static void writeShort(@NonNull Parcel r3, int r4, short r5) {
        zza(r3, r4, 4);
        r3.writeInt(r5);
    }

    public static void writeSparseBooleanArray(@NonNull Parcel r3, int r4, @NonNull SparseBooleanArray r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeSparseBooleanArray(r5);
        zzc(r3, r7);
    }

    public static void writeSparseIntArray(@NonNull Parcel r3, int r4, @NonNull SparseIntArray r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeInt(r5.keyAt(r7));
        r3.writeInt(r5.valueAt(r7));
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeSparseLongArray(@NonNull Parcel r3, int r4, @NonNull SparseLongArray r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeInt(r5.keyAt(r7));
        r3.writeLong(r5.valueAt(r7));
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static void writeString(@NonNull Parcel r3, int r4, @NonNull String r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeString(r5);
        zzc(r3, r7);
    }

    public static void writeStringArray(@NonNull Parcel r3, int r4, @NonNull String[] r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeStringArray(r5);
        zzc(r3, r7);
    }

    public static void writeStringList(@NonNull Parcel r3, int r4, @NonNull List<String> r5, boolean r6) {
        if (r5 != null) goto L6;
        if (r6 == false) goto L8;
        zza(r3, r4, 0);
        return;
    L8:
        return;
    L6:
        int r7 = zzb(r3, r4);
        r3.writeStringList(r5);
        zzc(r3, r7);
    }

    public static void writeStringSparseArray(@NonNull Parcel r3, int r4, @NonNull SparseArray<String> r5, boolean r6) {
        int r7 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zza(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.size();
        r3.writeInt(r9);
    L8:
        if (r7 >= r9) goto L10;
        r3.writeInt(r5.keyAt(r7));
        r3.writeString(r5.valueAt(r7));
        r7 = r7 + 1;
        goto L8
    L10:
        zzc(r3, r8);
    }

    public static <T extends Parcelable> void writeTypedArray(@NonNull Parcel r3, int r4, @NonNull T[] r5, int r6, boolean r7) {
        if (r5 != null) goto L7;
        if (r7 == false) goto L19;
        zza(r3, r4, 0);
        return;
    L19:
        return;
    L7:
        int r8 = zzb(r3, r4);
        int r9 = r5.length;
        r3.writeInt(r9);
        int r10 = 0;
    L8:
        if (r10 >= r9) goto L14;
        T r11 = r5[r10];
        if (r11 != null) goto L12;
        r3.writeInt(0);
    L13:
        r10 = r10 + 1;
        goto L8
    L12:
        zzd(r3, r11, r6);
        goto L13
    L14:
        zzc(r3, r8);
    }

    public static <T extends Parcelable> void writeTypedList(@NonNull Parcel r3, int r4, @NonNull List<T> r5, boolean r6) {
        if (r5 != null) goto L7;
        if (r6 == false) goto L19;
        zza(r3, r4, 0);
        return;
    L19:
        return;
    L7:
        int r7 = zzb(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
        int r9 = 0;
    L8:
        if (r9 >= r8) goto L14;
        T r10 = r5.get(r9);
        if (r10 != null) goto L12;
        r3.writeInt(0);
    L13:
        r9 = r9 + 1;
        goto L8
    L12:
        zzd(r3, r10, 0);
        goto L13
    L14:
        zzc(r3, r7);
    }

    public static <T extends Parcelable> void writeTypedSparseArray(@NonNull Parcel r3, int r4, @NonNull SparseArray<T> r5, boolean r6) {
        if (r5 != null) goto L7;
        if (r6 == false) goto L19;
        zza(r3, r4, 0);
        return;
    L19:
        return;
    L7:
        int r7 = zzb(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
        int r9 = 0;
    L8:
        if (r9 >= r8) goto L14;
        r3.writeInt(r5.keyAt(r9));
        T r10 = r5.valueAt(r9);
        if (r10 != null) goto L12;
        r3.writeInt(0);
    L13:
        r9 = r9 + 1;
        goto L8
    L12:
        zzd(r3, r10, 0);
        goto L13
    L14:
        zzc(r3, r7);
    }

    private static void zza(Parcel r3, int r4, int r5) {
        r3.writeInt(r4 | (r5 << 16));
    }

    private static int zzb(Parcel r3, int r4) {
        r3.writeInt(r4 | SupportMenu.CATEGORY_MASK);
        r3.writeInt(0);
        return r3.dataPosition();
    }

    private static void zzc(Parcel r3, int r4) {
        int r5 = r3.dataPosition();
        r3.setDataPosition(r4 - 4);
        r3.writeInt(r5 - r4);
        r3.setDataPosition(r5);
    }

    private static void zzd(Parcel r3, Parcelable r4, int r5) {
        int r6 = r3.dataPosition();
        r3.writeInt(1);
        int r7 = r3.dataPosition();
        r4.writeToParcel(r3, r5);
        int r8 = r3.dataPosition();
        r3.setDataPosition(r6);
        r3.writeInt(r8 - r7);
        r3.setDataPosition(r8);
    }
}
