package androidx.core.content;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class MimeTypeFilter {
    private MimeTypeFilter() {
    }

    public static boolean matches(@Nullable String r3, @NonNull String r4) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return mimeTypeAgainstFilter(r3.split("/"), r4.split("/"));
    }

    @NonNull
    public static String[] matchesMany(@Nullable String[] r6, @NonNull String r7) {
        int r3 = 0;
        if (r6 == null) goto L5;
        ArrayList r4 = new ArrayList();
        String[] r8 = r7.split("/");
        int r5 = r6.length;
    L7:
        if (r3 >= r5) goto L13;
        String r9 = r6[r3];
        if (mimeTypeAgainstFilter(r9.split("/"), r8) == false) goto L11;
        r4.add(r9);
    L11:
        r3 = r3 + 1;
        goto L7
    L13:
        return (String[]) r4.toArray(new String[r4.size()]);
    L5:
        return new String[0];
    }

    private static boolean mimeTypeAgainstFilter(@NonNull String[] r5, @NonNull String[] r6) {
        if (r6.length != 2) goto L25;
        if (r6[0].isEmpty() == true) goto L23;
        if (r6[1].isEmpty() == true) goto L23;
        if (r5.length == 2) goto L12;
        return false;
    L12:
        if (ProxyConfig.MATCH_ALL_SCHEMES.equals(r6[0]) == true) goto L17;
        if (r6[0].equals(r5[0]) == true) goto L17;
        return false;
    L17:
        if (ProxyConfig.MATCH_ALL_SCHEMES.equals(r6[1]) == false) goto L19;
    L21:
        return true;
    L19:
        if (r6[1].equals(r5[1]) == true) goto L21;
        return false;
    L23:
        throw new IllegalArgumentException("Ill-formatted MIME type filter. Type or subtype empty.");
    L25:
        throw new IllegalArgumentException("Ill-formatted MIME type filter. Must be type/subtype.");
    }

    @Nullable
    public static String matches(@Nullable String r6, @NonNull String[] r7) {
        if (r6 != null) goto L5;
        return null;
    L5:
        String[] r8 = r6.split("/");
        int r3 = r7.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        String r5 = r7[r4];
        if (mimeTypeAgainstFilter(r8, r5.split("/")) == true) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r5;
    L11:
        return null;
    }

    @Nullable
    public static String matches(@Nullable String[] r6, @NonNull String r7) {
        if (r6 != null) goto L5;
        return null;
    L5:
        String[] r8 = r7.split("/");
        int r3 = r6.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        String r5 = r6[r4];
        if (mimeTypeAgainstFilter(r5.split("/"), r8) == true) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r5;
    L11:
        return null;
    }
}
