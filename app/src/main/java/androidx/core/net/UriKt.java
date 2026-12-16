package androidx.core.net;

import android.net.Uri;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0004H\u0086\b¨\u0006\u0005"}, d2 = {"toFile", "Ljava/io/File;", "Landroid/net/Uri;", "toUri", "", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class UriKt {
    @NotNull
    public static final File toFile(@NotNull Uri r3) {
        if (Intrinsics.c(r3.getScheme(), "file") == false) goto L11;
        String r4 = r3.getPath();
        if (r4 == null) goto L9;
        return new File(r4);
    L9:
        throw new IllegalArgumentException(("Uri path is null: " + r3).toString());
    L11:
        throw new IllegalArgumentException(("Uri lacks 'file' scheme: " + r3).toString());
    }

    @NotNull
    public static final Uri toUri(@NotNull String r3) {
        return Uri.parse(r3);
    }

    @NotNull
    public static final Uri toUri(@NotNull File r3) {
        return Uri.fromFile(r3);
    }
}
