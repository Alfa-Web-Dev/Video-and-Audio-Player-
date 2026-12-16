package androidx.emoji2.text.flatbuffer;

import androidx.media3.muxer.MuxerUtil;
import com.inmobi.media.core.config.models.AdConfig;
import cz.msebera.android.httpclient.message.TokenParser;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class FlexBuffers {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final ReadBuf EMPTY_BB = null;
    public static final int FBT_BLOB = 25;
    public static final int FBT_BOOL = 26;
    public static final int FBT_FLOAT = 3;
    public static final int FBT_INDIRECT_FLOAT = 8;
    public static final int FBT_INDIRECT_INT = 6;
    public static final int FBT_INDIRECT_UINT = 7;
    public static final int FBT_INT = 1;
    public static final int FBT_KEY = 4;
    public static final int FBT_MAP = 9;
    public static final int FBT_NULL = 0;
    public static final int FBT_STRING = 5;
    public static final int FBT_UINT = 2;
    public static final int FBT_VECTOR = 10;
    public static final int FBT_VECTOR_BOOL = 36;
    public static final int FBT_VECTOR_FLOAT = 13;
    public static final int FBT_VECTOR_FLOAT2 = 18;
    public static final int FBT_VECTOR_FLOAT3 = 21;
    public static final int FBT_VECTOR_FLOAT4 = 24;
    public static final int FBT_VECTOR_INT = 11;
    public static final int FBT_VECTOR_INT2 = 16;
    public static final int FBT_VECTOR_INT3 = 19;
    public static final int FBT_VECTOR_INT4 = 22;
    public static final int FBT_VECTOR_KEY = 14;
    public static final int FBT_VECTOR_STRING_DEPRECATED = 15;
    public static final int FBT_VECTOR_UINT = 12;
    public static final int FBT_VECTOR_UINT2 = 17;
    public static final int FBT_VECTOR_UINT3 = 20;
    public static final int FBT_VECTOR_UINT4 = 23;

    public static class Blob extends Sized {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final Blob EMPTY = null;

        static {
            EMPTY = new Blob(FlexBuffers.access$000(), 1, 1);
        }

        Blob(ReadBuf r3, int r4, int r5) {
            super(r3, r4, r5);
        }

        public static Blob empty() {
            return EMPTY;
        }

        public ByteBuffer data() {
            ByteBuffer r3 = ByteBuffer.wrap(this.bb.data());
            r3.position(this.end);
            r3.limit(this.end + size());
            return r3.asReadOnlyBuffer().slice();
        }

        public byte get(int r3) {
            return this.bb.get(this.end + r3);
        }

        public byte[] getBytes() {
            int r3 = size();
            byte[] r4 = new byte[r3];
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L5;
            r4[r5] = this.bb.get(this.end + r5);
            r5 = r5 + 1;
            goto L3
        L5:
            return r4;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        public /* bridge */ /* synthetic */ int size() {
            return super.size();
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public String toString() {
            return this.bb.getString(this.end, size());
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public StringBuilder toString(StringBuilder r5) {
            r5.append(TokenParser.DQUOTE);
            r5.append(this.bb.getString(this.end, size()));
            r5.append(TokenParser.DQUOTE);
            return r5;
        }
    }

    public static class FlexBufferException extends RuntimeException {
        FlexBufferException(String r3) {
            super(r3);
        }
    }

    public static class Key extends Object {
        private static final Key EMPTY = null;

        static {
            EMPTY = new Key(FlexBuffers.access$000(), 0, 0);
        }

        Key(ReadBuf r3, int r4, int r5) {
            super(r3, r4, r5);
        }

        static /* synthetic */ Key access$700() {
            return EMPTY;
        }

        public static Key empty() {
            return EMPTY;
        }

        int compareTo(byte[] r6) {
            int r3 = this.end;
            int r4 = 0;
        L3:
            byte r5 = this.bb.get(r3);
            byte r7 = r6[r4];
            if (r5 == 0) goto L6;
            r3 = r3 + 1;
            r4 = r4 + 1;
            if (r4 == r6.length) goto L10;
            if (r5 == r7) goto L3;
            return r5 - r7;
        L10:
            return r5 - r7;
        L6:
            return r5 - r7;
        }

        public boolean equals(java.lang.Object r4) {
            if ((r4 instanceof Key) == true) goto L5;
            return false;
        L5:
            Key r5 = (Key) r4;
            if (r5.end == this.end) goto L8;
        L11:
            return false;
        L8:
            if (r5.byteWidth != this.byteWidth) goto L11;
            return true;
        }

        public int hashCode() {
            return this.end ^ this.byteWidth;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public StringBuilder toString(StringBuilder r3) {
            r3.append(toString());
            return r3;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public String toString() {
            int r3 = this.end;
        L4:
            if (this.bb.get(r3) == 0) goto L5;
            r3 = r3 + 1;
            goto L4
        L5:
            int r4 = this.end;
            ReadBuf r5 = this.bb;
            return r5.getString(r4, r3 - r4);
        }
    }

    public static class KeyVector {
        private final TypedVector vec;

        KeyVector(TypedVector r3) {
            this.vec = r3;
        }

        public Key get(int r4) {
            if (r4 >= size()) goto L5;
            TypedVector r3 = this.vec;
            int r5 = r3.end + (r4 * r3.byteWidth);
            TypedVector r6 = this.vec;
            ReadBuf r7 = r6.bb;
            return new Key(r7, FlexBuffers.access$200(r7, r5, r6.byteWidth), 1);
        L5:
            return Key.access$700();
        }

        public int size() {
            return this.vec.size();
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder();
            r3.append('[');
            int r4 = 0;
        L4:
            if (r4 >= this.vec.size()) goto L9;
            this.vec.get(r4).toString(r3);
            if (r4 == (this.vec.size() - 1)) goto L8;
            r3.append(", ");
        L8:
            r4 = r4 + 1;
            goto L4
        L9:
            r3.append("]");
            return r3.toString();
        }
    }

    public static class Map extends Vector {
        private static final Map EMPTY_MAP = null;

        static {
            EMPTY_MAP = new Map(FlexBuffers.access$000(), 1, 1);
        }

        Map(ReadBuf r3, int r4, int r5) {
            super(r3, r4, r5);
        }

        private int binarySearch(KeyVector r5, byte[] r6) {
            int r3 = r5.size() - 1;
            int r4 = 0;
        L3:
            if (r4 > r3) goto L11;
            int r7 = (r4 + r3) >>> 1;
            int r8 = r5.get(r7).compareTo(r6);
            if (r8 < 0) goto L6;
            if (r8 <= 0) goto L9;
            r3 = r7 - 1;
            goto L3
        L9:
            return r7;
        L6:
            r4 = r7 + 1;
            goto L3
        L11:
            return -(r4 + 1);
        }

        public static Map empty() {
            return EMPTY_MAP;
        }

        public Reference get(String r3) {
            return get(r3.getBytes(StandardCharsets.UTF_8));
        }

        public KeyVector keys() {
            int r3 = this.end - (this.byteWidth * 3);
            ReadBuf r4 = this.bb;
            int r5 = FlexBuffers.access$200(r4, r3, this.byteWidth);
            ReadBuf r6 = this.bb;
            int r7 = this.byteWidth;
            return new KeyVector(new TypedVector(r4, r5, FlexBuffers.access$100(r6, r3 + r7, r7), 4));
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector, androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public StringBuilder toString(StringBuilder r6) {
            r6.append("{ ");
            KeyVector r3 = keys();
            int r4 = size();
            Vector r5 = values();
            int r7 = 0;
        L3:
            if (r7 >= r4) goto L8;
            r6.append(TokenParser.DQUOTE);
            r6.append(r3.get(r7).toString());
            r6.append("\" : ");
            r6.append(r5.get(r7).toString());
            if (r7 == (r4 - 1)) goto L7;
            r6.append(", ");
        L7:
            r7 = r7 + 1;
            goto L3
        L8:
            r6.append(" }");
            return r6;
        }

        public Vector values() {
            return new Vector(this.bb, this.end, this.byteWidth);
        }

        public Reference get(byte[] r3) {
            KeyVector r4 = keys();
            int r5 = r4.size();
            int r6 = binarySearch(r4, r3);
            if (r6 < 0) goto L8;
            if (r6 >= r5) goto L8;
            return get(r6);
        L8:
            return Reference.access$600();
        }
    }

    private static abstract class Object {
        ReadBuf bb;
        int byteWidth;
        int end;

        Object(ReadBuf r3, int r4, int r5) {
            this.bb = r3;
            this.end = r4;
            this.byteWidth = r5;
        }

        public String toString() {
            return toString(new StringBuilder(128)).toString();
        }

        public abstract StringBuilder toString(StringBuilder r3);
    }

    public static class Reference {
        private static final Reference NULL_REFERENCE = null;
        private ReadBuf bb;
        private int byteWidth;
        private int end;
        private int parentWidth;
        private int type;

        static {
            NULL_REFERENCE = new Reference(FlexBuffers.access$000(), 0, 1, 0);
        }

        Reference(ReadBuf r9, int r10, int r11, int r12) {
            this(r9, r10, r11, 1 << (r12 & 3), r12 >> 2);
        }

        static /* synthetic */ Reference access$600() {
            return NULL_REFERENCE;
        }

        public Blob asBlob() {
            if (isBlob() == false) goto L5;
        L9:
            ReadBuf r3 = this.bb;
            return new Blob(r3, FlexBuffers.access$200(r3, this.end, this.parentWidth), this.byteWidth);
        L5:
            if (isString() == true) goto L9;
            return Blob.empty();
        }

        public boolean asBoolean() {
            if (isBoolean() == false) goto L9;
            if (this.bb.get(this.end) == 0) goto L7;
            return true;
        L7:
            return false;
        L9:
            if (asUInt() == 0) goto L11;
            return true;
        L11:
            return false;
        }

        public double asFloat() {
            int r3 = this.type;
            if (r3 != 3) goto L7;
            return FlexBuffers.access$400(this.bb, this.end, this.parentWidth);
        L7:
            if (r3 == 1) goto L37;
            if (r3 == 2) goto L35;
            if (r3 == 5) goto L33;
            if (r3 != 6) goto L15;
            ReadBuf r4 = this.bb;
            return FlexBuffers.access$100(r4, FlexBuffers.access$200(r4, this.end, this.parentWidth), this.byteWidth);
        L15:
            if (r3 != 7) goto L17;
            ReadBuf r5 = this.bb;
            return FlexBuffers.access$300(r5, FlexBuffers.access$200(r5, this.end, this.parentWidth), this.byteWidth);
        L17:
            if (r3 != 8) goto L19;
            ReadBuf r6 = this.bb;
            return FlexBuffers.access$400(r6, FlexBuffers.access$200(r6, this.end, this.parentWidth), this.byteWidth);
        L19:
            if (r3 == 10) goto L25;
            if (r3 == 26) goto L35;
            return 0.0d;
        L25:
            return asVector().size();
        L33:
            return Double.parseDouble(asString());
        L35:
            return FlexBuffers.access$300(this.bb, this.end, this.parentWidth);
        L37:
            return FlexBuffers.access$100(this.bb, this.end, this.parentWidth);
        }

        public int asInt() {
            int r3 = this.type;
            if (r3 != 1) goto L7;
            return FlexBuffers.access$100(this.bb, this.end, this.parentWidth);
        L7:
            if (r3 == 2) goto L39;
            if (r3 == 3) goto L37;
            if (r3 == 5) goto L35;
            if (r3 != 6) goto L15;
            ReadBuf r4 = this.bb;
            return FlexBuffers.access$100(r4, FlexBuffers.access$200(r4, this.end, this.parentWidth), this.byteWidth);
        L15:
            if (r3 != 7) goto L17;
            ReadBuf r5 = this.bb;
            return (int) FlexBuffers.access$300(r5, FlexBuffers.access$200(r5, this.end, this.parentWidth), this.parentWidth);
        L17:
            if (r3 != 8) goto L19;
            ReadBuf r6 = this.bb;
            return (int) FlexBuffers.access$400(r6, FlexBuffers.access$200(r6, this.end, this.parentWidth), this.byteWidth);
        L19:
            if (r3 == 10) goto L27;
            if (r3 == 26) goto L25;
            return 0;
        L25:
            return FlexBuffers.access$100(this.bb, this.end, this.parentWidth);
        L27:
            return asVector().size();
        L35:
            return Integer.parseInt(asString());
        L37:
            return (int) FlexBuffers.access$400(this.bb, this.end, this.parentWidth);
        L39:
            return (int) FlexBuffers.access$300(this.bb, this.end, this.parentWidth);
        }

        public Key asKey() {
            if (isKey() == false) goto L7;
            ReadBuf r3 = this.bb;
            return new Key(r3, FlexBuffers.access$200(r3, this.end, this.parentWidth), this.byteWidth);
        L7:
            return Key.empty();
        }

        public long asLong() {
            int r3 = this.type;
            if (r3 != 1) goto L7;
            return FlexBuffers.access$500(this.bb, this.end, this.parentWidth);
        L7:
            if (r3 == 2) goto L39;
            if (r3 == 3) goto L37;
            if (r3 != 5) goto L13;
            return Long.parseLong(asString());
        L35:
            return 0;
        L13:
            if (r3 != 6) goto L15;
            ReadBuf r4 = this.bb;
            return FlexBuffers.access$500(r4, FlexBuffers.access$200(r4, this.end, this.parentWidth), this.byteWidth);
        L15:
            if (r3 != 7) goto L17;
            ReadBuf r5 = this.bb;
            return FlexBuffers.access$300(r5, FlexBuffers.access$200(r5, this.end, this.parentWidth), this.parentWidth);
        L17:
            if (r3 != 8) goto L19;
            ReadBuf r6 = this.bb;
            return (long) FlexBuffers.access$400(r6, FlexBuffers.access$200(r6, this.end, this.parentWidth), this.byteWidth);
        L19:
            if (r3 == 10) goto L26;
            if (r3 == 26) goto L24;
            return 0;
        L24:
            return FlexBuffers.access$100(this.bb, this.end, this.parentWidth);
        L26:
            return asVector().size();
        L37:
            return (long) FlexBuffers.access$400(this.bb, this.end, this.parentWidth);
        L39:
            return FlexBuffers.access$300(this.bb, this.end, this.parentWidth);
        }

        public Map asMap() {
            if (isMap() == false) goto L7;
            ReadBuf r3 = this.bb;
            return new Map(r3, FlexBuffers.access$200(r3, this.end, this.parentWidth), this.byteWidth);
        L7:
            return Map.empty();
        }

        public String asString() {
            if (isString() == false) goto L7;
            int r3 = FlexBuffers.access$200(this.bb, this.end, this.parentWidth);
            ReadBuf r4 = this.bb;
            int r5 = this.byteWidth;
            int r6 = (int) FlexBuffers.access$300(r4, r3 - r5, r5);
            return this.bb.getString(r3, r6);
        L7:
            if (isKey() == false) goto L14;
            int r7 = FlexBuffers.access$200(this.bb, this.end, this.byteWidth);
            int r8 = r7;
        L10:
            if (this.bb.get(r8) == 0) goto L12;
            r8 = r8 + 1;
            goto L10
        L12:
            return this.bb.getString(r7, r8 - r7);
        L14:
            return "";
        }

        public long asUInt() {
            int r3 = this.type;
            if (r3 != 2) goto L7;
            return FlexBuffers.access$300(this.bb, this.end, this.parentWidth);
        L7:
            if (r3 == 1) goto L39;
            if (r3 == 3) goto L37;
            if (r3 == 10) goto L35;
            if (r3 == 26) goto L33;
            if (r3 == 5) goto L31;
            if (r3 != 6) goto L19;
            ReadBuf r4 = this.bb;
            return FlexBuffers.access$500(r4, FlexBuffers.access$200(r4, this.end, this.parentWidth), this.byteWidth);
        L19:
            if (r3 != 7) goto L21;
            ReadBuf r5 = this.bb;
            return FlexBuffers.access$300(r5, FlexBuffers.access$200(r5, this.end, this.parentWidth), this.byteWidth);
        L21:
            if (r3 == 8) goto L24;
            return 0;
        L24:
            ReadBuf r6 = this.bb;
            return (long) FlexBuffers.access$400(r6, FlexBuffers.access$200(r6, this.end, this.parentWidth), this.parentWidth);
        L31:
            return Long.parseLong(asString());
        L33:
            return FlexBuffers.access$100(this.bb, this.end, this.parentWidth);
        L35:
            return asVector().size();
        L37:
            return (long) FlexBuffers.access$400(this.bb, this.end, this.parentWidth);
        L39:
            return FlexBuffers.access$500(this.bb, this.end, this.parentWidth);
        }

        public Vector asVector() {
            if (isVector() == false) goto L6;
            ReadBuf r3 = this.bb;
            return new Vector(r3, FlexBuffers.access$200(r3, this.end, this.parentWidth), this.byteWidth);
        L6:
            int r4 = this.type;
            if (r4 != 15) goto L11;
            ReadBuf r5 = this.bb;
            return new TypedVector(r5, FlexBuffers.access$200(r5, this.end, this.parentWidth), this.byteWidth, 4);
        L11:
            if (FlexBuffers.isTypedVector(r4) == false) goto L15;
            ReadBuf r6 = this.bb;
            return new TypedVector(r6, FlexBuffers.access$200(r6, this.end, this.parentWidth), this.byteWidth, FlexBuffers.toTypedVectorElementType(this.type));
        L15:
            return Vector.empty();
        }

        public int getType() {
            return this.type;
        }

        public boolean isBlob() {
            if (this.type != 25) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean isBoolean() {
            if (this.type != 26) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean isFloat() {
            int r3 = this.type;
            if (r3 != 3) goto L5;
            return true;
        L5:
            if (r3 == 8) goto L11;
            return false;
        L11:
            return true;
        }

        public boolean isInt() {
            int r3 = this.type;
            if (r3 != 1) goto L5;
        L9:
            return true;
        L5:
            if (r3 == 6) goto L9;
            return false;
        }

        public boolean isIntOrUInt() {
            if (isInt() == false) goto L5;
            return true;
        L5:
            if (isUInt() == true) goto L11;
            return false;
        L11:
            return true;
        }

        public boolean isKey() {
            if (this.type != 4) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean isMap() {
            if (this.type != 9) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean isNull() {
            if (this.type != 0) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean isNumeric() {
            if (isIntOrUInt() == false) goto L5;
            return true;
        L5:
            if (isFloat() == true) goto L11;
            return false;
        L11:
            return true;
        }

        public boolean isString() {
            if (this.type != 5) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean isTypedVector() {
            return FlexBuffers.isTypedVector(this.type);
        }

        public boolean isUInt() {
            int r3 = this.type;
            if (r3 != 2) goto L5;
            return true;
        L5:
            if (r3 == 7) goto L11;
            return false;
        L11:
            return true;
        }

        public boolean isVector() {
            int r3 = this.type;
            if (r3 != 10) goto L5;
            return true;
        L5:
            if (r3 == 9) goto L11;
            return false;
        L11:
            return true;
        }

        public String toString() {
            return toString(new StringBuilder(128)).toString();
        }

        Reference(ReadBuf r3, int r4, int r5, int r6, int r7) {
            this.bb = r3;
            this.end = r4;
            this.parentWidth = r5;
            this.byteWidth = r6;
            this.type = r7;
        }

        StringBuilder toString(StringBuilder r3) {
            int r4 = this.type;
            if (r4 != 36) goto L5;
        L29:
            r3.append(asVector());
            return r3;
        L5:
            switch(r4) {
                case 0: goto L27;
                case 1: goto L25;
                case 2: goto L23;
                case 3: goto L21;
                case 4: goto L19;
                case 5: goto L17;
                case 6: goto L25;
                case 7: goto L23;
                case 8: goto L21;
                case 9: goto L16;
                case 10: goto L14;
                case 11: goto L29;
                case 12: goto L29;
                case 13: goto L29;
                case 14: goto L29;
                case 15: goto L29;
                case 16: goto L12;
                case 17: goto L12;
                case 18: goto L12;
                case 19: goto L12;
                case 20: goto L12;
                case 21: goto L12;
                case 22: goto L12;
                case 23: goto L12;
                case 24: goto L12;
                case 25: goto L10;
                case 26: goto L7;
                default: goto L6;
            };
        L6:
            return r3;
        L7:
            r3.append(asBoolean());
            return r3;
        L17:
            r3.append(TokenParser.DQUOTE);
            r3.append(asString());
            r3.append(TokenParser.DQUOTE);
            return r3;
        L19:
            Key r5 = asKey();
            r3.append(TokenParser.DQUOTE);
            StringBuilder r6 = r5.toString(r3);
            r6.append(TokenParser.DQUOTE);
            return r6;
        L21:
            r3.append(asFloat());
            return r3;
        L23:
            r3.append(asUInt());
            return r3;
        L25:
            r3.append(asLong());
            return r3;
        L27:
            r3.append("null");
            return r3;
        L10:
            return asBlob().toString(r3);
        L12:
            throw new FlexBufferException("not_implemented:" + this.type);
        L14:
            return asVector().toString(r3);
        L16:
            return asMap().toString(r3);
        }
    }

    private static abstract class Sized extends Object {
        protected final int size;

        Sized(ReadBuf r3, int r4, int r5) {
            super(r3, r4, r5);
            this.size = FlexBuffers.access$100(this.bb, r4 - r5, r5);
        }

        public int size() {
            return this.size;
        }
    }

    public static class TypedVector extends Vector {
        private static final TypedVector EMPTY_VECTOR = null;
        private final int elemType;

        static {
            EMPTY_VECTOR = new TypedVector(FlexBuffers.access$000(), 1, 1, 1);
        }

        TypedVector(ReadBuf r3, int r4, int r5, int r6) {
            super(r3, r4, r5);
            this.elemType = r6;
        }

        public static TypedVector empty() {
            return EMPTY_VECTOR;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector
        public Reference get(int r8) {
            if (r8 >= size()) goto L5;
            int r3 = this.end + (r8 * this.byteWidth);
            return new Reference(this.bb, r3, this.byteWidth, 1, this.elemType);
        L5:
            return Reference.access$600();
        }

        public int getElemType() {
            return this.elemType;
        }

        public boolean isEmptyVector() {
            if (this != EMPTY_VECTOR) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static class Unsigned {
        Unsigned() {
        }

        static int byteToUnsignedInt(byte r3) {
            return r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        static long intToUnsignedLong(int r4) {
            return ((long) r4) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        }

        static int shortToUnsignedInt(short r3) {
            return r3 & 65535;
        }
    }

    public static class Vector extends Sized {
        private static final Vector EMPTY_VECTOR = null;

        static {
            EMPTY_VECTOR = new Vector(FlexBuffers.access$000(), 1, 1);
        }

        Vector(ReadBuf r3, int r4, int r5) {
            super(r3, r4, r5);
        }

        public static Vector empty() {
            return EMPTY_VECTOR;
        }

        public Reference get(int r10) {
            long r3 = size();
            long r4 = r10;
            if (r4 >= r3) goto L5;
            int r5 = Unsigned.byteToUnsignedInt(this.bb.get((int) ((((long) this.end) + (r3 * ((long) this.byteWidth))) + r4)));
            return new Reference(this.bb, this.end + (r10 * this.byteWidth), this.byteWidth, r5);
        L5:
            return Reference.access$600();
        }

        public boolean isEmpty() {
            if (this != EMPTY_VECTOR) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        public /* bridge */ /* synthetic */ int size() {
            return super.size();
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public StringBuilder toString(StringBuilder r4) {
            r4.append("[ ");
            int r3 = size();
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L8;
            get(r5).toString(r4);
            if (r5 == (r3 - 1)) goto L7;
            r4.append(", ");
        L7:
            r5 = r5 + 1;
            goto L3
        L8:
            r4.append(" ]");
            return r4;
        }
    }

    static {
        EMPTY_BB = new ArrayReadWriteBuf(new byte[]{0}, 1);
    }

    public FlexBuffers() {
    }

    static /* synthetic */ ReadBuf access$000() {
        return EMPTY_BB;
    }

    static /* synthetic */ int access$100(ReadBuf r3, int r4, int r5) {
        return readInt(r3, r4, r5);
    }

    static /* synthetic */ int access$200(ReadBuf r3, int r4, int r5) {
        return indirect(r3, r4, r5);
    }

    static /* synthetic */ long access$300(ReadBuf r3, int r4, int r5) {
        return readUInt(r3, r4, r5);
    }

    static /* synthetic */ double access$400(ReadBuf r3, int r4, int r5) {
        return readDouble(r3, r4, r5);
    }

    static /* synthetic */ long access$500(ReadBuf r3, int r4, int r5) {
        return readLong(r3, r4, r5);
    }

    @Deprecated
    public static Reference getRoot(ByteBuffer r3) {
        if (r3.hasArray() == false) goto L5;
        ReadBuf r4 = new ArrayReadWriteBuf(r3.array(), r3.limit());
    L7:
        return getRoot(r4);
    L5:
        r4 = new ByteBufferReadWriteBuf(r3);
        goto L7
    }

    private static int indirect(ReadBuf r3, int r4, int r5) {
        return (int) (((long) r4) - readUInt(r3, r4, r5));
    }

    static boolean isTypeInline(int r3) {
        if (r3 > 3) goto L5;
        return true;
    L5:
        if (r3 == 26) goto L11;
        return false;
    L11:
        return true;
    }

    static boolean isTypedVector(int r3) {
        if (r3 < 11) goto L7;
        if (r3 > 15) goto L7;
        return true;
    L7:
        if (r3 == 36) goto L12;
        return false;
    L12:
        return true;
    }

    static boolean isTypedVectorElementType(int r3) {
        if (r3 < 1) goto L7;
        if (r3 > 4) goto L7;
    L8:
        return true;
    L7:
        if (r3 == 26) goto L8;
        return false;
    }

    private static double readDouble(ReadBuf r3, int r4, int r5) {
        if (r5 == 4) goto L11;
        if (r5 == 8) goto L9;
        return -1.0d;
    L9:
        return r3.getDouble(r4);
    L11:
        return r3.getFloat(r4);
    }

    private static int readInt(ReadBuf r3, int r4, int r5) {
        return (int) readLong(r3, r4, r5);
    }

    private static long readLong(ReadBuf r3, int r4, int r5) {
        if (r5 != 1) goto L5;
        int r6 = r3.get(r4);
    L16:
        return r6;
    L5:
        if (r5 != 2) goto L7;
        r6 = r3.getShort(r4);
        goto L16
    L7:
        if (r5 != 4) goto L9;
        r6 = r3.getInt(r4);
        goto L16
    L9:
        if (r5 == 8) goto L13;
        return -1;
    L13:
        return r3.getLong(r4);
    }

    private static long readUInt(ReadBuf r3, int r4, int r5) {
        if (r5 == 1) goto L19;
        if (r5 == 2) goto L17;
        if (r5 == 4) goto L15;
        if (r5 == 8) goto L13;
        return -1;
    L13:
        return r3.getLong(r4);
    L15:
        return Unsigned.intToUnsignedLong(r3.getInt(r4));
    L17:
        return Unsigned.shortToUnsignedInt(r3.getShort(r4));
    L19:
        return Unsigned.byteToUnsignedInt(r3.get(r4));
    }

    static int toTypedVector(int r3, int r4) {
        if (r4 == 0) goto L18;
        if (r4 == 2) goto L16;
        if (r4 == 3) goto L14;
        if (r4 == 4) goto L12;
        return 0;
    L12:
        return r3 + 21;
    L14:
        return r3 + 18;
    L16:
        return r3 + 15;
    L18:
        return r3 + 10;
    }

    static int toTypedVectorElementType(int r3) {
        return r3 - 10;
    }

    public static Reference getRoot(ReadBuf r4) {
        int r3 = r4.limit();
        byte r5 = r4.get(r3 - 1);
        int r6 = r3 - 2;
        return new Reference(r4, r6 - r5, r5, Unsigned.byteToUnsignedInt(r4.get(r6)));
    }
}
