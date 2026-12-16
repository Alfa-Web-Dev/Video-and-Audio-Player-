package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataItem extends Table {

    public static final class Vector extends BaseVector {
        public Vector() {
        }

        public Vector __assign(int r3, int r4, ByteBuffer r5) {
            __reset(r3, r4, r5);
            return this;
        }

        public MetadataItem get(int r3) {
            return get(new MetadataItem(), r3);
        }

        public MetadataItem get(MetadataItem r3, int r4) {
            return r3.__assign(MetadataItem.access$000(__element(r4), this.bb), this.bb);
        }
    }

    public MetadataItem() {
    }

    public static void ValidateVersion() {
        Constants.FLATBUFFERS_1_12_0();
    }

    static /* synthetic */ int access$000(int r3, ByteBuffer r4) {
        return Table.__indirect(r3, r4);
    }

    public static void addCodepoints(FlatBufferBuilder r3, int r4) {
        r3.addOffset(6, r4, 0);
    }

    public static void addCompatAdded(FlatBufferBuilder r3, short r4) {
        r3.addShort(3, r4, 0);
    }

    public static void addEmojiStyle(FlatBufferBuilder r3, boolean r4) {
        r3.addBoolean(1, r4, false);
    }

    public static void addHeight(FlatBufferBuilder r3, short r4) {
        r3.addShort(5, r4, 0);
    }

    public static void addId(FlatBufferBuilder r3, int r4) {
        r3.addInt(0, r4, 0);
    }

    public static void addSdkAdded(FlatBufferBuilder r3, short r4) {
        r3.addShort(2, r4, 0);
    }

    public static void addWidth(FlatBufferBuilder r3, short r4) {
        r3.addShort(4, r4, 0);
    }

    public static int createCodepointsVector(FlatBufferBuilder r3, int[] r4) {
        r3.startVector(4, r4.length, 4);
        int r5 = r4.length - 1;
    L3:
        if (r5 < 0) goto L6;
        r3.addInt(r4[r5]);
        r5 = r5 - 1;
        goto L3
    L6:
        return r3.endVector();
    }

    public static int createMetadataItem(FlatBufferBuilder r3, int r4, boolean r5, short r6, short r7, short r8, short r9, int r10) {
        r3.startTable(7);
        addCodepoints(r3, r10);
        addId(r3, r4);
        addHeight(r3, r9);
        addWidth(r3, r8);
        addCompatAdded(r3, r7);
        addSdkAdded(r3, r6);
        addEmojiStyle(r3, r5);
        return endMetadataItem(r3);
    }

    public static int endMetadataItem(FlatBufferBuilder r3) {
        return r3.endTable();
    }

    public static MetadataItem getRootAsMetadataItem(ByteBuffer r3) {
        return getRootAsMetadataItem(r3, new MetadataItem());
    }

    public static void startCodepointsVector(FlatBufferBuilder r3, int r4) {
        r3.startVector(4, r4, 4);
    }

    public static void startMetadataItem(FlatBufferBuilder r3) {
        r3.startTable(7);
    }

    public MetadataItem __assign(int r3, ByteBuffer r4) {
        __init(r3, r4);
        return this;
    }

    public void __init(int r3, ByteBuffer r4) {
        __reset(r3, r4);
    }

    public int codepoints(int r3) {
        int r4 = __offset(16);
        if (r4 != 0) goto L5;
        return 0;
    L5:
        return this.bb.getInt(__vector(r4) + (r3 * 4));
    }

    public ByteBuffer codepointsAsByteBuffer() {
        return __vector_as_bytebuffer(16, 4);
    }

    public ByteBuffer codepointsInByteBuffer(ByteBuffer r3) {
        return __vector_in_bytebuffer(r3, 16, 4);
    }

    public int codepointsLength() {
        int r3 = __offset(16);
        if (r3 != 0) goto L5;
        return 0;
    L5:
        return __vector_len(r3);
    }

    public IntVector codepointsVector() {
        return codepointsVector(new IntVector());
    }

    public short compatAdded() {
        int r3 = __offset(10);
        if (r3 != 0) goto L5;
        return 0;
    L5:
        return this.bb.getShort(r3 + this.bb_pos);
    }

    public boolean emojiStyle() {
        int r3 = __offset(6);
        if (r3 != 0) goto L5;
    L8:
        return false;
    L5:
        if (this.bb.get(r3 + this.bb_pos) == 0) goto L8;
        return true;
    }

    public short height() {
        int r3 = __offset(14);
        if (r3 != 0) goto L5;
        return 0;
    L5:
        return this.bb.getShort(r3 + this.bb_pos);
    }

    public int id() {
        int r3 = __offset(4);
        if (r3 != 0) goto L5;
        return 0;
    L5:
        return this.bb.getInt(r3 + this.bb_pos);
    }

    public short sdkAdded() {
        int r3 = __offset(8);
        if (r3 != 0) goto L5;
        return 0;
    L5:
        return this.bb.getShort(r3 + this.bb_pos);
    }

    public short width() {
        int r3 = __offset(12);
        if (r3 != 0) goto L5;
        return 0;
    L5:
        return this.bb.getShort(r3 + this.bb_pos);
    }

    public static MetadataItem getRootAsMetadataItem(ByteBuffer r3, MetadataItem r4) {
        r3.order(ByteOrder.LITTLE_ENDIAN);
        return r4.__assign(r3.getInt(r3.position()) + r3.position(), r3);
    }

    public IntVector codepointsVector(IntVector r3) {
        int r4 = __offset(16);
        if (r4 != 0) goto L5;
        return null;
    L5:
        return r3.__assign(__vector(r4), this.bb);
    }
}
