package androidx.emoji2.text.flatbuffer;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class FlexBuffersBuilder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int BUILDER_FLAG_NONE = 0;
    public static final int BUILDER_FLAG_SHARE_ALL = 7;
    public static final int BUILDER_FLAG_SHARE_KEYS = 1;
    public static final int BUILDER_FLAG_SHARE_KEYS_AND_STRINGS = 3;
    public static final int BUILDER_FLAG_SHARE_KEY_VECTORS = 4;
    public static final int BUILDER_FLAG_SHARE_STRINGS = 2;
    private static final int WIDTH_16 = 1;
    private static final int WIDTH_32 = 2;
    private static final int WIDTH_64 = 3;
    private static final int WIDTH_8 = 0;
    private final ReadWriteBuf bb;
    private boolean finished;
    private final int flags;
    private Comparator<Value> keyComparator;
    private final HashMap<String, Integer> keyPool;
    private final ArrayList<Value> stack;
    private final HashMap<String, Integer> stringPool;

    private static class Value {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        final double dValue;
        long iValue;
        int key;
        final int minBitWidth;
        final int type;

        static {
        }

        Value(int r3, int r4, int r5, long r6) {
            this.key = r3;
            this.type = r4;
            this.minBitWidth = r5;
            this.iValue = r6;
            this.dValue = Double.MIN_VALUE;
        }

        static /* synthetic */ int access$100(int r3, int r4) {
            return paddingBytes(r3, r4);
        }

        static /* synthetic */ int access$200(Value r3, int r4, int r5) {
            return r3.elemWidth(r4, r5);
        }

        static /* synthetic */ byte access$300(Value r3) {
            return r3.storedPackedType();
        }

        static /* synthetic */ byte access$400(Value r3, int r4) {
            return r3.storedPackedType(r4);
        }

        static /* synthetic */ int access$500(int r3, int r4, long r5, int r6, int r7) {
            return elemWidth(r3, r4, r5, r6, r7);
        }

        static Value blob(int r6, int r7, int r8, int r9) {
            return new Value(r6, r8, r9, r7);
        }

        static Value bool(int r6, boolean r7) {
            if (r7 == false) goto L6;
            long r3 = 1;
        L8:
            return new Value(r6, 26, 0, r3);
        L6:
            r3 = 0;
            goto L8
        }

        private int elemWidth(int r7, int r8) {
            return elemWidth(this.type, this.minBitWidth, this.iValue, r7, r8);
        }

        static Value float32(int r6, float r7) {
            return new Value(r6, 3, 2, r7);
        }

        static Value float64(int r6, double r7) {
            return new Value(r6, 3, 3, r7);
        }

        static Value int16(int r6, int r7) {
            return new Value(r6, 1, 1, r7);
        }

        static Value int32(int r6, int r7) {
            return new Value(r6, 1, 2, r7);
        }

        static Value int64(int r6, long r7) {
            return new Value(r6, 1, 3, r7);
        }

        static Value int8(int r6, int r7) {
            return new Value(r6, 1, 0, r7);
        }

        private static byte packedType(int r3, int r4) {
            return (byte) (r3 | (r4 << 2));
        }

        private static int paddingBytes(int r3, int r4) {
            return ((~r3) + 1) & (r4 - 1);
        }

        private byte storedPackedType() {
            return storedPackedType(0);
        }

        private int storedWidth(int r3) {
            if (FlexBuffers.isTypeInline(this.type) == false) goto L7;
            return Math.max(this.minBitWidth, r3);
        L7:
            return this.minBitWidth;
        }

        static Value uInt16(int r6, int r7) {
            return new Value(r6, 2, 1, r7);
        }

        static Value uInt32(int r6, int r7) {
            return new Value(r6, 2, 2, r7);
        }

        static Value uInt64(int r6, long r7) {
            return new Value(r6, 2, 3, r7);
        }

        static Value uInt8(int r6, int r7) {
            return new Value(r6, 2, 0, r7);
        }

        private static int elemWidth(int r4, int r5, long r6, int r8, int r9) {
            if (FlexBuffers.isTypeInline(r4) == false) goto L5;
            return r5;
        L5:
            int r7 = 1;
        L7:
            if (r7 > 32) goto L12;
            int r10 = FlexBuffersBuilder.widthUInBits((int) (((long) ((paddingBytes(r8, r7) + r8) + (r9 * r7))) - r6));
            if ((1 << r10) == r7) goto L10;
            r7 = r7 * 2;
            goto L7
        L10:
            return r10;
        L12:
            return 3;
        }

        private byte storedPackedType(int r3) {
            return packedType(storedWidth(r3), this.type);
        }

        Value(int r3, int r4, int r5, double r6) {
            this.key = r3;
            this.type = r4;
            this.minBitWidth = r5;
            this.dValue = r6;
            this.iValue = Long.MIN_VALUE;
        }
    }

    static {
    }

    public FlexBuffersBuilder(int r3) {
        this(new ArrayReadWriteBuf(r3), 1);
    }

    static /* synthetic */ ReadWriteBuf access$000(FlexBuffersBuilder r3) {
        return r3.bb;
    }

    private int align(int r4) {
        int r5 = 1 << r4;
        int r3 = Value.access$100(this.bb.writePosition(), r5);
    L3:
        int r6 = r3 - 1;
        if (r3 == 0) goto L6;
        this.bb.put((byte) 0);
        r3 = r6;
        goto L3
    L6:
        return r5;
    }

    private Value createKeyVector(int r14, int r15) {
        long r3 = r15;
        int r6 = Math.max(0, widthUInBits(r3));
        int r16 = r14;
    L4:
        if (r16 >= this.stack.size()) goto L6;
        int r12 = r16 + 1;
        r6 = Math.max(r6, Value.access$500(4, 0, this.stack.get(r16).key, this.bb.writePosition(), r12));
        r16 = r12;
        goto L4
    L6:
        int r17 = align(r6);
        writeInt(r3, r17);
        int r4 = this.bb.writePosition();
    L8:
        if (r14 >= this.stack.size()) goto L11;
        int r5 = this.stack.get(r14).key;
        writeOffset(this.stack.get(r14).key, r17);
        r14 = r14 + 1;
        goto L8
    L11:
        return new Value(-1, FlexBuffers.toTypedVector(4, 0), r6, r4);
    }

    private Value createVector(int r15, int r16, int r17, boolean r18, boolean r19, Value r20) {
        int r3 = r17;
        long r4 = r3;
        int r5 = Math.max(0, widthUInBits(r4));
        if (r20 == null) goto L5;
        r5 = Math.max(r5, Value.access$200(r20, this.bb.writePosition(), 0));
        int r6 = 3;
    L6:
        int r7 = 4;
        int r11 = r5;
        int r8 = r16;
    L8:
        if (r8 >= this.stack.size()) goto L18;
        r11 = Math.max(r11, Value.access$200(this.stack.get(r8), this.bb.writePosition(), r8 + r6));
        if (r18 == false) goto L17;
        if (r8 != r16) goto L17;
        r7 = this.stack.get(r8).type;
        if (FlexBuffers.isTypedVectorElementType(r7) == true) goto L17;
        throw new FlexBuffers.FlexBufferException("TypedVector does not support this element type");
    L17:
        r8 = r8 + 1;
        goto L8
    L18:
        int r9 = r16;
        int r10 = align(r11);
        if (r20 == null) goto L21;
        writeOffset(r20.iValue, r10);
        writeInt(1 << r20.minBitWidth, r10);
    L21:
        if (r19 == true) goto L23;
        writeInt(r4, r10);
    L23:
        int r12 = this.bb.writePosition();
        int r13 = r9;
    L25:
        if (r13 >= this.stack.size()) goto L27;
        writeAny(this.stack.get(r13), r10);
        r13 = r13 + 1;
        goto L25
    L27:
        if (r18 == true) goto L32;
    L29:
        if (r9 >= this.stack.size()) goto L32;
        this.bb.put(Value.access$400(this.stack.get(r9), r11));
        r9 = r9 + 1;
    L32:
        if (r20 == null) goto L35;
        int r14 = 9;
    L42:
        return new Value(r15, r14, r11, r12);
    L35:
        if (r18 == false) goto L40;
        if (r19 == true) goto L39;
        r3 = 0;
    L39:
        r14 = FlexBuffers.toTypedVector(r7, r3);
        goto L42
    L40:
        r14 = 10;
        goto L42
    L5:
        r6 = 1;
        goto L6
    }

    private int putKey(String r6) {
        if (r6 != null) goto L5;
        return -1;
    L5:
        int r3 = this.bb.writePosition();
        if ((this.flags & 1) == 0) goto L13;
        Integer r4 = this.keyPool.get(r6);
        if (r4 != null) goto L12;
        byte[] r5 = r6.getBytes(StandardCharsets.UTF_8);
        this.bb.put(r5, 0, r5.length);
        this.bb.put((byte) 0);
        this.keyPool.put(r6, Integer.valueOf(r3));
        return r3;
    L12:
        return r4.intValue();
    L13:
        byte[] r7 = r6.getBytes(StandardCharsets.UTF_8);
        this.bb.put(r7, 0, r7.length);
        this.bb.put((byte) 0);
        this.keyPool.put(r6, Integer.valueOf(r3));
        return r3;
    }

    static int widthUInBits(long r3) {
        if (r3 > FlexBuffers.Unsigned.byteToUnsignedInt((byte) -1)) goto L7;
        return 0;
    L7:
        if (r3 > FlexBuffers.Unsigned.shortToUnsignedInt(-1)) goto L11;
        return 1;
    L11:
        if (r3 > FlexBuffers.Unsigned.intToUnsignedLong(-1)) goto L14;
        return 2;
    L14:
        return 3;
    }

    private void writeAny(Value r3, int r4) {
        int r5 = r3.type;
        if (r5 != 0) goto L5;
    L16:
        writeInt(r3.iValue, r4);
        return;
    L5:
        if (r5 == 1) goto L16;
        if (r5 == 2) goto L16;
        if (r5 != 3) goto L11;
        writeDouble(r3.dValue, r4);
        return;
    L11:
        if (r5 == 26) goto L16;
        writeOffset(r3.iValue, r4);
    }

    private Value writeBlob(int r6, byte[] r7, int r8, boolean r9) {
        int r3 = widthUInBits(r7.length);
        writeInt(r7.length, align(r3));
        int r4 = this.bb.writePosition();
        this.bb.put(r7, 0, r7.length);
        if (r9 == false) goto L6;
        this.bb.put((byte) 0);
    L6:
        return Value.blob(r6, r4, r8, r3);
    }

    private void writeDouble(double r3, int r4) {
        if (r4 != 4) goto L7;
        this.bb.putFloat((float) r3);
        return;
    L7:
        if (r4 != 8) goto L10;
        this.bb.putDouble(r3);
        return;
    }

    private void writeInt(long r3, int r4) {
        if (r4 != 1) goto L5;
        this.bb.put((byte) r3);
        return;
    L5:
        if (r4 != 2) goto L7;
        this.bb.putShort((short) r3);
        return;
    L7:
        if (r4 != 4) goto L9;
        this.bb.putInt((int) r3);
        return;
    L9:
        if (r4 == 8) goto L11;
        return;
    L11:
        this.bb.putLong(r3);
    }

    private void writeOffset(long r3, int r5) {
        writeInt((int) (((long) this.bb.writePosition()) - r3), r5);
    }

    private Value writeString(int r3, String r4) {
        return writeBlob(r3, r4.getBytes(StandardCharsets.UTF_8), 5, true);
    }

    public int endMap(String r8, int r9) {
        int r3 = putKey(r8);
        ArrayList<Value> r10 = this.stack;
        Collections.sort(r10.subList(r9, r10.size()), this.keyComparator);
        Value r11 = createVector(r3, r9, this.stack.size() - r9, false, false, createKeyVector(r9, this.stack.size() - r9));
    L4:
        if (this.stack.size() <= r9) goto L6;
        ArrayList<Value> r12 = this.stack;
        r12.remove(r12.size() - 1);
        goto L4
    L6:
        this.stack.add(r11);
        return (int) r11.iValue;
    }

    public int endVector(String r8, int r9, boolean r10, boolean r11) {
        Value r12 = createVector(putKey(r8), r9, this.stack.size() - r9, r10, r11, null);
    L4:
        if (this.stack.size() <= r9) goto L6;
        ArrayList<Value> r13 = this.stack;
        r13.remove(r13.size() - 1);
        goto L4
    L6:
        this.stack.add(r12);
        return (int) r12.iValue;
    }

    public ByteBuffer finish() {
        int r3 = align(Value.access$200(this.stack.get(0), this.bb.writePosition(), 0));
        writeAny(this.stack.get(0), r3);
        this.bb.put(Value.access$300(this.stack.get(0)));
        this.bb.put((byte) r3);
        this.finished = true;
        return ByteBuffer.wrap(this.bb.data(), 0, this.bb.writePosition());
    }

    public ReadWriteBuf getBuffer() {
        return this.bb;
    }

    public int putBlob(byte[] r3) {
        return putBlob(null, r3);
    }

    public void putBoolean(boolean r3) {
        putBoolean(null, r3);
    }

    public void putFloat(float r3) {
        putFloat(null, r3);
    }

    public void putInt(int r3) {
        putInt(null, r3);
    }

    public int putString(String r3) {
        return putString(null, r3);
    }

    public void putUInt(int r4) {
        putUInt(null, r4);
    }

    public void putUInt64(BigInteger r4) {
        putUInt64(null, r4.longValue());
    }

    public int startMap() {
        return this.stack.size();
    }

    public int startVector() {
        return this.stack.size();
    }

    public FlexBuffersBuilder() {
        this(256);
    }

    private void putUInt64(String r3, long r4) {
        this.stack.add(Value.uInt64(putKey(r3), r4));
    }

    public int putBlob(String r3, byte[] r4) {
        Value r5 = writeBlob(putKey(r3), r4, 25, false);
        this.stack.add(r5);
        return (int) r5.iValue;
    }

    public void putBoolean(String r3, boolean r4) {
        this.stack.add(Value.bool(putKey(r3), r4));
    }

    public void putFloat(String r3, float r4) {
        this.stack.add(Value.float32(putKey(r3), r4));
    }

    public void putInt(String r3, int r4) {
        putInt(r3, r4);
    }

    public int putString(String r5, String r6) {
        int r7 = putKey(r5);
        if ((this.flags & 2) == 0) goto L10;
        Integer r3 = this.stringPool.get(r6);
        if (r3 != null) goto L8;
        Value r8 = writeString(r7, r6);
        this.stringPool.put(r6, Integer.valueOf((int) r8.iValue));
        this.stack.add(r8);
        return (int) r8.iValue;
    L8:
        this.stack.add(Value.blob(r7, r3.intValue(), 5, widthUInBits(r6.length())));
        return r3.intValue();
    L10:
        Value r9 = writeString(r7, r6);
        this.stack.add(r9);
        return (int) r9.iValue;
    }

    public void putUInt(long r3) {
        putUInt(null, r3);
    }

    @Deprecated
    public FlexBuffersBuilder(ByteBuffer r3, int r4) {
        this(new ArrayReadWriteBuf(r3.array()), r4);
    }

    private void putUInt(String r3, long r4) {
        int r5 = putKey(r3);
        int r6 = widthUInBits(r4);
        if (r6 != 0) goto L6;
        Value r7 = Value.uInt8(r5, (int) r4);
    L12:
        this.stack.add(r7);
        return;
    L6:
        if (r6 != 1) goto L9;
        r7 = Value.uInt16(r5, (int) r4);
        goto L12
    L9:
        if (r6 != 2) goto L11;
        r7 = Value.uInt32(r5, (int) r4);
        goto L12
    L11:
        r7 = Value.uInt64(r5, r4);
        goto L12
    }

    public void putFloat(double r3) {
        putFloat(null, r3);
    }

    public void putInt(String r3, long r4) {
        int r5 = putKey(r3);
        if ((-128) > r4) goto L9;
        if (r4 > 127) goto L9;
        this.stack.add(Value.int8(r5, (int) r4));
        return;
    L9:
        if ((-32768) > r4) goto L15;
        if (r4 > 32767) goto L15;
        this.stack.add(Value.int16(r5, (int) r4));
        return;
    L15:
        if ((-2147483648L) <= r4) goto L17;
    L20:
        this.stack.add(Value.int64(r5, r4));
        return;
    L17:
        if (r4 > 2147483647L) goto L20;
        this.stack.add(Value.int32(r5, (int) r4));
    }

    public FlexBuffersBuilder(ReadWriteBuf r3, int r4) {
        this.stack = new ArrayList();
        this.keyPool = new HashMap();
        this.stringPool = new HashMap();
        this.finished = false;
        this.keyComparator = new AnonymousClass1(this);
        this.bb = r3;
        this.flags = r4;
    }

    public void putFloat(String r3, double r4) {
        this.stack.add(Value.float64(putKey(r3), r4));
    }

    public void putInt(long r3) {
        putInt(null, r3);
    }

    public FlexBuffersBuilder(ByteBuffer r3) {
        this(r3, 1);
    }
}
