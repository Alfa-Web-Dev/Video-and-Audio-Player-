package androidx.core.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class DocumentsContractCompat {
    private static final String PATH_TREE = "tree";

    public static final class DocumentCompat {
        public static final int FLAG_VIRTUAL_DOCUMENT = 512;

        private DocumentCompat() {
        }
    }

    @RequiresApi(21)
    private static class DocumentsContractApi21Impl {
        private DocumentsContractApi21Impl() {
        }

        static Uri buildChildDocumentsUri(String r3, String r4) {
            return DocumentsContract.buildChildDocumentsUri(r3, r4);
        }

        static Uri buildChildDocumentsUriUsingTree(Uri r3, String r4) {
            return DocumentsContract.buildChildDocumentsUriUsingTree(r3, r4);
        }

        static Uri buildDocumentUriUsingTree(Uri r3, String r4) {
            return DocumentsContract.buildDocumentUriUsingTree(r3, r4);
        }

        public static Uri buildTreeDocumentUri(String r3, String r4) {
            return DocumentsContract.buildTreeDocumentUri(r3, r4);
        }

        static Uri createDocument(ContentResolver r3, Uri r4, String r5, String r6) throws FileNotFoundException {
            return DocumentsContract.createDocument(r3, r4, r5, r6);
        }

        static String getTreeDocumentId(Uri r3) {
            return DocumentsContract.getTreeDocumentId(r3);
        }

        static Uri renameDocument(@NonNull ContentResolver r3, @NonNull Uri r4, @NonNull String r5) throws FileNotFoundException {
            return DocumentsContract.renameDocument(r3, r4, r5);
        }
    }

    @RequiresApi(24)
    private static class DocumentsContractApi24Impl {
        private DocumentsContractApi24Impl() {
        }

        static boolean isTreeUri(@NonNull Uri r3) {
            return DocumentsContract.isTreeUri(r3);
        }

        static boolean removeDocument(ContentResolver r3, Uri r4, Uri r5) throws FileNotFoundException {
            return DocumentsContract.removeDocument(r3, r4, r5);
        }
    }

    private DocumentsContractCompat() {
    }

    @Nullable
    public static Uri buildChildDocumentsUri(@NonNull String r3, @Nullable String r4) {
        return DocumentsContractApi21Impl.buildChildDocumentsUri(r3, r4);
    }

    @Nullable
    public static Uri buildChildDocumentsUriUsingTree(@NonNull Uri r3, @NonNull String r4) {
        return DocumentsContractApi21Impl.buildChildDocumentsUriUsingTree(r3, r4);
    }

    @Nullable
    public static Uri buildDocumentUri(@NonNull String r3, @NonNull String r4) {
        return DocumentsContract.buildDocumentUri(r3, r4);
    }

    @Nullable
    public static Uri buildDocumentUriUsingTree(@NonNull Uri r3, @NonNull String r4) {
        return DocumentsContractApi21Impl.buildDocumentUriUsingTree(r3, r4);
    }

    @Nullable
    public static Uri buildTreeDocumentUri(@NonNull String r3, @NonNull String r4) {
        return DocumentsContractApi21Impl.buildTreeDocumentUri(r3, r4);
    }

    @Nullable
    public static Uri createDocument(@NonNull ContentResolver r3, @NonNull Uri r4, @NonNull String r5, @NonNull String r6) throws FileNotFoundException {
        return DocumentsContractApi21Impl.createDocument(r3, r4, r5, r6);
    }

    @Nullable
    public static String getDocumentId(@NonNull Uri r3) {
        return DocumentsContract.getDocumentId(r3);
    }

    @Nullable
    public static String getTreeDocumentId(@NonNull Uri r3) {
        return DocumentsContractApi21Impl.getTreeDocumentId(r3);
    }

    public static boolean isDocumentUri(@NonNull Context r3, @Nullable Uri r4) {
        return DocumentsContract.isDocumentUri(r3, r4);
    }

    public static boolean isTreeUri(@NonNull Uri r3) {
        return DocumentsContractApi24Impl.isTreeUri(r3);
    }

    public static boolean removeDocument(@NonNull ContentResolver r3, @NonNull Uri r4, @NonNull Uri r5) throws FileNotFoundException {
        return DocumentsContractApi24Impl.removeDocument(r3, r4, r5);
    }

    @Nullable
    public static Uri renameDocument(@NonNull ContentResolver r3, @NonNull Uri r4, @NonNull String r5) throws FileNotFoundException {
        return DocumentsContractApi21Impl.renameDocument(r3, r4, r5);
    }
}
