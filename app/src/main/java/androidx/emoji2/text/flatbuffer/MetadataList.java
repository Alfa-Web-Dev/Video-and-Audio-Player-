package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataList extends Table {

    public static final class Vector extends BaseVector {
        public Vector() {
        }

        public Vector __assign(int r3, int r4, ByteBuffer r5) {
            __reset(r3, r4, r5);
            return this;
        }

        public MetadataList get(int r3) {
            return get(new MetadataList(), r3);
        }

        public MetadataList get(MetadataList r3, int r4) {
            return r3.__assign(MetadataList.access$000(__element(r4), this.bb), this.bb);
        }
    }

    public MetadataList() {
    }

    public static void ValidateVersion() {
        Constants.FLATBUFFERS_1_12_0();
    }

    static /* synthetic */ int access$000(int r3, ByteBuffer r4) {
        return Table.__indirect(r3, r4);
    }

    public static void addList(FlatBufferBuilder r3, int r4) {
        r3.addOffset(1, r4, 0);
    }

    public static void addSourceSha(FlatBufferBuilder r3, int r4) {
        r3.addOffset(2, r4, 0);
    }

    public static void addVersion(FlatBufferBuilder r3, int r4) {
        r3.addInt(0, r4, 0);
    }

    public static int createListVector(FlatBufferBuilder r3, int[] r4) {
        r3.startVector(4, r4.length, 4);
        int r5 = r4.length - 1;
    L3:
        if (r5 < 0) goto L6;
        r3.addOffset(r4[r5]);
        r5 = r5 - 1;
        goto L3
    L6:
        return r3.endVector();
    }

    public static int createMetadataList(FlatBufferBuilder r3, int r4, int r5, int r6) {
        r3.startTable(3);
        addSourceSha(r3, r6);
        addList(r3, r5);
        addVersion(r3, r4);
        return endMetadataList(r3);
    }

    public static int endMetadataList(FlatBufferBuilder r3) {
        return r3.endTable();
    }

    public static void finishMetadataListBuffer(FlatBufferBuilder r3, int r4) {
        r3.finish(r4);
    }

    public static void finishSizePrefixedMetadataListBuffer(FlatBufferBuilder r3, int r4) {
        r3.finishSizePrefixed(r4);
    }

    public static MetadataList getRootAsMetadataList(ByteBuffer r3) {
        return getRootAsMetadataList(r3, new MetadataList());
    }

    public static void startListVector(FlatBufferBuilder r3, int r4) {
        r3.startVector(4, r4, 4);
    }

    public static void startMetadataList(FlatBufferBuilder r3) {
        r3.startTable(3);
    }

    public MetadataList __assign(int r3, ByteBuffer r4) {
        __init(r3, r4);
        return this;
    }

    public void __init(int r3, ByteBuffer r4) {
        __reset(r3, r4);
    }

    public MetadataItem list(int r3) {
        return list(new MetadataItem(), r3);
    }

    public int listLength() {
        int r3 = __offset(6);
        if (r3 != 0) goto L5;
        return 0;
    L5:
        return __vector_len(r3);
    }

    public MetadataItem.Vector listVector() {
        return listVector(new MetadataItem.Vector());
    }

    public String sourceSha() {
        int r3 = __offset(8);
        if (r3 != 0) goto L5;
        return null;
    L5:
        return __string(r3 + this.bb_pos);
    }

    public ByteBuffer sourceShaAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer sourceShaInByteBuffer(ByteBuffer r3) {
        return __vector_in_bytebuffer(r3, 8, 1);
    }

    public int version() {
        int r3 = __offset(4);
        if (r3 != 0) goto L5;
        return 0;
    L5:
        return this.bb.getInt(r3 + this.bb_pos);
    }

    public static MetadataList getRootAsMetadataList(ByteBuffer r3, MetadataList r4) {
        r3.order(ByteOrder.LITTLE_ENDIAN);
        return r4.__assign(r3.getInt(r3.position()) + r3.position(), r3);
    }

    public MetadataItem list(MetadataItem r3, int r4) {
        int r5 = __offset(6);
        if (r5 != 0) goto L5;
        return null;
    L5:
        return r3.__assign(__indirect(__vector(r5) + (r4 * 4)), this.bb);
    }

    public MetadataItem.Vector listVector(MetadataItem.Vector r4) {
        int r3 = __offset(6);
        if (r3 != 0) goto L5;
        return null;
    L5:
        return r4.__assign(__vector(r3), 4, this.bb);
    }
}
