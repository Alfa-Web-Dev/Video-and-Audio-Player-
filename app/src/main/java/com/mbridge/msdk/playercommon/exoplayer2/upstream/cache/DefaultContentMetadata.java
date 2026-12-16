package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultContentMetadata implements ContentMetadata {
    public static final DefaultContentMetadata EMPTY = null;
    private static final int MAX_VALUE_LENGTH = 10485760;
    private int hashCode;
    private final Map<String, byte[]> metadata;

    static {
        EMPTY = new DefaultContentMetadata(Collections.EMPTY_MAP);
    }

    private DefaultContentMetadata(Map<String, byte[]> r3) {
        this.metadata = Collections.unmodifiableMap(r3);
    }

    private static void addValues(HashMap<String, byte[]> r5, Map<String, Object> r6) {
        Iterator<String> r3 = r6.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        String r4 = r3.next();
        byte[] r7 = getBytes(r6.get(r4));
        if (r7.length > MAX_VALUE_LENGTH) goto L9;
        r5.put(r4, r7);
        goto L4
    L9:
        throw new IllegalArgumentException(String.format("The size of %s (%d) is greater than maximum allowed: %d", new Object[]{r4, Integer.valueOf(r7.length), Integer.valueOf(MAX_VALUE_LENGTH)}));
    }

    private static Map<String, byte[]> applyMutations(Map<String, byte[]> r3, ContentMetadataMutations r4) {
        HashMap r5 = new HashMap(r3);
        removeValues(r5, r4.getRemovedValues());
        addValues(r5, r4.getEditedValues());
        return r5;
    }

    private static byte[] getBytes(Object r3) {
        if ((r3 instanceof Long) == false) goto L7;
        return ByteBuffer.allocate(8).putLong(((Long) r3).longValue()).array();
    L7:
        if ((r3 instanceof String) == false) goto L11;
        return ((String) r3).getBytes(Charset.forName("UTF-8"));
    L11:
        if ((r3 instanceof byte[]) == false) goto L15;
        return (byte[]) r3;
    L15:
        throw new IllegalArgumentException();
    }

    private boolean isMetadataEqual(Map<String, byte[]> r5) {
        if (this.metadata.size() == r5.size()) goto L5;
        return false;
    L5:
        Iterator<Map.Entry<String, byte[]>> r3 = this.metadata.entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L11;
        Map.Entry<String, byte[]> r4 = r3.next();
        if (Arrays.equals(r4.getValue(), r5.get(r4.getKey())) == true) goto L7;
        return false;
    L11:
        return true;
    }

    public static DefaultContentMetadata readFromStream(DataInputStream r6) throws IOException {
        int r3 = r6.readInt();
        HashMap r4 = new HashMap();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L12;
        String r7 = r6.readUTF();
        int r8 = r6.readInt();
        if (r8 < 0) goto L10;
        if (r8 > MAX_VALUE_LENGTH) goto L10;
        byte[] r9 = new byte[r8];
        r6.readFully(r9);
        r4.put(r7, r9);
        r5 = r5 + 1;
    L10:
        throw new IOException("Invalid value size: " + r8);
    L12:
        return new DefaultContentMetadata(r4);
    }

    private static void removeValues(HashMap<String, byte[]> r3, List<String> r4) {
        int r5 = 0;
    L4:
        if (r5 >= r4.size()) goto L6;
        r3.remove(r4.get(r5));
        r5 = r5 + 1;
        goto L4
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadata
    public final boolean contains(String r3) {
        return this.metadata.containsKey(r3);
    }

    public DefaultContentMetadata copyWithMutationsApplied(ContentMetadataMutations r3) {
        Map<String, byte[]> r4 = applyMutations(this.metadata, r3);
        if (isMetadataEqual(r4) == false) goto L6;
        return this;
    L6:
        return new DefaultContentMetadata(r4);
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (DefaultContentMetadata.class == r3.getClass()) goto L10;
        return false;
    L10:
        return isMetadataEqual(((DefaultContentMetadata) r3).metadata);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadata
    public final byte[] get(String r3, byte[] r4) {
        if (this.metadata.containsKey(r3) == false) goto L6;
        byte[] r5 = this.metadata.get(r3);
        return Arrays.copyOf(r5, r5.length);
    L6:
        return r4;
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L10;
        Iterator<Map.Entry<String, byte[]>> r3 = this.metadata.entrySet().iterator();
        int r4 = 0;
    L6:
        if (r3.hasNext() == false) goto L8;
        Map.Entry<String, byte[]> r5 = r3.next();
        int r6 = r5.getKey().hashCode();
        r4 = r4 + (Arrays.hashCode(r5.getValue()) ^ r6);
        goto L6
    L8:
        this.hashCode = r4;
    L10:
        return this.hashCode;
    }

    public void writeToStream(DataOutputStream r4) throws IOException {
        r4.writeInt(this.metadata.size());
        Iterator<Map.Entry<String, byte[]>> r3 = this.metadata.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry<String, byte[]> r5 = r3.next();
        r4.writeUTF(r5.getKey());
        byte[] r6 = r5.getValue();
        r4.writeInt(r6.length);
        r4.write(r6);
        goto L4
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadata
    public final String get(String r3, String r4) {
        if (this.metadata.containsKey(r3) == true) goto L5;
        return r4;
    L5:
        return new String(this.metadata.get(r3), Charset.forName("UTF-8"));
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.ContentMetadata
    public final long get(String r3, long r4) {
        if (this.metadata.containsKey(r3) == true) goto L5;
        return r4;
    L5:
        return ByteBuffer.wrap(this.metadata.get(r3)).getLong();
    }
}
