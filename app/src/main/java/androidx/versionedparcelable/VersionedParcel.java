package androidx.versionedparcelable;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.NetworkOnMainThreadException;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class VersionedParcel {
    private static final int EX_BAD_PARCELABLE = -2;
    private static final int EX_ILLEGAL_ARGUMENT = -3;
    private static final int EX_ILLEGAL_STATE = -5;
    private static final int EX_NETWORK_MAIN_THREAD = -6;
    private static final int EX_NULL_POINTER = -4;
    private static final int EX_PARCELABLE = -9;
    private static final int EX_SECURITY = -1;
    private static final int EX_UNSUPPORTED_OPERATION = -7;
    private static final String TAG = "VersionedParcel";
    private static final int TYPE_BINDER = 5;
    private static final int TYPE_FLOAT = 8;
    private static final int TYPE_INTEGER = 7;
    private static final int TYPE_PARCELABLE = 2;
    private static final int TYPE_SERIALIZABLE = 3;
    private static final int TYPE_STRING = 4;
    private static final int TYPE_VERSIONED_PARCELABLE = 1;
    protected final ArrayMap<String, Class> mParcelizerCache;
    protected final ArrayMap<String, Method> mReadCache;
    protected final ArrayMap<String, Method> mWriteCache;

    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable r3) {
            super(r3);
        }
    }

    public VersionedParcel(ArrayMap<String, Method> r3, ArrayMap<String, Method> r4, ArrayMap<String, Class> r5) {
        this.mReadCache = r3;
        this.mWriteCache = r4;
        this.mParcelizerCache = r5;
    }

    private Exception createException(int r4, String r5) {
        switch(r4) {
            case -9: goto L20;
            case -8: goto L4;
            case -7: goto L18;
            case -6: goto L16;
            case -5: goto L14;
            case -4: goto L12;
            case -3: goto L10;
            case -2: goto L8;
            case -1: goto L6;
            default: goto L4;
        };
    L4:
        return new RuntimeException("Unknown exception code: " + r4 + " msg " + r5);
    L6:
        return new SecurityException(r5);
    L8:
        return new BadParcelableException(r5);
    L10:
        return new IllegalArgumentException(r5);
    L12:
        return new NullPointerException(r5);
    L14:
        return new IllegalStateException(r5);
    L16:
        return new NetworkOnMainThreadException();
    L18:
        return new UnsupportedOperationException(r5);
    L20:
        return (Exception) readParcelable();
    }

    private Class findParcelClass(Class<? extends VersionedParcelable> r4) throws ClassNotFoundException {
        Class r3 = this.mParcelizerCache.get(r4.getName());
        if (r3 != null) goto L6;
        Class<?> r5 = Class.forName(String.format("%s.%sParcelizer", new Object[]{r4.getPackage().getName(), r4.getSimpleName()}), false, r4.getClassLoader());
        this.mParcelizerCache.put(r4.getName(), r5);
        return r5;
    L6:
        return r3;
    }

    private Method getReadMethod(String r4) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method r3 = this.mReadCache.get(r4);
        if (r3 != null) goto L6;
        System.currentTimeMillis();
        Method r5 = Class.forName(r4, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", new Class[]{VersionedParcel.class});
        this.mReadCache.put(r4, r5);
        return r5;
    L6:
        return r3;
    }

    @NonNull
    protected static Throwable getRootCause(@NonNull Throwable r3) {
    L3:
        if (r3.getCause() == null) goto L5;
        r3 = r3.getCause();
        goto L3
    L5:
        return r3;
    }

    private <T> int getType(T r3) {
        if ((r3 instanceof String) == false) goto L7;
        return 4;
    L7:
        if ((r3 instanceof Parcelable) == false) goto L11;
        return 2;
    L11:
        if ((r3 instanceof VersionedParcelable) == false) goto L15;
        return 1;
    L15:
        if ((r3 instanceof Serializable) == false) goto L19;
        return 3;
    L19:
        if ((r3 instanceof IBinder) == false) goto L23;
        return 5;
    L23:
        if ((r3 instanceof Integer) == false) goto L27;
        return 7;
    L27:
        if ((r3 instanceof Float) == false) goto L31;
        return 8;
    L31:
        throw new IllegalArgumentException(r3.getClass().getName() + " cannot be VersionedParcelled");
    }

    private Method getWriteMethod(Class r4) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method r3 = this.mWriteCache.get(r4.getName());
        if (r3 != null) goto L6;
        Class r5 = findParcelClass(r4);
        System.currentTimeMillis();
        Method r6 = r5.getDeclaredMethod("write", new Class[]{r4, VersionedParcel.class});
        this.mWriteCache.put(r4.getName(), r6);
        return r6;
    L6:
        return r3;
    }

    private <T, S extends Collection<T>> S readCollection(S r4) {
        int r3 = readInt();
        if (r3 >= 0) goto L5;
        return null;
    L5:
        if (r3 == 0) goto L30;
        int r5 = readInt();
        if (r3 >= 0) goto L10;
        return null;
    L10:
        if (r5 != 1) goto L12;
    L28:
        if (r3 <= 0) goto L30;
        r4.add(readVersionedParcelable());
        r3 = r3 - 1;
        goto L28
    L12:
        if (r5 != 2) goto L14;
    L26:
        if (r3 <= 0) goto L30;
        r4.add(readParcelable());
        r3 = r3 - 1;
        goto L26
    L14:
        if (r5 != 3) goto L16;
    L24:
        if (r3 <= 0) goto L30;
        r4.add(readSerializable());
        r3 = r3 - 1;
        goto L24
    L16:
        if (r5 != 4) goto L18;
    L22:
        if (r3 <= 0) goto L30;
        r4.add(readString());
        r3 = r3 - 1;
        goto L22
    L18:
        if (r5 != 5) goto L30;
    L20:
        if (r3 <= 0) goto L30;
        r4.add(readStrongBinder());
        r3 = r3 - 1;
    L30:
        return r4;
    }

    private int readExceptionCode() {
        return readInt();
    }

    private <T> void writeCollection(Collection<T> r3, int r4) {
        setOutputField(r4);
        writeCollection(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void writeVersionedParcelableCreator(VersionedParcelable r4) {
        writeString(findParcelClass(r4.getClass()).getName());
        return;
    L5:
        e = move-exception;
        throw new RuntimeException(r4.getClass().getSimpleName() + " does not have a Parcelizer", e);
    }

    protected abstract void closeField();

    protected abstract VersionedParcel createSubParcel();

    public boolean isStream() {
        return false;
    }

    public <T> T[] readArray(T[] r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return (T[]) readArray(r3);
    }

    protected abstract boolean readBoolean();

    public boolean readBoolean(boolean r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readBoolean();
    }

    public boolean[] readBooleanArray(boolean[] r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readBooleanArray();
    }

    protected abstract Bundle readBundle();

    public Bundle readBundle(Bundle r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readBundle();
    }

    public byte readByte(byte r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return (byte) (readInt() & 255);
    }

    protected abstract byte[] readByteArray();

    public byte[] readByteArray(byte[] r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readByteArray();
    }

    public char[] readCharArray(char[] r3, int r4) {
        if (readField(r4) == true) goto L5;
        return r3;
    L5:
        int r5 = readInt();
        if (r5 >= 0) goto L9;
        return null;
    L9:
        char[] r6 = new char[r5];
        int r7 = 0;
    L10:
        if (r7 >= r5) goto L12;
        r6[r7] = (char) readInt();
        r7 = r7 + 1;
        goto L10
    L12:
        return r6;
    }

    protected abstract CharSequence readCharSequence();

    public CharSequence readCharSequence(CharSequence r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readCharSequence();
    }

    protected abstract double readDouble();

    public double readDouble(double r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readDouble();
    }

    public double[] readDoubleArray(double[] r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readDoubleArray();
    }

    public Exception readException(Exception r3, int r4) {
        if (readField(r4) == false) goto L10;
        int r5 = readExceptionCode();
        if (r5 != 0) goto L8;
        return r3;
    L8:
        return readException(r5, readString());
    L10:
        return r3;
    }

    protected abstract boolean readField(int r3);

    protected abstract float readFloat();

    public float readFloat(float r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readFloat();
    }

    public float[] readFloatArray(float[] r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readFloatArray();
    }

    protected <T extends VersionedParcelable> T readFromParcel(String r3, VersionedParcel r4) {
        return (T) getReadMethod(r3).invoke(null, new Object[]{r4});
    L4:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
    L10:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e);
    L6:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e);
    L8:
        e = move-exception;
        if ((e.getCause() instanceof RuntimeException) == false) goto L21;
        throw ((RuntimeException) e.getCause());
    L21:
        throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e);
    }

    protected abstract int readInt();

    public int readInt(int r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readInt();
    }

    public int[] readIntArray(int[] r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readIntArray();
    }

    public <T> List<T> readList(List<T> r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return (List) readCollection(new ArrayList());
    }

    protected abstract long readLong();

    public long readLong(long r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readLong();
    }

    public long[] readLongArray(long[] r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readLongArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K, V> Map<K, V> readMap(Map<K, V> r6, int r7) {
        if (readField(r7) == true) goto L5;
        return r6;
    L5:
        int r8 = readInt();
        if (r8 >= 0) goto L9;
        return null;
    L9:
        ArrayMap r9 = new ArrayMap();
        if (r8 == 0) goto L15;
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        readCollection(r3);
        readCollection(r4);
        int r5 = 0;
    L13:
        if (r5 >= r8) goto L15;
        r9.put(r3.get(r5), r4.get(r5));
        r5 = r5 + 1;
    L15:
        return r9;
    }

    protected abstract <T extends Parcelable> T readParcelable();

    public <T extends Parcelable> T readParcelable(T r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return (T) readParcelable();
    }

    protected Serializable readSerializable() {
        String r3 = readString();
        if (r3 != null) goto L6;
        return null;
    L6:
        final ByteArrayInputStream r4 = new ByteArrayInputStream(readByteArray());
        return (Serializable) new AnonymousClass1(this, r4).readObject();
    L11:
        e = move-exception;
        throw new RuntimeException("VersionedParcelable encountered IOException reading a Serializable object (name = " + r3 + ")", e);
    L9:
        e = move-exception;
        throw new RuntimeException("VersionedParcelable encountered ClassNotFoundException reading a Serializable object (name = " + r3 + ")", e);
    }

    public <T> Set<T> readSet(Set<T> r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return (Set) readCollection(new ArraySet());
    }

    @RequiresApi(api = 21)
    public Size readSize(Size r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        if (readBoolean() == true) goto L8;
        return null;
    L8:
        return new Size(readInt(), readInt());
    }

    @RequiresApi(api = 21)
    public SizeF readSizeF(SizeF r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        if (readBoolean() == true) goto L8;
        return null;
    L8:
        return new SizeF(readFloat(), readFloat());
    }

    public SparseBooleanArray readSparseBooleanArray(SparseBooleanArray r4, int r5) {
        if (readField(r5) == true) goto L5;
        return r4;
    L5:
        int r6 = readInt();
        if (r6 >= 0) goto L9;
        return null;
    L9:
        SparseBooleanArray r7 = new SparseBooleanArray(r6);
        int r3 = 0;
    L10:
        if (r3 >= r6) goto L12;
        r7.put(readInt(), readBoolean());
        r3 = r3 + 1;
        goto L10
    L12:
        return r7;
    }

    protected abstract String readString();

    public String readString(String r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readString();
    }

    protected abstract IBinder readStrongBinder();

    public IBinder readStrongBinder(IBinder r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return readStrongBinder();
    }

    public <T extends VersionedParcelable> T readVersionedParcelable(T r3, int r4) {
        if (readField(r4) == true) goto L6;
        return r3;
    L6:
        return (T) readVersionedParcelable();
    }

    protected abstract void setOutputField(int r3);

    public void setSerializationFlags(boolean r3, boolean r4) {
    }

    public <T> void writeArray(T[] r3, int r4) {
        setOutputField(r4);
        writeArray(r3);
    }

    protected abstract void writeBoolean(boolean r3);

    public void writeBoolean(boolean r3, int r4) {
        setOutputField(r4);
        writeBoolean(r3);
    }

    public void writeBooleanArray(boolean[] r3, int r4) {
        setOutputField(r4);
        writeBooleanArray(r3);
    }

    protected abstract void writeBundle(Bundle r3);

    public void writeBundle(Bundle r3, int r4) {
        setOutputField(r4);
        writeBundle(r3);
    }

    public void writeByte(byte r3, int r4) {
        setOutputField(r4);
        writeInt(r3);
    }

    protected abstract void writeByteArray(byte[] r3);

    public void writeByteArray(byte[] r3, int r4) {
        setOutputField(r4);
        writeByteArray(r3);
    }

    protected abstract void writeByteArray(byte[] r3, int r4, int r5);

    public void writeCharArray(char[] r3, int r4) {
        setOutputField(r4);
        if (r3 == null) goto L8;
        int r5 = r3.length;
        writeInt(r5);
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L7;
        writeInt(r3[r6]);
        r6 = r6 + 1;
        goto L5
    L7:
        return;
    L8:
        writeInt(-1);
    }

    protected abstract void writeCharSequence(CharSequence r3);

    public void writeCharSequence(CharSequence r3, int r4) {
        setOutputField(r4);
        writeCharSequence(r3);
    }

    protected abstract void writeDouble(double r3);

    public void writeDouble(double r3, int r4) {
        setOutputField(r4);
        writeDouble(r3);
    }

    public void writeDoubleArray(double[] r3, int r4) {
        setOutputField(r4);
        writeDoubleArray(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void writeException(Exception r3, int r4) {
        setOutputField(r4);
        if (r3 != 0) goto L7;
        writeNoException();
        return;
    L7:
        if ((r3 instanceof Parcelable) == false) goto L12;
        if (r3.getClass().getClassLoader() != Parcelable.class.getClassLoader()) goto L12;
        int r5 = -9;
    L33:
        writeInt(r5);
        if (r5 == 0) goto L36;
        writeString(r3.getMessage());
        if (r5 == (-9)) goto L44;
        return;
    L44:
        writeParcelable((Parcelable) r3);
        return;
    L36:
        if ((r3 instanceof RuntimeException) == false) goto L40;
        throw ((RuntimeException) r3);
    L40:
        throw new RuntimeException(r3);
    L12:
        if ((r3 instanceof SecurityException) == false) goto L15;
        r5 = -1;
        goto L33
    L15:
        if ((r3 instanceof BadParcelableException) == false) goto L18;
        r5 = -2;
        goto L33
    L18:
        if ((r3 instanceof IllegalArgumentException) == false) goto L21;
        r5 = -3;
        goto L33
    L21:
        if ((r3 instanceof NullPointerException) == false) goto L24;
        r5 = -4;
        goto L33
    L24:
        if ((r3 instanceof IllegalStateException) == false) goto L27;
        r5 = -5;
        goto L33
    L27:
        if ((r3 instanceof NetworkOnMainThreadException) == false) goto L30;
        r5 = -6;
        goto L33
    L30:
        if ((r3 instanceof UnsupportedOperationException) == false) goto L32;
        r5 = -7;
        goto L33
    L32:
        r5 = 0;
        goto L33
    }

    protected abstract void writeFloat(float r3);

    public void writeFloat(float r3, int r4) {
        setOutputField(r4);
        writeFloat(r3);
    }

    public void writeFloatArray(float[] r3, int r4) {
        setOutputField(r4);
        writeFloatArray(r3);
    }

    protected abstract void writeInt(int r3);

    public void writeInt(int r3, int r4) {
        setOutputField(r4);
        writeInt(r3);
    }

    public void writeIntArray(int[] r3, int r4) {
        setOutputField(r4);
        writeIntArray(r3);
    }

    public <T> void writeList(List<T> r3, int r4) {
        writeCollection(r3, r4);
    }

    protected abstract void writeLong(long r3);

    public void writeLong(long r3, int r4) {
        setOutputField(r4);
        writeLong(r3);
    }

    public void writeLongArray(long[] r3, int r4) {
        setOutputField(r4);
        writeLongArray(r3);
    }

    public <K, V> void writeMap(Map<K, V> r4, int r5) {
        setOutputField(r5);
        if (r4 != null) goto L6;
        writeInt(-1);
        return;
    L6:
        int r6 = r4.size();
        writeInt(r6);
        if (r6 != 0) goto L9;
        return;
    L9:
        ArrayList r7 = new ArrayList();
        ArrayList r3 = new ArrayList();
        Iterator<Map.Entry<K, V>> r8 = r4.entrySet().iterator();
    L11:
        if (r8.hasNext() == false) goto L13;
        Map.Entry<K, V> r9 = r8.next();
        r7.add(r9.getKey());
        r3.add(r9.getValue());
        goto L11
    L13:
        writeCollection(r7);
        writeCollection(r3);
    }

    protected void writeNoException() {
        writeInt(0);
    }

    protected abstract void writeParcelable(Parcelable r3);

    public void writeParcelable(Parcelable r3, int r4) {
        setOutputField(r4);
        writeParcelable(r3);
    }

    public void writeSerializable(Serializable r3, int r4) {
        setOutputField(r4);
        writeSerializable(r3);
    }

    public <T> void writeSet(Set<T> r3, int r4) {
        writeCollection(r3, r4);
    }

    @RequiresApi(api = 21)
    public void writeSize(Size r3, int r4) {
        setOutputField(r4);
        if (r3 == null) goto L5;
        boolean r5 = true;
    L6:
        writeBoolean(r5);
        if (r3 == null) goto L10;
        writeInt(r3.getWidth());
        writeInt(r3.getHeight());
        return;
    L10:
        return;
    L5:
        r5 = false;
        goto L6
    }

    @RequiresApi(api = 21)
    public void writeSizeF(SizeF r3, int r4) {
        setOutputField(r4);
        if (r3 == null) goto L5;
        boolean r5 = true;
    L6:
        writeBoolean(r5);
        if (r3 == null) goto L10;
        writeFloat(r3.getWidth());
        writeFloat(r3.getHeight());
        return;
    L10:
        return;
    L5:
        r5 = false;
        goto L6
    }

    public void writeSparseBooleanArray(SparseBooleanArray r3, int r4) {
        setOutputField(r4);
        if (r3 != null) goto L6;
        writeInt(-1);
        return;
    L6:
        int r5 = r3.size();
        writeInt(r5);
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L9;
        writeInt(r3.keyAt(r6));
        writeBoolean(r3.valueAt(r6));
        r6 = r6 + 1;
        goto L7
    }

    protected abstract void writeString(String r3);

    public void writeString(String r3, int r4) {
        setOutputField(r4);
        writeString(r3);
    }

    protected abstract void writeStrongBinder(IBinder r3);

    public void writeStrongBinder(IBinder r3, int r4) {
        setOutputField(r4);
        writeStrongBinder(r3);
    }

    protected abstract void writeStrongInterface(IInterface r3);

    public void writeStrongInterface(IInterface r3, int r4) {
        setOutputField(r4);
        writeStrongInterface(r3);
    }

    protected <T extends VersionedParcelable> void writeToParcel(T r3, VersionedParcel r4) {
        getWriteMethod(r3.getClass()).invoke(null, new Object[]{r3, r4});     // Catch: ClassNotFoundException -> L4 NoSuchMethodException -> L6 InvocationTargetException -> L8 IllegalAccessException -> L10
        return;
    L4:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
    L10:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e);
    L6:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e);
    L8:
        e = move-exception;
        if ((e.getCause() instanceof RuntimeException) == false) goto L21;
        throw ((RuntimeException) e.getCause());
    L21:
        throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e);
    }

    public void writeVersionedParcelable(VersionedParcelable r3, int r4) {
        setOutputField(r4);
        writeVersionedParcelable(r3);
    }

    private <T> void writeCollection(Collection<T> r3) {
        if (r3 != null) goto L5;
        writeInt(-1);
        return;
    L5:
        int r4 = r3.size();
        writeInt(r4);
        if (r4 <= 0) goto L38;
        int r5 = getType(r3.iterator().next());
        writeInt(r5);
        switch(r5) {
            case 1: goto L34;
            case 2: goto L30;
            case 3: goto L26;
            case 4: goto L22;
            case 5: goto L18;
            case 6: goto L46;
            case 7: goto L14;
            case 8: goto L10;
            default: goto L46;
        };
    L10:
        Iterator<T> r6 = r3.iterator();
    L12:
        if (r6.hasNext() == false) goto L47;
        writeFloat(((Float) r6.next()).floatValue());
        goto L12
    L47:
        return;
    L14:
        Iterator<T> r7 = r3.iterator();
    L16:
        if (r7.hasNext() == false) goto L48;
        writeInt(((Integer) r7.next()).intValue());
        goto L16
    L48:
        return;
    L18:
        Iterator<T> r8 = r3.iterator();
    L20:
        if (r8.hasNext() == false) goto L49;
        writeStrongBinder((IBinder) r8.next());
        goto L20
    L49:
        return;
    L22:
        Iterator<T> r9 = r3.iterator();
    L24:
        if (r9.hasNext() == false) goto L50;
        writeString((String) r9.next());
        goto L24
    L50:
        return;
    L26:
        Iterator<T> r10 = r3.iterator();
    L28:
        if (r10.hasNext() == false) goto L51;
        writeSerializable((Serializable) r10.next());
        goto L28
    L51:
        return;
    L30:
        Iterator<T> r11 = r3.iterator();
    L32:
        if (r11.hasNext() == false) goto L52;
        writeParcelable((Parcelable) r11.next());
        goto L32
    L52:
        return;
    L34:
        Iterator<T> r12 = r3.iterator();
    L36:
        if (r12.hasNext() == false) goto L53;
        writeVersionedParcelable((VersionedParcelable) r12.next());
        goto L36
    L53:
        return;
    L46:
        return;
    }

    private void writeSerializable(Serializable r5) {
        if (r5 != null) goto L5;
        writeString(null);
        return;
    L5:
        String r3 = r5.getClass().getName();
        writeString(r3);
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();
        ObjectOutputStream r6 = new ObjectOutputStream(r4);     // Catch: IOException -> L8
        r6.writeObject(r5);     // Catch: IOException -> L8
        r6.close();     // Catch: IOException -> L8
        writeByteArray(r4.toByteArray());     // Catch: IOException -> L8
        return;
    L8:
        e = move-exception;
        throw new RuntimeException("VersionedParcelable encountered IOException writing serializable object (name = " + r3 + ")", e);
    }

    protected <T> T[] readArray(T[] r5) {
        int r3 = readInt();
        if (r3 >= 0) goto L5;
        return null;
    L5:
        ArrayList r4 = new ArrayList(r3);
        if (r3 == 0) goto L32;
        int r6 = readInt();
        if (r3 >= 0) goto L11;
        return null;
    L11:
        if (r6 != 1) goto L13;
    L29:
        if (r3 <= 0) goto L32;
        r4.add(readVersionedParcelable());
        r3 = r3 - 1;
        goto L29
    L13:
        if (r6 != 2) goto L15;
    L27:
        if (r3 <= 0) goto L32;
        r4.add(readParcelable());
        r3 = r3 - 1;
        goto L27
    L15:
        if (r6 != 3) goto L17;
    L25:
        if (r3 <= 0) goto L32;
        r4.add(readSerializable());
        r3 = r3 - 1;
        goto L25
    L17:
        if (r6 != 4) goto L19;
    L23:
        if (r3 <= 0) goto L32;
        r4.add(readString());
        r3 = r3 - 1;
        goto L23
    L19:
        if (r6 != 5) goto L32;
    L21:
        if (r3 <= 0) goto L32;
        r4.add(readStrongBinder());
        r3 = r3 - 1;
    L32:
        return (T[]) r4.toArray(r5);
    }

    protected boolean[] readBooleanArray() {
        int r3 = readInt();
        if (r3 >= 0) goto L6;
        return null;
    L6:
        boolean[] r4 = new boolean[r3];
        int r5 = 0;
    L7:
        if (r5 >= r3) goto L13;
        if (readInt() == 0) goto L11;
        boolean r6 = true;
    L12:
        r4[r5] = r6;
        r5 = r5 + 1;
        goto L7
    L11:
        r6 = false;
        goto L12
    L13:
        return r4;
    }

    protected double[] readDoubleArray() {
        int r3 = readInt();
        if (r3 >= 0) goto L6;
        return null;
    L6:
        double[] r4 = new double[r3];
        int r5 = 0;
    L7:
        if (r5 >= r3) goto L9;
        r4[r5] = readDouble();
        r5 = r5 + 1;
        goto L7
    L9:
        return r4;
    }

    protected float[] readFloatArray() {
        int r3 = readInt();
        if (r3 >= 0) goto L6;
        return null;
    L6:
        float[] r4 = new float[r3];
        int r5 = 0;
    L7:
        if (r5 >= r3) goto L9;
        r4[r5] = readFloat();
        r5 = r5 + 1;
        goto L7
    L9:
        return r4;
    }

    protected int[] readIntArray() {
        int r3 = readInt();
        if (r3 >= 0) goto L6;
        return null;
    L6:
        int[] r4 = new int[r3];
        int r5 = 0;
    L7:
        if (r5 >= r3) goto L9;
        r4[r5] = readInt();
        r5 = r5 + 1;
        goto L7
    L9:
        return r4;
    }

    protected long[] readLongArray() {
        int r3 = readInt();
        if (r3 >= 0) goto L6;
        return null;
    L6:
        long[] r4 = new long[r3];
        int r5 = 0;
    L7:
        if (r5 >= r3) goto L9;
        r4[r5] = readLong();
        r5 = r5 + 1;
        goto L7
    L9:
        return r4;
    }

    protected <T extends VersionedParcelable> T readVersionedParcelable() {
        String r3 = readString();
        if (r3 != null) goto L7;
        return null;
    L7:
        return (T) readFromParcel(r3, createSubParcel());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <T> void writeArray(T[] r5) {
        if (r5 != 0) goto L5;
        writeInt(-1);
        return;
    L5:
        int r3 = r5.length;
        writeInt(r3);
        if (r3 <= 0) goto L28;
        int r4 = 0;
        int r6 = getType(r5[0]);
        writeInt(r6);
        if (r6 != 1) goto L10;
    L26:
        if (r4 >= r3) goto L39;
        writeVersionedParcelable((VersionedParcelable) r5[r4]);
        r4 = r4 + 1;
        goto L26
    L39:
        return;
    L10:
        if (r6 != 2) goto L12;
    L24:
        if (r4 >= r3) goto L38;
        writeParcelable((Parcelable) r5[r4]);
        r4 = r4 + 1;
        goto L24
    L38:
        return;
    L12:
        if (r6 != 3) goto L14;
    L22:
        if (r4 >= r3) goto L37;
        writeSerializable((Serializable) r5[r4]);
        r4 = r4 + 1;
        goto L22
    L37:
        return;
    L14:
        if (r6 != 4) goto L16;
    L20:
        if (r4 >= r3) goto L36;
        writeString((String) r5[r4]);
        r4 = r4 + 1;
        goto L20
    L36:
        return;
    L16:
        if (r6 != 5) goto L34;
    L18:
        if (r4 >= r3) goto L35;
        writeStrongBinder((IBinder) r5[r4]);
        r4 = r4 + 1;
        goto L18
    L35:
        return;
    L34:
        return;
    }

    protected void writeBooleanArray(boolean[] r4) {
        if (r4 == null) goto L7;
        int r3 = r4.length;
        writeInt(r3);
        int r5 = 0;
    L4:
        if (r5 >= r3) goto L6;
        writeInt(r4[r5] ? 1 : 0);
        r5 = r5 + 1;
        goto L4
    L6:
        return;
    L7:
        writeInt(-1);
    }

    public void writeByteArray(byte[] r3, int r4, int r5, int r6) {
        setOutputField(r6);
        writeByteArray(r3, r4, r5);
    }

    protected void writeDoubleArray(double[] r5) {
        if (r5 == null) goto L7;
        int r3 = r5.length;
        writeInt(r3);
        int r4 = 0;
    L4:
        if (r4 >= r3) goto L6;
        writeDouble(r5[r4]);
        r4 = r4 + 1;
        goto L4
    L6:
        return;
    L7:
        writeInt(-1);
    }

    protected void writeFloatArray(float[] r4) {
        if (r4 == null) goto L7;
        int r3 = r4.length;
        writeInt(r3);
        int r5 = 0;
    L4:
        if (r5 >= r3) goto L6;
        writeFloat(r4[r5]);
        r5 = r5 + 1;
        goto L4
    L6:
        return;
    L7:
        writeInt(-1);
    }

    protected void writeIntArray(int[] r4) {
        if (r4 == null) goto L7;
        int r3 = r4.length;
        writeInt(r3);
        int r5 = 0;
    L4:
        if (r5 >= r3) goto L6;
        writeInt(r4[r5]);
        r5 = r5 + 1;
        goto L4
    L6:
        return;
    L7:
        writeInt(-1);
    }

    protected void writeLongArray(long[] r5) {
        if (r5 == null) goto L7;
        int r3 = r5.length;
        writeInt(r3);
        int r4 = 0;
    L4:
        if (r4 >= r3) goto L6;
        writeLong(r5[r4]);
        r4 = r4 + 1;
        goto L4
    L6:
        return;
    L7:
        writeInt(-1);
    }

    protected void writeVersionedParcelable(VersionedParcelable r3) {
        if (r3 != null) goto L5;
        writeString(null);
        return;
    L5:
        writeVersionedParcelableCreator(r3);
        VersionedParcel r4 = createSubParcel();
        writeToParcel(r3, r4);
        r4.closeField();
    }

    private Exception readException(int r3, String r4) {
        return createException(r3, r4);
    }
}
