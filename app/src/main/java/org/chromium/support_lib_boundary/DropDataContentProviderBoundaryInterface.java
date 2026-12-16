package org.chromium.support_lib_boundary;

import android.content.ContentProvider;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface DropDataContentProviderBoundaryInterface {
    Uri cache(byte[] r3, String r4, String r5);

    Bundle call(String r3, String r4, Bundle r5);

    String[] getStreamTypes(Uri r3, String r4);

    String getType(Uri r3);

    boolean onCreate();

    void onDragEnd(boolean r3);

    ParcelFileDescriptor openFile(ContentProvider r3, Uri r4) throws FileNotFoundException;

    Cursor query(Uri r3, String[] r4, String r5, String[] r6, String r7);

    void setClearCachedDataIntervalMs(int r3);
}
