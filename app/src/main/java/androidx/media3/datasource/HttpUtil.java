package androidx.media3.datasource;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.net.CookieHandler;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class HttpUtil {
    private static final Pattern CONTENT_RANGE_WITH_SIZE = null;
    private static final Pattern CONTENT_RANGE_WITH_START_AND_END = null;
    private static final String TAG = "HttpUtil";

    static {
        CONTENT_RANGE_WITH_START_AND_END = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");
        CONTENT_RANGE_WITH_SIZE = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");
    }

    private HttpUtil() {
    }

    @Nullable
    public static String buildRangeRequestHeader(long r4, long r6) {
        if (r4 == 0) goto L5;
    L8:
        StringBuilder r3 = new StringBuilder();
        r3.append("bytes=");
        r3.append(r4);
        r3.append("-");
        if (r6 == (-1)) goto L12;
        r3.append((r4 + r6) - 1);
    L12:
        return r3.toString();
    L5:
        if (r6 != (-1)) goto L8;
        return null;
    }

    public static long getContentLength(@Nullable String r9, @Nullable String r10) {
        if (TextUtils.isEmpty(r9) == false) goto L22;
    L7:
        long r3 = -1;
    L9:
        if (TextUtils.isEmpty(r10) == true) goto L26;
        Matcher r4 = CONTENT_RANGE_WITH_START_AND_END.matcher(r10);
        if (r4.matches() == true) goto L24;
        return r3;
    L24:
        long r5 = (Long.parseLong((String) Preconditions.t(r4.group(2))) - Long.parseLong((String) Preconditions.t(r4.group(1)))) + 1;     // Catch: NumberFormatException -> L20
        if (r3 >= 0) goto L17;
        return r5;
    L17:
        if (r3 == r5) goto L29;
        Log.w(TAG, "Inconsistent headers [" + r9 + "] [" + r10 + "]");     // Catch: NumberFormatException -> L20
        return Math.max(r3, r5);
    L29:
        return r3;
    L20:
        Log.e(TAG, "Unexpected Content-Range [" + r10 + "]");
        return r3;
    L26:
        return r3;
    L22:
        r3 = Long.parseLong(r9);     // Catch: NumberFormatException -> L6
    L6:
        Log.e(TAG, "Unexpected Content-Length [" + r9 + "]");
        goto L7
    }

    public static String getCookieHeader(String r3, Map<String, List<String>> r4, @Nullable CookieHandler r5) {
        if (r5 != null) goto L5;
        return "";
    L5:
        Map<String, List<String>> r6 = ImmutableMap.t();
        r6 = r5.get(new URI(r3), r4);     // Catch: Exception -> L8
    L10:
        StringBuilder r7 = new StringBuilder();
        if (r6.containsKey("Cookie") == false) goto L19;
        List<String> r8 = r6.get("Cookie");
        if (r8 == null) goto L19;
        Iterator<String> r9 = r8.iterator();
    L16:
        if (r9.hasNext() == false) goto L19;
        r7.append(r9.next());
        r7.append("; ");
    L19:
        return i0.a(r7.toString());
    L8:
        e = move-exception;
        Log.w(TAG, "Failed to read cookies from CookieHandler", e);
        goto L10
    }

    public static long getDocumentSize(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return -1;
    L5:
        Matcher r4 = CONTENT_RANGE_WITH_SIZE.matcher(r3);
        if (r4.matches() == true) goto L8;
        return -1;
    L8:
        return Long.parseLong((String) Preconditions.t(r4.group(1)));
    }

    public static void storeCookiesFromHeaders(String r3, Map<String, List<String>> r4, @Nullable CookieHandler r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        r5.put(new URI(r3), r4);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        Log.w(TAG, "Failed to store cookies in CookieHandler", e);
    }
}
