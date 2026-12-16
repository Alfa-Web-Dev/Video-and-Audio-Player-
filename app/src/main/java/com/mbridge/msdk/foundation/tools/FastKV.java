package com.mbridge.msdk.foundation.tools;

import androidx.media3.muxer.MuxerUtil;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public class FastKV {
    static final int ASYNC_BLOCKING = 1;
    private static final String A_SUFFIX = ".kva";
    private static final int BASE_GC_BYTES_THRESHOLD = 4096;
    private static final int BASE_GC_KEYS_THRESHOLD = 80;
    private static final String BOTH_FILES_ERROR = "both files error";
    private static final String B_SUFFIX = ".kvb";
    private static final String C_SUFFIX = ".kvc";
    private static final int DATA_SIZE_LIMIT = 536870912;
    private static final int DATA_START = 12;
    private static final int DOUBLE_LIMIT = 0;
    private static final byte[] EMPTY_ARRAY = null;
    static final String GC_FINISH = "gc finish";
    private static final int INTERNAL_LIMIT = 2048;
    private static final String MAP_FAILED = "map failed";
    static final int NON_BLOCKING = 0;
    private static final String OPEN_FILE_FAILED = "open file failed";
    private static final int PAGE_SIZE = 0;
    private static final String PARSE_DATA_FAILED = "parse dara failed";
    static final int SYNC_BLOCKING = 2;
    private static final String TEMP_SUFFIX = ".tmp";
    static final String TRUNCATE_FINISH = "truncate finish";
    private static final int TRUNCATE_THRESHOLD = 0;
    private static final int[] TYPE_SIZE = null;
    private MappedByteBuffer aBuffer;
    private FileChannel aChannel;
    private boolean autoCommit;
    private MappedByteBuffer bBuffer;
    private FileChannel bChannel;
    private long checksum;
    private final Map<String, j> data;
    private int dataEnd;
    private final Map<String, b> encoderMap;
    private final Executor executor;
    private b0 fastBuffer;
    private int invalidBytes;
    private final ArrayList<d> invalids;
    private final c logger;
    private final String name;
    private final String path;
    private int removeStart;
    private boolean sizeChanged;
    private String tempExternalName;
    private int updateSize;
    private int updateStart;
    private int writingMode;

    public static class Builder {
        private static final Map<String, FastKV> INSTANCE_MAP = null;
        private b[] encoders;
        private final String name;
        private final String path;
        private int writingMode;

        static {
            INSTANCE_MAP = new ConcurrentHashMap();
        }

        public Builder(String r3, String r4) {
            this.writingMode = 0;
            if (r3 == null) goto L18;
            if (r3.isEmpty() == true) goto L18;
            if (r4 == null) goto L16;
            if (r4.isEmpty() == true) goto L16;
            if (r3.endsWith("/") == true) goto L13;
            r3 = r3 + '/';
        L13:
            this.path = r3;
            this.name = r4;
            return;
        L16:
            throw new IllegalArgumentException("name is empty");
        L18:
            throw new IllegalArgumentException("path is empty");
        }

        public Builder asyncBlocking() {
            this.writingMode = 1;
            return this;
        }

        public Builder blocking() {
            this.writingMode = 2;
            return this;
        }

        public FastKV build() {
            String r3 = this.path + this.name;
            Map<String, FastKV> r4 = INSTANCE_MAP;
            FastKV r5 = r4.get(r3);
            if (r5 == null) goto L5;
            return r5;
        L5:
            monitor-enter(Builder.class);
            FastKV r6 = r4.get(r3);     // Catch: Throwable -> L9
            if (r6 != null) goto L11;
            r6 = new FastKV(this.path, this.name, this.encoders, this.writingMode);     // Catch: Throwable -> L9
            r4.put(r3, r6);     // Catch: Throwable -> L9
        L11:
            monitor-exit(Builder.class);     // Catch: Throwable -> L9
            return r6;
        L9:
            th = move-exception;
            throw th;
        }

        public Builder encoder(b[] r3) {
            this.encoders = r3;
            return this;
        }
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FastKV f54078a;

        a(FastKV r3) {
            this.f54078a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            FastKV.access$000(this.f54078a);
        }
    }

    public interface b<T> {
        T a(byte[] r3, int r4, int r5);

        String a();

        byte[] a(T r3);
    }

    public interface c {
        void a(String r3, Exception r4);

        void a(String r3, String r4);

        void b(String r3, Exception r4);
    }

    private static class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f54080b;

        d(int r3, int r4) {
            this.f54080b = r3;
            this.f54079a = r4;
        }

        public int a(d r3) {
            return this.f54080b - r3.f54080b;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(d r3) {
            return a(r3);
        }
    }

    static {
        EMPTY_ARRAY = new byte[0];
        int r3 = d1.a();
        PAGE_SIZE = r3;
        int r4 = Math.max(r3 << 1, 16384);
        DOUBLE_LIMIT = r4;
        TRUNCATE_THRESHOLD = r4 << 1;
        TYPE_SIZE = new int[]{0, 1, 4, 4, 8, 8};
    }

    FastKV(String r4, String r5, b[] r6, int r7) {
        this.data = new HashMap();
        this.executor = new e0();
        this.invalids = new ArrayList();
        this.logger = c0.f54126b;
        this.autoCommit = true;
        this.path = r4;
        this.name = r5;
        this.writingMode = r7;
        HashMap r8 = new HashMap();
        z0 r9 = z0.f54269a;
        r8.put(r9.a(), r9);
        if (r6 != null) goto L5;
    L13:
        this.encoderMap = r8;
        loadData();
        return;
    L5:
        if (r6.length <= 0) goto L13;
        int r10 = r6.length;
        int r11 = 0;
    L7:
        if (r11 >= r10) goto L13;
        b r3 = r6[r11];
        String r12 = r3.a();
        if (r8.containsKey(r12) == false) goto L11;
        error("duplicate encoder tag:" + r12);
    L12:
        r11 = r11 + 1;
        goto L7
    L11:
        r8.put(r12, r3);
        goto L12
    }

    static /* synthetic */ boolean access$000(FastKV r3) {
        return r3.writeToCFile();
    }

    private void addObject(String r7, Object r8, byte[] r9, byte r10) {
        int r3 = saveArray(r7, r9, r10);
        if (r3 == 0) goto L21;
        String r4 = this.tempExternalName;
        if (r4 == null) goto L8;
        boolean r5 = true;
    L7:
        boolean r6 = r5;
        if (r6 == false) goto L11;
        this.tempExternalName = null;
        int r11 = 32;
        Object r12 = r4;
    L13:
        if (r10 != 6) goto L16;
        j r13 = new q(this.updateStart, r3, (String) r12, r11, r6);
    L19:
        this.data.put(r7, r13);
        updateChange();
        return;
    L16:
        if (r10 != 7) goto L18;
        r13 = new i(this.updateStart, r3, r12, r11, r6);
        goto L19
    L18:
        r13 = new p(this.updateStart, r3, r12, r11, r6);
        goto L19
    L11:
        r12 = r8;
        r11 = r9.length;
        goto L13
    L8:
        r5 = false;
        goto L7
    }

    private void addOrUpdate(String r3, Object r4, byte[] r5, r r6, byte r7) {
        if (r6 != null) goto L5;
        addObject(r3, r4, r5, r7);
    L11:
        checkIfCommit();
        return;
    L5:
        if (r6.f54220b == false) goto L7;
    L10:
        updateObject(r3, r4, r5, r6);
        goto L11
    L7:
        if (r6.f54223e != r5.length) goto L10;
        updateBytes(r6.f54177a, r5);
        r6.f54222d = r4;
        goto L11
    }

    private int bytesThreshold() {
        int r3 = this.dataEnd;
        if (r3 > 16384) goto L7;
        return 4096;
    L7:
        if (r3 > 65536) goto L10;
        return 8192;
    L10:
        return 16384;
    }

    private void checkGC() {
        if (this.invalidBytes >= (bytesThreshold() << 1)) goto L11;
        int r3 = this.invalids.size();
        if (this.dataEnd >= 16384) goto L7;
        int r4 = 80;
    L8:
        if (r3 >= r4) goto L11;
        return;
    L7:
        r4 = 160;
    L11:
        gc(0);
    }

    private void checkIfCommit() {
        if (this.writingMode != 0) goto L5;
        return;
    L5:
        if (this.autoCommit == false) goto L9;
        commitToCFile();
        return;
    }

    private void checkKey(String r3) {
        if (r3 == null) goto L7;
        if (r3.isEmpty() == true) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("key is empty");
    }

    private void checkKeySize(int r3) {
        if (r3 > 255) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("key's length must less than 256");
    }

    private void checkValueSize(int r3, boolean r4) {
        if (r4 == true) goto L4;
        if (r3 < 0) goto L13;
        if (r3 >= 2048) goto L13;
        return;
    L13:
        throw new IllegalStateException("value size out of bound");
    L4:
        if (r3 != 32) goto L7;
        return;
    L7:
        throw new IllegalStateException("name size not match");
    }

    private void clearData() {
        this.dataEnd = 12;
        this.checksum = 0;
        clearInvalid();
        this.data.clear();
        b0 r3 = this.fastBuffer;
        if (r3 != null) goto L5;
    L9:
        this.fastBuffer = new b0(PAGE_SIZE);
        return;
    L5:
        if (r3.f54110a.length != PAGE_SIZE) goto L9;
        r3.b(0, 0);
        this.fastBuffer.a(4, 0);
    }

    private void clearInvalid() {
        this.invalidBytes = 0;
        this.invalids.clear();
    }

    private boolean commitToCFile() {
        int r3 = this.writingMode;
        if (r3 != 1) goto L6;
        this.executor.execute(new a(this));
    L9:
        return true;
    L6:
        if (r3 != 2) goto L9;
        return writeToCFile();
    }

    private void copyBuffer(MappedByteBuffer r8, MappedByteBuffer r9, int r10) {
        if (r8.capacity() != r9.capacity()) goto L20;
    L18:
        r8.rewind();
        r9.rewind();
        r8.limit(r10);
        r9.put(r8);
        r8.limit(r8.capacity());
        return;
    L20:
    L8:
        e = move-exception;
        error(e);
        toBlockingMode();
        return;
    L5:
        if (r9 != this.bBuffer) goto L10;
        FileChannel r3 = this.bChannel;     // Catch: IOException -> L8
    L11:
        MappedByteBuffer r4 = r3.map(FileChannel.MapMode.READ_WRITE, 0, r8.capacity());     // Catch: IOException -> L8
        r4.order(ByteOrder.LITTLE_ENDIAN);     // Catch: IOException -> L8
        if (r9 != this.bBuffer) goto L14;
        this.bBuffer = r4;     // Catch: IOException -> L8
    L15:
        r9 = r4;
        goto L18
    L14:
        this.aBuffer = r4;     // Catch: IOException -> L8
        goto L15
    L10:
        r3 = this.aChannel;     // Catch: IOException -> L8
        goto L11
    }

    private void countInvalid(int r3, int r4) {
        this.invalidBytes += r4 - r3;
        this.invalids.add(new d(r3, r4));
    }

    private void deleteCFiles() {
        d1.a(new File(this.path, this.name + C_SUFFIX));     // Catch: Exception -> L4
        d1.a(new File(this.path, this.name + TEMP_SUFFIX));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        error(e);
    }

    private void ensureSize(int r12) {
        int r3 = this.fastBuffer.f54110a.length;
        int r4 = this.dataEnd + r12;
        if (r4 < r3) goto L19;
        int r5 = this.invalidBytes;
        if (r5 > r12) goto L7;
    L10:
        int r13 = getNewCapacity(r3, r4);
        byte[] r6 = new byte[r13];
        System.arraycopy(this.fastBuffer.f54110a, 0, r6, 0, this.dataEnd);
        this.fastBuffer.f54110a = r6;
        if (this.writingMode != 0) goto L20;
        FileChannel r7 = this.aChannel;     // Catch: IOException -> L14
        FileChannel.MapMode r8 = FileChannel.MapMode.READ_WRITE;     // Catch: IOException -> L14
        long r9 = r13;
        MappedByteBuffer r14 = r7.map(r8, 0, r9);     // Catch: IOException -> L14
        this.aBuffer = r14;     // Catch: IOException -> L14
        ByteOrder r10 = ByteOrder.LITTLE_ENDIAN;     // Catch: IOException -> L14
        r14.order(r10);     // Catch: IOException -> L14
        MappedByteBuffer r15 = this.bChannel.map(r8, 0, r9);     // Catch: IOException -> L14
        this.bBuffer = r15;     // Catch: IOException -> L14
        r15.order(r10);     // Catch: IOException -> L14
        return;
    L14:
        e = move-exception;
        error(new Exception(MAP_FAILED, e));
        this.fastBuffer.b(0, this.dataEnd - 12);
        this.fastBuffer.a(4, this.checksum);
        toBlockingMode();
        return;
    L20:
        return;
    L7:
        if (r5 <= bytesThreshold()) goto L10;
        gc(r12);
        return;
    }

    private void error(Exception r3) {
        c r4 = this.logger;
        if (r4 == null) goto L6;
        r4.b(this.name, r3);
        return;
    }

    private void fastPutString(String r10, String r11, q r12) {
        int r4 = b0.b(r11);
        if (r12 != null) goto L5;
        int r13 = b0.b(r10);
        checkKeySize(r13);
        int r3 = r13 + 4;
        this.updateSize = r3 + r4;
        preparePutBytes();
        this.fastBuffer.a((byte) 6);
        putKey(r10, r13);
        putStringValue(r11, r4);
        Map<String, j> r14 = this.data;
        int r5 = this.updateStart;
        r14.put(r10, new q(r5, r3 + r5, r11, r4, false));
        updateChange();
    L21:
        checkIfCommit();
        return;
    L5:
        int r15 = r12.f54177a;
        int r16 = r15 - r12.f54221c;
        int r6 = r12.f54223e;
        boolean r7 = false;
        String r8 = null;
        if (r6 != r4) goto L12;
        this.checksum = this.fastBuffer.a(r15, r6) ^ this.checksum;
        if (r4 != r11.length()) goto L10;
        r11.getBytes(0, r4, this.fastBuffer.f54110a, r12.f54177a);
    L11:
        this.updateStart = r12.f54177a;
        this.updateSize = r4;
    L16:
        r12.f54222d = r11;
        updateChange();
        if (r7 == false) goto L19;
        checkGC();
    L19:
        if (r8 == null) goto L21;
        d1.a(new File(this.path + this.name, r8));
        goto L21
    L10:
        b0 r17 = this.fastBuffer;
        r17.f54111b = r12.f54177a;
        r17.c(r11);
        goto L11
    L12:
        this.updateSize = r16 + r4;
        preparePutBytes();
        this.fastBuffer.a((byte) 6);
        int r18 = r16 - 3;
        b0 r9 = this.fastBuffer;
        byte[] r19 = r9.f54110a;
        System.arraycopy(r19, r12.f54221c + 1, r19, r9.f54111b, r18);
        this.fastBuffer.f54111b += r18;
        putStringValue(r11, r4);
        remove((byte) 6, r12.f54221c, r12.f54177a + r12.f54223e);
        if (r12.f54220b == false) goto L15;
        r8 = (String) r12.f54222d;
    L15:
        r12.f54220b = false;
        int r110 = this.updateStart;
        r12.f54221c = r110;
        r12.f54177a = r110 + r16;
        r12.f54223e = r4;
        r7 = true;
        goto L16
    }

    private byte[] getArrayFromFile(i r4) {
        byte[] r5 = d1.c(new File(this.path + this.name, (String) r4.f54222d));     // Catch: Exception -> L8
        if (r5 == null) goto L6;
        return r5;
    L6:
        return EMPTY_ARRAY;
    L8:
        e = move-exception;
        error(e);
        return EMPTY_ARRAY;
    }

    private int getNewCapacity(int r3, int r4) {
        if (r4 > 536870912) goto L14;
        int r5 = PAGE_SIZE;
        if (r4 > r5) goto L7;
        return r5;
    L7:
        if (r3 >= r4) goto L12;
        int r6 = DOUBLE_LIMIT;
        if (r3 <= r6) goto L10;
        r3 = r3 + r6;
        goto L7
    L10:
        r3 = r3 << 1;
        goto L7
    L12:
        return r3;
    L14:
        throw new IllegalStateException("data size out of limit");
    }

    private Object getObjectFromFile(p r5) {
        byte[] r6 = d1.c(new File(this.path + this.name, (String) r5.f54222d));     // Catch: Exception -> L9
        if (r6 == null) goto L12;
        int r3 = r6[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: Exception -> L9
        String r4 = new String(r6, 1, r3, StandardCharsets.UTF_8);     // Catch: Exception -> L9
        b r7 = this.encoderMap.get(r4);     // Catch: Exception -> L9
        if (r7 == null) goto L11;
        int r8 = r3 + 1;     // Catch: Exception -> L9
        return r7.a(r6, r8, r6.length - r8);
    L11:
        warning(new Exception("No encoder for tag:" + r4));     // Catch: Exception -> L9
        return null;
    L12:
        warning(new Exception("Read object data failed"));     // Catch: Exception -> L9
        return null;
    L9:
        e = move-exception;
        error(e);
        return null;
    }

    private String getStringFromFile(q r5) {
        byte[] r6 = d1.c(new File(this.path + this.name, (String) r5.f54222d));     // Catch: Exception -> L10
        if (r6 != null) goto L6;
    L12:
        return "";
    L6:
        if (r6.length != 0) goto L8;
        return "";
    L8:
        return new String(r6, StandardCharsets.UTF_8);
    L10:
        e = move-exception;
        error(e);
        goto L12
    }

    private void info(String r3) {
        c r4 = this.logger;
        if (r4 == null) goto L6;
        r4.a(this.name, r3);
        return;
    }

    private boolean isABFileEqual() {
        b0 r3 = new b0(this.dataEnd);
        this.bBuffer.rewind();
        this.bBuffer.get(r3.f54110a, 0, this.dataEnd);
        byte[] r4 = this.fastBuffer.f54110a;
        byte[] r5 = r3.f54110a;
        int r6 = 0;
    L4:
        if (r6 >= this.dataEnd) goto L9;
        if (r4[r6] != r5[r6]) goto L7;
        r6 = r6 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    private synchronized void loadData() {
        monitor-enter(this);
        long r3 = System.nanoTime();     // Catch: Throwable -> L8
        if (loadFromCFile() == true) goto L11;
        if (this.writingMode != 0) goto L11;
        loadFromABFile();     // Catch: Throwable -> L8
    L11:
        if (this.fastBuffer != null) goto L14;
        this.fastBuffer = new b0(PAGE_SIZE);     // Catch: Throwable -> L8
    L14:
        if (this.logger == null) goto L16;
        info("loading finish, data len:" + this.dataEnd + ", get keys:" + this.data.size() + ", use time:" + ((System.nanoTime() - r3) / 1000000) + " ms");     // Catch: Throwable -> L8
    L16:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void loadFromABFile() {
        File r3 = new File(this.path, this.name + A_SUFFIX);
        File r4 = new File(this.path, this.name + B_SUFFIX);
    L23:
        e = move-exception;
        error(e);
        clearData();
        toBlockingMode();
        return;
    L4:
        if (d1.d(r3) == true) goto L6;
    L58:
        error(new Exception(OPEN_FILE_FAILED));     // Catch: Exception -> L23
        toBlockingMode();     // Catch: Exception -> L23
        return;
    L6:
        if (d1.d(r4) == false) goto L58;
        RandomAccessFile r5 = new RandomAccessFile(r3, "rw");     // Catch: Exception -> L23
        RandomAccessFile r6 = new RandomAccessFile(r4, "rw");     // Catch: Exception -> L23
        long r7 = r5.length();     // Catch: Exception -> L23
        long r8 = r6.length();     // Catch: Exception -> L23
        this.aChannel = r5.getChannel();     // Catch: Exception -> L23
        this.bChannel = r6.getChannel();     // Catch: Exception -> L23
        FileChannel r10 = this.aChannel;     // Catch: Exception -> L23 IOException -> L55
        FileChannel.MapMode r11 = FileChannel.MapMode.READ_WRITE;     // Catch: Exception -> L23 IOException -> L55
        if (r7 <= 0) goto L12;
        long r14 = r7;
    L13:
        MappedByteBuffer r12 = r10.map(r11, 0, r14);     // Catch: Exception -> L23 IOException -> L55
        this.aBuffer = r12;     // Catch: Exception -> L23 IOException -> L55
        ByteOrder r13 = ByteOrder.LITTLE_ENDIAN;     // Catch: Exception -> L23 IOException -> L55
        r12.order(r13);     // Catch: Exception -> L23 IOException -> L55
        FileChannel r15 = this.bChannel;     // Catch: Exception -> L23 IOException -> L55
        if (r8 <= 0) goto L16;
        long r16 = r8;
    L17:
        MappedByteBuffer r9 = r15.map(r11, 0, r16);     // Catch: Exception -> L23 IOException -> L55
        this.bBuffer = r9;     // Catch: Exception -> L23 IOException -> L55
        r9.order(r13);     // Catch: Exception -> L23 IOException -> L55
        this.fastBuffer = new b0(this.aBuffer.capacity());     // Catch: Exception -> L23
        if (r7 != 0) goto L25;
        if (r8 != 0) goto L25;
        this.dataEnd = 12;     // Catch: Exception -> L23
        return;
    L25:
        int r17 = this.aBuffer.getInt();     // Catch: Exception -> L23
        long r18 = this.aBuffer.getLong();     // Catch: Exception -> L23
        int r19 = this.bBuffer.getInt();     // Catch: Exception -> L23
        long r110 = this.bBuffer.getLong();     // Catch: Exception -> L23
        if (r17 >= 0) goto L28;
        long r111 = 12;
    L41:
        if (r19 >= 0) goto L43;
    L53:
        error(BOTH_FILES_ERROR);     // Catch: Exception -> L23
        resetData();     // Catch: Exception -> L23
        return;
    L43:
        if (r19 > (r8 - r111)) goto L53;
        this.data.clear();     // Catch: Exception -> L23
        clearInvalid();     // Catch: Exception -> L23
        this.dataEnd = r19 + 12;     // Catch: Exception -> L23
        if (this.fastBuffer.f54110a.length == this.bBuffer.capacity()) goto L47;
        this.fastBuffer = new b0(this.bBuffer.capacity());     // Catch: Exception -> L23
    L47:
        this.bBuffer.rewind();     // Catch: Exception -> L23
        this.bBuffer.get(this.fastBuffer.f54110a, 0, this.dataEnd);     // Catch: Exception -> L23
        if (r110 != this.fastBuffer.a(12, r19)) goto L53;
        if (parseData() != 0) goto L53;
        warning(new Exception("A file error"));     // Catch: Exception -> L23
        copyBuffer(this.bBuffer, this.aBuffer, this.dataEnd);     // Catch: Exception -> L23
        this.checksum = r110;     // Catch: Exception -> L23
        return;
    L28:
        if (r17 > (r7 - 12)) goto L39;
        this.dataEnd = r17 + 12;     // Catch: Exception -> L23
        this.aBuffer.rewind();     // Catch: Exception -> L23
        r111 = 12;
        this.aBuffer.get(this.fastBuffer.f54110a, 0, this.dataEnd);     // Catch: Exception -> L23
        if (r18 != this.fastBuffer.a(12, r17)) goto L41;
        if (parseData() != 0) goto L41;
        this.checksum = r18;     // Catch: Exception -> L23
        if (r7 == r8) goto L36;
    L37:
        warning(new Exception("B file error"));     // Catch: Exception -> L23
        copyBuffer(this.aBuffer, this.bBuffer, this.dataEnd);     // Catch: Exception -> L23
        return;
    L36:
        if (isABFileEqual() == false) goto L37;
        return;
    L39:
        r111 = 12;
        goto L41
    L16:
        r16 = PAGE_SIZE;     // Catch: Exception -> L23 IOException -> L55
        goto L17
    L12:
        r14 = PAGE_SIZE;     // Catch: Exception -> L23 IOException -> L55
    L55:
        e = move-exception;
        error(e);     // Catch: Exception -> L23
        toBlockingMode();     // Catch: Exception -> L23
        tryBlockingIO(r3, r4);     // Catch: Exception -> L23
    }

    private boolean loadFromCFile() {
        File r3 = new File(this.path, this.name + C_SUFFIX);
        File r4 = new File(this.path, this.name + TEMP_SUFFIX);
        boolean r5 = false;
    L22:
        e = e;
    L36:
        error(e);
        return r5;
    L4:
        if (r3.exists() == false) goto L7;
    L10:
        if (r3 == null) goto L29;
        if (loadWithBlockingIO(r3) == true) goto L14;
        clearData();     // Catch: Exception -> L22
        deleteCFiles();     // Catch: Exception -> L22
        return false;
    L14:
        if (this.writingMode == 0) goto L16;
    L35:
        return false;
    L16:
        if (writeToABFile(this.fastBuffer) == false) goto L24;
        info("recover from c file");     // Catch: Exception -> L22
        deleteCFiles();     // Catch: Exception -> L20
        return true;
    L20:
        e = e;
        r5 = true;
        goto L36
    L24:
        this.writingMode = 1;     // Catch: Exception -> L22
        return false;
    L29:
        if (this.writingMode == 0) goto L35;
        File r6 = new File(this.path, this.name + A_SUFFIX);     // Catch: Exception -> L22
        File r7 = new File(this.path, this.name + B_SUFFIX);     // Catch: Exception -> L22
        if (r6.exists() == false) goto L35;
        if (r7.exists() == false) goto L35;
        tryBlockingIO(r6, r7);     // Catch: Exception -> L22
        goto L35
    L7:
        if (r4.exists() == false) goto L9;
        r3 = r4;
        goto L10
    L9:
        r3 = null;
        goto L10
    }

    private boolean loadWithBlockingIO(File r7) throws IOException {
        long r3 = r7.length();
        if (r3 != 0) goto L5;
    L23:
        return false;
    L5:
        if (r3 > IjkMediaMeta.AV_CH_STEREO_LEFT) goto L23;
        int r4 = (int) r3;
        int r5 = getNewCapacity(PAGE_SIZE, r4);
        b0 r6 = this.fastBuffer;
        if (r6 != null) goto L10;
    L12:
        r6 = new b0(new byte[r5]);
        this.fastBuffer = r6;
    L13:
        d1.a(r7, r6.f54110a, r4);
        int r8 = r6.d();
        long r9 = r6.e();
        this.dataEnd = r8 + 12;
        if (r8 < 0) goto L23;
        if (r8 > (r4 - 12)) goto L23;
        if (r9 != r6.a(12, r8)) goto L23;
        if (parseData() != 0) goto L23;
        this.checksum = r9;
        return true;
    L10:
        if (r6.f54110a.length != r5) goto L12;
        r6.f54111b = 0;
        goto L13
    }

    private void mergeInvalids() {
        int r3 = this.invalids.size() - 1;
        d r4 = this.invalids.get(r3);
    L3:
        if (r3 <= 0) goto L8;
        int r5 = r3 - 1;
        d r6 = this.invalids.get(r5);
        if (r4.f54080b != r6.f54079a) goto L7;
        r6.f54079a = r4.f54079a;
        this.invalids.remove(r3);
    L7:
        r4 = r6;
        r3 = r5;
        goto L3
    }

    private int parseData() {
        b0 r3 = this.fastBuffer;
        r3.f54111b = 12;
    L77:
        int r4 = r3.f54111b;     // Catch: Exception -> L16
        int r5 = this.dataEnd;     // Catch: Exception -> L16
        boolean r6 = false;
        if (r4 >= r5) goto L69;
        byte r7 = r3.a();     // Catch: Exception -> L16
        byte r8 = (byte) (r7 & 63);     // Catch: Exception -> L16
        if (r8 < 1) goto L68;
        if (r8 > 8) goto L68;
        int r9 = r3.a() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: Exception -> L16
        if (r7 < 0) goto L13;
        String r11 = r3.e(r9);     // Catch: Exception -> L16
        int r10 = r3.f54111b;     // Catch: Exception -> L16
        if (r8 <= 5) goto L22;
        int r12 = 65535 & r3.f();     // Catch: Exception -> L16
        if ((r7 & 64) == 0) goto L40;
        r6 = true;
    L40:
        checkValueSize(r12, r6);     // Catch: Exception -> L16
        if (r8 != 6) goto L43;
        String r13 = r3.e(r12);     // Catch: Exception -> L16
        this.data.put(r11, new q(r4, r10 + 2, r13, r12, r6));     // Catch: Exception -> L16
        goto L77
    L43:
        if (r8 != 7) goto L44;
        if (r6 == false) goto L64;
        Object r14 = r3.e(r12);     // Catch: Exception -> L16
    L65:
        this.data.put(r11, new i(r4, r10 + 2, r14, r12, r6));     // Catch: Exception -> L16
        goto L77
    L64:
        r14 = r3.b(r12);     // Catch: Exception -> L16
        goto L65
    L44:
        if (r6 == true) goto L45;
        int r15 = r3.a() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: Exception -> L16
        String r16 = r3.e(r15);     // Catch: Exception -> L16
        b r17 = this.encoderMap.get(r16);     // Catch: Exception -> L16
        int r18 = r12 - (r15 + 1);
        if (r18 < 0) goto L59;
        if (r17 != null) goto L75;
        error("object with tag: " + r16 + " without encoder");     // Catch: Exception -> L16
    L57:
        r3.f54111b += r18;     // Catch: Exception -> L16
        goto L77
    L75:
        Object r19 = r17.a(r3.f54110a, r3.f54111b, r18);     // Catch: Exception -> L54
        if (r19 == null) goto L57;
        this.data.put(r11, new p(r4, r10 + 2, r19, r12, false));     // Catch: Exception -> L54
    L54:
        e = move-exception;
        error(e);     // Catch: Exception -> L16
        goto L57
    L59:
        throw new Exception(PARSE_DATA_FAILED);     // Catch: Exception -> L16
    L45:
        this.data.put(r11, new p(r4, r10 + 2, r3.e(r12), r12, true));     // Catch: Exception -> L16
        goto L77
    L22:
        if (r8 != 1) goto L24;
        Map<String, j> r20 = this.data;     // Catch: Exception -> L16
        if (r3.a() != 1) goto L36;
        r6 = true;
    L36:
        r20.put(r11, new k(r10, r6));     // Catch: Exception -> L16
        goto L77
    L24:
        if (r8 != 2) goto L26;
        this.data.put(r11, new n(r10, r3.d()));     // Catch: Exception -> L16
        goto L77
    L26:
        if (r8 != 3) goto L28;
        this.data.put(r11, new m(r10, r3.c()));     // Catch: Exception -> L16
        goto L77
    L28:
        if (r8 != 4) goto L29;
        this.data.put(r11, new o(r10, r3.e()));     // Catch: Exception -> L16
        goto L77
    L29:
        this.data.put(r11, new l(r10, r3.b()));     // Catch: Exception -> L16
        goto L77
    L13:
        r3.f54111b += r9;     // Catch: Exception -> L16
        if (r8 > 5) goto L18;
        int r21 = TYPE_SIZE[r8];     // Catch: Exception -> L16
    L19:
        b0 r22 = this.fastBuffer;     // Catch: Exception -> L16
        int r23 = r22.f54111b + r21;     // Catch: Exception -> L16
        r22.f54111b = r23;     // Catch: Exception -> L16
        countInvalid(r4, r23);     // Catch: Exception -> L16
        goto L77
    L18:
        r21 = r3.f() & 65535;     // Catch: Exception -> L16
    L68:
        throw new Exception(PARSE_DATA_FAILED);     // Catch: Exception -> L16
    L69:
        if (r4 == r5) goto L72;
        warning(new Exception(PARSE_DATA_FAILED));
        return -1;
    L72:
        return 0;
    L16:
        e = move-exception;
        warning(e);
        return -1;
    }

    private void preparePutBytes() {
        ensureSize(this.updateSize);
        int r3 = this.dataEnd;
        this.updateStart = r3;
        this.dataEnd = this.updateSize + r3;
        this.fastBuffer.f54111b = r3;
        this.sizeChanged = true;
    }

    private void putKey(String r4, int r5) {
        this.fastBuffer.a((byte) r5);
        if (r5 != r4.length()) goto L6;
        b0 r3 = this.fastBuffer;
        r4.getBytes(0, r5, r3.f54110a, r3.f54111b);
        this.fastBuffer.f54111b += r5;
        return;
    L6:
        this.fastBuffer.c(r4);
    }

    private void putStringValue(String r4, int r5) {
        this.fastBuffer.a((short) r5);
        if (r5 != r4.length()) goto L6;
        b0 r3 = this.fastBuffer;
        r4.getBytes(0, r5, r3.f54110a, r3.f54111b);
        return;
    L6:
        this.fastBuffer.c(r4);
    }

    private void resetBuffer(MappedByteBuffer r9) throws IOException {
        int r3 = r9.capacity();
        int r4 = PAGE_SIZE;
        if (r3 != r4) goto L5;
    L14:
        r9.putInt(0, 0);
        r9.putLong(4, 0);
        return;
    L5:
        if (r9 != this.aBuffer) goto L8;
        FileChannel r5 = this.aChannel;
    L7:
        FileChannel r6 = r5;
        long r7 = r4;
        r6.truncate(r7);
        MappedByteBuffer r8 = r6.map(FileChannel.MapMode.READ_WRITE, 0, r7);
        r8.order(ByteOrder.LITTLE_ENDIAN);
        if (r9 != this.aBuffer) goto L12;
        this.aBuffer = r8;
    L13:
        r9 = r8;
        goto L14
    L12:
        this.bBuffer = r8;
        goto L13
    L8:
        r5 = this.bChannel;
        goto L7
    }

    private void resetData() {
        if (this.writingMode == 0) goto L9;
    L7:
        clearData();
        d1.a(new File(this.path + this.name));
        return;
    L9:
        resetBuffer(this.aBuffer);     // Catch: IOException -> L6
        resetBuffer(this.bBuffer);     // Catch: IOException -> L6
    L6:
        toBlockingMode();
        goto L7
    }

    private int saveArray(String r5, byte[] r6, byte r7) {
        this.tempExternalName = null;
        if (r6.length < 2048) goto L5;
        info("large value, key: " + r5 + ", size: " + r6.length);
        String r3 = d1.b();
        if (d1.a(new File(this.path + this.name, r3), r6) == false) goto L10;
        this.tempExternalName = r3;
        byte[] r4 = new byte[32];
        r3.getBytes(0, 32, r4, 0);
        return wrapArray(r5, r4, (byte) (r7 | 64));
    L10:
        error("save large value failed");
        return 0;
    L5:
        return wrapArray(r5, r6, r7);
    }

    private long shiftCheckSum(long r3, int r5) {
        int r6 = (r5 & 7) << 3;
        long r4 = r3 << r6;
        return (r3 >>> (64 - r6)) | r4;
    }

    private void syncABBuffer(MappedByteBuffer r4) {
        if (this.sizeChanged == true) goto L5;
    L7:
        r4.putLong(4, this.checksum);
        int r3 = this.removeStart;
        if (r3 == 0) goto L11;
        r4.put(r3, this.fastBuffer.f54110a[r3]);
    L11:
        if (this.updateSize == 0) goto L14;
        r4.position(this.updateStart);
        r4.put(this.fastBuffer.f54110a, this.updateStart, this.updateSize);
        return;
    L14:
        return;
    L5:
        if (r4 == this.aBuffer) goto L7;
        r4.putInt(0, this.dataEnd - 12);
        goto L7
    }

    private void toBlockingMode() {
        this.writingMode = 1;
        d1.a(this.aChannel);
        d1.a(this.bChannel);
        this.aChannel = null;
        this.bChannel = null;
        this.aBuffer = null;
        this.bBuffer = null;
    }

    private void truncate(int r8) {
        int r3 = PAGE_SIZE;
        int r9 = getNewCapacity(r3, r8 + r3);
        byte[] r4 = this.fastBuffer.f54110a;
        if (r9 < r4.length) goto L5;
        return;
    L5:
        byte[] r5 = new byte[r9];
        System.arraycopy(r4, 0, r5, 0, this.dataEnd);
        this.fastBuffer.f54110a = r5;
        if (this.writingMode == 0) goto L13;
    L11:
        info(TRUNCATE_FINISH);
        return;
    L13:
        long r6 = r9;
        this.aChannel.truncate(r6);     // Catch: IOException -> L9
        FileChannel r7 = this.aChannel;     // Catch: IOException -> L9
        FileChannel.MapMode r10 = FileChannel.MapMode.READ_WRITE;     // Catch: IOException -> L9
        MappedByteBuffer r11 = r7.map(r10, 0, r6);     // Catch: IOException -> L9
        this.aBuffer = r11;     // Catch: IOException -> L9
        ByteOrder r12 = ByteOrder.LITTLE_ENDIAN;     // Catch: IOException -> L9
        r11.order(r12);     // Catch: IOException -> L9
        this.bChannel.truncate(r6);     // Catch: IOException -> L9
        MappedByteBuffer r13 = this.bChannel.map(r10, 0, r6);     // Catch: IOException -> L9
        this.bBuffer = r13;     // Catch: IOException -> L9
        r13.order(r12);     // Catch: IOException -> L9
    L9:
        e = move-exception;
        error(new Exception(MAP_FAILED, e));
        toBlockingMode();
        goto L11
    }

    private void tryBlockingIO(File r3, File r4) {
        if (loadWithBlockingIO(r3) == true) goto L19;
    L7:
        clearData();
        if (loadWithBlockingIO(r4) == false) goto L13;
        return;
    L13:
        clearData();
        return;
    L11:
        e = move-exception;
        warning(e);
        goto L13
    L19:
        return;
    L5:
        e = move-exception;
        warning(e);
        goto L7
    }

    private void updateBoolean(byte r5, int r6) {
        long r3 = this.checksum ^ shiftCheckSum(1, r6);
        this.checksum = r3;
        if (this.writingMode != 0) goto L5;
        this.aBuffer.putLong(4, r3);
        this.aBuffer.put(r6, r5);
        this.bBuffer.putLong(4, this.checksum);
        this.bBuffer.put(r6, r5);
    L6:
        this.fastBuffer.f54110a[r6] = r5;
        return;
    L5:
        this.fastBuffer.a(4, r3);
        goto L6
    }

    private void updateBytes(int r7, byte[] r8) {
        int r3 = r8.length;
        this.checksum ^= this.fastBuffer.a(r7, r3);
        b0 r4 = this.fastBuffer;
        r4.f54111b = r7;
        r4.a(r8);
        long r5 = this.checksum ^ this.fastBuffer.a(r7, r3);
        this.checksum = r5;
        if (this.writingMode != 0) goto L6;
        this.aBuffer.putInt(0, -1);
        this.aBuffer.putLong(4, this.checksum);
        this.aBuffer.position(r7);
        this.aBuffer.put(r8);
        this.aBuffer.putInt(0, this.dataEnd - 12);
        this.bBuffer.putLong(4, this.checksum);
        this.bBuffer.position(r7);
        this.bBuffer.put(r8);
        return;
    L6:
        this.fastBuffer.a(4, r5);
    }

    private void updateChange() {
        this.checksum ^= this.fastBuffer.a(this.updateStart, this.updateSize);
        if (this.writingMode != 0) goto L6;
        this.aBuffer.putInt(0, -1);
        syncABBuffer(this.aBuffer);
        this.aBuffer.putInt(0, this.dataEnd - 12);
        syncABBuffer(this.bBuffer);
    L9:
        this.sizeChanged = false;
        this.removeStart = 0;
        this.updateSize = 0;
        return;
    L6:
        if (this.sizeChanged == false) goto L8;
        this.fastBuffer.b(0, this.dataEnd - 12);
    L8:
        this.fastBuffer.a(4, this.checksum);
        goto L9
    }

    private void updateInt32(int r5, long r6, int r8) {
        long r3 = this.checksum;
        long r7 = shiftCheckSum(r6, r8) ^ r3;
        this.checksum = r7;
        if (this.writingMode != 0) goto L5;
        this.aBuffer.putLong(4, r7);
        this.aBuffer.putInt(r8, r5);
        this.bBuffer.putLong(4, this.checksum);
        this.bBuffer.putInt(r8, r5);
    L6:
        this.fastBuffer.b(r8, r5);
        return;
    L5:
        this.fastBuffer.a(4, r7);
        goto L6
    }

    private void updateInt64(long r5, long r7, int r9) {
        long r3 = this.checksum;
        long r8 = shiftCheckSum(r7, r9) ^ r3;
        this.checksum = r8;
        if (this.writingMode != 0) goto L5;
        this.aBuffer.putLong(4, r8);
        this.aBuffer.putLong(r9, r5);
        this.bBuffer.putLong(4, this.checksum);
        this.bBuffer.putLong(r9, r5);
    L6:
        this.fastBuffer.a(r9, r5);
        return;
    L5:
        this.fastBuffer.a(4, r8);
        goto L6
    }

    private void updateObject(String r7, Object r8, byte[] r9, r r10) {
        int r11 = saveArray(r7, r9, r10.a());
        if (r11 != 0) goto L5;
        return;
    L5:
        if (r10.f54220b == false) goto L7;
        String r3 = (String) r10.f54222d;
    L8:
        remove(r10.a(), r10.f54221c, r10.f54177a + r10.f54223e);
        String r4 = this.tempExternalName;
        if (r4 == null) goto L11;
        boolean r5 = true;
    L12:
        r10.f54221c = this.updateStart;
        r10.f54177a = r11;
        r10.f54220b = r5;
        if (r5 == false) goto L15;
        r10.f54222d = r4;
        r10.f54223e = 32;
        this.tempExternalName = null;
    L16:
        updateChange();
        checkGC();
        if (r3 == null) goto L21;
        d1.a(new File(this.path + this.name, r3));
        return;
    L21:
        return;
    L15:
        r10.f54222d = r8;
        r10.f54223e = r9.length;
        goto L16
    L11:
        r5 = false;
        goto L12
    L7:
        r3 = null;
        goto L8
    }

    private void updateOffset(int r6, int[] r7) {
        Iterator<j> r3 = this.data.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        j r4 = r3.next();
        int r5 = r4.f54177a;
        if (r5 <= r6) goto L4;
        int r8 = r7[(d1.a(r7, r5) << 1) + 1];
        r4.f54177a -= r8;
        if (r4.a() < 6) goto L4;
        ((r) r4).f54221c -= r8;
        goto L4
    }

    private void warning(Exception r3) {
        c r4 = this.logger;
        if (r4 == null) goto L6;
        r4.a(this.name, r3);
        return;
    }

    private int wrapArray(String r3, byte[] r4, byte r5) {
        wrapHeader(r3, r5, r4.length + 2);
        this.fastBuffer.a((short) r4.length);
        b0 r6 = this.fastBuffer;
        int r7 = r6.f54111b;
        r6.a(r4);
        return r7;
    }

    private void wrapHeader(String r3, byte r4) {
        wrapHeader(r3, r4, TYPE_SIZE[r4]);
    }

    private boolean writeToABFile(b0 r13) {
        int r3 = r13.f54110a.length;
        File r4 = new File(this.path, this.name + A_SUFFIX);
        File r5 = new File(this.path, this.name + B_SUFFIX);
    L9:
        e = move-exception;
        error(e);
        return false;
    L4:
        if (d1.d(r4) == false) goto L12;
        if (d1.d(r5) == false) goto L12;
        RandomAccessFile r6 = new RandomAccessFile(r4, "rw");     // Catch: Exception -> L9
        RandomAccessFile r7 = new RandomAccessFile(r5, "rw");     // Catch: Exception -> L9
        long r10 = r3;
        r6.setLength(r10);     // Catch: Exception -> L9
        r7.setLength(r10);     // Catch: Exception -> L9
        this.aChannel = r6.getChannel();     // Catch: Exception -> L9
        this.bChannel = r7.getChannel();     // Catch: Exception -> L9
        FileChannel r8 = this.aChannel;     // Catch: Exception -> L9
        FileChannel.MapMode r9 = FileChannel.MapMode.READ_WRITE;     // Catch: Exception -> L9
        MappedByteBuffer r11 = r8.map(r9, 0, r10);     // Catch: Exception -> L9
        this.aBuffer = r11;     // Catch: Exception -> L9
        ByteOrder r12 = ByteOrder.LITTLE_ENDIAN;     // Catch: Exception -> L9
        r11.order(r12);     // Catch: Exception -> L9
        MappedByteBuffer r14 = this.bChannel.map(r9, 0, r10);     // Catch: Exception -> L9
        this.bBuffer = r14;     // Catch: Exception -> L9
        r14.order(r12);     // Catch: Exception -> L9
        this.aBuffer.put(r13.f54110a, 0, this.dataEnd);     // Catch: Exception -> L9
        this.bBuffer.put(r13.f54110a, 0, this.dataEnd);     // Catch: Exception -> L9
        return true;
    L12:
        throw new Exception(OPEN_FILE_FAILED);     // Catch: Exception -> L9
    }

    private synchronized boolean writeToCFile() {
        monitor-enter(this);
        File r3 = new File(this.path, this.name + TEMP_SUFFIX);     // Catch: Throwable -> L11 Exception -> L13
        if (d1.d(r3) == false) goto L23;
        RandomAccessFile r4 = new RandomAccessFile(r3, "rw");     // Catch: Throwable -> L11 Exception -> L13
        r4.setLength(this.dataEnd);     // Catch: Throwable -> L11 Exception -> L13
        r4.write(this.fastBuffer.f54110a, 0, this.dataEnd);     // Catch: Throwable -> L11 Exception -> L13
        r4.close();     // Catch: Throwable -> L11 Exception -> L13
        File r5 = new File(this.path, this.name + C_SUFFIX);     // Catch: Throwable -> L11 Exception -> L13
        if (r5.exists() == false) goto L16;
        if (r5.delete() == false) goto L23;
    L16:
        if (r3.renameTo(r5) == false) goto L20;
        monitor-exit(this);
        return true;
    L20:
        warning(new Exception("rename failed"));     // Catch: Throwable -> L11 Exception -> L13
    L23:
        monitor-exit(this);
        return false;
    L11:
        th = move-exception;
        throw th;
    L13:
        e = move-exception;
        error(e);     // Catch: Throwable -> L11
        goto L23
    }

    public synchronized void clear() {
        monitor-enter(this);
        resetData();     // Catch: Throwable -> L7
        if (this.writingMode == 0) goto L9;
        deleteCFiles();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized boolean commit() {
        monitor-enter(this);
        this.autoCommit = true;     // Catch: Throwable -> L7
        boolean r3 = commitToCFile();     // Catch: Throwable -> L7
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized boolean contains(String r3) {
        monitor-enter(this);
        boolean r4 = this.data.containsKey(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void disableAutoCommit() {
        monitor-enter(this);
        this.autoCommit = false;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void force() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.writingMode != 0) goto L9;
        this.aBuffer.force();     // Catch: Throwable -> L7
        this.bBuffer.force();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }

    void gc(int r18) {
        Collections.sort(this.invalids);
        mergeInvalids();
        d r3 = this.invalids.get(0);
        int r4 = r3.f54080b;
        int r5 = this.dataEnd;
        int r6 = r5 - this.invalidBytes;
        int r7 = r6 - 12;
        int r8 = r6 - r4;
        int r9 = r5 - r4;
        boolean r10 = true;
        if (r7 >= (r9 + r8)) goto L5;
        boolean r11 = true;
    L6:
        if (r11 == true) goto L8;
        this.checksum ^= this.fastBuffer.a(r4, r9);
    L8:
        int r12 = this.invalids.size();
        int r13 = r12 - 1;
        int r14 = this.dataEnd - this.invalids.get(r13).f54079a;
        if (r14 <= 0) goto L11;
        int r15 = r12;
    L12:
        int[] r16 = new int[r15 << 1];
        int r17 = r3.f54080b;
        int r19 = r3.f54079a;
        int r110 = 1;
    L13:
        if (r110 >= r12) goto L16;
        d r111 = this.invalids.get(r110);
        boolean r112 = r10;
        int r20 = r111.f54080b - r19;
        byte[] r21 = this.fastBuffer.f54110a;
        System.arraycopy(r21, r19, r21, r17, r20);
        int r22 = (r110 - 1) << 1;
        r16[r22] = r19;
        r16[r22 + 1] = r19 - r17;
        r17 = r17 + r20;
        r19 = r111.f54079a;
        r110 = r110 + 1;
        r10 = r112;
        goto L13
    L16:
        if (r14 <= 0) goto L18;
        byte[] r23 = this.fastBuffer.f54110a;
        System.arraycopy(r23, r19, r23, r17, r14);
        int r24 = r13 << 1;
        r16[r24] = r19;
        r16[r24 + 1] = r19 - r17;
    L18:
        clearInvalid();
        if (r11 == false) goto L21;
        this.checksum = this.fastBuffer.a(12, r7);
    L22:
        this.dataEnd = r6;
        if (this.writingMode != 0) goto L25;
        this.aBuffer.putInt(0, -1);
        this.aBuffer.putLong(4, this.checksum);
        this.aBuffer.position(r4);
        this.aBuffer.put(this.fastBuffer.f54110a, r4, r8);
        this.aBuffer.putInt(0, r7);
        this.bBuffer.putInt(0, r7);
        this.bBuffer.putLong(4, this.checksum);
        this.bBuffer.position(r4);
        this.bBuffer.put(this.fastBuffer.f54110a, r4, r8);
    L26:
        updateOffset(r4, r16);
        int r25 = r6 + r18;
        if ((this.fastBuffer.f54110a.length - r25) <= TRUNCATE_THRESHOLD) goto L29;
        truncate(r25);
    L29:
        info(GC_FINISH);
        return;
    L25:
        this.fastBuffer.b(0, r7);
        this.fastBuffer.a(4, this.checksum);
        goto L26
    L21:
        this.checksum ^= this.fastBuffer.a(r4, r8);
        goto L22
    L11:
        r15 = r13;
        goto L12
    L5:
        r11 = false;
        goto L6
    }

    public synchronized Map<String, Object> getAll() {
        monitor-enter(this);
        int r3 = this.data.size();     // Catch: Throwable -> L8
        if (r3 != 0) goto L10;
        HashMap r4 = new HashMap();     // Catch: Throwable -> L8
        monitor-exit(this);
        return r4;
    L10:
        HashMap r5 = new HashMap(((r3 * 4) / 3) + 1);     // Catch: Throwable -> L8
        Iterator<Map.Entry<String, j>> r6 = this.data.entrySet().iterator();     // Catch: Throwable -> L8
    L12:
        if (r6.hasNext() == false) goto L35;
        Map.Entry<String, j> r7 = r6.next();     // Catch: Throwable -> L8
        String r8 = r7.getKey();     // Catch: Throwable -> L8
        j r9 = r7.getValue();     // Catch: Throwable -> L8
        switch(r9.a()) {
            case 1: goto L32;
            case 2: goto L31;
            case 3: goto L30;
            case 4: goto L29;
            case 5: goto L28;
            case 6: goto L24;
            case 7: goto L20;
            case 8: goto L16;
            default: goto L15;
        };     // Catch: Throwable -> L8
    L15:
        Object r10 = null;
    L33:
        r5.put(r8, r10);     // Catch: Throwable -> L8
        goto L12
    L16:
        p r11 = (p) r9;     // Catch: Throwable -> L8
        if (r11.f54220b == false) goto L19;
        r10 = getObjectFromFile(r11);     // Catch: Throwable -> L8
        goto L33
    L19:
        r10 = r11.f54222d;     // Catch: Throwable -> L8
        goto L33
    L20:
        i r12 = (i) r9;     // Catch: Throwable -> L8
        if (r12.f54220b == false) goto L23;
        r10 = getArrayFromFile(r12);     // Catch: Throwable -> L8
        goto L33
    L23:
        r10 = r12.f54222d;     // Catch: Throwable -> L8
        goto L33
    L24:
        q r13 = (q) r9;     // Catch: Throwable -> L8
        if (r13.f54220b == false) goto L27;
        r10 = getStringFromFile(r13);     // Catch: Throwable -> L8
        goto L33
    L27:
        r10 = r13.f54222d;     // Catch: Throwable -> L8
        goto L33
    L28:
        r10 = Double.valueOf(((l) r9).f54185b);     // Catch: Throwable -> L8
        goto L33
    L29:
        r10 = Long.valueOf(((o) r9).f54211b);     // Catch: Throwable -> L8
        goto L33
    L30:
        r10 = Float.valueOf(((m) r9).f54186b);     // Catch: Throwable -> L8
        goto L33
    L31:
        r10 = Integer.valueOf(((n) r9).f54207b);     // Catch: Throwable -> L8
        goto L33
    L32:
        r10 = Boolean.valueOf(((k) r9).f54180b);     // Catch: Throwable -> L8
        goto L33
    L35:
        monitor-exit(this);
        return r5;
    L8:
        th = move-exception;
        throw th;
    }

    public byte[] getArray(String r3) {
        return getArray(r3, EMPTY_ARRAY);
    }

    public synchronized boolean getBoolean(String r3) {
        monitor-enter(this);
        boolean r4 = getBoolean(r3, false);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public double getDouble(String r3) {
        return getDouble(r3, 0.0d);
    }

    public float getFloat(String r3) {
        return getFloat(r3, 0.0f);
    }

    public int getInt(String r3) {
        return getInt(r3, 0);
    }

    public synchronized long getLong(String r3) {
        monitor-enter(this);
        o r4 = (o) this.data.get(r3);     // Catch: Throwable -> L9
        if (r4 != null) goto L6;
        long r5 = 0;
    L7:
        monitor-exit(this);
        return r5;
    L6:
        r5 = r4.f54211b;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized <T> T getObject(String r3) {
        monitor-enter(this);
        p r4 = (p) this.data.get(r3);     // Catch: Throwable -> L8
        if (r4 != null) goto L6;
        monitor-exit(this);
        return null;
    L6:
        if (r4.f54220b == false) goto L10;
        T r5 = (T) getObjectFromFile(r4);
    L11:
        monitor-exit(this);
        return r5;
    L10:
        r5 = (T) r4.f54222d;
    L8:
        th = move-exception;
        throw th;
    }

    public String getString(String r3) {
        return getString(r3, "");
    }

    public synchronized Set<String> getStringSet(String r3) {
        monitor-enter(this);
        Set<String> r4 = (Set) getObject(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public void putAll(Map<String, Object> r3) {
        putAll(r3, null);
    }

    public synchronized void putArray(String r8, byte[] r9) {
        monitor-enter(this);
        checkKey(r8);     // Catch: Throwable -> L16
        if (r9 == null) goto L22;
        addOrUpdate(r8, r9, r9, (i) this.data.get(r8), (byte) 7);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return;
    L22:
        remove(r8);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        Throwable r10 = th;
    L18:
        monitor-exit(this);     // Catch: Throwable -> L14
        throw r10;
    L14:
        th = th;
    L15:
        r10 = th;
    L16:
        th = th;
        goto L15
    }

    public synchronized void putBoolean(String r4, boolean r5) {
        monitor-enter(this);
        checkKey(r4);     // Catch: Throwable -> L6
        k r3 = (k) this.data.get(r4);     // Catch: Throwable -> L6
        if (r3 != null) goto L9;
        wrapHeader(r4, (byte) 1);     // Catch: Throwable -> L6
        b0 r6 = this.fastBuffer;     // Catch: Throwable -> L6
        int r7 = r6.f54111b;     // Catch: Throwable -> L6
        r6.a(r5 ? 1 : 0);     // Catch: Throwable -> L6
        updateChange();     // Catch: Throwable -> L6
        this.data.put(r4, new k(r7, r5));     // Catch: Throwable -> L6
        checkIfCommit();     // Catch: Throwable -> L6
    L11:
        monitor-exit(this);
        return;
    L9:
        if (r3.f54180b == r5) goto L11;
        r3.f54180b = r5;     // Catch: Throwable -> L6
        updateBoolean(r5 ? 1 : 0, r3.f54177a);     // Catch: Throwable -> L6
        checkIfCommit();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putDouble(String r8, double r9) {
        monitor-enter(this);
        checkKey(r8);     // Catch: Throwable -> L18
        l r3 = (l) this.data.get(r8);     // Catch: Throwable -> L18
        if (r3 != null) goto L11;
        wrapHeader(r8, (byte) 5);     // Catch: Throwable -> L8
        b0 r4 = this.fastBuffer;     // Catch: Throwable -> L8
        int r5 = r4.f54111b;     // Catch: Throwable -> L8
        r4.a(Double.doubleToRawLongBits(r9));     // Catch: Throwable -> L8
        updateChange();     // Catch: Throwable -> L8
        this.data.put(r8, new l(r5, r9));     // Catch: Throwable -> L8
        checkIfCommit();     // Catch: Throwable -> L8
    L20:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        Throwable r10 = th;
    L22:
        monitor-exit(this);     // Catch: Throwable -> L16
        throw r10;
    L11:
        if (r3.f54185b == r9) goto L20;
        long r6 = Double.doubleToRawLongBits(r9);     // Catch: Throwable -> L18
        long r7 = Double.doubleToRawLongBits(r3.f54185b) ^ r6;     // Catch: Throwable -> L18
        r3.f54185b = r9;     // Catch: Throwable -> L18
        updateInt64(r6, r7, r3.f54177a);     // Catch: Throwable -> L16
        checkIfCommit();     // Catch: Throwable -> L16
    L16:
        th = th;
    L17:
        r10 = th;
    L18:
        th = th;
        goto L17
    }

    public synchronized void putFloat(String r6, float r7) {
        monitor-enter(this);
        checkKey(r6);     // Catch: Throwable -> L6
        m r3 = (m) this.data.get(r6);     // Catch: Throwable -> L6
        if (r3 != null) goto L9;
        wrapHeader(r6, (byte) 3);     // Catch: Throwable -> L6
        b0 r4 = this.fastBuffer;     // Catch: Throwable -> L6
        int r5 = r4.f54111b;     // Catch: Throwable -> L6
        r4.g(Float.floatToRawIntBits(r7));     // Catch: Throwable -> L6
        updateChange();     // Catch: Throwable -> L6
        this.data.put(r6, new m(r5, r7));     // Catch: Throwable -> L6
        checkIfCommit();     // Catch: Throwable -> L6
    L11:
        monitor-exit(this);
        return;
    L9:
        if (r3.f54186b == r7) goto L11;
        int r8 = Float.floatToRawIntBits(r7);     // Catch: Throwable -> L6
        long r9 = ((long) (Float.floatToRawIntBits(r3.f54186b) ^ r8)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;     // Catch: Throwable -> L6
        r3.f54186b = r7;     // Catch: Throwable -> L6
        updateInt32(r8, r9, r3.f54177a);     // Catch: Throwable -> L6
        checkIfCommit();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putInt(String r6, int r7) {
        monitor-enter(this);
        checkKey(r6);     // Catch: Throwable -> L6
        n r3 = (n) this.data.get(r6);     // Catch: Throwable -> L6
        if (r3 != null) goto L8;
        wrapHeader(r6, (byte) 2);     // Catch: Throwable -> L6
        b0 r4 = this.fastBuffer;     // Catch: Throwable -> L6
        int r5 = r4.f54111b;     // Catch: Throwable -> L6
        r4.g(r7);     // Catch: Throwable -> L6
        updateChange();     // Catch: Throwable -> L6
        this.data.put(r6, new n(r5, r7));     // Catch: Throwable -> L6
        checkIfCommit();     // Catch: Throwable -> L6
    L11:
        monitor-exit(this);
        return;
    L8:
        int r8 = r3.f54207b;     // Catch: Throwable -> L6
        if (r8 == r7) goto L11;
        long r9 = ((long) (r8 ^ r7)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;     // Catch: Throwable -> L6
        r3.f54207b = r7;     // Catch: Throwable -> L6
        updateInt32(r7, r9, r3.f54177a);     // Catch: Throwable -> L6
        checkIfCommit();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putLong(String r10, long r11) {
        monitor-enter(this);
        checkKey(r10);     // Catch: Throwable -> L18
        o r3 = (o) this.data.get(r10);     // Catch: Throwable -> L18
        if (r3 == null) goto L26;
        long r4 = r3.f54211b;     // Catch: Throwable -> L18
        if (r4 == r11) goto L20;
        long r6 = r11 ^ r4;     // Catch: Throwable -> L18
        r3.f54211b = r11;     // Catch: Throwable -> L18
        updateInt64(r11, r6, r3.f54177a);     // Catch: Throwable -> L16
        checkIfCommit();     // Catch: Throwable -> L16
    L20:
        monitor-exit(this);
        return;
    L26:
        wrapHeader(r10, (byte) 4);     // Catch: Throwable -> L8
        b0 r5 = this.fastBuffer;     // Catch: Throwable -> L8
        int r7 = r5.f54111b;     // Catch: Throwable -> L8
        r5.a(r11);     // Catch: Throwable -> L8
        updateChange();     // Catch: Throwable -> L8
        this.data.put(r10, new o(r7, r11));     // Catch: Throwable -> L8
        checkIfCommit();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        Throwable r12 = th;
    L22:
        monitor-exit(this);     // Catch: Throwable -> L16
        throw r12;
    L16:
        th = th;
    L17:
        r12 = th;
    L18:
        th = th;
        goto L17
    }

    public synchronized <T> void putObject(String r10, T r11, b<T> r12) {
        monitor-enter(this);
        checkKey(r10);     // Catch: Throwable -> L36
        if (r12 == null) goto L44;
        String r3 = r12.a();     // Catch: Throwable -> L36
        if (r3 == null) goto L42;
        if (r3.isEmpty() == true) goto L42;
        if (r3.length() > 50) goto L42;
        if (this.encoderMap.containsKey(r3) == false) goto L40;
        if (r11 != null) goto L49;
        remove(r10);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L49:
        byte[] r13 = r12.a(r11);     // Catch: Throwable -> L17 Exception -> L21
    L25:
        if (r13 != null) goto L29;
        remove(r10);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L29:
        int r4 = b0.b(r3);     // Catch: Throwable -> L36
        b0 r5 = new b0((r4 + 1) + r13.length);     // Catch: Throwable -> L36
        r5.a((byte) r4);     // Catch: Throwable -> L36
        r5.c(r3);     // Catch: Throwable -> L36
        r5.a(r13);     // Catch: Throwable -> L36
        addOrUpdate(r10, r11, r5.f54110a, (p) this.data.get(r10), (byte) 8);     // Catch: Throwable -> L34
        monitor-exit(this);
        return;
    L21:
        e = move-exception;
        error(e);     // Catch: Throwable -> L36
        r13 = null;
    L17:
        th = move-exception;
        Throwable r14 = th;
    L45:
        monitor-exit(this);     // Catch: Throwable -> L34
        throw r14;
    L40:
        throw new IllegalArgumentException("Encoder hasn't been registered");     // Catch: Throwable -> L34
    L42:
        throw new IllegalArgumentException("Invalid encoder tag:" + r3);     // Catch: Throwable -> L34
    L44:
        throw new IllegalArgumentException("Encoder is null");     // Catch: Throwable -> L34
    L34:
        th = th;
    L35:
        r14 = th;
    L36:
        th = th;
        goto L35
    }

    public synchronized void putString(String r8, String r9) {
        monitor-enter(this);
        checkKey(r8);     // Catch: Throwable -> L26
        if (r9 != null) goto L9;
        remove(r8);     // Catch: Throwable -> L7
    L22:
        monitor-exit(this);
        return;
    L9:
        q r5 = (q) this.data.get(r8);     // Catch: Throwable -> L26
        if ((r9.length() * 3) >= 2048) goto L15;
        fastPutString(r8, r9, r5);     // Catch: Throwable -> L7
        goto L22
    L15:
        if (r9.isEmpty() == false) goto L18;
        byte[] r3 = EMPTY_ARRAY;     // Catch: Throwable -> L7
    L21:
        addOrUpdate(r8, r9, r3, r5, (byte) 6);     // Catch: Throwable -> L24
        goto L22
    L18:
        r3 = r9.getBytes(StandardCharsets.UTF_8);     // Catch: Throwable -> L26
    L7:
        th = move-exception;
        Throwable r10 = th;
    L28:
        monitor-exit(this);     // Catch: Throwable -> L24
        throw r10;
    L24:
        th = th;
    L25:
        r10 = th;
    L26:
        th = th;
        goto L25
    }

    public synchronized void putStringSet(String r3, Set<String> r4) {
        monitor-enter(this);
        if (r4 != null) goto L7;
        remove(r3);     // Catch: Throwable -> L5
    L8:
        monitor-exit(this);
        return;
    L7:
        putObject(r3, r4, z0.f54269a);     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        throw th;
    }

    public synchronized void remove(String r7) {
        monitor-enter(this);
        j r3 = this.data.get(r7);     // Catch: Throwable -> L8
        if (r3 == null) goto L21;
        this.data.remove(r7);     // Catch: Throwable -> L8
        byte r4 = r3.a();     // Catch: Throwable -> L8
        String r5 = null;
        if (r4 > 5) goto L10;
        int r8 = b0.b(r7);     // Catch: Throwable -> L8
        int r6 = r3.f54177a;     // Catch: Throwable -> L8
        remove(r4, r6 - (r8 + 2), r6 + TYPE_SIZE[r4]);     // Catch: Throwable -> L8
    L13:
        byte r9 = (byte) (r4 | (-128));     // Catch: Throwable -> L8
        if (this.writingMode != 0) goto L16;
        this.aBuffer.putLong(4, this.checksum);     // Catch: Throwable -> L8
        this.aBuffer.put(this.removeStart, r9);     // Catch: Throwable -> L8
        this.bBuffer.putLong(4, this.checksum);     // Catch: Throwable -> L8
        this.bBuffer.put(this.removeStart, r9);     // Catch: Throwable -> L8
    L17:
        this.removeStart = 0;     // Catch: Throwable -> L8
        if (r5 == null) goto L20;
        d1.a(new File(this.path + this.name, r5));     // Catch: Throwable -> L8
    L20:
        checkGC();     // Catch: Throwable -> L8
        checkIfCommit();     // Catch: Throwable -> L8
        goto L21
    L16:
        this.fastBuffer.a(4, this.checksum);     // Catch: Throwable -> L8
        goto L17
    L10:
        r r10 = (r) r3;     // Catch: Throwable -> L8
        remove(r4, r10.f54221c, r10.f54177a + r10.f54223e);     // Catch: Throwable -> L8
        if (r10.f54220b == false) goto L13;
        r5 = (String) r10.f54222d;     // Catch: Throwable -> L8
    L21:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized String toString() {
        monitor-enter(this);
        String r3 = "FastKV: path:" + this.path + " name:" + this.name;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    private void wrapHeader(String r3, byte r4, int r5) {
        int r6 = b0.b(r3);
        checkKeySize(r6);
        this.updateSize = (r6 + 2) + r5;
        preparePutBytes();
        this.fastBuffer.a(r4);
        putKey(r3, r6);
    }

    public synchronized byte[] getArray(String r3, byte[] r4) {
        monitor-enter(this);
        i r5 = (i) this.data.get(r3);     // Catch: Throwable -> L8
        if (r5 != null) goto L6;
        monitor-exit(this);
        return r4;
    L6:
        if (r5.f54220b == false) goto L10;
        byte[] r6 = getArrayFromFile(r5);     // Catch: Throwable -> L8
    L11:
        monitor-exit(this);
        return r6;
    L10:
        r6 = (byte[]) r5.f54222d;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized boolean getBoolean(String r3, boolean r4) {
        monitor-enter(this);
        k r5 = (k) this.data.get(r3);     // Catch: Throwable -> L9
        if (r5 == null) goto L7;
        r4 = r5.f54180b;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r4;
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized double getDouble(String r3, double r4) {
        monitor-enter(this);
        l r5 = (l) this.data.get(r3);     // Catch: Throwable -> L9
        if (r5 == null) goto L7;
        r4 = r5.f54185b;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r4;
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized float getFloat(String r3, float r4) {
        monitor-enter(this);
        m r5 = (m) this.data.get(r3);     // Catch: Throwable -> L9
        if (r5 == null) goto L7;
        r4 = r5.f54186b;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r4;
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized int getInt(String r3, int r4) {
        monitor-enter(this);
        n r5 = (n) this.data.get(r3);     // Catch: Throwable -> L9
        if (r5 == null) goto L7;
        r4 = r5.f54207b;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r4;
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized String getString(String r3, String r4) {
        monitor-enter(this);
        q r5 = (q) this.data.get(r3);     // Catch: Throwable -> L8
        if (r5 != null) goto L6;
        monitor-exit(this);
        return r4;
    L6:
        if (r5.f54220b == false) goto L10;
        String r6 = getStringFromFile(r5);     // Catch: Throwable -> L8
    L11:
        monitor-exit(this);
        return r6;
    L10:
        r6 = (String) r5.f54222d;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void putAll(Map<String, Object> r5, Map<Class, b> r6) {
        monitor-enter(this);
        Iterator<Map.Entry<String, Object>> r7 = r5.entrySet().iterator();     // Catch: Throwable -> L13
    L4:
        if (r7.hasNext() == false) goto L47;
        Map.Entry<String, Object> r3 = r7.next();     // Catch: Throwable -> L13
        String r4 = r3.getKey();     // Catch: Throwable -> L13
        Object r8 = r3.getValue();     // Catch: Throwable -> L13
        if (r4 == null) goto L4;
        if (r4.isEmpty() == true) goto L4;
        if ((r8 instanceof String) == true) goto L12;
        if ((r8 instanceof Boolean) == true) goto L17;
        if ((r8 instanceof Integer) == true) goto L20;
        if ((r8 instanceof Long) == true) goto L23;
        if ((r8 instanceof Float) == true) goto L26;
        if ((r8 instanceof Double) == true) goto L29;
        if ((r8 instanceof Set) == true) goto L32;
        if ((r8 instanceof byte[]) == true) goto L39;
        if (r6 != null) goto L41;
        warning(new Exception("missing encoders"));     // Catch: Throwable -> L13
        goto L4
    L41:
        b r9 = r6.get(r8.getClass());     // Catch: Throwable -> L13
        if (r9 != null) goto L43;
        warning(new Exception("missing encoder for type:" + r8.getClass()));     // Catch: Throwable -> L13
        goto L4
    L43:
        putObject(r4, r8, r9);     // Catch: Throwable -> L13
        goto L4
    L39:
        putArray(r4, (byte[]) r8);     // Catch: Throwable -> L13
        goto L4
    L32:
        Set<String> r10 = (Set) r8;     // Catch: Throwable -> L13
        if (r10.isEmpty() == true) goto L4;
        if ((r10.iterator().next() instanceof String) == false) goto L4;
        putStringSet(r4, r10);     // Catch: Throwable -> L13
        goto L4
    L29:
        putDouble(r4, ((Double) r8).doubleValue());     // Catch: Throwable -> L13
        goto L4
    L26:
        putFloat(r4, ((Float) r8).floatValue());     // Catch: Throwable -> L13
        goto L4
    L23:
        putLong(r4, ((Long) r8).longValue());     // Catch: Throwable -> L13
        goto L4
    L20:
        putInt(r4, ((Integer) r8).intValue());     // Catch: Throwable -> L13
        goto L4
    L17:
        putBoolean(r4, ((Boolean) r8).booleanValue());     // Catch: Throwable -> L13
        goto L4
    L12:
        putString(r4, (String) r8);     // Catch: Throwable -> L13
        goto L4
    L47:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    private void error(String r4) {
        c r3 = this.logger;
        if (r3 == null) goto L6;
        r3.b(this.name, new Exception(r4));
        return;
    }

    public synchronized long getLong(String r3, long r4) {
        monitor-enter(this);
        o r5 = (o) this.data.get(r3);     // Catch: Throwable -> L9
        if (r5 == null) goto L7;
        r4 = r5.f54211b;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r4;
    L9:
        th = move-exception;
        throw th;
    }

    private void remove(byte r9, int r10, int r11) {
        countInvalid(r10, r11);
        byte r12 = (byte) (r9 | (-128));
        byte[] r13 = this.fastBuffer.f54110a;
        byte r3 = r13[r10];
        long r4 = ((long) (r3 ^ r12)) & 255;
        long r5 = r4 << ((r10 & 7) << 3);
        this.checksum = r5 ^ this.checksum;
        r13[r10] = r12;
        this.removeStart = r10;
    }
}
