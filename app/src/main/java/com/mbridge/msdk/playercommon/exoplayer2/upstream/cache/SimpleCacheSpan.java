package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
final class SimpleCacheSpan extends CacheSpan {
    private static final Pattern CACHE_FILE_PATTERN_V1 = null;
    private static final Pattern CACHE_FILE_PATTERN_V2 = null;
    private static final Pattern CACHE_FILE_PATTERN_V3 = null;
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
    public static SimpleCacheSpan createCacheEntry(File r12, CachedContentIndex r13) {
        String r3 = r12.getName();
        if (r3.endsWith(SUFFIX) == true) goto L8;
        r12 = upgradeFile(r12, r13);
        if (r12 != null) goto L7;
        return null;
    L7:
        r3 = r12.getName();
    L8:
        File r11 = r12;
        Matcher r14 = CACHE_FILE_PATTERN_V3.matcher(r3);
        if (r14.matches() == true) goto L11;
        return null;
    L11:
        long r7 = r11.length();
        String r4 = r13.getKeyForId(Integer.parseInt(r14.group(1)));
        if (r4 != null) goto L15;
        return null;
    L15:
        return new SimpleCacheSpan(r4, Long.parseLong(r14.group(2)), r7, Long.parseLong(r14.group(3)), r11);
    }

    public static SimpleCacheSpan createClosedHole(String r9, long r10, long r12) {
        return new SimpleCacheSpan(r9, r10, r12, -9223372036854775807L, null);
    }

    public static SimpleCacheSpan createLookup(String r9, long r10) {
        return new SimpleCacheSpan(r9, r10, -1, -9223372036854775807L, null);
    }

    public static SimpleCacheSpan createOpenHole(String r9, long r10) {
        return new SimpleCacheSpan(r9, r10, -1, -9223372036854775807L, null);
    }

    public static File getCacheFile(File r3, int r4, long r5, long r6) {
        return new File(r3, r4 + "." + r5 + "." + r6 + SUFFIX);
    }

    @Nullable
    private static File upgradeFile(File r11, CachedContentIndex r12) {
        String r3 = r11.getName();
        Matcher r4 = CACHE_FILE_PATTERN_V2.matcher(r3);
        if (r4.matches() == false) goto L7;
        String r5 = Util.unescapeFileName(r4.group(1));
        if (r5 != null) goto L11;
        return null;
    L11:
        File r13 = getCacheFile(r11.getParentFile(), r12.assignIdForKey(r5), Long.parseLong(r4.group(2)), Long.parseLong(r4.group(3)));
        if (r11.renameTo(r13) == true) goto L14;
        return null;
    L14:
        return r13;
    L7:
        r4 = CACHE_FILE_PATTERN_V1.matcher(r3);
        if (r4.matches() == true) goto L10;
        return null;
    L10:
        r5 = r4.group(1);
        goto L11
    }

    public SimpleCacheSpan copyWithUpdatedLastAccessTime(int r11) {
        Assertions.checkState(this.isCached);
        long r5 = System.currentTimeMillis();
        File r9 = getCacheFile(this.file.getParentFile(), r11, this.position, r5);
        return new SimpleCacheSpan(this.key, this.position, this.length, r5, r9);
    }
}
