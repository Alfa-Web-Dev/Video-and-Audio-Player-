package okhttp3.internal.io;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\bf\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\r¨\u0006\u001b"}, d2 = {"Lokhttp3/internal/io/FileSystem;", "", "Ljava/io/File;", "file", "Lokio/Source;", "g", "(Ljava/io/File;)Lokio/Source;", "Lokio/Sink;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/File;)Lokio/Sink;", "e", "", "c", "(Ljava/io/File;)V", "", "d", "(Ljava/io/File;)Z", "", "f", "(Ljava/io/File;)J", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;Ljava/io/File;)V", "directory", "a", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface FileSystem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f97077a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FileSystem f97078b = null;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0006"}, d2 = {"Lokhttp3/internal/io/FileSystem$Companion;", "", "()V", "SYSTEM", "Lokhttp3/internal/io/FileSystem;", "SystemFileSystem", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f97079a = null;

        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lokhttp3/internal/io/FileSystem$Companion$SystemFileSystem;", "Lokhttp3/internal/io/FileSystem;", "<init>", "()V", "Ljava/io/File;", "file", "Lokio/Source;", "g", "(Ljava/io/File;)Lokio/Source;", "Lokio/Sink;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/File;)Lokio/Sink;", "e", "", "c", "(Ljava/io/File;)V", "", "d", "(Ljava/io/File;)Z", "", "f", "(Ljava/io/File;)J", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;Ljava/io/File;)V", "directory", "a", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        private static final class SystemFileSystem implements FileSystem {
            public SystemFileSystem() {
            }

            @Override // okhttp3.internal.io.FileSystem
            public void a(File r5) {
                Intrinsics.h(r5, "directory");
                File[] r3 = r5.listFiles();
                if (r3 == null) goto L16;
                int r6 = r3.length;
                int r4 = 0;
            L5:
                if (r4 >= r6) goto L14;
                File r7 = r3[r4];
                if (r7.isDirectory() == false) goto L10;
                Intrinsics.g(r7, "file");
                a(r7);
            L10:
                if (r7.delete() == false) goto L13;
                r4 = r4 + 1;
                goto L5
            L13:
                throw new IOException("failed to delete " + r7);
            L14:
                return;
            L16:
                throw new IOException("not a readable directory: " + r5);
            }

            @Override // okhttp3.internal.io.FileSystem
            public void b(File r4, File r5) {
                Intrinsics.h(r4, TypedValues.TransitionType.S_FROM);
                Intrinsics.h(r5, TypedValues.TransitionType.S_TO);
                c(r5);
                if (r4.renameTo(r5) == false) goto L6;
                return;
            L6:
                throw new IOException("failed to rename " + r4 + " to " + r5);
            }

            @Override // okhttp3.internal.io.FileSystem
            public void c(File r4) {
                Intrinsics.h(r4, "file");
                if (r4.delete() == false) goto L5;
                return;
            L5:
                if (r4.exists() == true) goto L8;
                return;
            L8:
                throw new IOException("failed to delete " + r4);
            }

            @Override // okhttp3.internal.io.FileSystem
            public boolean d(File r3) {
                Intrinsics.h(r3, "file");
                return r3.exists();
            }

            @Override // okhttp3.internal.io.FileSystem
            public Sink e(File r3) {
                Intrinsics.h(r3, "file");
                return Okio.a(r3);
            L5:
                r3.getParentFile().mkdirs();
                return Okio.a(r3);
            }

            @Override // okhttp3.internal.io.FileSystem
            public long f(File r3) {
                Intrinsics.h(r3, "file");
                return r3.length();
            }

            @Override // okhttp3.internal.io.FileSystem
            public Source g(File r3) {
                Intrinsics.h(r3, "file");
                return Okio.j(r3);
            }

            @Override // okhttp3.internal.io.FileSystem
            public Sink h(File r5) {
                Intrinsics.h(r5, "file");
                return Okio.i(r5, false, 1, null);
            L5:
                r5.getParentFile().mkdirs();
                return Okio.i(r5, false, 1, null);
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        static {
            f97079a = new Companion();
        }

        private Companion() {
        }
    }

    static {
        f97077a = Companion.f97079a;
        f97078b = new Companion.SystemFileSystem();
    }

    void a(File r3);

    void b(File r3, File r4);

    void c(File r3);

    boolean d(File r3);

    Sink e(File r3);

    long f(File r3);

    Source g(File r3);

    Sink h(File r3);
}
