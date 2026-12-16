package androidx.emoji2.text.flatbuffer;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class FlatBufferBuilder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    ByteBuffer bb;
    ByteBufferFactory bb_factory;
    boolean finished;
    boolean force_defaults;
    int minalign;
    boolean nested;
    int num_vtables;
    int object_start;
    int space;
    final Utf8 utf8;
    int vector_num_elems;
    int[] vtable;
    int vtable_in_use;
    int[] vtables;

    static class ByteBufferBackedInputStream extends InputStream {
        ByteBuffer buf;

        public ByteBufferBackedInputStream(ByteBuffer r3) {
            this.buf = r3;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            return this.buf.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        L5:
            return -1;
        }
    }

    public static abstract class ByteBufferFactory {
        public ByteBufferFactory() {
        }

        public abstract ByteBuffer newByteBuffer(int r3);

        public void releaseByteBuffer(ByteBuffer r3) {
        }
    }

    public static final class HeapByteBufferFactory extends ByteBufferFactory {
        public static final HeapByteBufferFactory INSTANCE = null;

        static {
            INSTANCE = new HeapByteBufferFactory();
        }

        public HeapByteBufferFactory() {
        }

        @Override // androidx.emoji2.text.flatbuffer.FlatBufferBuilder.ByteBufferFactory
        public ByteBuffer newByteBuffer(int r3) {
            return ByteBuffer.allocate(r3).order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    static {
    }

    public FlatBufferBuilder(int r3, ByteBufferFactory r4) {
        this(r3, r4, null, Utf8.getDefault());
    }

    @Deprecated
    private int dataStart() {
        finished();
        return this.space;
    }

    static ByteBuffer growByteBuffer(ByteBuffer r3, ByteBufferFactory r4) {
        int r5 = r3.capacity();
        if (((-1073741824) & r5) != 0) goto L10;
        if (r5 != 0) goto L6;
        int r6 = 1;
    L7:
        r3.position(0);
        ByteBuffer r7 = r4.newByteBuffer(r6);
        r7.position(r7.clear().capacity() - r5);
        r7.put(r3);
        return r7;
    L6:
        r6 = r5 << 1;
        goto L7
    L10:
        throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
    }

    public static boolean isFieldPresent(Table r3, int r4) {
        if (r3.__offset(r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void Nested(int r3) {
        if (r3 != offset()) goto L6;
        return;
    L6:
        throw new AssertionError("FlatBuffers: struct must be serialized inline.");
    }

    public void addBoolean(boolean r3) {
        prep(1, 0);
        putBoolean(r3);
    }

    public void addByte(byte r3) {
        prep(1, 0);
        putByte(r3);
    }

    public void addDouble(double r3) {
        prep(8, 0);
        putDouble(r3);
    }

    public void addFloat(float r3) {
        prep(4, 0);
        putFloat(r3);
    }

    public void addInt(int r3) {
        prep(4, 0);
        putInt(r3);
    }

    public void addLong(long r3) {
        prep(8, 0);
        putLong(r3);
    }

    public void addOffset(int r3) {
        prep(4, 0);
        putInt((offset() - r3) + 4);
    }

    public void addShort(short r3) {
        prep(2, 0);
        putShort(r3);
    }

    public void addStruct(int r3, int r4, int r5) {
        if (r4 == r5) goto L5;
        Nested(r4);
        slot(r3);
        return;
    }

    public void clear() {
        this.space = this.bb.capacity();
        this.bb.clear();
        this.minalign = 1;
    L3:
        int r3 = this.vtable_in_use;
        if (r3 <= 0) goto L6;
        int[] r4 = this.vtable;
        int r5 = r3 - 1;
        this.vtable_in_use = r5;
        r4[r5] = 0;
        goto L3
    L6:
        this.vtable_in_use = 0;
        this.nested = false;
        this.finished = false;
        this.object_start = 0;
        this.num_vtables = 0;
        this.vector_num_elems = 0;
    }

    public int createByteVector(byte[] r4) {
        int r3 = r4.length;
        startVector(1, r3, 1);
        ByteBuffer r5 = this.bb;
        int r6 = this.space - r3;
        this.space = r6;
        r5.position(r6);
        this.bb.put(r4);
        return endVector();
    }

    public <T extends Table> int createSortedVectorOfTables(T r3, int[] r4) {
        r3.sortTables(r4, this.bb);
        return createVectorOfTables(r4);
    }

    public int createString(CharSequence r4) {
        int r3 = this.utf8.encodedLength(r4);
        addByte((byte) 0);
        startVector(1, r3, 1);
        ByteBuffer r5 = this.bb;
        int r6 = this.space - r3;
        this.space = r6;
        r5.position(r6);
        this.utf8.encodeUtf8(r4, this.bb);
        return endVector();
    }

    public ByteBuffer createUnintializedVector(int r3, int r4, int r5) {
        int r6 = r3 * r4;
        startVector(r3, r4, r5);
        ByteBuffer r7 = this.bb;
        int r8 = this.space - r6;
        this.space = r8;
        r7.position(r8);
        ByteBuffer r9 = this.bb.slice().order(ByteOrder.LITTLE_ENDIAN);
        r9.limit(r6);
        return r9;
    }

    public int createVectorOfTables(int[] r3) {
        notNested();
        startVector(4, r3.length, 4);
        int r4 = r3.length - 1;
    L3:
        if (r4 < 0) goto L6;
        addOffset(r3[r4]);
        r4 = r4 - 1;
        goto L3
    L6:
        return endVector();
    }

    public ByteBuffer dataBuffer() {
        finished();
        return this.bb;
    }

    public int endTable() {
        if (this.vtable == null) goto L41;
        if (this.nested == false) goto L41;
        addInt(0);
        int r3 = offset();
        int r4 = this.vtable_in_use - 1;
    L7:
        if (r4 < 0) goto L11;
        if (this.vtable[r4] != 0) goto L11;
        r4 = r4 - 1;
    L11:
        int r5 = r4;
    L12:
        if (r5 < 0) goto L18;
        int r6 = this.vtable[r5];
        if (r6 == 0) goto L16;
        int r7 = r3 - r6;
    L17:
        addShort((short) r7);
        r5 = r5 - 1;
        goto L12
    L16:
        r7 = 0;
        goto L17
    L18:
        addShort((short) (r3 - this.object_start));
        addShort((short) ((r4 + 3) * 2));
        int r8 = 0;
    L20:
        if (r8 >= this.num_vtables) goto L31;
        int r9 = this.bb.capacity() - this.vtables[r8];
        int r10 = this.space;
        short r11 = this.bb.getShort(r9);
        if (r11 != this.bb.getShort(r10)) goto L30;
        int r12 = 2;
    L24:
        if (r12 >= r11) goto L29;
        if (this.bb.getShort(r9 + r12) != this.bb.getShort(r10 + r12)) goto L30;
        r12 = r12 + 2;
        goto L24
    L29:
        int r13 = this.vtables[r8];
    L32:
        if (r13 == 0) goto L34;
        int r14 = this.bb.capacity() - r3;
        this.space = r14;
        this.bb.putInt(r14, r13 - r3);
    L38:
        this.nested = false;
        return r3;
    L34:
        int r15 = this.num_vtables;
        int[] r16 = this.vtables;
        if (r15 != r16.length) goto L37;
        this.vtables = Arrays.copyOf(r16, r15 * 2);
    L37:
        int[] r17 = this.vtables;
        int r18 = this.num_vtables;
        this.num_vtables = r18 + 1;
        r17[r18] = offset();
        ByteBuffer r19 = this.bb;
        r19.putInt(r19.capacity() - r3, offset() - r3);
    L30:
        r8 = r8 + 1;
        goto L20
    L31:
        r13 = 0;
    L41:
        throw new AssertionError("FlatBuffers: endTable called without startTable");
    }

    public int endVector() {
        if (this.nested == false) goto L7;
        this.nested = false;
        putInt(this.vector_num_elems);
        return offset();
    L7:
        throw new AssertionError("FlatBuffers: endVector called without startVector");
    }

    protected void finish(int r4, boolean r5) {
        int r3 = this.minalign;
        if (r5 == false) goto L5;
        int r6 = 4;
    L6:
        prep(r3, r6 + 4);
        addOffset(r4);
        if (r5 == false) goto L9;
        addInt(this.bb.capacity() - this.space);
    L9:
        this.bb.position(this.space);
        this.finished = true;
        return;
    L5:
        r6 = 0;
        goto L6
    }

    public void finishSizePrefixed(int r3) {
        finish(r3, true);
    }

    public void finished() {
        if (this.finished == false) goto L6;
        return;
    L6:
        throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
    }

    public FlatBufferBuilder forceDefaults(boolean r3) {
        this.force_defaults = r3;
        return this;
    }

    public FlatBufferBuilder init(ByteBuffer r3, ByteBufferFactory r4) {
        this.bb_factory = r4;
        this.bb = r3;
        r3.clear();
        this.bb.order(ByteOrder.LITTLE_ENDIAN);
        this.minalign = 1;
        this.space = this.bb.capacity();
        this.vtable_in_use = 0;
        this.nested = false;
        this.finished = false;
        this.object_start = 0;
        this.num_vtables = 0;
        this.vector_num_elems = 0;
        return this;
    }

    public void notNested() {
        if (this.nested == true) goto L6;
        return;
    L6:
        throw new AssertionError("FlatBuffers: object serialization must not be nested.");
    }

    public int offset() {
        return this.bb.capacity() - this.space;
    }

    public void pad(int r5) {
        int r3 = 0;
    L3:
        if (r3 >= r5) goto L5;
        ByteBuffer r4 = this.bb;
        int r6 = this.space - 1;
        this.space = r6;
        r4.put(r6, (byte) 0);
        r3 = r3 + 1;
        goto L3
    }

    public void prep(int r5, int r6) {
        if (r5 <= this.minalign) goto L5;
        this.minalign = r5;
    L5:
        int r3 = ((~((this.bb.capacity() - this.space) + r6)) + 1) & (r5 - 1);
    L7:
        if (this.space >= ((r3 + r5) + r6)) goto L12;
        int r4 = this.bb.capacity();
        ByteBuffer r7 = this.bb;
        ByteBuffer r8 = growByteBuffer(r7, this.bb_factory);
        this.bb = r8;
        if (r7 == r8) goto L11;
        this.bb_factory.releaseByteBuffer(r7);
    L11:
        this.space += this.bb.capacity() - r4;
        goto L7
    L12:
        pad(r3);
    }

    public void putBoolean(boolean r3) {
        ByteBuffer r4 = this.bb;
        int r5 = this.space - 1;
        this.space = r5;
        r4.put(r5, r3 ? 1 : 0);
    }

    public void putByte(byte r3) {
        ByteBuffer r4 = this.bb;
        int r5 = this.space - 1;
        this.space = r5;
        r4.put(r5, r3);
    }

    public void putDouble(double r3) {
        ByteBuffer r4 = this.bb;
        int r5 = this.space - 8;
        this.space = r5;
        r4.putDouble(r5, r3);
    }

    public void putFloat(float r3) {
        ByteBuffer r4 = this.bb;
        int r5 = this.space - 4;
        this.space = r5;
        r4.putFloat(r5, r3);
    }

    public void putInt(int r3) {
        ByteBuffer r4 = this.bb;
        int r5 = this.space - 4;
        this.space = r5;
        r4.putInt(r5, r3);
    }

    public void putLong(long r3) {
        ByteBuffer r4 = this.bb;
        int r5 = this.space - 8;
        this.space = r5;
        r4.putLong(r5, r3);
    }

    public void putShort(short r3) {
        ByteBuffer r4 = this.bb;
        int r5 = this.space - 2;
        this.space = r5;
        r4.putShort(r5, r3);
    }

    public void required(int r3, int r4) {
        int r5 = this.bb.capacity() - r3;
        if (this.bb.getShort((r5 - this.bb.getInt(r5)) + r4) == 0) goto L6;
        return;
    L6:
        throw new AssertionError("FlatBuffers: field " + r4 + " must be set");
    }

    public byte[] sizedByteArray(int r3, int r4) {
        finished();
        byte[] r5 = new byte[r4];
        this.bb.position(r3);
        this.bb.get(r5);
        return r5;
    }

    public InputStream sizedInputStream() {
        finished();
        ByteBuffer r3 = this.bb.duplicate();
        r3.position(this.space);
        r3.limit(this.bb.capacity());
        return new ByteBufferBackedInputStream(r3);
    }

    public void slot(int r3) {
        this.vtable[r3] = offset();
    }

    public void startTable(int r3) {
        notNested();
        int[] r4 = this.vtable;
        if (r4 != null) goto L5;
    L6:
        this.vtable = new int[r3];
    L7:
        this.vtable_in_use = r3;
        Arrays.fill(this.vtable, 0, r3, 0);
        this.nested = true;
        this.object_start = offset();
        return;
    L5:
        if (r4.length >= r3) goto L7;
        goto L6
    }

    public void startVector(int r3, int r4, int r5) {
        notNested();
        this.vector_num_elems = r4;
        int r6 = r3 * r4;
        prep(4, r6);
        prep(r5, r6);
        this.nested = true;
    }

    public FlatBufferBuilder(int r4, ByteBufferFactory r5, ByteBuffer r6, Utf8 r7) {
        this.minalign = 1;
        this.vtable = null;
        this.vtable_in_use = 0;
        this.nested = false;
        this.finished = false;
        this.vtables = new int[16];
        this.num_vtables = 0;
        this.vector_num_elems = 0;
        this.force_defaults = false;
        if (r4 > 0) goto L5;
        r4 = 1;
    L5:
        this.bb_factory = r5;
        if (r6 == null) goto L8;
        this.bb = r6;
        r6.clear();
        this.bb.order(ByteOrder.LITTLE_ENDIAN);
    L9:
        this.utf8 = r7;
        this.space = this.bb.capacity();
        return;
    L8:
        this.bb = r5.newByteBuffer(r4);
        goto L9
    }

    public void addBoolean(int r3, boolean r4, boolean r5) {
        if (this.force_defaults == true) goto L7;
        if (r4 != r5) goto L7;
        return;
    L7:
        addBoolean(r4);
        slot(r3);
    }

    public void addByte(int r3, byte r4, int r5) {
        if (this.force_defaults == true) goto L7;
        if (r4 != r5) goto L7;
        return;
    L7:
        addByte(r4);
        slot(r3);
    }

    public void addDouble(int r3, double r4, double r5) {
        if (this.force_defaults == false) goto L5;
    L8:
        addDouble(r4);
        slot(r3);
        return;
    L5:
        if (r4 != r5) goto L8;
    }

    public void addFloat(int r3, float r4, double r5) {
        if (this.force_defaults == false) goto L5;
    L8:
        addFloat(r4);
        slot(r3);
        return;
    L5:
        if (r4 != r5) goto L8;
    }

    public void addInt(int r3, int r4, int r5) {
        if (this.force_defaults == true) goto L7;
        if (r4 != r5) goto L7;
        return;
    L7:
        addInt(r4);
        slot(r3);
    }

    public void addLong(int r3, long r4, long r5) {
        if (this.force_defaults == false) goto L5;
    L8:
        addLong(r4);
        slot(r3);
        return;
    L5:
        if (r4 != r5) goto L8;
    }

    public void addShort(int r3, short r4, int r5) {
        if (this.force_defaults == true) goto L7;
        if (r4 != r5) goto L7;
        return;
    L7:
        addShort(r4);
        slot(r3);
    }

    public void finishSizePrefixed(int r3, String r4) {
        finish(r3, r4, true);
    }

    public void addOffset(int r3, int r4, int r5) {
        if (this.force_defaults == true) goto L7;
        if (r4 != r5) goto L7;
        return;
    L7:
        addOffset(r4);
        slot(r3);
    }

    public byte[] sizedByteArray() {
        return sizedByteArray(this.space, this.bb.capacity() - this.space);
    }

    public int createByteVector(byte[] r3, int r4, int r5) {
        startVector(1, r5, 1);
        ByteBuffer r6 = this.bb;
        int r7 = this.space - r5;
        this.space = r7;
        r6.position(r7);
        this.bb.put(r3, r4, r5);
        return endVector();
    }

    public void finish(int r3) {
        finish(r3, false);
    }

    public int createString(ByteBuffer r4) {
        int r3 = r4.remaining();
        addByte((byte) 0);
        startVector(1, r3, 1);
        ByteBuffer r5 = this.bb;
        int r6 = this.space - r3;
        this.space = r6;
        r5.position(r6);
        this.bb.put(r4);
        return endVector();
    }

    protected void finish(int r4, String r5, boolean r6) {
        int r3 = this.minalign;
        if (r6 == false) goto L5;
        int r7 = 4;
    L6:
        prep(r3, r7 + 8);
        if (r5.length() != 4) goto L14;
        int r8 = 3;
    L9:
        if (r8 < 0) goto L11;
        addByte((byte) r5.charAt(r8));
        r8 = r8 - 1;
        goto L9
    L11:
        finish(r4, r6);
        return;
    L14:
        throw new AssertionError("FlatBuffers: file identifier must be length 4");
    L5:
        r7 = 0;
        goto L6
    }

    public int createByteVector(ByteBuffer r4) {
        int r3 = r4.remaining();
        startVector(1, r3, 1);
        ByteBuffer r5 = this.bb;
        int r6 = this.space - r3;
        this.space = r6;
        r5.position(r6);
        this.bb.put(r4);
        return endVector();
    }

    public void finish(int r3, String r4) {
        finish(r3, r4, false);
    }

    public FlatBufferBuilder(int r4) {
        this(r4, HeapByteBufferFactory.INSTANCE, null, Utf8.getDefault());
    }

    public FlatBufferBuilder() {
        this(1024);
    }

    public FlatBufferBuilder(ByteBuffer r3, ByteBufferFactory r4) {
        this(r3.capacity(), r4, r3, Utf8.getDefault());
    }

    public FlatBufferBuilder(ByteBuffer r3) {
        this(r3, new HeapByteBufferFactory());
    }
}
