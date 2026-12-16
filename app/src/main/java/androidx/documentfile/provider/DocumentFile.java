package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class DocumentFile {
    static final String TAG = "DocumentFile";

    @Nullable
    private final DocumentFile mParent;

    DocumentFile(@Nullable DocumentFile r3) {
        this.mParent = r3;
    }

    @NonNull
    public static DocumentFile fromFile(@NonNull File r3) {
        return new RawDocumentFile(null, r3);
    }

    @Nullable
    public static DocumentFile fromSingleUri(@NonNull Context r3, @NonNull Uri r4) {
        return new SingleDocumentFile(null, r3, r4);
    }

    @Nullable
    public static DocumentFile fromTreeUri(@NonNull Context r3, @NonNull Uri r4) {
        String r5 = DocumentsContract.getTreeDocumentId(r4);
        if (DocumentsContract.isDocumentUri(r3, r4) == false) goto L6;
        r5 = DocumentsContract.getDocumentId(r4);
    L6:
        return new TreeDocumentFile(null, r3, DocumentsContract.buildDocumentUriUsingTree(r4, r5));
    }

    public static boolean isDocumentUri(@NonNull Context r3, @Nullable Uri r4) {
        return DocumentsContract.isDocumentUri(r3, r4);
    }

    public abstract boolean canRead();

    public abstract boolean canWrite();

    @Nullable
    public abstract DocumentFile createDirectory(@NonNull String r3);

    @Nullable
    public abstract DocumentFile createFile(@NonNull String r3, @NonNull String r4);

    public abstract boolean delete();

    public abstract boolean exists();

    @Nullable
    public DocumentFile findFile(@NonNull String r6) {
        DocumentFile[] r3 = listFiles();
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        DocumentFile r7 = r3[r5];
        if (r6.equals(r7.getName()) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r7;
    L8:
        return null;
    }

    @Nullable
    public abstract String getName();

    @Nullable
    public DocumentFile getParentFile() {
        return this.mParent;
    }

    @Nullable
    public abstract String getType();

    @NonNull
    public abstract Uri getUri();

    public abstract boolean isDirectory();

    public abstract boolean isFile();

    public abstract boolean isVirtual();

    public abstract long lastModified();

    public abstract long length();

    @NonNull
    public abstract DocumentFile[] listFiles();

    public abstract boolean renameTo(@NonNull String r3);
}
