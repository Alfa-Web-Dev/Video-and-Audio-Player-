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
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SafeParcelReader {

    public static class ParseException extends RuntimeException {
        public ParseException(@NonNull String r5, @NonNull Parcel r6) {
            int r3 = r6.dataPosition();
            int r7 = r6.dataSize();
            int r4 = String.valueOf(r5).length();
            int r8 = String.valueOf(r3).length();
            int r9 = ((r4 + 13) + r8) + 6;
            StringBuilder r10 = new StringBuilder(r9 + String.valueOf(r7).length());
            r10.append(r5);
            r10.append(" Parcel: pos=");
            r10.append(r3);
            r10.append(" size=");
            r10.append(r7);
            super(r10.toString());
        }
    }

    private SafeParcelReader() {
    }

    @NonNull
    public static BigDecimal createBigDecimal(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        byte[] r7 = r3.createByteArray();
        int r8 = r3.readInt();
        r3.setDataPosition(r6 + r5);
        return new BigDecimal(new BigInteger(r7), r8);
    }

    @NonNull
    public static BigDecimal[] createBigDecimalArray(@NonNull Parcel r8, int r9) {
        int r10 = readSize(r8, r9);
        int r3 = r8.dataPosition();
        if (r10 != 0) goto L6;
        return null;
    L6:
        int r4 = r8.readInt();
        BigDecimal[] r5 = new BigDecimal[r4];
        int r6 = 0;
    L7:
        if (r6 >= r4) goto L9;
        byte[] r7 = r8.createByteArray();
        int r11 = r8.readInt();
        r5[r6] = new BigDecimal(new BigInteger(r7), r11);
        r6 = r6 + 1;
        goto L7
    L9:
        r8.setDataPosition(r3 + r10);
        return r5;
    }

    @NonNull
    public static BigInteger createBigInteger(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        byte[] r7 = r3.createByteArray();
        r3.setDataPosition(r6 + r5);
        return new BigInteger(r7);
    }

    @NonNull
    public static BigInteger[] createBigIntegerArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r3 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        int r4 = r6.readInt();
        BigInteger[] r5 = new BigInteger[r4];
        int r9 = 0;
    L7:
        if (r9 >= r4) goto L9;
        r5[r9] = new BigInteger(r6.createByteArray());
        r9 = r9 + 1;
        goto L7
    L9:
        r6.setDataPosition(r3 + r8);
        return r5;
    }

    @NonNull
    public static boolean[] createBooleanArray(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        boolean[] r7 = r3.createBooleanArray();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static ArrayList<Boolean> createBooleanList(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r3 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ArrayList<Boolean> r4 = new ArrayList();
        int r5 = r6.readInt();
        int r9 = 0;
    L7:
        if (r9 >= r5) goto L13;
        if (r6.readInt() == 0) goto L11;
        boolean r10 = true;
    L12:
        r4.add(Boolean.valueOf(r10));
        r9 = r9 + 1;
        goto L7
    L11:
        r10 = false;
        goto L12
    L13:
        r6.setDataPosition(r3 + r8);
        return r4;
    }

    @NonNull
    public static Bundle createBundle(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        Bundle r7 = r3.readBundle();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static byte[] createByteArray(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        byte[] r7 = r3.createByteArray();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static byte[][] createByteArrayArray(@NonNull Parcel r5, int r6) {
        int r7 = readSize(r5, r6);
        int r3 = r5.dataPosition();
        if (r7 != 0) goto L6;
        return null;
    L6:
        int r4 = r5.readInt();
        byte[][] r8 = new byte[r4][];
        int r9 = 0;
    L7:
        if (r9 >= r4) goto L9;
        r8[r9] = r5.createByteArray();
        r9 = r9 + 1;
        goto L7
    L9:
        r5.setDataPosition(r3 + r7);
        return r8;
    }

    @NonNull
    public static SparseArray<byte[]> createByteArraySparseArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r3 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        int r4 = r6.readInt();
        SparseArray<byte[]> r5 = new SparseArray(r4);
        int r9 = 0;
    L7:
        if (r9 >= r4) goto L9;
        r5.append(r6.readInt(), r6.createByteArray());
        r9 = r9 + 1;
        goto L7
    L9:
        r6.setDataPosition(r3 + r8);
        return r5;
    }

    @NonNull
    public static char[] createCharArray(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        char[] r7 = r3.createCharArray();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static double[] createDoubleArray(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        double[] r7 = r3.createDoubleArray();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static ArrayList<Double> createDoubleList(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r3 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ArrayList<Double> r4 = new ArrayList();
        int r5 = r6.readInt();
        int r9 = 0;
    L7:
        if (r9 >= r5) goto L9;
        r4.add(Double.valueOf(r6.readDouble()));
        r9 = r9 + 1;
        goto L7
    L9:
        r6.setDataPosition(r3 + r8);
        return r4;
    }

    @NonNull
    public static SparseArray<Double> createDoubleSparseArray(@NonNull Parcel r7, int r8) {
        int r9 = readSize(r7, r8);
        int r3 = r7.dataPosition();
        if (r9 != 0) goto L6;
        return null;
    L6:
        SparseArray<Double> r4 = new SparseArray();
        int r5 = r7.readInt();
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L9;
        r4.append(r7.readInt(), Double.valueOf(r7.readDouble()));
        r6 = r6 + 1;
        goto L7
    L9:
        r7.setDataPosition(r3 + r9);
        return r4;
    }

    @NonNull
    public static float[] createFloatArray(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        float[] r7 = r3.createFloatArray();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static ArrayList<Float> createFloatList(@NonNull Parcel r5, int r6) {
        int r7 = readSize(r5, r6);
        int r3 = r5.dataPosition();
        if (r7 != 0) goto L6;
        return null;
    L6:
        ArrayList<Float> r4 = new ArrayList();
        int r8 = r5.readInt();
        int r9 = 0;
    L7:
        if (r9 >= r8) goto L9;
        r4.add(Float.valueOf(r5.readFloat()));
        r9 = r9 + 1;
        goto L7
    L9:
        r5.setDataPosition(r3 + r7);
        return r4;
    }

    @NonNull
    public static SparseArray<Float> createFloatSparseArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r3 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        SparseArray<Float> r4 = new SparseArray();
        int r5 = r6.readInt();
        int r9 = 0;
    L7:
        if (r9 >= r5) goto L9;
        r4.append(r6.readInt(), Float.valueOf(r6.readFloat()));
        r9 = r9 + 1;
        goto L7
    L9:
        r6.setDataPosition(r3 + r8);
        return r4;
    }

    @NonNull
    public static IBinder[] createIBinderArray(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        IBinder[] r7 = r3.createBinderArray();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static ArrayList<IBinder> createIBinderList(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        ArrayList<IBinder> r7 = r3.createBinderArrayList();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static SparseArray<IBinder> createIBinderSparseArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r3 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        int r4 = r6.readInt();
        SparseArray<IBinder> r5 = new SparseArray(r4);
        int r9 = 0;
    L7:
        if (r9 >= r4) goto L9;
        r5.append(r6.readInt(), r6.readStrongBinder());
        r9 = r9 + 1;
        goto L7
    L9:
        r6.setDataPosition(r3 + r8);
        return r5;
    }

    @NonNull
    public static int[] createIntArray(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        int[] r7 = r3.createIntArray();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static ArrayList<Integer> createIntegerList(@NonNull Parcel r5, int r6) {
        int r7 = readSize(r5, r6);
        int r3 = r5.dataPosition();
        if (r7 != 0) goto L6;
        return null;
    L6:
        ArrayList<Integer> r4 = new ArrayList();
        int r8 = r5.readInt();
        int r9 = 0;
    L7:
        if (r9 >= r8) goto L9;
        r4.add(Integer.valueOf(r5.readInt()));
        r9 = r9 + 1;
        goto L7
    L9:
        r5.setDataPosition(r3 + r7);
        return r4;
    }

    @NonNull
    public static long[] createLongArray(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        long[] r7 = r3.createLongArray();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static ArrayList<Long> createLongList(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r3 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ArrayList<Long> r4 = new ArrayList();
        int r5 = r6.readInt();
        int r9 = 0;
    L7:
        if (r9 >= r5) goto L9;
        r4.add(Long.valueOf(r6.readLong()));
        r9 = r9 + 1;
        goto L7
    L9:
        r6.setDataPosition(r3 + r8);
        return r4;
    }

    @NonNull
    public static Parcel createParcel(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        Parcel r7 = Parcel.obtain();
        r7.appendFrom(r3, r6, r5);
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static Parcel[] createParcelArray(@NonNull Parcel r8, int r9) {
        int r10 = readSize(r8, r9);
        int r3 = r8.dataPosition();
        if (r10 != 0) goto L5;
        return null;
    L5:
        int r4 = r8.readInt();
        Parcel[] r5 = new Parcel[r4];
        int r6 = 0;
    L6:
        if (r6 >= r4) goto L12;
        int r7 = r8.readInt();
        if (r7 == 0) goto L10;
        int r11 = r8.dataPosition();
        Parcel r12 = Parcel.obtain();
        r12.appendFrom(r8, r11, r7);
        r5[r6] = r12;
        r8.setDataPosition(r11 + r7);
    L11:
        r6 = r6 + 1;
        goto L6
    L10:
        r5[r6] = null;
        goto L11
    L12:
        r8.setDataPosition(r3 + r10);
        return r5;
    }

    @NonNull
    public static ArrayList<Parcel> createParcelList(@NonNull Parcel r8, int r9) {
        int r10 = readSize(r8, r9);
        int r3 = r8.dataPosition();
        if (r10 != 0) goto L5;
        return null;
    L5:
        int r4 = r8.readInt();
        ArrayList<Parcel> r5 = new ArrayList();
        int r6 = 0;
    L6:
        if (r6 >= r4) goto L12;
        int r7 = r8.readInt();
        if (r7 == 0) goto L10;
        int r11 = r8.dataPosition();
        Parcel r12 = Parcel.obtain();
        r12.appendFrom(r8, r11, r7);
        r5.add(r12);
        r8.setDataPosition(r11 + r7);
    L11:
        r6 = r6 + 1;
        goto L6
    L10:
        r5.add(null);
        goto L11
    L12:
        r8.setDataPosition(r3 + r10);
        return r5;
    }

    @NonNull
    public static SparseArray<Parcel> createParcelSparseArray(@NonNull Parcel r9, int r10) {
        int r11 = readSize(r9, r10);
        int r3 = r9.dataPosition();
        if (r11 != 0) goto L5;
        return null;
    L5:
        int r4 = r9.readInt();
        SparseArray<Parcel> r5 = new SparseArray();
        int r6 = 0;
    L6:
        if (r6 >= r4) goto L12;
        int r7 = r9.readInt();
        int r8 = r9.readInt();
        if (r8 == 0) goto L10;
        int r12 = r9.dataPosition();
        Parcel r13 = Parcel.obtain();
        r13.appendFrom(r9, r12, r8);
        r5.append(r7, r13);
        r9.setDataPosition(r12 + r8);
    L11:
        r6 = r6 + 1;
        goto L6
    L10:
        r5.append(r7, null);
        goto L11
    L12:
        r9.setDataPosition(r3 + r11);
        return r5;
    }

    @NonNull
    public static <T extends Parcelable> T createParcelable(@NonNull Parcel r3, int r4, @NonNull Parcelable.Creator<T> r5) {
        int r6 = readSize(r3, r4);
        int r7 = r3.dataPosition();
        if (r6 != 0) goto L6;
        return null;
    L6:
        T r8 = r5.createFromParcel(r3);
        r3.setDataPosition(r7 + r6);
        return r8;
    }

    @NonNull
    public static SparseBooleanArray createSparseBooleanArray(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        SparseBooleanArray r7 = r3.readSparseBooleanArray();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static SparseIntArray createSparseIntArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r3 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        SparseIntArray r4 = new SparseIntArray();
        int r5 = r6.readInt();
        int r9 = 0;
    L7:
        if (r9 >= r5) goto L9;
        r4.append(r6.readInt(), r6.readInt());
        r9 = r9 + 1;
        goto L7
    L9:
        r6.setDataPosition(r3 + r8);
        return r4;
    }

    @NonNull
    public static SparseLongArray createSparseLongArray(@NonNull Parcel r7, int r8) {
        int r9 = readSize(r7, r8);
        int r3 = r7.dataPosition();
        if (r9 != 0) goto L6;
        return null;
    L6:
        SparseLongArray r4 = new SparseLongArray();
        int r5 = r7.readInt();
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L9;
        r4.append(r7.readInt(), r7.readLong());
        r6 = r6 + 1;
        goto L7
    L9:
        r7.setDataPosition(r3 + r9);
        return r4;
    }

    @NonNull
    public static String createString(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        String r7 = r3.readString();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static String[] createStringArray(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        String[] r7 = r3.createStringArray();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static ArrayList<String> createStringList(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        ArrayList<String> r7 = r3.createStringArrayList();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    @NonNull
    public static SparseArray<String> createStringSparseArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r3 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        SparseArray<String> r4 = new SparseArray();
        int r5 = r6.readInt();
        int r9 = 0;
    L7:
        if (r9 >= r5) goto L9;
        r4.append(r6.readInt(), r6.readString());
        r9 = r9 + 1;
        goto L7
    L9:
        r6.setDataPosition(r3 + r8);
        return r4;
    }

    @NonNull
    public static <T> T[] createTypedArray(@NonNull Parcel r3, int r4, @NonNull Parcelable.Creator<T> r5) {
        int r6 = readSize(r3, r4);
        int r7 = r3.dataPosition();
        if (r6 != 0) goto L6;
        return null;
    L6:
        T[] r8 = (T[]) r3.createTypedArray(r5);
        r3.setDataPosition(r7 + r6);
        return r8;
    }

    @NonNull
    public static <T> ArrayList<T> createTypedList(@NonNull Parcel r3, int r4, @NonNull Parcelable.Creator<T> r5) {
        int r6 = readSize(r3, r4);
        int r7 = r3.dataPosition();
        if (r6 != 0) goto L6;
        return null;
    L6:
        ArrayList<T> r8 = r3.createTypedArrayList(r5);
        r3.setDataPosition(r7 + r6);
        return r8;
    }

    @NonNull
    public static <T> SparseArray<T> createTypedSparseArray(@NonNull Parcel r7, int r8, @NonNull Parcelable.Creator<T> r9) {
        int r10 = readSize(r7, r8);
        int r3 = r7.dataPosition();
        if (r10 != 0) goto L5;
        return null;
    L5:
        int r4 = r7.readInt();
        SparseArray<T> r5 = new SparseArray();
        int r6 = 0;
    L6:
        if (r6 >= r4) goto L12;
        int r11 = r7.readInt();
        if (r7.readInt() == 0) goto L10;
        T r12 = r9.createFromParcel(r7);
    L11:
        r5.append(r11, r12);
        r6 = r6 + 1;
        goto L6
    L10:
        r12 = null;
        goto L11
    L12:
        r7.setDataPosition(r3 + r10);
        return r5;
    }

    public static void ensureAtEnd(@NonNull Parcel r3, int r4) {
        if (r3.dataPosition() != r4) goto L5;
        return;
    L5:
        StringBuilder r5 = new StringBuilder(String.valueOf(r4).length() + 26);
        r5.append("Overread allowed size end=");
        r5.append(r4);
        throw new ParseException(r5.toString(), r3);
    }

    public static int getFieldId(int r3) {
        return (char) r3;
    }

    public static boolean readBoolean(@NonNull Parcel r3, int r4) {
        zza(r3, r4, 4);
        if (r3.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @NonNull
    public static Boolean readBooleanObject(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        if (r5 != 0) goto L6;
        return null;
    L6:
        zzb(r3, r4, r5, 4);
        if (r3.readInt() == 0) goto L9;
        boolean r6 = true;
    L11:
        return Boolean.valueOf(r6);
    L9:
        r6 = false;
        goto L11
    }

    public static byte readByte(@NonNull Parcel r3, int r4) {
        zza(r3, r4, 4);
        return (byte) r3.readInt();
    }

    public static char readChar(@NonNull Parcel r3, int r4) {
        zza(r3, r4, 4);
        return (char) r3.readInt();
    }

    public static double readDouble(@NonNull Parcel r3, int r4) {
        zza(r3, r4, 8);
        return r3.readDouble();
    }

    @NonNull
    public static Double readDoubleObject(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        if (r5 != 0) goto L6;
        return null;
    L6:
        zzb(r3, r4, r5, 8);
        return Double.valueOf(r3.readDouble());
    }

    public static float readFloat(@NonNull Parcel r3, int r4) {
        zza(r3, r4, 4);
        return r3.readFloat();
    }

    @NonNull
    public static Float readFloatObject(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        if (r5 != 0) goto L6;
        return null;
    L6:
        zzb(r3, r4, r5, 4);
        return Float.valueOf(r3.readFloat());
    }

    public static int readHeader(@NonNull Parcel r3) {
        return r3.readInt();
    }

    @NonNull
    public static IBinder readIBinder(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        IBinder r7 = r3.readStrongBinder();
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    public static int readInt(@NonNull Parcel r3, int r4) {
        zza(r3, r4, 4);
        return r3.readInt();
    }

    @NonNull
    public static Integer readIntegerObject(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        if (r5 != 0) goto L6;
        return null;
    L6:
        zzb(r3, r4, r5, 4);
        return Integer.valueOf(r3.readInt());
    }

    public static void readList(@NonNull Parcel r3, int r4, @NonNull List r5, @NonNull ClassLoader r6) {
        int r7 = readSize(r3, r4);
        int r8 = r3.dataPosition();
        if (r7 != 0) goto L5;
        return;
    L5:
        r3.readList(r5, r6);
        r3.setDataPosition(r8 + r7);
    }

    public static long readLong(@NonNull Parcel r3, int r4) {
        zza(r3, r4, 8);
        return r3.readLong();
    }

    @NonNull
    public static Long readLongObject(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        if (r5 != 0) goto L6;
        return null;
    L6:
        zzb(r3, r4, r5, 8);
        return Long.valueOf(r3.readLong());
    }

    @NonNull
    public static PendingIntent readPendingIntent(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r6 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        PendingIntent r7 = PendingIntent.readPendingIntentOrNullFromParcel(r3);
        r3.setDataPosition(r6 + r5);
        return r7;
    }

    public static short readShort(@NonNull Parcel r3, int r4) {
        zza(r3, r4, 4);
        return (short) r3.readInt();
    }

    public static int readSize(@NonNull Parcel r3, int r4) {
        if ((r4 & SupportMenu.CATEGORY_MASK) == (-65536)) goto L7;
        return (char) (r4 >> 16);
    L7:
        return r3.readInt();
    }

    public static void skipUnknownField(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        r3.setDataPosition(r3.dataPosition() + r5);
    }

    public static int validateObjectHeader(@NonNull Parcel r6) {
        int r3 = readHeader(r6);
        int r4 = readSize(r6, r3);
        int r5 = getFieldId(r3);
        int r7 = r6.dataPosition();
        if (r5 != 20293) goto L12;
        int r8 = r4 + r7;
        if (r8 >= r7) goto L7;
    L9:
        int r9 = String.valueOf(r7).length();
        StringBuilder r10 = new StringBuilder((r9 + 32) + String.valueOf(r8).length());
        r10.append("Size read is invalid start=");
        r10.append(r7);
        r10.append(" end=");
        r10.append(r8);
        throw new ParseException(r10.toString(), r6);
    L7:
        if (r8 > r6.dataSize()) goto L9;
        return r8;
    L12:
        throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(r3))), r6);
    }

    private static void zza(Parcel r5, int r6, int r7) {
        int r8 = readSize(r5, r6);
        if (r8 != r7) goto L5;
        return;
    L5:
        String r3 = Integer.toHexString(r8);
        int r4 = String.valueOf(r7).length();
        int r9 = String.valueOf(r8).length();
        StringBuilder r10 = new StringBuilder(((((r4 + 19) + r9) + 4) + String.valueOf(r3).length()) + 1);
        r10.append("Expected size ");
        r10.append(r7);
        r10.append(" got ");
        r10.append(r8);
        r10.append(" (0x");
        r10.append(r3);
        r10.append(")");
        throw new ParseException(r10.toString(), r5);
    }

    private static void zzb(Parcel r4, int r5, int r6, int r7) {
        if (r6 != r7) goto L4;
        return;
    L4:
        String r3 = Integer.toHexString(r6);
        int r8 = String.valueOf(r7).length();
        int r9 = String.valueOf(r6).length();
        StringBuilder r10 = new StringBuilder(((((r8 + 19) + r9) + 4) + String.valueOf(r3).length()) + 1);
        r10.append("Expected size ");
        r10.append(r7);
        r10.append(" got ");
        r10.append(r6);
        r10.append(" (0x");
        r10.append(r3);
        r10.append(")");
        throw new ParseException(r10.toString(), r4);
    }
}
