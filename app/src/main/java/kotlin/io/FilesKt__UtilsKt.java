package kotlin.io;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.codeless.internal.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\u001a-\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0002*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f\"\u0015\u0010\u0012\u001a\u00020\r*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0015\u0010\u0014\u001a\u00020\r*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Ljava/io/File;", TypedValues.AttributesType.S_TARGET, "", "overwrite", "", "bufferSize", "t", "(Ljava/io/File;Ljava/io/File;ZI)Ljava/io/File;", "v", "(Ljava/io/File;)Z", Constants.PATH_TYPE_RELATIVE, "y", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "", "z", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "w", "(Ljava/io/File;)Ljava/lang/String;", "extension", "x", "nameWithoutExtension", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/io/FilesKt")
@SourceDebugExtension
class FilesKt__UtilsKt extends FilesKt__FileTreeWalkKt {
    public static final File t(File r6, File r7, boolean r8, int r9) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r7, TypedValues.AttributesType.S_TARGET);
        if (r6.exists() == false) goto L45;
        if (r7.exists() == false) goto L15;
        if (r8 == false) goto L13;
        if (r7.delete() == true) goto L15;
        throw new FileAlreadyExistsException(r6, r7, "Tried to overwrite the destination, but failed to delete it.");
    L13:
        throw new FileAlreadyExistsException(r6, r7, "The destination file already exists.");
    L15:
        if (r6.isDirectory() == true) goto L17;
        File r10 = r7.getParentFile();
        if (r10 == null) goto L24;
        r10.mkdirs();
    L24:
        FileInputStream r11 = new FileInputStream(r6);
        FileOutputStream r12 = new FileOutputStream(r7);     // Catch: Throwable -> L31
        ByteStreamsKt.a(r11, r12, r9);     // Catch: Throwable -> L33
    L28:
        CloseableKt.a(r12, null);     // Catch: Throwable -> L31
        CloseableKt.a(r11, null);
        return r7;
    L33:
        th = move-exception;
        throw th;     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        CloseableKt.a(r12, th);     // Catch: Throwable -> L31
        throw th;     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        throw th;     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        CloseableKt.a(r11, th);
        throw th;
    L17:
        if (r7.mkdirs() == false) goto L20;
        return r7;
    L20:
        throw new FileSystemException(r6, r7, "Failed to create target directory.");
    L45:
        throw new NoSuchFileException(r6, null, "The source file doesn't exist.", 2, null);
    }

    public static /* synthetic */ File u(File r3, File r4, boolean r5, int r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = false;
    L6:
        if ((r7 & 4) == 0) goto L9;
        r6 = 8192;
    L9:
        return t(r3, r4, r5, r6);
    }

    public static boolean v(File r4) {
        Intrinsics.h(r4, "<this>");
        Iterator r5 = FilesKt__FileTreeWalkKt.r(r4).iterator();
    L3:
        boolean r3 = true;
    L5:
        if (r5.hasNext() == false) goto L13;
        File r6 = (File) r5.next();
        if (r6.delete() == true) goto L10;
        if (r6.exists() == false) goto L10;
    L12:
        r3 = false;
    L10:
        if (r3 == false) goto L12;
    L13:
        return r3;
    }

    public static String w(File r3) {
        Intrinsics.h(r3, "<this>");
        String r4 = r3.getName();
        Intrinsics.g(r4, "getName(...)");
        return StringsKt.k1(r4, '.', "");
    }

    public static String x(File r3) {
        Intrinsics.h(r3, "<this>");
        String r4 = r3.getName();
        Intrinsics.g(r4, "getName(...)");
        return StringsKt.v1(r4, ".", null, 2, null);
    }

    public static final File y(File r4, File r5) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, Constants.PATH_TYPE_RELATIVE);
        if (FilesKt__FilePathComponentsKt.b(r5) == false) goto L5;
        return r5;
    L5:
        String r6 = r4.toString();
        Intrinsics.g(r6, "toString(...)");
        if (r6.length() == 0) goto L11;
        char r3 = File.separatorChar;
        if (StringsKt.j0(r6, r3, false, 2, null) == true) goto L11;
        return new File(r6 + r3 + r5);
    L11:
        return new File(r6 + r5);
    }

    public static File z(File r3, String r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, Constants.PATH_TYPE_RELATIVE);
        return y(r3, new File(r4));
    }
}
