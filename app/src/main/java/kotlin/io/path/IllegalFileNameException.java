package kotlin.io.path;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.nio.file.FileSystemException;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lkotlin/io/path/IllegalFileNameException;", "Ljava/nio/file/FileSystemException;", "file", "Ljava/nio/file/Path;", "other", PglCryptUtils.KEY_MESSAGE, "", "<init>", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/String;)V", "(Ljava/nio/file/Path;)V", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IllegalFileNameException extends FileSystemException {
    public IllegalFileNameException(Path r3, Path r4, String r5) {
        Intrinsics.h(r3, "file");
        String r6 = r3.toString();
        if (r4 == null) goto L5;
        String r7 = r4.toString();
    L6:
        super(r6, r7, r5);
        return;
    L5:
        r7 = null;
        goto L6
    }

    public IllegalFileNameException(Path r3) {
        Intrinsics.h(r3, "file");
        this(r3, null, null);
    }
}
