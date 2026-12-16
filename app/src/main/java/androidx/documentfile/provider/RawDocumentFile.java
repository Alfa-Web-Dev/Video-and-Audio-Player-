package androidx.documentfile.provider;

import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class RawDocumentFile extends DocumentFile {
    private File mFile;

    RawDocumentFile(@Nullable DocumentFile r3, File r4) {
        super(r3);
        this.mFile = r4;
    }

    private static boolean deleteContents(File r6) {
        File[] r7 = r6.listFiles();
        boolean r3 = true;
        if (r7 == null) goto L13;
        int r4 = r7.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L13;
        File r8 = r7[r5];
        if (r8.isDirectory() == false) goto L10;
        r3 = r3 & deleteContents(r8);
    L10:
        if (r8.delete() == true) goto L12;
        Log.w("DocumentFile", "Failed to delete " + r8);
        r3 = false;
    L12:
        r5 = r5 + 1;
    L13:
        return r3;
    }

    private static String getTypeForName(String r3) {
        int r4 = r3.lastIndexOf(46);
        if (r4 < 0) goto L7;
        String r5 = r3.substring(r4 + 1).toLowerCase();
        String r6 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(r5);
        if (r6 == null) goto L9;
        return r6;
    L9:
        return "application/octet-stream";
    L7:
        return "application/octet-stream";
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean canRead() {
        return this.mFile.canRead();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean canWrite() {
        return this.mFile.canWrite();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    @Nullable
    public DocumentFile createDirectory(String r3) {
        File r4 = new File(this.mFile, r3);
        if (r4.isDirectory() == true) goto L10;
        if (r4.mkdir() == true) goto L10;
        return null;
    L10:
        return new RawDocumentFile(this, r4);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    @Nullable
    public DocumentFile createFile(String r3, String r4) {
        String r5 = MimeTypeMap.getSingleton().getExtensionFromMimeType(r3);
        if (r5 == null) goto L5;
        r4 = r4 + "." + r5;
    L5:
        File r6 = new File(this.mFile, r4);
        r6.createNewFile();     // Catch: IOException -> L8
        return new RawDocumentFile(this, r6);
    L8:
        e = move-exception;
        Log.w("DocumentFile", "Failed to createFile: " + e);
        return null;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean delete() {
        deleteContents(this.mFile);
        return this.mFile.delete();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean exists() {
        return this.mFile.exists();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public String getName() {
        return this.mFile.getName();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    @Nullable
    public String getType() {
        if (this.mFile.isDirectory() == false) goto L7;
        return null;
    L7:
        return getTypeForName(this.mFile.getName());
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public Uri getUri() {
        return Uri.fromFile(this.mFile);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean isDirectory() {
        return this.mFile.isDirectory();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean isFile() {
        return this.mFile.isFile();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean isVirtual() {
        return false;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public long lastModified() {
        return this.mFile.lastModified();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public long length() {
        return this.mFile.length();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public DocumentFile[] listFiles() {
        ArrayList r3 = new ArrayList();
        File[] r4 = this.mFile.listFiles();
        if (r4 == null) goto L8;
        int r5 = r4.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L8;
        r3.add(new RawDocumentFile(this, r4[r6]));
        r6 = r6 + 1;
    L8:
        return (DocumentFile[]) r3.toArray(new DocumentFile[r3.size()]);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean renameTo(String r3) {
        File r4 = new File(this.mFile.getParentFile(), r3);
        if (this.mFile.renameTo(r4) == false) goto L6;
        this.mFile = r4;
        return true;
    L6:
        return false;
    }
}
