package androidx.media3.datasource.cache;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DefaultContentMetadata implements ContentMetadata {
    public static final DefaultContentMetadata EMPTY = null;
    private int hashCode;
    private final Map<String, byte[]> metadata;

    static {
        EMPTY = new DefaultContentMetadata(Collections.EMPTY_MAP);
    }

    public DefaultContentMetadata() {
        this(Collections.EMPTY_MAP);
    }

    private static void addValues(HashMap<String, byte[]> r3, Map<String, Object> r4) {
        Iterator<Map.Entry<String, Object>> r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry<String, Object> r6 = r5.next();
        r3.put(r6.getKey(), getBytes(r6.getValue()));
        goto L4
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
        return ((String) r3).getBytes(StandardCharsets.UTF_8);
    L11:
        if ((r3 instanceof byte[]) == false) goto L15;
        return (byte[]) r3;
    L15:
        throw new IllegalArgumentException();
    }

    private static boolean isMetadataEqual(Map<String, byte[]> r3, Map<String, byte[]> r4) {
        if (r3.size() == r4.size()) goto L5;
        return false;
    L5:
        Iterator<Map.Entry<String, byte[]>> r5 = r3.entrySet().iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        Map.Entry<String, byte[]> r6 = r5.next();
        if (Arrays.equals(r6.getValue(), r4.get(r6.getKey())) == true) goto L7;
        return false;
    L11:
        return true;
    }

    private static void removeValues(HashMap<String, byte[]> r3, List<String> r4) {
        int r5 = 0;
    L4:
        if (r5 >= r4.size()) goto L6;
        r3.remove(r4.get(r5));
        r5 = r5 + 1;
        goto L4
    }

    @Override // androidx.media3.datasource.cache.ContentMetadata
    public final boolean contains(String r3) {
        return this.metadata.containsKey(r3);
    }

    public DefaultContentMetadata copyWithMutationsApplied(ContentMetadataMutations r3) {
        Map<String, byte[]> r4 = applyMutations(this.metadata, r3);
        if (isMetadataEqual(this.metadata, r4) == false) goto L6;
        return this;
    L6:
        return new DefaultContentMetadata(r4);
    }

    public Set<Map.Entry<String, byte[]>> entrySet() {
        return this.metadata.entrySet();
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
        return isMetadataEqual(this.metadata, ((DefaultContentMetadata) r3).metadata);
    }

    @Override // androidx.media3.datasource.cache.ContentMetadata
    @Nullable
    public final byte[] get(String r3, @Nullable byte[] r4) {
        byte[] r5 = this.metadata.get(r3);
        if (r5 != null) goto L5;
        return r4;
    L5:
        return Arrays.copyOf(r5, r5.length);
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

    public DefaultContentMetadata(Map<String, byte[]> r3) {
        this.metadata = Collections.unmodifiableMap(r3);
    }

    @Override // androidx.media3.datasource.cache.ContentMetadata
    @Nullable
    public final String get(String r3, @Nullable String r4) {
        byte[] r5 = this.metadata.get(r3);
        if (r5 != null) goto L5;
        return r4;
    L5:
        return new String(r5, StandardCharsets.UTF_8);
    }

    @Override // androidx.media3.datasource.cache.ContentMetadata
    public final long get(String r3, long r4) {
        byte[] r5 = this.metadata.get(r3);
        if (r5 != null) goto L5;
        return r4;
    L5:
        return ByteBuffer.wrap(r5).getLong();
    }
}
