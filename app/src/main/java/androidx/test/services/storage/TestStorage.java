package androidx.test.services.storage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.test.internal.util.Checks;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.platform.io.PlatformTestStorage;
import androidx.test.services.storage.file.HostedFile;
import androidx.test.services.storage.file.PropertyFile;
import androidx.test.services.storage.internal.TestStorageUtil;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class TestStorage implements PlatformTestStorage {
    private static final String PROPERTIES_FILE_NAME = "properties.dat";
    private static final String TAG = "TestStorage";
    private final ContentResolver contentResolver;

    static {
    }

    public TestStorage() {
        this(InstrumentationRegistry.getInstrumentation().getTargetContext().getContentResolver());
    }

    private static Cursor doQuery(ContentResolver r6, Uri r7) {
        Checks.checkNotNull(r6);
        Checks.checkNotNull(r7);
        Cursor r8 = r6.query(r7, null, null, null, null);
        if (r8 == null) goto L6;
        return r8;
    L6:
        throw new TestStorageException(String.format("Failed to resolve query for URI: %s", new Object[]{r7}));
    }

    private static Map<String, String> getProperties(Cursor r3) {
        Checks.checkNotNull(r3);
        HashMap r4 = new HashMap();
    L4:
        if (r3.moveToNext() == false) goto L6;
        r4.put(r3.getString(PropertyFile.Column.NAME.getPosition()), r3.getString(PropertyFile.Column.VALUE.getPosition()));
        goto L4
    L6:
        return r4;
    }

    private static Uri getPropertyFileUri() {
        return HostedFile.buildUri(HostedFile.FileHost.EXPORT_PROPERTIES, PROPERTIES_FILE_NAME);
    }

    private static void silentlyClose(InputStream r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public void addOutputProperties(Map<String, Serializable> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.isEmpty() == true) goto L34;
        Map<String, Serializable> r3 = getOutputProperties();
        r3.putAll(r5);
        Uri r6 = getPropertyFileUri();
        ObjectOutputStream r4 = null;
        ObjectOutputStream r7 = new ObjectOutputStream(new BufferedOutputStream(TestStorageUtil.getOutputStream(r6, this.contentResolver)));     // Catch: Throwable -> L17 IOException -> L19 FileNotFoundException -> L21
    L32:
        r7.writeObject(r3);     // Catch: Throwable -> L11 IOException -> L13 FileNotFoundException -> L15
        silentlyClose(r7);
        return;
    L15:
        e = e;
    L26:
        throw new TestStorageException("Unable to create file", e);     // Catch: Throwable -> L17
    L13:
        e = e;
    L24:
        throw new TestStorageException("I/O error occurred during reading test properties.", e);     // Catch: Throwable -> L17
    L11:
        th = th;
        r4 = r7;
    L27:
        silentlyClose(r4);
        throw th;
    L17:
        th = th;
    L21:
        e = e;
    L19:
        e = e;
        goto L24
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public String getInputArg(@NonNull String r4) {
        Checks.checkNotNull(r4);
        Uri r5 = PropertyFile.buildUri(PropertyFile.Authority.TEST_ARGS, r4);
        Cursor r3 = null;
        Cursor r6 = doQuery(this.contentResolver, r5);     // Catch: Throwable -> L10
        if (r6.getCount() == 0) goto L15;
        if (r6.getCount() > 1) goto L13;
        r6.moveToFirst();     // Catch: Throwable -> L10
        String r7 = r6.getString(PropertyFile.Column.VALUE.getPosition());     // Catch: Throwable -> L10
        r6.close();
        return r7;
    L13:
        throw new TestStorageException(String.format("Query for URI '%s' returned more than one result. Weird.", new Object[]{r5}));     // Catch: Throwable -> L10
    L15:
        throw new TestStorageException(String.format("Query for URI '%s' did not return any results. Make sure the argName is actually being passed in as a test argument.", new Object[]{r5}));     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (0 == 0) goto L18;
        r3.close();
    L18:
        throw th;
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public Map<String, String> getInputArgs() {
        Uri r3 = PropertyFile.buildUri(PropertyFile.Authority.TEST_ARGS);
        Cursor r4 = null;
        r4 = doQuery(this.contentResolver, r3);     // Catch: Throwable -> L7
        Map<String, String> r5 = getProperties(r4);     // Catch: Throwable -> L7
        if (r4 == null) goto L6;
        r4.close();
    L6:
        return r5;
    L7:
        th = move-exception;
        if (r4 == null) goto L10;
        r4.close();
    L10:
        throw th;
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public Uri getInputFileUri(@NonNull String r3) {
        Checks.checkNotNull(r3);
        return HostedFile.buildUri(HostedFile.FileHost.TEST_FILE, r3);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public Uri getOutputFileUri(@NonNull String r3) {
        Checks.checkNotNull(r3);
        return HostedFile.buildUri(HostedFile.FileHost.OUTPUT, r3);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public Map<String, Serializable> getOutputProperties() {
        Uri r3 = getPropertyFileUri();
        ObjectInputStream r4 = null;
        InputStream r5 = TestStorageUtil.getInputStream(r3, this.contentResolver);     // Catch: Throwable -> L23 ClassNotFoundException -> L25 IOException -> L27 FileNotFoundException -> L29
        ObjectInputStream r6 = new ObjectInputStream(r5);     // Catch: Throwable -> L17 ClassNotFoundException -> L19 IOException -> L21 FileNotFoundException -> L38
        goto L32
    L42:
        Map<String, Serializable> r7 = (Map) r6.readObject();     // Catch: Throwable -> L10 ClassNotFoundException -> L12 IOException -> L14 FileNotFoundException -> L16
        if (r7 != null) goto L8;
        r7 = new HashMap();     // Catch: Throwable -> L10 ClassNotFoundException -> L12 IOException -> L14 FileNotFoundException -> L16
    L8:
        silentlyClose(r6);
        silentlyClose(r5);
        return r7;
    L16:
        r4 = r6;
    L14:
        e = e;
    L13:
        r4 = r6;
    L30:
        Log.w(TAG, "Failed to read recorded stats!", e);     // Catch: Throwable -> L17
    L31:
        silentlyClose(r4);
        silentlyClose(r5);
        return new HashMap();
    L12:
        e = e;
    L10:
        th = th;
        r4 = r6;
    L36:
        silentlyClose(r4);
        silentlyClose(r5);
        throw th;
    L21:
        e = e;
    L19:
        e = e;
    L32:
        Log.i(TAG, String.format("%s: does not exist, we must be the first call.", new Object[]{r3}));     // Catch: Throwable -> L17
        goto L31
    L17:
        th = th;
    L29:
        r5 = null;
    L27:
        e = e;
    L26:
        r5 = null;
    L25:
        e = e;
    L23:
        th = th;
        r5 = null;
        goto L36
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public boolean isTestStorageFilePath(@NonNull String r4) {
        return (r4 + "/").startsWith(new File(HostedFile.getOutputRootDirectory(InstrumentationRegistry.getInstrumentation().getTargetContext()), TestStorageConstants.ON_DEVICE_PATH_ROOT).getAbsolutePath());
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public InputStream openInputFile(@NonNull String r3) throws FileNotFoundException {
        return TestStorageUtil.getInputStream(getInputFileUri(r3), this.contentResolver);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public InputStream openInternalInputFile(String r3) throws FileNotFoundException {
        Checks.checkNotNull(r3);
        return TestStorageUtil.getInputStream(HostedFile.buildUri(HostedFile.FileHost.INTERNAL_USE_ONLY, r3), this.contentResolver);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public OutputStream openInternalOutputFile(String r3) throws FileNotFoundException {
        Checks.checkNotNull(r3);
        return TestStorageUtil.getOutputStream(HostedFile.buildUri(HostedFile.FileHost.INTERNAL_USE_ONLY, r3), this.contentResolver);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public OutputStream openOutputFile(@NonNull String r3) throws FileNotFoundException {
        return openOutputFile(r3, false);
    }

    public TestStorage(@NonNull ContentResolver r3) {
        this.contentResolver = r3;
    }

    private static void silentlyClose(OutputStream r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public OutputStream openOutputFile(@NonNull String r3, boolean r4) throws FileNotFoundException {
        Checks.checkNotNull(r3);
        return TestStorageUtil.getOutputStream(getOutputFileUri(r3), this.contentResolver, r4);
    }
}
