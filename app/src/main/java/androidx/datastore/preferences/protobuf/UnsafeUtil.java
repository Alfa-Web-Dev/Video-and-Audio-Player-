package androidx.datastore.preferences.protobuf;

import com.facebook.appevents.integrity.IntegrityManager;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class UnsafeUtil {
    private static final long BOOLEAN_ARRAY_BASE_OFFSET = 0;
    private static final long BOOLEAN_ARRAY_INDEX_SCALE = 0;
    private static final long BUFFER_ADDRESS_OFFSET = 0;
    private static final int BYTE_ARRAY_ALIGNMENT = 0;
    static final long BYTE_ARRAY_BASE_OFFSET = 0;
    private static final long DOUBLE_ARRAY_BASE_OFFSET = 0;
    private static final long DOUBLE_ARRAY_INDEX_SCALE = 0;
    private static final long FLOAT_ARRAY_BASE_OFFSET = 0;
    private static final long FLOAT_ARRAY_INDEX_SCALE = 0;
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS = false;
    private static final boolean HAS_UNSAFE_BYTEBUFFER_OPERATIONS = false;
    private static final long INT_ARRAY_BASE_OFFSET = 0;
    private static final long INT_ARRAY_INDEX_SCALE = 0;
    private static final boolean IS_ANDROID_32 = false;
    private static final boolean IS_ANDROID_64 = false;
    static final boolean IS_BIG_ENDIAN = false;
    private static final long LONG_ARRAY_BASE_OFFSET = 0;
    private static final long LONG_ARRAY_INDEX_SCALE = 0;
    private static final MemoryAccessor MEMORY_ACCESSOR = null;
    private static final Class<?> MEMORY_CLASS = null;
    private static final long OBJECT_ARRAY_BASE_OFFSET = 0;
    private static final long OBJECT_ARRAY_INDEX_SCALE = 0;
    private static final int STRIDE = 8;
    private static final int STRIDE_ALIGNMENT_MASK = 7;
    private static final Unsafe UNSAFE = null;

    private static final class Android32MemoryAccessor extends MemoryAccessor {
        private static final long SMALL_ADDRESS_MASK = -1;

        Android32MemoryAccessor(Unsafe r3) {
            super(r3);
        }

        private static int smallAddress(long r3) {
            return (int) r3;
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(long r3, byte[] r4, long r5, long r6) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public boolean getBoolean(Object r3, long r4) {
            if (UnsafeUtil.IS_BIG_ENDIAN == false) goto L7;
            return UnsafeUtil.access$600(r3, r4);
        L7:
            return UnsafeUtil.access$700(r3, r4);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(Object r3, long r4) {
            if (UnsafeUtil.IS_BIG_ENDIAN == false) goto L7;
            return UnsafeUtil.access$200(r3, r4);
        L7:
            return UnsafeUtil.access$300(r3, r4);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public double getDouble(Object r3, long r4) {
            return Double.longBitsToDouble(getLong(r3, r4));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public float getFloat(Object r3, long r4) {
            return Float.intBitsToFloat(getInt(r3, r4));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public int getInt(long r3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public long getLong(long r3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public Object getStaticObject(java.lang.reflect.Field r3) {
            return r3.get(null);
        L5:
            return null;
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putBoolean(Object r3, long r4, boolean r5) {
            if (UnsafeUtil.IS_BIG_ENDIAN == false) goto L6;
            UnsafeUtil.access$800(r3, r4, r5);
            return;
        L6:
            UnsafeUtil.access$900(r3, r4, r5);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(Object r3, long r4, byte r5) {
            if (UnsafeUtil.IS_BIG_ENDIAN == false) goto L6;
            UnsafeUtil.access$400(r3, r4, r5);
            return;
        L6:
            UnsafeUtil.access$500(r3, r4, r5);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putDouble(Object r7, long r8, double r10) {
            putLong(r7, r8, Double.doubleToLongBits(r10));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putFloat(Object r3, long r4, float r5) {
            putInt(r3, r4, Float.floatToIntBits(r5));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putInt(long r3, int r4) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putLong(long r3, long r4) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(byte[] r3, long r4, long r5, long r6) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(long r3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(long r3, byte r4) {
            throw new UnsupportedOperationException();
        }
    }

    private static final class Android64MemoryAccessor extends MemoryAccessor {
        Android64MemoryAccessor(Unsafe r3) {
            super(r3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(long r3, byte[] r4, long r5, long r6) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public boolean getBoolean(Object r3, long r4) {
            if (UnsafeUtil.IS_BIG_ENDIAN == false) goto L7;
            return UnsafeUtil.access$600(r3, r4);
        L7:
            return UnsafeUtil.access$700(r3, r4);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(Object r3, long r4) {
            if (UnsafeUtil.IS_BIG_ENDIAN == false) goto L7;
            return UnsafeUtil.access$200(r3, r4);
        L7:
            return UnsafeUtil.access$300(r3, r4);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public double getDouble(Object r3, long r4) {
            return Double.longBitsToDouble(getLong(r3, r4));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public float getFloat(Object r3, long r4) {
            return Float.intBitsToFloat(getInt(r3, r4));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public int getInt(long r3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public long getLong(long r3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public Object getStaticObject(java.lang.reflect.Field r3) {
            return r3.get(null);
        L5:
            return null;
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putBoolean(Object r3, long r4, boolean r5) {
            if (UnsafeUtil.IS_BIG_ENDIAN == false) goto L6;
            UnsafeUtil.access$800(r3, r4, r5);
            return;
        L6:
            UnsafeUtil.access$900(r3, r4, r5);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(Object r3, long r4, byte r5) {
            if (UnsafeUtil.IS_BIG_ENDIAN == false) goto L6;
            UnsafeUtil.access$400(r3, r4, r5);
            return;
        L6:
            UnsafeUtil.access$500(r3, r4, r5);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putDouble(Object r7, long r8, double r10) {
            putLong(r7, r8, Double.doubleToLongBits(r10));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putFloat(Object r3, long r4, float r5) {
            putInt(r3, r4, Float.floatToIntBits(r5));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putInt(long r3, int r4) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putLong(long r3, long r4) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(byte[] r3, long r4, long r5, long r6) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(long r3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(long r3, byte r4) {
            throw new UnsupportedOperationException();
        }
    }

    private static final class JvmMemoryAccessor extends MemoryAccessor {
        JvmMemoryAccessor(Unsafe r3) {
            super(r3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(long r10, byte[] r12, long r13, long r15) {
            this.unsafe.copyMemory(null, r10, r12, UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + r13, r15);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public boolean getBoolean(Object r3, long r4) {
            return this.unsafe.getBoolean(r3, r4);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(Object r3, long r4) {
            return this.unsafe.getByte(r3, r4);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public double getDouble(Object r3, long r4) {
            return this.unsafe.getDouble(r3, r4);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public float getFloat(Object r3, long r4) {
            return this.unsafe.getFloat(r3, r4);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public int getInt(long r3) {
            return this.unsafe.getInt(r3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public long getLong(long r3) {
            return this.unsafe.getLong(r3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public Object getStaticObject(java.lang.reflect.Field r4) {
            return getObject(this.unsafe.staticFieldBase(r4), this.unsafe.staticFieldOffset(r4));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putBoolean(Object r3, long r4, boolean r5) {
            this.unsafe.putBoolean(r3, r4, r5);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(Object r3, long r4, byte r5) {
            this.unsafe.putByte(r3, r4, r5);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putDouble(Object r7, long r8, double r10) {
            this.unsafe.putDouble(r7, r8, r10);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putFloat(Object r3, long r4, float r5) {
            this.unsafe.putFloat(r3, r4, r5);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putInt(long r3, int r4) {
            this.unsafe.putInt(r3, r4);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putLong(long r3, long r4) {
            this.unsafe.putLong(r3, r4);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeArrayOperations() {
            if (super.supportsUnsafeArrayOperations() == true) goto L11;
            return false;
        L11:
            Class<?> r3 = this.unsafe.getClass();     // Catch: Throwable -> L8
            Class r4 = Long.TYPE;     // Catch: Throwable -> L8
            r3.getMethod("getByte", new Class[]{Object.class, r4});     // Catch: Throwable -> L8
            r3.getMethod("putByte", new Class[]{Object.class, r4, Byte.TYPE});     // Catch: Throwable -> L8
            r3.getMethod("getBoolean", new Class[]{Object.class, r4});     // Catch: Throwable -> L8
            r3.getMethod("putBoolean", new Class[]{Object.class, r4, Boolean.TYPE});     // Catch: Throwable -> L8
            r3.getMethod("getFloat", new Class[]{Object.class, r4});     // Catch: Throwable -> L8
            r3.getMethod("putFloat", new Class[]{Object.class, r4, Float.TYPE});     // Catch: Throwable -> L8
            r3.getMethod("getDouble", new Class[]{Object.class, r4});     // Catch: Throwable -> L8
            r3.getMethod("putDouble", new Class[]{Object.class, r4, Double.TYPE});     // Catch: Throwable -> L8
            return true;
        L8:
            th = move-exception;
            UnsafeUtil.access$000(th);
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeByteBufferOperations() {
            if (super.supportsUnsafeByteBufferOperations() == true) goto L11;
            return false;
        L11:
            Class<?> r3 = this.unsafe.getClass();     // Catch: Throwable -> L8
            Class r5 = Long.TYPE;     // Catch: Throwable -> L8
            r3.getMethod("getByte", new Class[]{r5});     // Catch: Throwable -> L8
            r3.getMethod("putByte", new Class[]{r5, Byte.TYPE});     // Catch: Throwable -> L8
            r3.getMethod("getInt", new Class[]{r5});     // Catch: Throwable -> L8
            r3.getMethod("putInt", new Class[]{r5, Integer.TYPE});     // Catch: Throwable -> L8
            r3.getMethod("getLong", new Class[]{r5});     // Catch: Throwable -> L8
            r3.getMethod("putLong", new Class[]{r5, r5});     // Catch: Throwable -> L8
            r3.getMethod("copyMemory", new Class[]{r5, r5, r5});     // Catch: Throwable -> L8
            r3.getMethod("copyMemory", new Class[]{Object.class, r5, Object.class, r5, r5});     // Catch: Throwable -> L8
            return true;
        L8:
            th = move-exception;
            UnsafeUtil.access$000(th);
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(byte[] r10, long r11, long r13, long r15) {
            this.unsafe.copyMemory(r10, UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + r11, null, r13, r15);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(long r3) {
            return this.unsafe.getByte(r3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(long r3, byte r4) {
            this.unsafe.putByte(r3, r4);
        }
    }

    private static abstract class MemoryAccessor {
        Unsafe unsafe;

        MemoryAccessor(Unsafe r3) {
            this.unsafe = r3;
        }

        public final int arrayBaseOffset(Class<?> r3) {
            return this.unsafe.arrayBaseOffset(r3);
        }

        public final int arrayIndexScale(Class<?> r3) {
            return this.unsafe.arrayIndexScale(r3);
        }

        public abstract void copyMemory(long r3, byte[] r4, long r5, long r6);

        public abstract void copyMemory(byte[] r3, long r4, long r5, long r6);

        public abstract boolean getBoolean(Object r3, long r4);

        public abstract byte getByte(long r3);

        public abstract byte getByte(Object r3, long r4);

        public abstract double getDouble(Object r3, long r4);

        public abstract float getFloat(Object r3, long r4);

        public abstract int getInt(long r3);

        public final int getInt(Object r3, long r4) {
            return this.unsafe.getInt(r3, r4);
        }

        public abstract long getLong(long r3);

        public final long getLong(Object r3, long r4) {
            return this.unsafe.getLong(r3, r4);
        }

        public final Object getObject(Object r3, long r4) {
            return this.unsafe.getObject(r3, r4);
        }

        public abstract Object getStaticObject(java.lang.reflect.Field r3);

        public final long objectFieldOffset(java.lang.reflect.Field r3) {
            return this.unsafe.objectFieldOffset(r3);
        }

        public abstract void putBoolean(Object r3, long r4, boolean r5);

        public abstract void putByte(long r3, byte r4);

        public abstract void putByte(Object r3, long r4, byte r5);

        public abstract void putDouble(Object r3, long r4, double r5);

        public abstract void putFloat(Object r3, long r4, float r5);

        public abstract void putInt(long r3, int r4);

        public final void putInt(Object r3, long r4, int r5) {
            this.unsafe.putInt(r3, r4, r5);
        }

        public abstract void putLong(long r3, long r4);

        public final void putLong(Object r7, long r8, long r10) {
            this.unsafe.putLong(r7, r8, r10);
        }

        public final void putObject(Object r3, long r4, Object r5) {
            this.unsafe.putObject(r3, r4, r5);
        }

        public boolean supportsUnsafeArrayOperations() {
            Unsafe r3 = this.unsafe;
            if (r3 != null) goto L11;
            return false;
        L11:
            Class<?> r4 = r3.getClass();     // Catch: Throwable -> L8
            r4.getMethod("objectFieldOffset", new Class[]{java.lang.reflect.Field.class});     // Catch: Throwable -> L8
            r4.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L8
            r4.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L8
            Class r5 = Long.TYPE;     // Catch: Throwable -> L8
            r4.getMethod("getInt", new Class[]{Object.class, r5});     // Catch: Throwable -> L8
            r4.getMethod("putInt", new Class[]{Object.class, r5, Integer.TYPE});     // Catch: Throwable -> L8
            r4.getMethod("getLong", new Class[]{Object.class, r5});     // Catch: Throwable -> L8
            r4.getMethod("putLong", new Class[]{Object.class, r5, r5});     // Catch: Throwable -> L8
            r4.getMethod("getObject", new Class[]{Object.class, r5});     // Catch: Throwable -> L8
            r4.getMethod("putObject", new Class[]{Object.class, r5, Object.class});     // Catch: Throwable -> L8
            return true;
        L8:
            th = move-exception;
            UnsafeUtil.access$000(th);
            return false;
        }

        public boolean supportsUnsafeByteBufferOperations() {
            Unsafe r3 = this.unsafe;
            if (r3 != null) goto L13;
            return false;
        L13:
            Class<?> r4 = r3.getClass();     // Catch: Throwable -> L10
            r4.getMethod("objectFieldOffset", new Class[]{java.lang.reflect.Field.class});     // Catch: Throwable -> L10
            r4.getMethod("getLong", new Class[]{Object.class, Long.TYPE});     // Catch: Throwable -> L10
            if (UnsafeUtil.access$100() != null) goto L8;
            return false;
        L8:
            return true;
        L10:
            th = move-exception;
            UnsafeUtil.access$000(th);
            return false;
        }
    }

    static {
        UNSAFE = getUnsafe();
        MEMORY_CLASS = Android.getMemoryClass();
        IS_ANDROID_64 = determineAndroidSupportByAddressSize(Long.TYPE);
        IS_ANDROID_32 = determineAndroidSupportByAddressSize(Integer.TYPE);
        MEMORY_ACCESSOR = getMemoryAccessor();
        HAS_UNSAFE_BYTEBUFFER_OPERATIONS = supportsUnsafeByteBufferOperations();
        HAS_UNSAFE_ARRAY_OPERATIONS = supportsUnsafeArrayOperations();
        long r3 = arrayBaseOffset(byte[].class);
        BYTE_ARRAY_BASE_OFFSET = r3;
        BOOLEAN_ARRAY_BASE_OFFSET = arrayBaseOffset(boolean[].class);
        BOOLEAN_ARRAY_INDEX_SCALE = arrayIndexScale(boolean[].class);
        INT_ARRAY_BASE_OFFSET = arrayBaseOffset(int[].class);
        INT_ARRAY_INDEX_SCALE = arrayIndexScale(int[].class);
        LONG_ARRAY_BASE_OFFSET = arrayBaseOffset(long[].class);
        LONG_ARRAY_INDEX_SCALE = arrayIndexScale(long[].class);
        FLOAT_ARRAY_BASE_OFFSET = arrayBaseOffset(float[].class);
        FLOAT_ARRAY_INDEX_SCALE = arrayIndexScale(float[].class);
        DOUBLE_ARRAY_BASE_OFFSET = arrayBaseOffset(double[].class);
        DOUBLE_ARRAY_INDEX_SCALE = arrayIndexScale(double[].class);
        OBJECT_ARRAY_BASE_OFFSET = arrayBaseOffset(Object[].class);
        OBJECT_ARRAY_INDEX_SCALE = arrayIndexScale(Object[].class);
        BUFFER_ADDRESS_OFFSET = fieldOffset(bufferAddressField());
        BYTE_ARRAY_ALIGNMENT = (int) (r3 & 7);
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) goto L5;
        boolean r4 = true;
    L6:
        IS_BIG_ENDIAN = r4;
        return;
    L5:
        r4 = false;
        goto L6
    }

    private UnsafeUtil() {
    }

    static /* synthetic */ void access$000(Throwable r3) {
        logMissingMethod(r3);
    }

    static /* synthetic */ java.lang.reflect.Field access$100() {
        return bufferAddressField();
    }

    static /* synthetic */ byte access$200(Object r3, long r4) {
        return getByteBigEndian(r3, r4);
    }

    static /* synthetic */ byte access$300(Object r3, long r4) {
        return getByteLittleEndian(r3, r4);
    }

    static /* synthetic */ void access$400(Object r3, long r4, byte r5) {
        putByteBigEndian(r3, r4, r5);
    }

    static /* synthetic */ void access$500(Object r3, long r4, byte r5) {
        putByteLittleEndian(r3, r4, r5);
    }

    static /* synthetic */ boolean access$600(Object r3, long r4) {
        return getBooleanBigEndian(r3, r4);
    }

    static /* synthetic */ boolean access$700(Object r3, long r4) {
        return getBooleanLittleEndian(r3, r4);
    }

    static /* synthetic */ void access$800(Object r3, long r4, boolean r5) {
        putBooleanBigEndian(r3, r4, r5);
    }

    static /* synthetic */ void access$900(Object r3, long r4, boolean r5) {
        putBooleanLittleEndian(r3, r4, r5);
    }

    static long addressOffset(ByteBuffer r3) {
        return MEMORY_ACCESSOR.getLong(r3, BUFFER_ADDRESS_OFFSET);
    }

    static <T> T allocateInstance(Class<T> r3) {
        return (T) UNSAFE.allocateInstance(r3);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    private static int arrayBaseOffset(Class<?> r3) {
        if (HAS_UNSAFE_ARRAY_OPERATIONS == true) goto L5;
        return -1;
    L5:
        return MEMORY_ACCESSOR.arrayBaseOffset(r3);
    }

    private static int arrayIndexScale(Class<?> r3) {
        if (HAS_UNSAFE_ARRAY_OPERATIONS == true) goto L5;
        return -1;
    L5:
        return MEMORY_ACCESSOR.arrayIndexScale(r3);
    }

    private static java.lang.reflect.Field bufferAddressField() {
        if (Android.isOnAndroidDevice() == false) goto L7;
        java.lang.reflect.Field r3 = field(Buffer.class, "effectiveDirectAddress");
        if (r3 == null) goto L7;
        return r3;
    L7:
        java.lang.reflect.Field r4 = field(Buffer.class, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        if (r4 != null) goto L10;
        return null;
    L10:
        if (r4.getType() != Long.TYPE) goto L14;
        return r4;
    L14:
        return null;
    }

    static void copyMemory(byte[] r8, long r9, long r11, long r13) {
        MEMORY_ACCESSOR.copyMemory(r8, r9, r11, r13);
    }

    static boolean determineAndroidSupportByAddressSize(Class<?> r7) {
        if (Android.isOnAndroidDevice() == true) goto L9;
        return false;
    L9:
        Class<?> r3 = MEMORY_CLASS;     // Catch: Throwable -> L8
        Class r4 = Boolean.TYPE;     // Catch: Throwable -> L8
        r3.getMethod("peekLong", new Class[]{r7, r4});     // Catch: Throwable -> L8
        r3.getMethod("pokeLong", new Class[]{r7, Long.TYPE, r4});     // Catch: Throwable -> L8
        Class r5 = Integer.TYPE;     // Catch: Throwable -> L8
        r3.getMethod("pokeInt", new Class[]{r7, r5, r4});     // Catch: Throwable -> L8
        r3.getMethod("peekInt", new Class[]{r7, r4});     // Catch: Throwable -> L8
        r3.getMethod("pokeByte", new Class[]{r7, Byte.TYPE});     // Catch: Throwable -> L8
        r3.getMethod("peekByte", new Class[]{r7});     // Catch: Throwable -> L8
        r3.getMethod("pokeByteArray", new Class[]{r7, byte[].class, r5, r5});     // Catch: Throwable -> L8
        r3.getMethod("peekByteArray", new Class[]{r7, byte[].class, r5, r5});     // Catch: Throwable -> L8
        return true;
    L8:
        return false;
    }

    private static java.lang.reflect.Field field(Class<?> r3, String r4) {
        return r3.getDeclaredField(r4);
    L4:
        return null;
    }

    private static long fieldOffset(java.lang.reflect.Field r3) {
        if (r3 == null) goto L8;
        MemoryAccessor r4 = MEMORY_ACCESSOR;
        if (r4 != null) goto L7;
        return -1;
    L7:
        return r4.objectFieldOffset(r3);
    L8:
        return -1;
    }

    private static int firstDifferingByteIndexNativeEndian(long r3, long r4) {
        if (IS_BIG_ENDIAN == false) goto L5;
        int r5 = Long.numberOfLeadingZeros(r3 ^ r4);
    L7:
        return r5 >> 3;
    L5:
        r5 = Long.numberOfTrailingZeros(r3 ^ r4);
        goto L7
    }

    static boolean getBoolean(Object r3, long r4) {
        return MEMORY_ACCESSOR.getBoolean(r3, r4);
    }

    private static boolean getBooleanBigEndian(Object r3, long r4) {
        if (getByteBigEndian(r3, r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean getBooleanLittleEndian(Object r3, long r4) {
        if (getByteLittleEndian(r3, r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static byte getByte(Object r3, long r4) {
        return MEMORY_ACCESSOR.getByte(r3, r4);
    }

    private static byte getByteBigEndian(Object r3, long r4) {
        return (byte) ((getInt(r3, (-4) & r4) >>> ((int) (((~r4) & 3) << 3))) & 255);
    }

    private static byte getByteLittleEndian(Object r3, long r4) {
        return (byte) ((getInt(r3, (-4) & r4) >>> ((int) ((r4 & 3) << 3))) & 255);
    }

    static double getDouble(Object r3, long r4) {
        return MEMORY_ACCESSOR.getDouble(r3, r4);
    }

    static float getFloat(Object r3, long r4) {
        return MEMORY_ACCESSOR.getFloat(r3, r4);
    }

    static int getInt(Object r3, long r4) {
        return MEMORY_ACCESSOR.getInt(r3, r4);
    }

    static long getLong(Object r3, long r4) {
        return MEMORY_ACCESSOR.getLong(r3, r4);
    }

    private static MemoryAccessor getMemoryAccessor() {
        Unsafe r3 = UNSAFE;
        if (r3 != null) goto L6;
        return null;
    L6:
        if (Android.isOnAndroidDevice() == false) goto L16;
        if (IS_ANDROID_64 == false) goto L12;
        return new Android64MemoryAccessor(r3);
    L12:
        if (IS_ANDROID_32 == true) goto L14;
        return null;
    L14:
        return new Android32MemoryAccessor(r3);
    L16:
        return new JvmMemoryAccessor(r3);
    }

    static Object getObject(Object r3, long r4) {
        return MEMORY_ACCESSOR.getObject(r3, r4);
    }

    static Object getStaticObject(java.lang.reflect.Field r3) {
        return MEMORY_ACCESSOR.getStaticObject(r3);
    }

    static Unsafe getUnsafe() {
        return (Unsafe) AccessController.doPrivileged(new AnonymousClass1());
    L4:
        return null;
    }

    static boolean hasUnsafeArrayOperations() {
        return HAS_UNSAFE_ARRAY_OPERATIONS;
    }

    static boolean hasUnsafeByteBufferOperations() {
        return HAS_UNSAFE_BYTEBUFFER_OPERATIONS;
    }

    static boolean isAndroid64() {
        return IS_ANDROID_64;
    }

    private static void logMissingMethod(Throwable r4) {
        Logger.getLogger(UnsafeUtil.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + r4);
    }

    static int mismatch(byte[] r10, int r11, byte[] r12, int r13, int r14) {
        if (r11 < 0) goto L34;
        if (r13 < 0) goto L34;
        if (r14 < 0) goto L34;
        if ((r11 + r14) > r10.length) goto L34;
        if ((r13 + r14) > r12.length) goto L34;
        int r3 = 0;
        if (HAS_UNSAFE_ARRAY_OPERATIONS == false) goto L26;
        int r4 = (BYTE_ARRAY_ALIGNMENT + r11) & 7;
    L12:
        if (r3 >= r14) goto L19;
        if ((r4 & 7) == 0) goto L19;
        if (r10[r11 + r3] != r12[r13 + r3]) goto L17;
        r3 = r3 + 1;
        r4 = r4 + 1;
        goto L12
    L17:
        return r3;
    L19:
        int r5 = ((r14 - r3) & (-8)) + r3;
    L20:
        if (r3 >= r5) goto L26;
        long r6 = BYTE_ARRAY_BASE_OFFSET;
        long r7 = r3;
        long r8 = getLong(r10, (((long) r11) + r6) + r7);
        long r9 = getLong(r12, (r6 + ((long) r13)) + r7);
        if (r8 != r9) goto L24;
        r3 = r3 + 8;
        goto L20
    L24:
        return r3 + firstDifferingByteIndexNativeEndian(r8, r9);
    L26:
        if (r3 >= r14) goto L31;
        if (r10[r11 + r3] != r12[r13 + r3]) goto L29;
        r3 = r3 + 1;
        goto L26
    L29:
        return r3;
    L31:
        return -1;
    L34:
        throw new IndexOutOfBoundsException();
    }

    static long objectFieldOffset(java.lang.reflect.Field r3) {
        return MEMORY_ACCESSOR.objectFieldOffset(r3);
    }

    static void putBoolean(Object r3, long r4, boolean r5) {
        MEMORY_ACCESSOR.putBoolean(r3, r4, r5);
    }

    private static void putBooleanBigEndian(Object r3, long r4, boolean r5) {
        putByteBigEndian(r3, r4, r5 ? 1 : 0);
    }

    private static void putBooleanLittleEndian(Object r3, long r4, boolean r5) {
        putByteLittleEndian(r3, r4, r5 ? 1 : 0);
    }

    static void putByte(Object r3, long r4, byte r5) {
        MEMORY_ACCESSOR.putByte(r3, r4, r5);
    }

    private static void putByteBigEndian(Object r4, long r5, byte r7) {
        long r3 = (-4) & r5;
        int r6 = getInt(r4, r3);
        int r8 = ((~((int) r5)) & 3) << 3;
        int r9 = r6 & (~(255 << r8));
        putInt(r4, r3, ((255 & r7) << r8) | r9);
    }

    private static void putByteLittleEndian(Object r4, long r5, byte r7) {
        long r3 = (-4) & r5;
        int r6 = (((int) r5) & 3) << 3;
        int r8 = getInt(r4, r3) & (~(255 << r6));
        putInt(r4, r3, ((255 & r7) << r6) | r8);
    }

    static void putDouble(Object r6, long r7, double r9) {
        MEMORY_ACCESSOR.putDouble(r6, r7, r9);
    }

    static void putFloat(Object r3, long r4, float r5) {
        MEMORY_ACCESSOR.putFloat(r3, r4, r5);
    }

    static void putInt(Object r3, long r4, int r5) {
        MEMORY_ACCESSOR.putInt(r3, r4, r5);
    }

    static void putLong(Object r6, long r7, long r9) {
        MEMORY_ACCESSOR.putLong(r6, r7, r9);
    }

    static void putObject(Object r3, long r4, Object r5) {
        MEMORY_ACCESSOR.putObject(r3, r4, r5);
    }

    private static boolean supportsUnsafeArrayOperations() {
        MemoryAccessor r3 = MEMORY_ACCESSOR;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.supportsUnsafeArrayOperations();
    }

    private static boolean supportsUnsafeByteBufferOperations() {
        MemoryAccessor r3 = MEMORY_ACCESSOR;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.supportsUnsafeByteBufferOperations();
    }

    static void copyMemory(long r8, byte[] r10, long r11, long r13) {
        MEMORY_ACCESSOR.copyMemory(r8, r10, r11, r13);
    }

    static boolean getBoolean(boolean[] r5, long r6) {
        return MEMORY_ACCESSOR.getBoolean(r5, BOOLEAN_ARRAY_BASE_OFFSET + (r6 * BOOLEAN_ARRAY_INDEX_SCALE));
    }

    static byte getByte(byte[] r3, long r4) {
        return MEMORY_ACCESSOR.getByte(r3, BYTE_ARRAY_BASE_OFFSET + r4);
    }

    static double getDouble(double[] r5, long r6) {
        return MEMORY_ACCESSOR.getDouble(r5, DOUBLE_ARRAY_BASE_OFFSET + (r6 * DOUBLE_ARRAY_INDEX_SCALE));
    }

    static float getFloat(float[] r5, long r6) {
        return MEMORY_ACCESSOR.getFloat(r5, FLOAT_ARRAY_BASE_OFFSET + (r6 * FLOAT_ARRAY_INDEX_SCALE));
    }

    static int getInt(int[] r5, long r6) {
        return MEMORY_ACCESSOR.getInt(r5, INT_ARRAY_BASE_OFFSET + (r6 * INT_ARRAY_INDEX_SCALE));
    }

    static long getLong(long[] r5, long r6) {
        return MEMORY_ACCESSOR.getLong(r5, LONG_ARRAY_BASE_OFFSET + (r6 * LONG_ARRAY_INDEX_SCALE));
    }

    static Object getObject(Object[] r5, long r6) {
        return MEMORY_ACCESSOR.getObject(r5, OBJECT_ARRAY_BASE_OFFSET + (r6 * OBJECT_ARRAY_INDEX_SCALE));
    }

    static void putBoolean(boolean[] r5, long r6, boolean r8) {
        MEMORY_ACCESSOR.putBoolean(r5, BOOLEAN_ARRAY_BASE_OFFSET + (r6 * BOOLEAN_ARRAY_INDEX_SCALE), r8);
    }

    static void putByte(byte[] r3, long r4, byte r6) {
        MEMORY_ACCESSOR.putByte(r3, BYTE_ARRAY_BASE_OFFSET + r4, r6);
    }

    static void putDouble(double[] r6, long r7, double r9) {
        MEMORY_ACCESSOR.putDouble(r6, DOUBLE_ARRAY_BASE_OFFSET + (r7 * DOUBLE_ARRAY_INDEX_SCALE), r9);
    }

    static void putFloat(float[] r5, long r6, float r8) {
        MEMORY_ACCESSOR.putFloat(r5, FLOAT_ARRAY_BASE_OFFSET + (r6 * FLOAT_ARRAY_INDEX_SCALE), r8);
    }

    static void putInt(int[] r5, long r6, int r8) {
        MEMORY_ACCESSOR.putInt(r5, INT_ARRAY_BASE_OFFSET + (r6 * INT_ARRAY_INDEX_SCALE), r8);
    }

    static void putLong(long[] r6, long r7, long r9) {
        MEMORY_ACCESSOR.putLong(r6, LONG_ARRAY_BASE_OFFSET + (r7 * LONG_ARRAY_INDEX_SCALE), r9);
    }

    static void putObject(Object[] r5, long r6, Object r8) {
        MEMORY_ACCESSOR.putObject(r5, OBJECT_ARRAY_BASE_OFFSET + (r6 * OBJECT_ARRAY_INDEX_SCALE), r8);
    }

    static void copyMemory(byte[] r3, long r4, byte[] r5, long r6, long r7) {
        System.arraycopy(r3, (int) r4, r5, (int) r6, (int) r7);
    }

    static byte getByte(long r3) {
        return MEMORY_ACCESSOR.getByte(r3);
    }

    static int getInt(long r3) {
        return MEMORY_ACCESSOR.getInt(r3);
    }

    static long getLong(long r3) {
        return MEMORY_ACCESSOR.getLong(r3);
    }

    static void putByte(long r3, byte r4) {
        MEMORY_ACCESSOR.putByte(r3, r4);
    }

    static void putInt(long r3, int r4) {
        MEMORY_ACCESSOR.putInt(r3, r4);
    }

    static void putLong(long r3, long r4) {
        MEMORY_ACCESSOR.putLong(r3, r4);
    }
}
