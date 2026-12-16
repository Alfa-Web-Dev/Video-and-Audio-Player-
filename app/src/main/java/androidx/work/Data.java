package androidx.work;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.room.TypeConverter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes2.dex */
public final class Data {
    public static final Data EMPTY = null;

    @SuppressLint({"MinMaxConstant"})
    public static final int MAX_DATA_BYTES = 10240;
    private static final String TAG = null;
    Map<String, Object> mValues;

    public static final class Builder {
        private Map<String, Object> mValues;

        public Builder() {
            this.mValues = new HashMap();
        }

        @NonNull
        public Data build() {
            Data r3 = new Data(this.mValues);
            Data.toByteArrayInternal(r3);
            return r3;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public Builder put(@NonNull String r4, @Nullable Object r5) {
            if (r5 != null) goto L5;
            this.mValues.put(r4, null);
            return this;
        L5:
            Class<?> r3 = r5.getClass();
            if (r3 != Boolean.class) goto L8;
        L60:
            this.mValues.put(r4, r5);
            return this;
        L8:
            if (r3 == Byte.class) goto L60;
            if (r3 == Integer.class) goto L60;
            if (r3 == Long.class) goto L60;
            if (r3 == Float.class) goto L60;
            if (r3 == Double.class) goto L60;
            if (r3 == String.class) goto L60;
            if (r3 == Boolean[].class) goto L60;
            if (r3 == Byte[].class) goto L60;
            if (r3 == Integer[].class) goto L60;
            if (r3 == Long[].class) goto L60;
            if (r3 == Float[].class) goto L60;
            if (r3 == Double[].class) goto L60;
            if (r3 == String[].class) goto L60;
            if (r3 != boolean[].class) goto L39;
            this.mValues.put(r4, Data.convertPrimitiveBooleanArray((boolean[]) r5));
            return this;
        L39:
            if (r3 != byte[].class) goto L43;
            this.mValues.put(r4, Data.convertPrimitiveByteArray((byte[]) r5));
            return this;
        L43:
            if (r3 != int[].class) goto L47;
            this.mValues.put(r4, Data.convertPrimitiveIntArray((int[]) r5));
            return this;
        L47:
            if (r3 != long[].class) goto L51;
            this.mValues.put(r4, Data.convertPrimitiveLongArray((long[]) r5));
            return this;
        L51:
            if (r3 != float[].class) goto L55;
            this.mValues.put(r4, Data.convertPrimitiveFloatArray((float[]) r5));
            return this;
        L55:
            if (r3 != double[].class) goto L59;
            this.mValues.put(r4, Data.convertPrimitiveDoubleArray((double[]) r5));
            return this;
        L59:
            throw new IllegalArgumentException("Key " + r4 + " has invalid type " + r3);
        }

        @NonNull
        public Builder putAll(@NonNull Data r3) {
            putAll(r3.mValues);
            return this;
        }

        @NonNull
        public Builder putBoolean(@NonNull String r3, boolean r4) {
            this.mValues.put(r3, Boolean.valueOf(r4));
            return this;
        }

        @NonNull
        public Builder putBooleanArray(@NonNull String r3, @NonNull boolean[] r4) {
            this.mValues.put(r3, Data.convertPrimitiveBooleanArray(r4));
            return this;
        }

        @NonNull
        public Builder putByte(@NonNull String r3, byte r4) {
            this.mValues.put(r3, Byte.valueOf(r4));
            return this;
        }

        @NonNull
        public Builder putByteArray(@NonNull String r3, @NonNull byte[] r4) {
            this.mValues.put(r3, Data.convertPrimitiveByteArray(r4));
            return this;
        }

        @NonNull
        public Builder putDouble(@NonNull String r3, double r4) {
            this.mValues.put(r3, Double.valueOf(r4));
            return this;
        }

        @NonNull
        public Builder putDoubleArray(@NonNull String r3, @NonNull double[] r4) {
            this.mValues.put(r3, Data.convertPrimitiveDoubleArray(r4));
            return this;
        }

        @NonNull
        public Builder putFloat(@NonNull String r3, float r4) {
            this.mValues.put(r3, Float.valueOf(r4));
            return this;
        }

        @NonNull
        public Builder putFloatArray(@NonNull String r3, @NonNull float[] r4) {
            this.mValues.put(r3, Data.convertPrimitiveFloatArray(r4));
            return this;
        }

        @NonNull
        public Builder putInt(@NonNull String r3, int r4) {
            this.mValues.put(r3, Integer.valueOf(r4));
            return this;
        }

        @NonNull
        public Builder putIntArray(@NonNull String r3, @NonNull int[] r4) {
            this.mValues.put(r3, Data.convertPrimitiveIntArray(r4));
            return this;
        }

        @NonNull
        public Builder putLong(@NonNull String r3, long r4) {
            this.mValues.put(r3, Long.valueOf(r4));
            return this;
        }

        @NonNull
        public Builder putLongArray(@NonNull String r3, @NonNull long[] r4) {
            this.mValues.put(r3, Data.convertPrimitiveLongArray(r4));
            return this;
        }

        @NonNull
        public Builder putString(@NonNull String r3, @Nullable String r4) {
            this.mValues.put(r3, r4);
            return this;
        }

        @NonNull
        public Builder putStringArray(@NonNull String r3, @NonNull String[] r4) {
            this.mValues.put(r3, r4);
            return this;
        }

        @NonNull
        public Builder putAll(@NonNull Map<String, Object> r3) {
            Iterator<Map.Entry<String, Object>> r4 = r3.entrySet().iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            Map.Entry<String, Object> r5 = r4.next();
            put(r5.getKey(), r5.getValue());
            goto L4
        L6:
            return this;
        }
    }

