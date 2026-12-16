package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Table {
    protected ByteBuffer bb;
    protected int bb_pos;
    Utf8 utf8;
    private int vtable_size;
    private int vtable_start;

    public Table() {
        this.utf8 = Utf8.getDefault();
    }

    protected static boolean __has_identifier(ByteBuffer r5, String r6) {
        if (r6.length() != 4) goto L13;
        int r3 = 0;
    L5:
        if (r3 >= 4) goto L10;
        if (r6.charAt(r3) != ((char) r5.get((r5.position() + 4) + r3))) goto L8;
        r3 = r3 + 1;
        goto L5
    L8:
        return false;
    L10:
        return true;
    L13:
        throw new AssertionError("FlatBuffers: file identifier must be length 4");
    }

    protected static int compareStrings(int r8, int r9, ByteBuffer r10) {
        int r11 = r8 + r10.getInt(r8);
        int r12 = r9 + r10.getInt(r9);
        int r3 = r10.getInt(r11);
        int r4 = r10.getInt(r12);
        int r13 = r11 + 4;
        int r14 = r12 + 4;
        int r5 = Math.min(r3, r4);
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L10;
        int r7 = r6 + r13;
        int r15 = r6 + r14;
        if (r10.get(r7) != r10.get(r15)) goto L7;
        r6 = r6 + 1;
        goto L3
    L7:
        return r10.get(r7) - r10.get(r15);
    L10:
        return r3 - r4;
    }

    protected int __indirect(int r3) {
        return r3 + this.bb.getInt(r3);
    }

    protected int __offset(int r3) {
        if (r3 < this.vtable_size) goto L5;
        return 0;
    L5:
        return this.bb.getShort(this.vtable_start + r3);
    }

    protected void __reset(int r3, ByteBuffer r4) {
        this.bb = r4;
        if (r4 == null) goto L6;
        this.bb_pos = r3;
        int r5 = r3 - r4.getInt(r3);
        this.vtable_start = r5;
        this.vtable_size = this.bb.getShort(r5);
        return;
    L6:
        this.bb_pos = 0;
        this.vtable_start = 0;
        this.vtable_size = 0;
    }

    protected String __string(int r3) {
        return __string(r3, this.bb, this.utf8);
    }

    protected Table __union(Table r3, int r4) {
        return __union(r3, r4, this.bb);
    }

    protected int __vector(int r3) {
        int r4 = r3 + this.bb_pos;
        return (r4 + this.bb.getInt(r4)) + 4;
    }

    protected ByteBuffer __vector_as_bytebuffer(int r3, int r4) {
        int r5 = __offset(r3);
        if (r5 != 0) goto L6;
        return null;
    L6:
        ByteBuffer r6 = this.bb.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int r7 = __vector(r5);
        r6.position(r7);
        r6.limit(r7 + (__vector_len(r5) * r4));
        return r6;
    }

    protected ByteBuffer __vector_in_bytebuffer(ByteBuffer r3, int r4, int r5) {
        int r6 = __offset(r4);
        if (r6 != 0) goto L6;
        return null;
    L6:
        int r7 = __vector(r6);
        r3.rewind();
        r3.limit((__vector_len(r6) * r5) + r7);
        r3.position(r7);
        return r3;
    }

    protected int __vector_len(int r3) {
        int r4 = r3 + this.bb_pos;
        int r5 = r4 + this.bb.getInt(r4);
        return this.bb.getInt(r5);
    }

    public ByteBuffer getByteBuffer() {
        return this.bb;
    }

    protected int keysCompare(Integer r3, Integer r4, ByteBuffer r5) {
        return 0;
    }

    protected void sortTables(int[] r5, final ByteBuffer r6) {
        Integer[] r3 = new Integer[r5.length];
        int r4 = 0;
        int r7 = 0;
    L4:
        if (r7 >= r5.length) goto L6;
        r3[r7] = Integer.valueOf(r5[r7]);
        r7 = r7 + 1;
        goto L4
    L6:
        Arrays.sort(r3, new AnonymousClass1(this, r6));
    L8:
        if (r4 >= r5.length) goto L10;
        r5[r4] = r3[r4].intValue();
        r4 = r4 + 1;
        goto L8
    }

    protected static int __indirect(int r3, ByteBuffer r4) {
        return r3 + r4.getInt(r3);
    }

    protected static int __offset(int r3, int r4, ByteBuffer r5) {
        int r6 = r5.capacity() - r4;
        return r5.getShort((r3 + r6) - r5.getInt(r6)) + r6;
    }

    protected static String __string(int r3, ByteBuffer r4, Utf8 r5) {
        int r6 = r3 + r4.getInt(r3);
        int r7 = r4.getInt(r6);
        return r5.decodeUtf8(r4, r6 + 4, r7);
    }

    protected static Table __union(Table r3, int r4, ByteBuffer r5) {
        r3.__reset(__indirect(r4, r5), r5);
        return r3;
    }

    protected static int compareStrings(int r7, byte[] r8, ByteBuffer r9) {
        int r10 = r7 + r9.getInt(r7);
        int r3 = r9.getInt(r10);
        int r4 = r8.length;
        int r11 = r10 + 4;
        int r5 = Math.min(r3, r4);
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L10;
        int r12 = r6 + r11;
        if (r9.get(r12) != r8[r6]) goto L7;
        r6 = r6 + 1;
        goto L3
    L7:
        return r9.get(r12) - r8[r6];
    L10:
        return r3 - r4;
    }

    public void __reset() {
        __reset(0, null);
    }
}
