package androidx.webkit;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import androidx.webkit.internal.WebViewGlueCommunicator;
import java.io.FileNotFoundException;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public final class DropDataContentProvider extends ContentProvider {
    DropDataContentProviderBoundaryInterface mImpl;

    public DropDataContentProvider() {
    }

    private DropDataContentProviderBoundaryInterface getDropImpl() {
        if (this.mImpl != null) goto L6;
        DropDataContentProviderBoundaryInterface r3 = WebViewGlueCommunicator.getFactory().getDropDataProvider();
        this.mImpl = r3;
        r3.onCreate();
    L6:
        return this.mImpl;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String r3, String r4, Bundle r5) {
        return getDropImpl().call(r3, r4, r5);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri r3, String r4, String[] r5) {
        throw new UnsupportedOperationException("delete method is not supported.");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri r3) {
        return getDropImpl().getType(r3);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri r3, ContentValues r4) {
        throw new UnsupportedOperationException("Insert method is not supported.");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri r3, String r4) throws FileNotFoundException {
        return getDropImpl().openFile(this, r3);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri r7, String[] r8, String r9, String[] r10, String r11) {
        return getDropImpl().query(r7, r8, r9, r10, r11);
    }

    @Override // android.content.ContentProvider
    public int update(Uri r3, ContentValues r4, String r5, String[] r6) {
        throw new UnsupportedOperationException("update method is not supported.");
    }
}