    static {
        TAG = Logger.tagWithPrefix(DataTypes.OBJ_DATA);
        EMPTY = new Builder().build();
    }

    Data() {
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static Boolean[] convertPrimitiveBooleanArray(@NonNull boolean[] r3) {
        Boolean[] r4 = new Boolean[r3.length];
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        r4[r5] = Boolean.valueOf(r3[r5]);
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static Byte[] convertPrimitiveByteArray(@NonNull byte[] r3) {
        Byte[] r4 = new Byte[r3.length];
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        r4[r5] = Byte.valueOf(r3[r5]);
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static Double[] convertPrimitiveDoubleArray(@NonNull double[] r4) {
        Double[] r3 = new Double[r4.length];
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L6;
        r3[r5] = Double.valueOf(r4[r5]);
        r5 = r5 + 1;
        goto L4
    L6:
        return r3;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static Float[] convertPrimitiveFloatArray(@NonNull float[] r3) {
        Float[] r4 = new Float[r3.length];
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        r4[r5] = Float.valueOf(r3[r5]);
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static Integer[] convertPrimitiveIntArray(@NonNull int[] r3) {
        Integer[] r4 = new Integer[r3.length];
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        r4[r5] = Integer.valueOf(r3[r5]);
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static Long[] convertPrimitiveLongArray(@NonNull long[] r4) {
        Long[] r3 = new Long[r4.length];
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L6;
        r3[r5] = Long.valueOf(r4[r5]);
        r5 = r5 + 1;
        goto L4
    L6:
        return r3;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static boolean[] convertToPrimitiveArray(@NonNull Boolean[] r3) {
        boolean[] r4 = new boolean[r3.length];
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        r4[r5] = r3[r5].booleanValue();
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    @NonNull
    @TypeConverter
    public static Data fromByteArray(@NonNull byte[] r7) {
        if (r7.length > 10240) goto L46;
        HashMap r3 = new HashMap();
        ByteArrayInputStream r4 = new ByteArrayInputStream(r7);
        ObjectInputStream r8 = null;
        ObjectInputStream r5 = new ObjectInputStream(r4);     // Catch: Throwable -> L24 ClassNotFoundException -> L26 IOException -> L28
        int r9 = r5.readInt();     // Catch: Throwable -> L10 ClassNotFoundException -> L12 IOException -> L14
    L7:
        if (r9 <= 0) goto L49;
        r3.put(r5.readUTF(), r5.readObject());     // Catch: Throwable -> L10 ClassNotFoundException -> L12 IOException -> L14
        r9 = r9 - 1;
        goto L7
    L49:
        r5.close();     // Catch: IOException -> L18
    L53:
        r4.close();     // Catch: IOException -> L22
    L34:
        return new Data(r3);
    L22:
        e = move-exception;
        Log.e(TAG, "Error in Data#fromByteArray: ", e);
    L18:
        e = move-exception;
        Log.e(TAG, "Error in Data#fromByteArray: ", e);
    L14:
        Throwable e3 = e;
    L30:
        Log.e(TAG, "Error in Data#fromByteArray: ", e3);     // Catch: Throwable -> L10
        if (r5 == null) goto L53;
    L12:
        e3 = e;
        goto L30
    L10:
        Throwable th = th;
    L35:
        if (0 == 0) goto L51;
        r8.close();     // Catch: IOException -> L38
    L38:
        e = move-exception;
        Log.e(TAG, "Error in Data#fromByteArray: ", e);
    L51:
        r4.close();     // Catch: IOException -> L42
        throw th;
    L42:
        e = move-exception;
        Log.e(TAG, "Error in Data#fromByteArray: ", e);
        throw th;
    L28:
        e = e;
    L27:
        Throwable r6 = e;
        r5 = null;
        e3 = r6;
    L26:
        e = e;
    L24:
        th = move-exception;
        th = th;
        goto L35
    L46:
        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
    }

    @NonNull
    @TypeConverter
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static byte[] toByteArrayInternal(@NonNull Data r5) {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        ObjectOutputStream r4 = null;
        ObjectOutputStream r6 = new ObjectOutputStream(r3);     // Catch: Throwable -> L27 IOException -> L29
        r6.writeInt(r5.size());     // Catch: Throwable -> L9 IOException -> L11
        Iterator<Map.Entry<String, Object>> r7 = r5.mValues.entrySet().iterator();     // Catch: Throwable -> L9 IOException -> L11
    L6:
        if (r7.hasNext() == false) goto L51;
        Map.Entry<String, Object> r8 = r7.next();     // Catch: Throwable -> L9 IOException -> L11
        r6.writeUTF(r8.getKey());     // Catch: Throwable -> L9 IOException -> L11
        r6.writeObject(r8.getValue());     // Catch: Throwable -> L9 IOException -> L11
    L51:
        r6.close();     // Catch: IOException -> L15
    L57:
        r3.close();     // Catch: IOException -> L19
    L22:
        if (r3.size() > 10240) goto L26;
        return r3.toByteArray();
    L26:
        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
    L19:
        e = move-exception;
        Log.e(TAG, "Error in Data#toByteArray: ", e);
    L15:
        e = move-exception;
        Log.e(TAG, "Error in Data#toByteArray: ", e);
    L11:
        e = e;
        r4 = r6;
    L30:
        Log.e(TAG, "Error in Data#toByteArray: ", e);     // Catch: Throwable -> L27
        byte[] r9 = r3.toByteArray();     // Catch: Throwable -> L27
        if (r4 != null) goto L63;
    L53:
        r3.close();     // Catch: IOException -> L38
    L40:
        return r9;
    L38:
        e = move-exception;
        Log.e(TAG, "Error in Data#toByteArray: ", e);
        goto L40
    L63:
        r4.close();     // Catch: IOException -> L34
    L34:
        e = move-exception;
        Log.e(TAG, "Error in Data#toByteArray: ", e);
    L9:
        th = th;
        r4 = r6;
    L41:
        if (r4 == null) goto L61;
        r4.close();     // Catch: IOException -> L44
    L44:
        e = move-exception;
        Log.e(TAG, "Error in Data#toByteArray: ", e);
    L61:
        r3.close();     // Catch: IOException -> L48
        throw th;
    L48:
        e = move-exception;
        Log.e(TAG, "Error in Data#toByteArray: ", e);
        throw th;
    L27:
        th = th;
    L29:
        e = e;
        goto L30
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L32:
        return false;
    L8:
        if (Data.class != r7.getClass()) goto L32;
        Data r8 = (Data) r7;
        Set<String> r3 = this.mValues.keySet();
        if (r3.equals(r8.mValues.keySet()) == true) goto L13;
        return false;
    L13:
        Iterator<String> r4 = r3.iterator();
    L15:
        if (r4.hasNext() == false) goto L31;
        String r5 = r4.next();
        Object r6 = this.mValues.get(r5);
        Object r9 = r8.mValues.get(r5);
        if (r6 == null) goto L26;
        if (r9 == null) goto L26;
        if ((r6 instanceof Object[]) == true) goto L23;
    L25:
        boolean r10 = r6.equals(r9);
    L29:
        if (r10 == true) goto L15;
        return false;
    L23:
        if ((r9 instanceof Object[]) == false) goto L25;
        r10 = Arrays.deepEquals((Object[]) r6, (Object[]) r9);
    L26:
        if (r6 != r9) goto L28;
        r10 = true;
        goto L29
    L28:
        r10 = false;
        goto L29
    L31:
        return true;
    }

    public boolean getBoolean(@NonNull String r3, boolean r4) {
        Object r5 = this.mValues.get(r3);
        if ((r5 instanceof Boolean) == true) goto L5;
        return r4;
    L5:
        return ((Boolean) r5).booleanValue();
    }

    @Nullable
    public boolean[] getBooleanArray(@NonNull String r3) {
        Object r4 = this.mValues.get(r3);
        if ((r4 instanceof Boolean[]) == true) goto L5;
        return null;
    L5:
        return convertToPrimitiveArray((Boolean[]) r4);
    }

    public byte getByte(@NonNull String r3, byte r4) {
        Object r5 = this.mValues.get(r3);
        if ((r5 instanceof Byte) == true) goto L5;
        return r4;
    L5:
        return ((Byte) r5).byteValue();
    }

    @Nullable
    public byte[] getByteArray(@NonNull String r3) {
        Object r4 = this.mValues.get(r3);
        if ((r4 instanceof Byte[]) == true) goto L5;
        return null;
    L5:
        return convertToPrimitiveArray((Byte[]) r4);
    }

    public double getDouble(@NonNull String r3, double r4) {
        Object r5 = this.mValues.get(r3);
        if ((r5 instanceof Double) == true) goto L5;
        return r4;
    L5:
        return ((Double) r5).doubleValue();
    }

    @Nullable
    public double[] getDoubleArray(@NonNull String r3) {
        Object r4 = this.mValues.get(r3);
        if ((r4 instanceof Double[]) == true) goto L5;
        return null;
    L5:
        return convertToPrimitiveArray((Double[]) r4);
    }

    public float getFloat(@NonNull String r3, float r4) {
        Object r5 = this.mValues.get(r3);
        if ((r5 instanceof Float) == true) goto L5;
        return r4;
    L5:
        return ((Float) r5).floatValue();
    }

    @Nullable
    public float[] getFloatArray(@NonNull String r3) {
        Object r4 = this.mValues.get(r3);
        if ((r4 instanceof Float[]) == true) goto L5;
        return null;
    L5:
        return convertToPrimitiveArray((Float[]) r4);
    }

    public int getInt(@NonNull String r3, int r4) {
        Object r5 = this.mValues.get(r3);
        if ((r5 instanceof Integer) == true) goto L5;
        return r4;
    L5:
        return ((Integer) r5).intValue();
    }

    @Nullable
    public int[] getIntArray(@NonNull String r3) {
        Object r4 = this.mValues.get(r3);
        if ((r4 instanceof Integer[]) == true) goto L5;
        return null;
    L5:
        return convertToPrimitiveArray((Integer[]) r4);
    }

    @NonNull
    public Map<String, Object> getKeyValueMap() {
        return Collections.unmodifiableMap(this.mValues);
    }

    public long getLong(@NonNull String r3, long r4) {
        Object r5 = this.mValues.get(r3);
        if ((r5 instanceof Long) == true) goto L5;
        return r4;
    L5:
        return ((Long) r5).longValue();
    }

    @Nullable
    public long[] getLongArray(@NonNull String r3) {
        Object r4 = this.mValues.get(r3);
        if ((r4 instanceof Long[]) == true) goto L5;
        return null;
    L5:
        return convertToPrimitiveArray((Long[]) r4);
    }

    @Nullable
    public String getString(@NonNull String r3) {
        Object r4 = this.mValues.get(r3);
        if ((r4 instanceof String) == true) goto L5;
        return null;
    L5:
        return (String) r4;
    }

    @Nullable
    public String[] getStringArray(@NonNull String r3) {
        Object r4 = this.mValues.get(r3);
        if ((r4 instanceof String[]) == true) goto L5;
        return null;
    L5:
        return (String[]) r4;
    }

    public <T> boolean hasKeyWithValueOfType(@NonNull String r3, @NonNull Class<T> r4) {
        Object r5 = this.mValues.get(r3);
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r4.isAssignableFrom(r5.getClass()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return this.mValues.hashCode() * 31;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    public int size() {
        return this.mValues.size();
    }

    @NonNull
    public byte[] toByteArray() {
        return toByteArrayInternal(this);
    }

    @NonNull
    public String toString() {
        StringBuilder r3 = new StringBuilder("Data {");
        if (this.mValues.isEmpty() == true) goto L12;
        Iterator<String> r4 = this.mValues.keySet().iterator();
    L6:
        if (r4.hasNext() == false) goto L12;
        String r5 = r4.next();
        r3.append(r5);
        r3.append(" : ");
        Object r6 = this.mValues.get(r5);
        if ((r6 instanceof Object[]) == false) goto L10;
        r3.append(Arrays.toString((Object[]) r6));
    L11:
        r3.append(", ");
        goto L6
    L10:
        r3.append(r6);
    L12:
        r3.append("}");
        return r3.toString();
    }

    public Data(@NonNull Data r3) {
        this.mValues = new HashMap(r3.mValues);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Data(@NonNull Map<String, ?> r3) {
        this.mValues = new HashMap(r3);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static byte[] convertToPrimitiveArray(@NonNull Byte[] r3) {
        byte[] r4 = new byte[r3.length];
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        r4[r5] = r3[r5].byteValue();
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static int[] convertToPrimitiveArray(@NonNull Integer[] r3) {
        int[] r4 = new int[r3.length];
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        r4[r5] = r3[r5].intValue();
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static long[] convertToPrimitiveArray(@NonNull Long[] r4) {
        long[] r3 = new long[r4.length];
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L6;
        r3[r5] = r4[r5].longValue();
        r5 = r5 + 1;
        goto L4
    L6:
        return r3;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static float[] convertToPrimitiveArray(@NonNull Float[] r3) {
        float[] r4 = new float[r3.length];
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L6;
        r4[r5] = r3[r5].floatValue();
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static double[] convertToPrimitiveArray(@NonNull Double[] r4) {
        double[] r3 = new double[r4.length];
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L6;
        r3[r5] = r4[r5].doubleValue();
        r5 = r5 + 1;
        goto L4
    L6:
        return r3;
    }
}
