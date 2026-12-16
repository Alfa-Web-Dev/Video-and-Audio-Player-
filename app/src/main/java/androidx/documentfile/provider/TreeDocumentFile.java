package androidx.documentfile.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
class TreeDocumentFile extends DocumentFile {
    private Context mContext;
    private Uri mUri;

    TreeDocumentFile(@Nullable DocumentFile r3, Context r4, Uri r5) {
        super(r3);
        this.mContext = r4;
        this.mUri = r5;
    }

    private static void closeQuietly(@Nullable AutoCloseable r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        a.a(r3);     // Catch: Exception -> L8 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean canRead() {
        return DocumentsContractApi19.canRead(this.mContext, this.mUri);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean canWrite() {
        return DocumentsContractApi19.canWrite(this.mContext, this.mUri);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    @Nullable
    public DocumentFile createDirectory(String r4) {
        Uri r5 = createFile(this.mContext, this.mUri, "vnd.android.document/directory", r4);
        if (r5 != null) goto L5;
        return null;
    L5:
        return new TreeDocumentFile(this, this.mContext, r5);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    @Nullable
    public DocumentFile createFile(String r3, String r4) {
        Uri r5 = createFile(this.mContext, this.mUri, r3, r4);
        if (r5 != null) goto L5;
        return null;
    L5:
        return new TreeDocumentFile(this, this.mContext, r5);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean delete() {
        return DocumentsContract.deleteDocument(this.mContext.getContentResolver(), this.mUri);
    L4:
        return false;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean exists() {
        return DocumentsContractApi19.exists(this.mContext, this.mUri);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    @Nullable
    public String getName() {
        return DocumentsContractApi19.getName(this.mContext, this.mUri);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    @Nullable
    public String getType() {
        return DocumentsContractApi19.getType(this.mContext, this.mUri);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public Uri getUri() {
        return this.mUri;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean isDirectory() {
        return DocumentsContractApi19.isDirectory(this.mContext, this.mUri);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean isFile() {
        return DocumentsContractApi19.isFile(this.mContext, this.mUri);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean isVirtual() {
        return DocumentsContractApi19.isVirtual(this.mContext, this.mUri);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public long lastModified() {
        return DocumentsContractApi19.lastModified(this.mContext, this.mUri);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public long length() {
        return DocumentsContractApi19.length(this.mContext, this.mUri);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public DocumentFile[] listFiles() {
        ContentResolver r3 = this.mContext.getContentResolver();
        Uri r4 = this.mUri;
        Uri r5 = DocumentsContract.buildChildDocumentsUriUsingTree(r4, DocumentsContract.getDocumentId(r4));
        ArrayList r7 = new ArrayList();
        int r8 = 0;
        Cursor r9 = null;
        r9 = r3.query(r5, new String[]{"document_id"}, null, null, null);     // Catch: Throwable -> L8 Exception -> L10
    L5:
        if (r9.moveToNext() == false) goto L12;
        r7.add(DocumentsContract.buildDocumentUriUsingTree(this.mUri, r9.getString(0)));     // Catch: Throwable -> L8 Exception -> L10
    L12:
        closeQuietly(r9);
        Uri[] r6 = (Uri[]) r7.toArray(new Uri[r7.size()]);
        DocumentFile[] r10 = new DocumentFile[r6.length];
    L17:
        if (r8 >= r6.length) goto L19;
        r10[r8] = new TreeDocumentFile(this, this.mContext, r6[r8]);
        r8 = r8 + 1;
        goto L17
    L19:
        return r10;
    L10:
        e = move-exception;
        Log.w("DocumentFile", "Failed query: " + e);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        closeQuietly(r9);
        throw th;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public boolean renameTo(String r4) {
        Uri r5 = DocumentsContract.renameDocument(this.mContext.getContentResolver(), this.mUri, r4);     // Catch: Exception -> L9
        if (r5 == null) goto L8;
        this.mUri = r5;     // Catch: Exception -> L9
        return true;
    L8:
        return false;
    }

    @Nullable
    private static Uri createFile(Context r3, Uri r4, String r5, String r6) {
        return DocumentsContract.createDocument(r3.getContentResolver(), r4, r5, r6);
    L4:
        return null;
    }
}
