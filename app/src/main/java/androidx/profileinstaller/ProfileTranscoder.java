package androidx.profileinstaller;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
class ProfileTranscoder {
    private static final int FIRST_FLAG = 1;
    private static final int HOT = 1;
    private static final int INLINE_CACHE_MEGAMORPHIC_ENCODING = 7;
    private static final int INLINE_CACHE_MISSING_TYPES_ENCODING = 6;
    private static final int LAST_FLAG = 4;
    static final byte[] MAGIC_PROF = null;
    static final byte[] MAGIC_PROFM = null;
    private static final int POST_STARTUP = 4;
    private static final int STARTUP = 2;

    static {
        MAGIC_PROF = new byte[]{112, 114, 111, 0};
        MAGIC_PROFM = new byte[]{112, 114, 109, 0};
    }

    private ProfileTranscoder() {
    }

    private static int computeMethodFlags(@NonNull DexProfileData r3) {
        Iterator<Map.Entry<Integer, Integer>> r4 = r3.methods.entrySet().iterator();
        int r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L6;
        r5 = r5 | r4.next().getValue().intValue();
        goto L4
    L6:
        return r5;
    }

    @NonNull
    private static byte[] createCompressibleBody(@NonNull DexProfileData[] r8, @NonNull byte[] r9) throws IOException {
        int r3 = r8.length;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r3) goto L5;
        DexProfileData r7 = r8[r5];
        r6 = r6 + ((((Encoding.utf8Length(generateDexKey(r7.apkName, r7.dexName, r9)) + 16) + (r7.classSetSize * 2)) + r7.hotMethodRegionSize) + getMethodBitmapStorageSize(r7.numMethodIds));
        r5 = r5 + 1;
        goto L3
    L5:
        ByteArrayOutputStream r10 = new ByteArrayOutputStream(r6);
        if (Arrays.equals(r9, ProfileVersion.V009_O_MR1) == false) goto L10;
        int r11 = r8.length;
    L8:
        if (r4 >= r11) goto L17;
        DexProfileData r12 = r8[r4];
        writeLineHeader(r10, r12, generateDexKey(r12.apkName, r12.dexName, r9));
        writeLineData(r10, r12);
        r4 = r4 + 1;
    L17:
        if (r10.size() != r6) goto L21;
        return r10.toByteArray();
    L21:
        throw Encoding.error("The bytes saved do not match expectation. actual=" + r10.size() + " expected=" + r6);
    L10:
        int r13 = r8.length;
        int r14 = 0;
    L11:
        if (r14 >= r13) goto L13;
        DexProfileData r15 = r8[r14];
        writeLineHeader(r10, r15, generateDexKey(r15.apkName, r15.dexName, r9));
        r14 = r14 + 1;
        goto L11
    L13:
        int r16 = r8.length;
    L14:
        if (r4 >= r16) goto L17;
        writeLineData(r10, r8[r4]);
        r4 = r4 + 1;
        goto L14
    }

    private static WritableFileSection createCompressibleClassSection(@NonNull DexProfileData[] r5) throws IOException {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        int r4 = 0;
        int r6 = 0;
    L20:
    L6:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L17
    L19:
        throw th;
    L17:
        th = move-exception;
        th.addSuppressed(th);
        goto L19
    L4:
        if (r4 >= r5.length) goto L8;
        DexProfileData r7 = r5[r4];     // Catch: Throwable -> L6
        Encoding.writeUInt16(r3, r4);     // Catch: Throwable -> L6
        Encoding.writeUInt16(r3, r7.classSetSize);     // Catch: Throwable -> L6
        r6 = (r6 + 4) + (r7.classSetSize * 2);     // Catch: Throwable -> L6
        writeClasses(r3, r7);     // Catch: Throwable -> L6
        r4 = r4 + 1;     // Catch: Throwable -> L6
        goto L20
    L8:
        byte[] r8 = r3.toByteArray();     // Catch: Throwable -> L6
        if (r6 != r8.length) goto L14;
        WritableFileSection r9 = new WritableFileSection(FileSectionType.CLASSES, r6, r8, true);     // Catch: Throwable -> L6
        r3.close();
        return r9;
    L14:
        throw Encoding.error("Expected size " + r6 + ", does not match actual size " + r8.length);     // Catch: Throwable -> L6
    }

    private static WritableFileSection createCompressibleMethodsSection(@NonNull DexProfileData[] r9) throws IOException {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        int r4 = 0;
        int r5 = 0;
    L20:
    L6:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L17
    L19:
        throw th;
    L17:
        th = move-exception;
        th.addSuppressed(th);
        goto L19
    L4:
        if (r4 >= r9.length) goto L8;
        DexProfileData r6 = r9[r4];     // Catch: Throwable -> L6
        int r7 = computeMethodFlags(r6);     // Catch: Throwable -> L6
        byte[] r8 = createMethodBitmapRegionForS(r7, r6);     // Catch: Throwable -> L6
        byte[] r10 = createMethodsWithInlineCaches(r6);     // Catch: Throwable -> L6
        Encoding.writeUInt16(r3, r4);     // Catch: Throwable -> L6
        int r11 = (r8.length + 2) + r10.length;     // Catch: Throwable -> L6
        Encoding.writeUInt32(r3, r11);     // Catch: Throwable -> L6
        Encoding.writeUInt16(r3, r7);     // Catch: Throwable -> L6
        r3.write(r8);     // Catch: Throwable -> L6
        r3.write(r10);     // Catch: Throwable -> L6
        r5 = (r5 + 6) + r11;     // Catch: Throwable -> L6
        r4 = r4 + 1;     // Catch: Throwable -> L6
        goto L20
    L8:
        byte[] r12 = r3.toByteArray();     // Catch: Throwable -> L6
        if (r5 != r12.length) goto L14;
        WritableFileSection r13 = new WritableFileSection(FileSectionType.METHODS, r5, r12, true);     // Catch: Throwable -> L6
        r3.close();
        return r13;
    L14:
        throw Encoding.error("Expected size " + r5 + ", does not match actual size " + r12.length);     // Catch: Throwable -> L6
    }

    private static byte[] createMethodBitmapRegionForS(int r3, @NonNull DexProfileData r4) throws IOException {
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();
        writeMethodBitmapForS(r5, r3, r4);     // Catch: Throwable -> L6
        byte[] r6 = r5.toByteArray();     // Catch: Throwable -> L6
        r5.close();
        return r6;
    L6:
        th = move-exception;
        r5.close();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    private static byte[] createMethodsWithInlineCaches(@NonNull DexProfileData r3) throws IOException {
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();
        writeMethodsWithInlineCaches(r4, r3);     // Catch: Throwable -> L6
        byte[] r5 = r4.toByteArray();     // Catch: Throwable -> L6
        r4.close();
        return r5;
    L6:
        th = move-exception;
        r4.close();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    @NonNull
    private static String enforceSeparator(@NonNull String r3, @NonNull String r4) {
        if ("!".equals(r4) == false) goto L7;
        return r3.replace(":", "!");
    L7:
        if (":".equals(r4) == true) goto L9;
        return r3;
    L9:
        return r3.replace("!", ":");
    }

    @NonNull
    private static String extractKey(@NonNull String r3) {
        int r4 = r3.indexOf("!");
        if (r4 >= 0) goto L5;
        r4 = r3.indexOf(":");
    L5:
        if (r4 > 0) goto L7;
        return r3;
    L7:
        return r3.substring(r4 + 1);
    }

    @Nullable
    private static DexProfileData findByDexName(@NonNull DexProfileData[] r3, @NonNull String r4) {
        if (r3.length > 0) goto L5;
        return null;
    L5:
        String r5 = extractKey(r4);
        int r6 = 0;
    L7:
        if (r6 >= r3.length) goto L13;
        if (r3[r6].dexName.equals(r5) == true) goto L11;
        r6 = r6 + 1;
        goto L7
    L11:
        return r3[r6];
    L13:
        return null;
    }

    @NonNull
    private static String generateDexKey(@NonNull String r3, @NonNull String r4, @NonNull byte[] r5) {
        String r6 = ProfileVersion.dexKeySeparator(r5);
        if (r3.length() > 0) goto L7;
        return enforceSeparator(r4, r6);
    L7:
        if (r4.equals("classes.dex") == false) goto L10;
        return r3;
    L10:
        if (r4.contains("!") == true) goto L20;
        if (r4.contains(":") == true) goto L20;
        if (r4.endsWith(".apk") == false) goto L18;
        return r4;
    L18:
        return r3 + ProfileVersion.dexKeySeparator(r5) + r4;
    L20:
        return enforceSeparator(r4, r6);
    }

    private static int getMethodBitmapStorageSize(int r3) {
        return roundUpToByte(r3 * 2) / 8;
    }

    private static int getMethodBitmapStorageSizeForS(int r3, int r4) {
        return roundUpToByte(Integer.bitCount(r3 & (-2)) * r4) / 8;
    }

    private static int methodFlagBitmapIndex(int r3, int r4, int r5) {
        if (r3 == 1) goto L14;
        if (r3 != 2) goto L7;
        return r4;
    L7:
        if (r3 != 4) goto L11;
        return r4 + r5;
    L11:
        throw Encoding.error("Unexpected flag: " + r3);
    L14:
        throw Encoding.error("HOT methods are not stored in the bitmap");
    }

    private static int[] readClasses(@NonNull InputStream r4, int r5) throws IOException {
        int[] r3 = new int[r5];
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r7 = r7 + Encoding.readUInt16(r4);
        r3[r6] = r7;
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    private static int readFlagsFromBitmap(@NonNull BitSet r3, int r4, int r5) {
        int r6 = 2;
        if (r3.get(methodFlagBitmapIndex(2, r4, r5)) == true) goto L7;
        r6 = 0;
    L7:
        if (r3.get(methodFlagBitmapIndex(4, r4, r5)) == true) goto L9;
        return r6;
    L9:
        return r6 | 4;
    }

    static byte[] readHeader(@NonNull InputStream r3, @NonNull byte[] r4) throws IOException {
        if (Arrays.equals(r4, Encoding.read(r3, r4.length)) == false) goto L7;
        return Encoding.read(r3, ProfileVersion.V010_P.length);
    L7:
        throw Encoding.error("Invalid magic");
    }

    private static void readHotMethodRegion(@NonNull InputStream r5, @NonNull DexProfileData r6) throws IOException {
        int r3 = r5.available() - r6.hotMethodRegionSize;
        int r4 = 0;
    L4:
        if (r5.available() <= r3) goto L9;
        r4 = r4 + Encoding.readUInt16(r5);
        r6.methods.put(Integer.valueOf(r4), 1);
        int r7 = Encoding.readUInt16(r5);
    L6:
        if (r7 <= 0) goto L4;
        skipInlineCache(r5);
        r7 = r7 - 1;
        goto L6
    L9:
        if (r5.available() != r3) goto L12;
        return;
    L12:
        throw Encoding.error("Read too much data during profile line parse");
    }

    @NonNull
    static DexProfileData[] readMeta(@NonNull InputStream r3, @NonNull byte[] r4, @NonNull byte[] r5, DexProfileData[] r6) throws IOException {
        if (Arrays.equals(r4, ProfileVersion.METADATA_V001_N) == false) goto L11;
        if (Arrays.equals(ProfileVersion.V015_S, r5) == true) goto L9;
        return readMetadata001(r3, r4, r6);
    L9:
        throw Encoding.error("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
    L11:
        if (Arrays.equals(r4, ProfileVersion.METADATA_V002) == false) goto L15;
        return readMetadataV002(r3, r5, r6);
    L15:
        throw Encoding.error("Unsupported meta version");
    }

    @NonNull
    static DexProfileData[] readMetadata001(@NonNull InputStream r4, @NonNull byte[] r5, DexProfileData[] r6) throws IOException {
        if (Arrays.equals(r5, ProfileVersion.METADATA_V001_N) == false) goto L19;
        int r7 = Encoding.readUInt8(r4);
        long r3 = Encoding.readUInt32(r4);
        byte[] r8 = Encoding.readCompressed(r4, (int) Encoding.readUInt32(r4), (int) r3);
        if (r4.read() > 0) goto L17;
        ByteArrayInputStream r9 = new ByteArrayInputStream(r8);
        DexProfileData[] r10 = readMetadataForNBody(r9, r7, r6);     // Catch: Throwable -> L10
        r9.close();
        return r10;
    L10:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L13
    L15:
        throw th;
    L13:
        th = move-exception;
        th.addSuppressed(th);
        goto L15
    L17:
        throw Encoding.error("Content found after the end of file");
    L19:
        throw Encoding.error("Unsupported meta version");
    }

    @NonNull
    private static DexProfileData[] readMetadataForNBody(@NonNull InputStream r6, int r7, DexProfileData[] r8) throws IOException {
        int r3 = 0;
        if (r6.available() != 0) goto L7;
        return new DexProfileData[0];
    L7:
        if (r7 != r8.length) goto L19;
        String[] r4 = new String[r7];
        int[] r5 = new int[r7];
        int r9 = 0;
    L9:
        if (r9 >= r7) goto L11;
        int r10 = Encoding.readUInt16(r6);
        r5[r9] = Encoding.readUInt16(r6);
        r4[r9] = Encoding.readString(r6, r10);
        r9 = r9 + 1;
    L11:
        if (r3 >= r7) goto L17;
        DexProfileData r11 = r8[r3];
        if (r11.dexName.equals(r4[r3]) == false) goto L16;
        int r12 = r5[r3];
        r11.classSetSize = r12;
        r11.classes = readClasses(r6, r12);
        r3 = r3 + 1;
        goto L11
    L16:
        throw Encoding.error("Order of dexfiles in metadata did not match baseline");
    L17:
        return r8;
    L19:
        throw Encoding.error("Mismatched number of dex files found in metadata");
    }

    @NonNull
    static DexProfileData[] readMetadataV002(@NonNull InputStream r5, @NonNull byte[] r6, DexProfileData[] r7) throws IOException {
        int r3 = Encoding.readUInt16(r5);
        long r4 = Encoding.readUInt32(r5);
        byte[] r8 = Encoding.readCompressed(r5, (int) Encoding.readUInt32(r5), (int) r4);
        if (r5.read() > 0) goto L15;
        ByteArrayInputStream r9 = new ByteArrayInputStream(r8);
        DexProfileData[] r10 = readMetadataV002Body(r9, r6, r3, r7);     // Catch: Throwable -> L8
        r9.close();
        return r10;
    L8:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L11
    L13:
        throw th;
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    L15:
        throw Encoding.error("Content found after the end of file");
    }

    @NonNull
    private static DexProfileData[] readMetadataV002Body(@NonNull InputStream r6, @NonNull byte[] r7, int r8, DexProfileData[] r9) throws IOException {
        int r3 = 0;
        if (r6.available() != 0) goto L7;
        return new DexProfileData[0];
    L7:
        if (r8 != r9.length) goto L19;
    L8:
        if (r3 >= r8) goto L17;
        Encoding.readUInt16(r6);
        String r4 = Encoding.readString(r6, Encoding.readUInt16(r6));
        long r5 = Encoding.readUInt32(r6);
        int r10 = Encoding.readUInt16(r6);
        DexProfileData r11 = findByDexName(r9, r4);
        if (r11 == null) goto L16;
        r11.mTypeIdCount = r5;
        int[] r12 = readClasses(r6, r10);
        if (Arrays.equals(r7, ProfileVersion.V001_N) == false) goto L14;
        r11.classSetSize = r10;
        r11.classes = r12;
    L14:
        r3 = r3 + 1;
        goto L8
    L16:
        throw Encoding.error("Missing profile key: " + r4);
    L17:
        return r9;
    L19:
        throw Encoding.error("Mismatched number of dex files found in metadata");
    }

    private static void readMethodBitmap(@NonNull InputStream r6, @NonNull DexProfileData r7) throws IOException {
        BitSet r8 = BitSet.valueOf(Encoding.read(r6, Encoding.bitsToBytes(r7.numMethodIds * 2)));
        int r3 = 0;
    L3:
        int r4 = r7.numMethodIds;
        if (r3 >= r4) goto L12;
        int r5 = readFlagsFromBitmap(r8, r3, r4);
        if (r5 == 0) goto L11;
        Integer r9 = r7.methods.get(Integer.valueOf(r3));
        if (r9 != null) goto L10;
        r9 = 0;
    L10:
        r7.methods.put(Integer.valueOf(r3), Integer.valueOf(r5 | r9.intValue()));
    L11:
        r3 = r3 + 1;
        goto L3
    }

    @NonNull
    static DexProfileData[] readProfile(@NonNull InputStream r4, @NonNull byte[] r5, @NonNull String r6) throws IOException {
        if (Arrays.equals(r5, ProfileVersion.V010_P) == false) goto L19;
        int r7 = Encoding.readUInt8(r4);
        long r3 = Encoding.readUInt32(r4);
        byte[] r8 = Encoding.readCompressed(r4, (int) Encoding.readUInt32(r4), (int) r3);
        if (r4.read() > 0) goto L17;
        ByteArrayInputStream r9 = new ByteArrayInputStream(r8);
        DexProfileData[] r10 = readUncompressedBody(r9, r6, r7);     // Catch: Throwable -> L10
        r9.close();
        return r10;
    L10:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L13
    L15:
        throw th;
    L13:
        th = move-exception;
        th.addSuppressed(th);
        goto L15
    L17:
        throw Encoding.error("Content found after the end of file");
    L19:
        throw Encoding.error("Unsupported version");
    }

    @NonNull
    private static DexProfileData[] readUncompressedBody(@NonNull InputStream r18, @NonNull String r19, int r20) throws IOException {
        int r3 = 0;
        if (r18.available() == 0) goto L5;
        DexProfileData[] r4 = new DexProfileData[r20];
        int r5 = 0;
    L7:
        if (r5 >= r20) goto L9;
        int r6 = Encoding.readUInt16(r18);
        int r13 = Encoding.readUInt16(r18);
        long r7 = Encoding.readUInt32(r18);
        r4[r5] = new DexProfileData(r19, Encoding.readString(r18, r6), Encoding.readUInt32(r18), 0, r13, (int) r7, (int) Encoding.readUInt32(r18), new int[r13], new TreeMap());
        r5 = r5 + 1;
    L9:
        if (r3 >= r20) goto L11;
        DexProfileData r8 = r4[r3];
        readHotMethodRegion(r18, r8);
        r8.classes = readClasses(r18, r8.classSetSize);
        readMethodBitmap(r18, r8);
        r3 = r3 + 1;
        goto L9
    L11:
        return r4;
    L5:
        return new DexProfileData[0];
    }

    private static int roundUpToByte(int r3) {
        return (r3 + 7) & (-8);
    }

    private static void setMethodBitmapBit(@NonNull byte[] r3, int r4, int r5, @NonNull DexProfileData r6) {
        int r7 = methodFlagBitmapIndex(r4, r5, r6.numMethodIds);
        int r8 = r7 / 8;
        int r9 = 1 << (r7 % 8);
        r3[r8] = (byte) (r9 | r3[r8]);
    }

    private static void skipInlineCache(@NonNull InputStream r3) throws IOException {
        Encoding.readUInt16(r3);
        int r4 = Encoding.readUInt8(r3);
        if (r4 != 6) goto L6;
        return;
    L6:
        if (r4 == 7) goto L16;
    L8:
        if (r4 <= 0) goto L17;
        Encoding.readUInt8(r3);
        int r5 = Encoding.readUInt8(r3);
    L10:
        if (r5 <= 0) goto L12;
        Encoding.readUInt16(r3);
        r5 = r5 - 1;
        goto L10
    L12:
        r4 = r4 - 1;
        goto L8
    L17:
        return;
    }

    static boolean transcodeAndWriteBody(@NonNull OutputStream r3, @NonNull byte[] r4, @NonNull DexProfileData[] r5) throws IOException {
        if (Arrays.equals(r4, ProfileVersion.V015_S) == false) goto L7;
        writeProfileForS(r3, r5);
        return true;
    L7:
        if (Arrays.equals(r4, ProfileVersion.V010_P) == false) goto L11;
        writeProfileForP(r3, r5);
        return true;
    L11:
        if (Arrays.equals(r4, ProfileVersion.V005_O) == false) goto L15;
        writeProfileForO(r3, r5);
        return true;
    L15:
        if (Arrays.equals(r4, ProfileVersion.V009_O_MR1) == false) goto L19;
        writeProfileForO_MR1(r3, r5);
        return true;
    L19:
        if (Arrays.equals(r4, ProfileVersion.V001_N) == false) goto L22;
        writeProfileForN(r3, r5);
        return true;
    L22:
        return false;
    }

    private static void writeClasses(@NonNull OutputStream r4, @NonNull DexProfileData r5) throws IOException {
        int[] r6 = r5.classes;
        int r3 = r6.length;
        int r7 = 0;
        int r8 = 0;
    L3:
        if (r7 >= r3) goto L5;
        int r9 = r6[r7];
        Encoding.writeUInt16(r4, r9 - r8);
        r7 = r7 + 1;
        r8 = r9;
        goto L3
    }

    private static WritableFileSection writeDexFileSection(@NonNull DexProfileData[] r7) throws IOException {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        Encoding.writeUInt16(r3, r7.length);     // Catch: Throwable -> L7
        int r4 = 2;
        int r5 = 0;
    L5:
        if (r5 >= r7.length) goto L9;
        DexProfileData r6 = r7[r5];     // Catch: Throwable -> L7
        Encoding.writeUInt32(r3, r6.dexChecksum);     // Catch: Throwable -> L7
        Encoding.writeUInt32(r3, r6.mTypeIdCount);     // Catch: Throwable -> L7
        Encoding.writeUInt32(r3, r6.numMethodIds);     // Catch: Throwable -> L7
        String r8 = generateDexKey(r6.apkName, r6.dexName, ProfileVersion.V015_S);     // Catch: Throwable -> L7
        int r9 = Encoding.utf8Length(r8);     // Catch: Throwable -> L7
        Encoding.writeUInt16(r3, r9);     // Catch: Throwable -> L7
        r4 = (r4 + 14) + r9;     // Catch: Throwable -> L7
        Encoding.writeString(r3, r8);     // Catch: Throwable -> L7
        r5 = r5 + 1;     // Catch: Throwable -> L7
        goto L5
    L9:
        byte[] r10 = r3.toByteArray();     // Catch: Throwable -> L7
        if (r4 != r10.length) goto L15;
        WritableFileSection r11 = new WritableFileSection(FileSectionType.DEX_FILES, r4, r10, false);     // Catch: Throwable -> L7
        r3.close();
        return r11;
    L15:
        throw Encoding.error("Expected size " + r4 + ", does not match actual size " + r10.length);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L18
    L20:
        throw th;
    L18:
        th = move-exception;
        th.addSuppressed(th);
        goto L20
    }

    static void writeHeader(@NonNull OutputStream r3, byte[] r4) throws IOException {
        r3.write(MAGIC_PROF);
        r3.write(r4);
    }

    private static void writeLineData(@NonNull OutputStream r3, @NonNull DexProfileData r4) throws IOException {
        writeMethodsWithInlineCaches(r3, r4);
        writeClasses(r3, r4);
        writeMethodBitmap(r3, r4);
    }

    private static void writeLineHeader(@NonNull OutputStream r3, @NonNull DexProfileData r4, @NonNull String r5) throws IOException {
        Encoding.writeUInt16(r3, Encoding.utf8Length(r5));
        Encoding.writeUInt16(r3, r4.classSetSize);
        Encoding.writeUInt32(r3, r4.hotMethodRegionSize);
        Encoding.writeUInt32(r3, r4.dexChecksum);
        Encoding.writeUInt32(r3, r4.numMethodIds);
        Encoding.writeString(r3, r5);
    }

    private static void writeMethodBitmap(@NonNull OutputStream r5, @NonNull DexProfileData r6) throws IOException {
        byte[] r3 = new byte[getMethodBitmapStorageSize(r6.numMethodIds)];
        Iterator<Map.Entry<Integer, Integer>> r4 = r6.methods.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        Map.Entry<Integer, Integer> r7 = r4.next();
        int r8 = r7.getKey().intValue();
        int r9 = r7.getValue().intValue();
        if ((r9 & 2) == 0) goto L9;
        setMethodBitmapBit(r3, 2, r8, r6);
    L9:
        if ((r9 & 4) == 0) goto L4;
        setMethodBitmapBit(r3, 4, r8, r6);
        goto L4
    L11:
        r5.write(r3);
    }

    private static void writeMethodBitmapForS(@NonNull OutputStream r10, int r11, @NonNull DexProfileData r12) throws IOException {
        byte[] r3 = new byte[getMethodBitmapStorageSizeForS(r11, r12.numMethodIds)];
        Iterator<Map.Entry<Integer, Integer>> r4 = r12.methods.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L17;
        Map.Entry<Integer, Integer> r5 = r4.next();
        int r6 = r5.getKey().intValue();
        int r7 = r5.getValue().intValue();
        int r8 = 0;
        int r9 = 1;
    L7:
        if (r9 > 4) goto L4;
        if (r9 == 1) goto L9;
        if ((r9 & r11) == 0) goto L9;
        if ((r9 & r7) != r9) goto L16;
        int r13 = (r12.numMethodIds * r8) + r6;
        int r14 = r13 / 8;
        r3[r14] = (byte) ((1 << (r13 % 8)) | r3[r14]);
    L16:
        r8 = r8 + 1;
    L9:
        r9 = r9 << 1;
        goto L7
    L17:
        r10.write(r3);
    }

    private static void writeMethodsWithInlineCaches(@NonNull OutputStream r4, @NonNull DexProfileData r5) throws IOException {
        Iterator<Map.Entry<Integer, Integer>> r6 = r5.methods.entrySet().iterator();
        int r3 = 0;
    L4:
        if (r6.hasNext() == false) goto L9;
        Map.Entry<Integer, Integer> r7 = r6.next();
        int r8 = r7.getKey().intValue();
        if ((r7.getValue().intValue() & 1) == 0) goto L4;
        Encoding.writeUInt16(r4, r8 - r3);
        Encoding.writeUInt16(r4, 0);
        r3 = r8;
        goto L4
    }

    private static void writeProfileForN(@NonNull OutputStream r7, @NonNull DexProfileData[] r8) throws IOException {
        Encoding.writeUInt16(r7, r8.length);
        int r3 = r8.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L12;
        DexProfileData r5 = r8[r4];
        String r6 = generateDexKey(r5.apkName, r5.dexName, ProfileVersion.V001_N);
        Encoding.writeUInt16(r7, Encoding.utf8Length(r6));
        Encoding.writeUInt16(r7, r5.methods.size());
        Encoding.writeUInt16(r7, r5.classes.length);
        Encoding.writeUInt32(r7, r5.dexChecksum);
        Encoding.writeString(r7, r6);
        Iterator<Integer> r9 = r5.methods.keySet().iterator();
    L6:
        if (r9.hasNext() == false) goto L8;
        Encoding.writeUInt16(r7, r9.next().intValue());
        goto L6
    L8:
        int[] r10 = r5.classes;
        int r11 = r10.length;
        int r12 = 0;
    L9:
        if (r12 >= r11) goto L11;
        Encoding.writeUInt16(r7, r10[r12]);
        r12 = r12 + 1;
        goto L9
    L11:
        r4 = r4 + 1;
        goto L3
    }

    private static void writeProfileForO(@NonNull OutputStream r8, @NonNull DexProfileData[] r9) throws IOException {
        Encoding.writeUInt8(r8, r9.length);
        int r3 = r9.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L12;
        DexProfileData r5 = r9[r4];
        int r6 = r5.methods.size() * 4;
        String r7 = generateDexKey(r5.apkName, r5.dexName, ProfileVersion.V005_O);
        Encoding.writeUInt16(r8, Encoding.utf8Length(r7));
        Encoding.writeUInt16(r8, r5.classes.length);
        Encoding.writeUInt32(r8, r6);
        Encoding.writeUInt32(r8, r5.dexChecksum);
        Encoding.writeString(r8, r7);
        Iterator<Integer> r10 = r5.methods.keySet().iterator();
    L6:
        if (r10.hasNext() == false) goto L8;
        Encoding.writeUInt16(r8, r10.next().intValue());
        Encoding.writeUInt16(r8, 0);
        goto L6
    L8:
        int[] r11 = r5.classes;
        int r12 = r11.length;
        int r13 = 0;
    L9:
        if (r13 >= r12) goto L11;
        Encoding.writeUInt16(r8, r11[r13]);
        r13 = r13 + 1;
        goto L9
    L11:
        r4 = r4 + 1;
        goto L3
    }

    private static void writeProfileForO_MR1(@NonNull OutputStream r3, @NonNull DexProfileData[] r4) throws IOException {
        byte[] r5 = createCompressibleBody(r4, ProfileVersion.V009_O_MR1);
        Encoding.writeUInt8(r3, r4.length);
        Encoding.writeCompressed(r3, r5);
    }

    private static void writeProfileForP(@NonNull OutputStream r3, @NonNull DexProfileData[] r4) throws IOException {
        byte[] r5 = createCompressibleBody(r4, ProfileVersion.V010_P);
        Encoding.writeUInt8(r3, r4.length);
        Encoding.writeCompressed(r3, r5);
    }

    private static void writeProfileForS(@NonNull OutputStream r3, @NonNull DexProfileData[] r4) throws IOException {
        writeProfileSections(r3, r4);
    }

    private static void writeProfileSections(@NonNull OutputStream r10, @NonNull DexProfileData[] r11) throws IOException {
        ArrayList r3 = new ArrayList(3);
        ArrayList r4 = new ArrayList(3);
        r3.add(writeDexFileSection(r11));
        r3.add(createCompressibleClassSection(r11));
        r3.add(createCompressibleMethodsSection(r11));
        long r5 = ((((long) ProfileVersion.V015_S.length) + ((long) MAGIC_PROF.length)) + 4) + ((long) (r3.size() * 16));
        Encoding.writeUInt32(r10, r3.size());
        int r12 = 0;
        int r6 = 0;
    L4:
        if (r6 >= r3.size()) goto L12;
        WritableFileSection r7 = (WritableFileSection) r3.get(r6);
        Encoding.writeUInt32(r10, r7.mType.getValue());
        Encoding.writeUInt32(r10, r5);
        if (r7.mNeedsCompression == false) goto L9;
        byte[] r8 = r7.mContents;
        long r9 = r8.length;
        byte[] r13 = Encoding.compress(r8);
        r4.add(r13);
        Encoding.writeUInt32(r10, r13.length);
        Encoding.writeUInt32(r10, r9);
        int r14 = r13.length;
    L8:
        r5 = r5 + ((long) r14);
        r6 = r6 + 1;
        goto L4
    L9:
        r4.add(r7.mContents);
        Encoding.writeUInt32(r10, r7.mContents.length);
        Encoding.writeUInt32(r10, 0);
        r14 = r7.mContents.length;
    L12:
        if (r12 >= r4.size()) goto L14;
        r10.write((byte[]) r4.get(r12));
        r12 = r12 + 1;
        goto L12
    }
}
