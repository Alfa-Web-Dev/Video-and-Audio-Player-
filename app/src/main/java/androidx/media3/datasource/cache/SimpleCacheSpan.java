package androidx.media3.datasource.cache;

import androidx.annotation.Nullable;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class SimpleCacheSpan extends CacheSpan {
    private static final Pattern CACHE_FILE_PATTERN_V1 = null;
    private static final Pattern CACHE_FILE_PATTERN_V2 = null;
    private static final Pattern CACHE_FILE_PATTERN_V3 = null;
    static final String COMMON_SUFFIX = ".exo";
    private static final String SUFFIX = ".v3.exo";

    static {
        CACHE_FILE_PATTERN_V1 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
        CACHE_FILE_PATTERN_V2 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
        CACHE_FILE_PATTERN_V3 = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);
    }

    private SimpleCacheSpan(String r3, long r4, long r5, long r6, @Nullable File r8) {
        super(r3, r4, r5, r6, r8);
    }

    @Nullable
    public static SimpleCacheSpan createCacheEntry(File r6, long r7, CachedContentIndex r9) {
        return createCacheEntry(r6, r7, -9223372036854775807L, r9);
    }

    public static SimpleCacheSpan createHole(String r9, long r10, long r12) {
        return new SimpleCacheSpan(r9, r10, r12, -9223372036854775807L, null);
    }

    public static SimpleCacheSpan createLookup(String r9, long r10) {
        return new SimpleCacheSpan(r9, r10, -1, -9223372036854775807L, null);
    }

    public static File getCacheFile(File r3, int r4, long r5, long r6) {
        return new File(r3, r4 + "." + r5 + "." + r6 + SUFFIX);
    }

    @Nullable
    private static File upgradeFile(File r11, CachedContentIndex r12) {
        String r3 = r11.getName();
        Matcher r4 = CACHE_FILE_PATTERN_V2.matcher(r3);
        if (r4.matches() == false) goto L5;
        String r5 = Util.unescapeFileName((String) Preconditions.t(r4.group(1)));
    L9:
        if (r5 != null) goto L11;
        return null;
    L11:
        File r13 = getCacheFile((File) Preconditions.t(r11.getParentFile()), r12.assignIdForKey(r5), Long.parseLong((String) Preconditions.t(r4.group(2))), Long.parseLong((String) Preconditions.t(r4.group(3))));
        if (r11.renameTo(r13) == true) goto L14;
        return null;
    L14:
        return r13;
    L5:
        r4 = CACHE_FILE_PATTERN_V1.matcher(r3);
        if (r4.matches() == false) goto L8;
        r5 = (String) Preconditions.t(r4.group(1));
        goto L9
    L8:
        r5 = null;
        goto L9
    }

    public SimpleCacheSpan copyWithFileAndLastTouchTimestamp(File r11, long r12) {
        Preconditions.z(this.isCached);
        return new SimpleCacheSpan(this.key, this.position, this.length, r12, r11);
    }

    @Nullable
    public static SimpleCacheSpan createCacheEntry(File r13, long r14, long r16, CachedContentIndex r18) {
        String r3 = r13.getName();
        if (r3.endsWith(SUFFIX) == true) goto L8;
        r13 = upgradeFile(r13, r18);
        if (r13 != null) goto L7;
        return null;
    L7:
        r3 = r13.getName();
    L8:
        File r12 = r13;
        Matcher r15 = CACHE_FILE_PATTERN_V3.matcher(r3);
        if (r15.matches() == true) goto L11;
        return null;
    L11:
        String r5 = r18.getKeyForId(Integer.parseInt((String) Preconditions.t(r15.group(1))));
        if (r5 != null) goto L15;
        return null;
    L15:
        if (r14 != (-1)) goto L17;
        r14 = r12.length();
    L17:
        long r8 = r14;
        if (r8 != 0) goto L20;
        return null;
    L20:
        long r6 = Long.parseLong((String) Preconditions.t(r15.group(2)));
        if (r16 != (-9223372036854775807L)) goto L23;
        long r10 = Long.parseLong((String) Preconditions.t(r15.group(3)));
    L25:
        return new SimpleCacheSpan(r5, r6, r8, r10, r12);
    L23:
        r10 = r16;
        goto L25
    }
}
