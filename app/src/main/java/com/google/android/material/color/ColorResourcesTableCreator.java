package com.google.android.material.color;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.ColorInt;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class ColorResourcesTableCreator {
    private static final byte ANDROID_PACKAGE_ID = 1;
    private static final PackageInfo ANDROID_PACKAGE_INFO = null;
    private static final byte APPLICATION_PACKAGE_ID = 127;
    private static final Comparator<ColorResource> COLOR_RESOURCE_COMPARATOR = null;
    private static final short HEADER_TYPE_PACKAGE = 512;
    private static final short HEADER_TYPE_RES_TABLE = 2;
    private static final short HEADER_TYPE_STRING_POOL = 1;
    private static final short HEADER_TYPE_TYPE = 513;
    private static final short HEADER_TYPE_TYPE_SPEC = 514;
    private static final String RESOURCE_TYPE_NAME_COLOR = "color";
    private static byte typeIdColor;

    static class ColorResource {
        private final short entryId;
        private final String name;
        private final byte packageId;
        private final byte typeId;

        @ColorInt
        private final int value;

        ColorResource(int r3, String r4, int r5) {
            this.name = r4;
            this.value = r5;
            this.entryId = (short) (65535 & r3);
            this.typeId = (byte) ((r3 >> 16) & 255);
            this.packageId = (byte) ((r3 >> 24) & 255);
        }

        static /* synthetic */ short access$000(ColorResource r3) {
            return r3.entryId;
        }

        static /* synthetic */ String access$100(ColorResource r3) {
            return r3.name;
        }

        static /* synthetic */ int access$1400(ColorResource r3) {
            return r3.value;
        }

        static /* synthetic */ byte access$200(ColorResource r3) {
            return r3.typeId;
        }

        static /* synthetic */ byte access$300(ColorResource r3) {
            return r3.packageId;
        }
    }

    private static class PackageChunk {
        private static final short HEADER_SIZE = 288;
        private static final int PACKAGE_NAME_MAX_LENGTH = 128;
        private final ResChunkHeader header;
        private final StringPoolChunk keyStrings;
        private final PackageInfo packageInfo;
        private final TypeSpecChunk typeSpecChunk;
        private final StringPoolChunk typeStrings;

        PackageChunk(PackageInfo r7, List<ColorResource> r8) {
            this.packageInfo = r7;
            int r3 = 0;
            this.typeStrings = new StringPoolChunk(false, new String[]{"?1", "?2", "?3", "?4", "?5", "color"});
            String[] r9 = new String[r8.size()];
        L4:
            if (r3 >= r8.size()) goto L6;
            r9[r3] = ColorResource.access$100(r8.get(r3));
            r3 = r3 + 1;
            goto L4
        L6:
            this.keyStrings = new StringPoolChunk(true, r9);
            this.typeSpecChunk = new TypeSpecChunk(r8);
            this.header = new ResChunkHeader(ColorResourcesTableCreator.HEADER_TYPE_PACKAGE, HEADER_SIZE, getChunkSize());
        }

        int getChunkSize() {
            return ((this.typeStrings.getChunkSize() + 288) + this.keyStrings.getChunkSize()) + this.typeSpecChunk.getChunkSizeWithTypeChunk();
        }

        void writeTo(ByteArrayOutputStream r5) throws IOException {
            this.header.writeTo(r5);
            r5.write(ColorResourcesTableCreator.access$500(PackageInfo.access$1000(this.packageInfo)));
            char[] r3 = PackageInfo.access$1100(this.packageInfo).toCharArray();
            int r4 = 0;
        L4:
            if (r4 >= 128) goto L10;
            if (r4 >= r3.length) goto L8;
            r5.write(ColorResourcesTableCreator.access$1200(r3[r4]));
        L9:
            r4 = r4 + 1;
            goto L4
        L8:
            r5.write(ColorResourcesTableCreator.access$1200(0));
            goto L9
        L10:
            r5.write(ColorResourcesTableCreator.access$500(288));
            r5.write(ColorResourcesTableCreator.access$500(0));
            r5.write(ColorResourcesTableCreator.access$500(this.typeStrings.getChunkSize() + 288));
            r5.write(ColorResourcesTableCreator.access$500(0));
            r5.write(ColorResourcesTableCreator.access$500(0));
            this.typeStrings.writeTo(r5);
            this.keyStrings.writeTo(r5);
            this.typeSpecChunk.writeTo(r5);
        }
    }

    static class PackageInfo {
        private final int id;
        private final String name;

        PackageInfo(int r3, String r4) {
            this.id = r3;
            this.name = r4;
        }

        static /* synthetic */ int access$1000(PackageInfo r3) {
            return r3.id;
        }

        static /* synthetic */ String access$1100(PackageInfo r3) {
            return r3.name;
        }
    }

    private static class ResChunkHeader {
        private final int chunkSize;
        private final short headerSize;
        private final short type;

        ResChunkHeader(short r3, short r4, int r5) {
            this.type = r3;
            this.headerSize = r4;
            this.chunkSize = r5;
        }

        void writeTo(ByteArrayOutputStream r3) throws IOException {
            r3.write(ColorResourcesTableCreator.access$600(this.type));
            r3.write(ColorResourcesTableCreator.access$600(this.headerSize));
            r3.write(ColorResourcesTableCreator.access$500(this.chunkSize));
        }
    }

    private static class ResEntry {
        private static final byte DATA_TYPE_AARRGGBB = 28;
        private static final short ENTRY_SIZE = 8;
        private static final short FLAG_PUBLIC = 2;
        private static final int SIZE = 16;
        private static final short VALUE_SIZE = 8;
        private final int data;
        private final int keyStringIndex;

        ResEntry(int r3, @ColorInt int r4) {
            this.keyStringIndex = r3;
            this.data = r4;
        }

        void writeTo(ByteArrayOutputStream r4) throws IOException {
            r4.write(ColorResourcesTableCreator.access$600(8));
            r4.write(ColorResourcesTableCreator.access$600(2));
            r4.write(ColorResourcesTableCreator.access$500(this.keyStringIndex));
            r4.write(ColorResourcesTableCreator.access$600(8));
            r4.write(new byte[]{0, DATA_TYPE_AARRGGBB});
            r4.write(ColorResourcesTableCreator.access$500(this.data));
        }
    }

    private static class ResTable {
        private static final short HEADER_SIZE = 12;
        private final ResChunkHeader header;
        private final List<PackageChunk> packageChunks;
        private final int packageCount;
        private final StringPoolChunk stringPool;

        ResTable(Map<PackageInfo, List<ColorResource>> r5) {
            this.packageChunks = new ArrayList();
            this.packageCount = r5.size();
            this.stringPool = new StringPoolChunk(new String[0]);
            Iterator<Map.Entry<PackageInfo, List<ColorResource>>> r6 = r5.entrySet().iterator();
        L4:
            if (r6.hasNext() == false) goto L6;
            Map.Entry<PackageInfo, List<ColorResource>> r3 = r6.next();
            List<ColorResource> r4 = r3.getValue();
            Collections.sort(r4, ColorResourcesTableCreator.access$400());
            this.packageChunks.add(new PackageChunk(r3.getKey(), r4));
            goto L4
        L6:
            this.header = new ResChunkHeader(2, 12, getOverallSize());
        }

        private int getOverallSize() {
            Iterator<PackageChunk> r3 = this.packageChunks.iterator();
            int r4 = 0;
        L4:
            if (r3.hasNext() == false) goto L7;
            r4 = r4 + r3.next().getChunkSize();
            goto L4
        L7:
            return (this.stringPool.getChunkSize() + 12) + r4;
        }

        void writeTo(ByteArrayOutputStream r3) throws IOException {
            this.header.writeTo(r3);
            r3.write(ColorResourcesTableCreator.access$500(this.packageCount));
            this.stringPool.writeTo(r3);
            Iterator<PackageChunk> r4 = this.packageChunks.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            r4.next().writeTo(r3);
            goto L4
        }
    }

    private static class StringPoolChunk {
        private static final int FLAG_UTF8 = 256;
        private static final short HEADER_SIZE = 28;
        private static final int STYLED_SPAN_LIST_END = -1;
        private final int chunkSize;
        private final ResChunkHeader header;
        private final int stringCount;
        private final List<Integer> stringIndex;
        private final List<byte[]> strings;
        private final int stringsPaddingSize;
        private final int stringsStart;
        private final int styledSpanCount;
        private final List<Integer> styledSpanIndex;
        private final List<List<StringStyledSpan>> styledSpans;
        private final int styledSpansStart;
        private final boolean utf8Encode;

        StringPoolChunk(String... r3) {
            this(false, r3);
        }

        private Pair<byte[], List<StringStyledSpan>> processString(String r3) {
            if (this.utf8Encode == false) goto L5;
            byte[] r4 = ColorResourcesTableCreator.access$800(r3);
        L7:
            return new Pair(r4, Collections.EMPTY_LIST);
        L5:
            r4 = ColorResourcesTableCreator.access$900(r3);
            goto L7
        }

        int getChunkSize() {
            return this.chunkSize;
        }

        void writeTo(ByteArrayOutputStream r4) throws IOException {
            this.header.writeTo(r4);
            r4.write(ColorResourcesTableCreator.access$500(this.stringCount));
            r4.write(ColorResourcesTableCreator.access$500(this.styledSpanCount));
            if (this.utf8Encode == false) goto L5;
            int r3 = 256;
        L6:
            r4.write(ColorResourcesTableCreator.access$500(r3));
            r4.write(ColorResourcesTableCreator.access$500(this.stringsStart));
            r4.write(ColorResourcesTableCreator.access$500(this.styledSpansStart));
            Iterator<Integer> r5 = this.stringIndex.iterator();
        L8:
            if (r5.hasNext() == false) goto L10;
            r4.write(ColorResourcesTableCreator.access$500(r5.next().intValue()));
            goto L8
        L10:
            Iterator<Integer> r6 = this.styledSpanIndex.iterator();
        L12:
            if (r6.hasNext() == false) goto L14;
            r4.write(ColorResourcesTableCreator.access$500(r6.next().intValue()));
            goto L12
        L14:
            Iterator<byte[]> r7 = this.strings.iterator();
        L16:
            if (r7.hasNext() == false) goto L18;
            r4.write(r7.next());
            goto L16
        L18:
            int r8 = this.stringsPaddingSize;
            if (r8 <= 0) goto L21;
            r4.write(new byte[r8]);
        L21:
            Iterator<List<StringStyledSpan>> r9 = this.styledSpans.iterator();
        L23:
            if (r9.hasNext() == false) goto L29;
            Iterator<StringStyledSpan> r10 = r9.next().iterator();
        L26:
            if (r10.hasNext() == false) goto L28;
            r10.next().writeTo(r4);
            goto L26
        L28:
            r4.write(ColorResourcesTableCreator.access$500(-1));
            goto L23
        L29:
            return;
        L5:
            r3 = 0;
            goto L6
        }

        StringPoolChunk(boolean r9, String... r10) {
            this.stringIndex = new ArrayList();
            this.styledSpanIndex = new ArrayList();
            this.strings = new ArrayList();
            this.styledSpans = new ArrayList();
            this.utf8Encode = r9;
            int r11 = r10.length;
            int r3 = 0;
            int r4 = 0;
            int r5 = 0;
        L3:
            if (r4 >= r11) goto L5;
            Pair<byte[], List<StringStyledSpan>> r6 = processString(r10[r4]);
            this.stringIndex.add(Integer.valueOf(r5));
            Object r7 = r6.first;
            r5 = r5 + ((byte[]) r7).length;
            this.strings.add((byte[]) r7);
            this.styledSpans.add((List) r6.second);
            r4 = r4 + 1;
            goto L3
        L5:
            Iterator<List<StringStyledSpan>> r12 = this.styledSpans.iterator();
            int r8 = 0;
        L7:
            if (r12.hasNext() == false) goto L13;
            List<StringStyledSpan> r13 = r12.next();
            Iterator<StringStyledSpan> r14 = r13.iterator();
        L10:
            if (r14.hasNext() == false) goto L12;
            StringStyledSpan r15 = r14.next();
            this.stringIndex.add(Integer.valueOf(r5));
            r5 = r5 + StringStyledSpan.access$700(r15).length;
            this.strings.add(StringStyledSpan.access$700(r15));
            goto L10
        L12:
            this.styledSpanIndex.add(Integer.valueOf(r8));
            r8 = r8 + ((r13.size() * 12) + 4);
            goto L7
        L13:
            int r16 = r5 % 4;
            if (r16 != 0) goto L16;
            int r17 = 0;
        L17:
            this.stringsPaddingSize = r17;
            int r18 = this.strings.size();
            this.stringCount = r18;
            this.styledSpanCount = this.strings.size() - r10.length;
            if ((this.strings.size() - r10.length) <= 0) goto L20;
            boolean r19 = true;
        L21:
            if (r19 == true) goto L23;
            this.styledSpanIndex.clear();
            this.styledSpans.clear();
        L23:
            int r20 = ((r18 * 4) + 28) + (this.styledSpanIndex.size() * 4);
            this.stringsStart = r20;
            int r21 = r5 + r17;
            if (r19 == false) goto L26;
            int r22 = r20 + r21;
        L27:
            this.styledSpansStart = r22;
            int r23 = r20 + r21;
            if (r19 == false) goto L30;
            r3 = r8;
        L30:
            int r24 = r23 + r3;
            this.chunkSize = r24;
            this.header = new ResChunkHeader(1, HEADER_SIZE, r24);
            return;
        L26:
            r22 = 0;
            goto L27
        L20:
            r19 = false;
            goto L21
        L16:
            r17 = 4 - r16;
            goto L17
        }
    }

    private static class StringStyledSpan {
        private int firstCharacterIndex;
        private int lastCharacterIndex;
        private int nameReference;
        private byte[] styleString;

        private StringStyledSpan() {
        }

        static /* synthetic */ byte[] access$700(StringStyledSpan r3) {
            return r3.styleString;
        }

        void writeTo(ByteArrayOutputStream r3) throws IOException {
            r3.write(ColorResourcesTableCreator.access$500(this.nameReference));
            r3.write(ColorResourcesTableCreator.access$500(this.firstCharacterIndex));
            r3.write(ColorResourcesTableCreator.access$500(this.lastCharacterIndex));
        }
    }

    private static class TypeChunk {
        private static final byte CONFIG_SIZE = 64;
        private static final short HEADER_SIZE = 84;
        private static final int OFFSET_NO_ENTRY = -1;
        private final byte[] config;
        private final int entryCount;
        private final ResChunkHeader header;
        private final int[] offsetTable;
        private final ResEntry[] resEntries;

        TypeChunk(List<ColorResource> r6, Set<Short> r7, int r8) {
            byte[] r3 = new byte[64];
            this.config = r3;
            this.entryCount = r8;
            short r4 = 0;
            r3[0] = CONFIG_SIZE;
            this.resEntries = new ResEntry[r6.size()];
            int r5 = 0;
        L4:
            if (r5 >= r6.size()) goto L6;
            this.resEntries[r5] = new ResEntry(r5, ColorResource.access$1400(r6.get(r5)));
            r5 = r5 + 1;
            goto L4
        L6:
            this.offsetTable = new int[r8];
            int r9 = 0;
        L7:
            if (r4 >= r8) goto L13;
            if (r7.contains(Short.valueOf(r4)) == false) goto L11;
            this.offsetTable[r4] = r9;
            r9 = r9 + 16;
        L12:
            r4 = (short) (r4 + 1);
            goto L7
        L11:
            this.offsetTable[r4] = -1;
            goto L12
        L13:
            this.header = new ResChunkHeader(ColorResourcesTableCreator.HEADER_TYPE_TYPE, HEADER_SIZE, getChunkSize());
        }

        private int getEntryStart() {
            return getOffsetTableSize() + 84;
        }

        private int getOffsetTableSize() {
            return this.offsetTable.length * 4;
        }

        int getChunkSize() {
            return getEntryStart() + (this.resEntries.length * 16);
        }

        void writeTo(ByteArrayOutputStream r6) throws IOException {
            this.header.writeTo(r6);
            int r3 = 0;
            r6.write(new byte[]{ColorResourcesTableCreator.access$1300(), 0, 0, 0});
            r6.write(ColorResourcesTableCreator.access$500(this.entryCount));
            r6.write(ColorResourcesTableCreator.access$500(getEntryStart()));
            r6.write(this.config);
            int[] r4 = this.offsetTable;
            int r5 = r4.length;
            int r7 = 0;
        L3:
            if (r7 >= r5) goto L5;
            r6.write(ColorResourcesTableCreator.access$500(r4[r7]));
            r7 = r7 + 1;
            goto L3
        L5:
            ResEntry[] r8 = this.resEntries;
            int r9 = r8.length;
        L6:
            if (r3 >= r9) goto L8;
            r8[r3].writeTo(r6);
            r3 = r3 + 1;
            goto L6
        }
    }

    private static class TypeSpecChunk {
        private static final short HEADER_SIZE = 16;
        private static final int SPEC_PUBLIC = 1073741824;
        private final int entryCount;
        private final int[] entryFlags;
        private final ResChunkHeader header;
        private final TypeChunk typeChunk;

        TypeSpecChunk(List<ColorResource> r6) {
            this.entryCount = ColorResource.access$000(r6.get(r6.size() - 1)) + 1;
            HashSet r3 = new HashSet();
            Iterator<ColorResource> r4 = r6.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            r3.add(Short.valueOf(ColorResource.access$000(r4.next())));
            goto L4
        L6:
            this.entryFlags = new int[this.entryCount];
            short r5 = 0;
        L8:
            if (r5 >= this.entryCount) goto L13;
            if (r3.contains(Short.valueOf(r5)) == false) goto L12;
            this.entryFlags[r5] = 1073741824;
        L12:
            r5 = (short) (r5 + 1);
            goto L8
        L13:
            this.header = new ResChunkHeader(ColorResourcesTableCreator.HEADER_TYPE_TYPE_SPEC, 16, getChunkSize());
            this.typeChunk = new TypeChunk(r6, r3, this.entryCount);
        }

        private int getChunkSize() {
            return (this.entryCount * 4) + 16;
        }

        int getChunkSizeWithTypeChunk() {
            return getChunkSize() + this.typeChunk.getChunkSize();
        }

        void writeTo(ByteArrayOutputStream r5) throws IOException {
            this.header.writeTo(r5);
            int r3 = 0;
            r5.write(new byte[]{ColorResourcesTableCreator.access$1300(), 0, 0, 0});
            r5.write(ColorResourcesTableCreator.access$500(this.entryCount));
            int[] r4 = this.entryFlags;
            int r6 = r4.length;
        L3:
            if (r3 >= r6) goto L5;
            r5.write(ColorResourcesTableCreator.access$500(r4[r3]));
            r3 = r3 + 1;
            goto L3
        L5:
            this.typeChunk.writeTo(r5);
        }
    }

    static {
        ANDROID_PACKAGE_INFO = new PackageInfo(1, "android");
        COLOR_RESOURCE_COMPARATOR = new AnonymousClass1();
    }

    private ColorResourcesTableCreator() {
    }

    static /* synthetic */ byte[] access$1200(char r3) {
        return charToByteArray(r3);
    }

    static /* synthetic */ byte access$1300() {
        return typeIdColor;
    }

    static /* synthetic */ Comparator access$400() {
        return COLOR_RESOURCE_COMPARATOR;
    }

    static /* synthetic */ byte[] access$500(int r3) {
        return intToByteArray(r3);
    }

    static /* synthetic */ byte[] access$600(short r3) {
        return shortToByteArray(r3);
    }

    static /* synthetic */ byte[] access$800(String r3) {
        return stringToByteArrayUtf8(r3);
    }

    static /* synthetic */ byte[] access$900(String r3) {
        return stringToByteArray(r3);
    }

    private static byte[] charToByteArray(char r3) {
        return new byte[]{(byte) (r3 & 255), (byte) ((r3 >> '\b') & 255)};
    }

    static byte[] create(Context r8, Map<Integer, Integer> r9) throws IOException {
        if (r9.entrySet().isEmpty() == true) goto L30;
        PackageInfo r3 = new PackageInfo(127, r8.getPackageName());
        HashMap r4 = new HashMap();
        Iterator<Map.Entry<Integer, Integer>> r10 = r9.entrySet().iterator();
        ColorResource r5 = null;
    L6:
        if (r10.hasNext() == false) goto L23;
        Map.Entry<Integer, Integer> r6 = r10.next();
        ColorResource r7 = new ColorResource(r6.getKey().intValue(), r8.getResources().getResourceName(r6.getKey().intValue()), r6.getValue().intValue());
        if (r8.getResources().getResourceTypeName(r6.getKey().intValue()).equals("color") == false) goto L22;
        if (ColorResource.access$300(r7) != 1) goto L13;
        PackageInfo r11 = ANDROID_PACKAGE_INFO;
    L16:
        if (r4.containsKey(r11) == true) goto L18;
        r4.put(r11, new ArrayList());
    L18:
        ((List) r4.get(r11)).add(r7);
        r5 = r7;
        goto L6
    L13:
        if (ColorResource.access$300(r7) != 127) goto L20;
        r11 = r3;
        goto L16
    L20:
        throw new IllegalArgumentException("Not supported with unknown package id: " + ColorResource.access$300(r7));
    L22:
        throw new IllegalArgumentException("Non color resource found: name=" + ColorResource.access$100(r7) + ", typeId=" + Integer.toHexString(ColorResource.access$200(r7) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    L23:
        byte r12 = ColorResource.access$200(r5);
        typeIdColor = r12;
        if (r12 == 0) goto L28;
        ByteArrayOutputStream r13 = new ByteArrayOutputStream();
        new ResTable(r4).writeTo(r13);
        return r13.toByteArray();
    L28:
        throw new IllegalArgumentException("No color resources found for harmonization.");
    L30:
        throw new IllegalArgumentException("No color resources provided for harmonization.");
    }

    private static byte[] intToByteArray(int r5) {
        return new byte[]{(byte) (r5 & 255), (byte) ((r5 >> 8) & 255), (byte) ((r5 >> 16) & 255), (byte) ((r5 >> 24) & 255)};
    }

    private static byte[] shortToByteArray(short r3) {
        return new byte[]{(byte) (r3 & 255), (byte) ((r3 >> 8) & 255)};
    }

    private static byte[] stringToByteArray(String r9) {
        char[] r10 = r9.toCharArray();
        int r3 = r10.length * 2;
        byte[] r4 = new byte[r3 + 4];
        byte[] r5 = shortToByteArray((short) r10.length);
        r4[0] = r5[0];
        r4[1] = r5[1];
        int r6 = 0;
    L4:
        if (r6 >= r10.length) goto L6;
        byte[] r7 = charToByteArray(r10[r6]);
        int r8 = r6 * 2;
        r4[r8 + 2] = r7[0];
        r4[r8 + 3] = r7[1];
        r6 = r6 + 1;
        goto L4
    L6:
        r4[r3 + 2] = 0;
        r4[r3 + 3] = 0;
        return r4;
    }

    private static byte[] stringToByteArrayUtf8(String r5) {
        byte[] r6 = r5.getBytes(Charset.forName("UTF-8"));
        byte r3 = (byte) r6.length;
        int r4 = r6.length;
        byte[] r7 = new byte[r4 + 3];
        System.arraycopy(r6, 0, r7, 2, r3);
        r7[1] = r3;
        r7[0] = r3;
        r7[r4 + 2] = 0;
        return r7;
    }
}
