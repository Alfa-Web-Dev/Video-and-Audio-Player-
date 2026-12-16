package cz.msebera.android.httpclient.conn.util;

import cz.msebera.android.httpclient.Consts;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.extras.HttpClientAndroidLog;
import cz.msebera.android.httpclient.util.Args;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Arrays;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public final class PublicSuffixMatcherLoader {
    private static volatile PublicSuffixMatcher DEFAULT_INSTANCE;

    public PublicSuffixMatcherLoader() {
    }

    public static PublicSuffixMatcher getDefault() {
        if (DEFAULT_INSTANCE != null) goto L24;
        monitor-enter(PublicSuffixMatcherLoader.class);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (DEFAULT_INSTANCE != null) goto L19;
        URL r3 = PublicSuffixMatcherLoader.class.getResource("/mozilla/public-suffix-list.txt");     // Catch: Throwable -> L12
        if (r3 != null) goto L27;
        DEFAULT_INSTANCE = new PublicSuffixMatcher(Arrays.asList(new String[]{"com"}), null);     // Catch: Throwable -> L12
        goto L19
    L27:
        DEFAULT_INSTANCE = load(r3);     // Catch: Throwable -> L12 IOException -> L14
    L14:
        e = move-exception;
        HttpClientAndroidLog r4 = new HttpClientAndroidLog(PublicSuffixMatcherLoader.class);     // Catch: Throwable -> L12
        if (r4.isWarnEnabled() == false) goto L19;
        r4.warn("Failure loading public suffix list from default resource", e);     // Catch: Throwable -> L12
    L19:
        monitor-exit(PublicSuffixMatcherLoader.class);     // Catch: Throwable -> L12
    L24:
        return DEFAULT_INSTANCE;
    }

    private static PublicSuffixMatcher load(InputStream r3) throws IOException {
        return new PublicSuffixMatcher(new PublicSuffixListParser().parseByType(new InputStreamReader(r3, Consts.UTF_8)));
    }

    public static PublicSuffixMatcher load(URL r3) throws IOException {
        Args.notNull(r3, DataTypes.OBJ_URL);
        InputStream r4 = r3.openStream();
        PublicSuffixMatcher r5 = load(r4);     // Catch: Throwable -> L6
        r4.close();
        return r5;
    L6:
        th = move-exception;
        r4.close();
        throw th;
    }

    public static PublicSuffixMatcher load(File r3) throws IOException {
        Args.notNull(r3, "File");
        FileInputStream r4 = new FileInputStream(r3);
        PublicSuffixMatcher r5 = load(r4);     // Catch: Throwable -> L6
        r4.close();
        return r5;
    L6:
        th = move-exception;
        r4.close();
        throw th;
    }
}
