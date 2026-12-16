package androidx.test.platform.io;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.test.platform.app.InstrumentationRegistry;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class FileTestStorage implements PlatformTestStorage {
    private static final String TAG = "FileTestStorage";
    private final TestDirCalculator testDirCalculator;

    static {
    }

    public FileTestStorage() {
        this.testDirCalculator = new TestDirCalculator();
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public void addOutputProperties(Map<String, Serializable> r3) {
        Log.w(TAG, "Output properties is not supported.");
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public String getInputArg(String r3) {
        return InstrumentationRegistry.getArguments().getString(r3);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public Map<String, String> getInputArgs() {
        HashMap r3 = new HashMap();
        Bundle r4 = InstrumentationRegistry.getArguments();
        Iterator<String> r5 = r4.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r6 = r5.next();
        r3.put(r6, r4.getString(r6));
        goto L4
    L6:
        return r3;
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public Uri getInputFileUri(@NonNull String r3) {
        return Uri.fromFile(new File(this.testDirCalculator.getInputDir(), r3));
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public Uri getOutputFileUri(@NonNull String r3) {
        return Uri.fromFile(new File(this.testDirCalculator.getOutputDir(), r3));
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public Map<String, Serializable> getOutputProperties() {
        Log.w(TAG, "Output properties is not supported.");
        return Collections.EMPTY_MAP;
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public boolean isTestStorageFilePath(@NonNull String r3) {
        return r3.startsWith(this.testDirCalculator.getOutputDir().getAbsolutePath());
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public InputStream openInputFile(String r3) throws FileNotFoundException {
        return new FileInputStream(new File(this.testDirCalculator.getInputDir(), r3));
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public InputStream openInternalInputFile(String r3) throws FileNotFoundException {
        return openInputFile(r3);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public OutputStream openInternalOutputFile(String r3) throws FileNotFoundException {
        return openOutputFile(r3);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public OutputStream openOutputFile(String r3) throws FileNotFoundException {
        return openOutputFile(r3, false);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public OutputStream openOutputFile(String r3, boolean r4) throws FileNotFoundException {
        File r5 = new File(this.testDirCalculator.getOutputDir(), r3);
        Log.d("FileTestStorage", "openOutputFile from " + r5.getAbsolutePath());
        if (r5.getParentFile().exists() == true) goto L10;
        if (r5.getParentFile().mkdirs() == true) goto L10;
        throw new FileNotFoundException("Failed to create output dir " + r5.getParentFile().getAbsolutePath());
    L10:
        return new FileOutputStream(r5, r4);
    }
}
