package androidx.test.platform.io;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface PlatformTestStorage {
    void addOutputProperties(Map<String, Serializable> r3);

    String getInputArg(String r3);

    Map<String, String> getInputArgs();

    Uri getInputFileUri(@NonNull String r3);

    Uri getOutputFileUri(@NonNull String r3);

    Map<String, Serializable> getOutputProperties();

    boolean isTestStorageFilePath(@NonNull String r3);

    InputStream openInputFile(String r3) throws FileNotFoundException;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    default InputStream openInternalInputFile(String r3) throws FileNotFoundException {
        return openInputFile(r3);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    default OutputStream openInternalOutputFile(String r3) throws FileNotFoundException {
        return openOutputFile(r3);
    }

    OutputStream openOutputFile(String r3) throws FileNotFoundException;

    OutputStream openOutputFile(String r3, boolean r4) throws FileNotFoundException;
}
