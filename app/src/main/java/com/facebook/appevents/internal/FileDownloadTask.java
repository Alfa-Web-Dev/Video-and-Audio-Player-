package com.facebook.appevents.internal;

import android.os.AsyncTask;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0012B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ%\u0010\u000b\u001a\u00020\u00042\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\r\"\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/facebook/appevents/internal/FileDownloadTask;", "Landroid/os/AsyncTask;", "", "Ljava/lang/Void;", "", "uriStr", "destFile", "Ljava/io/File;", "onSuccess", "Lcom/facebook/appevents/internal/FileDownloadTask$Callback;", "(Ljava/lang/String;Ljava/io/File;Lcom/facebook/appevents/internal/FileDownloadTask$Callback;)V", "doInBackground", "args", "", "([Ljava/lang/String;)Ljava/lang/Boolean;", "onPostExecute", "", "isSuccess", "Callback", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FileDownloadTask extends AsyncTask<String, Void, Boolean> {

    @NotNull
    private final File destFile;

    @NotNull
    private final Callback onSuccess;

    @NotNull
    private final String uriStr;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/facebook/appevents/internal/FileDownloadTask$Callback;", "", "onComplete", "", "file", "Ljava/io/File;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Callback {
        void onComplete(@NotNull File r3);
    }

    public FileDownloadTask(@NotNull String r3, @NotNull File r4, @NotNull Callback r5) {
        Intrinsics.h(r3, "uriStr");
        Intrinsics.h(r4, "destFile");
        Intrinsics.h(r5, "onSuccess");
        this.uriStr = r3;
        this.destFile = r4;
        this.onSuccess = r5;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Boolean doInBackground(String[] r3) {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L18;
        return null;
    L18:
    L13:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return null;
    L6:
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L16;
        return null;
    L16:
        return doInBackground2(r3);
    L10:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);     // Catch: Throwable -> L13
        return null;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Boolean r3) {
        if (CrashShieldHandler.isObjectCrashing(this) == true) goto L20;
    L13:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return;
    L6:
        if (CrashShieldHandler.isObjectCrashing(this) == true) goto L21;
        onPostExecute(r3.booleanValue());     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);     // Catch: Throwable -> L13
        return;
    L21:
        return;
    }

    @VisibleForTesting(otherwise = 4)
    @NotNull
    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public Boolean doInBackground2(@NotNull String... r5) {
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L22;
        return null;
    L22:
    L17:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return null;
    L6:
        if (CrashShieldHandler.isObjectCrashing(this) == false) goto L23;
        return null;
    L23:
        Intrinsics.h(r5, "args");     // Catch: Throwable -> L11
        URL r6 = new URL(this.uriStr);     // Catch: Throwable -> L11 Exception -> L13
        int r3 = r6.openConnection().getContentLength();     // Catch: Throwable -> L11 Exception -> L13
        DataInputStream r4 = new DataInputStream(r6.openStream());     // Catch: Throwable -> L11 Exception -> L13
        byte[] r7 = new byte[r3];     // Catch: Throwable -> L11 Exception -> L13
        r4.readFully(r7);     // Catch: Throwable -> L11 Exception -> L13
        r4.close();     // Catch: Throwable -> L11 Exception -> L13
        DataOutputStream r8 = new DataOutputStream(new FileOutputStream(this.destFile));     // Catch: Throwable -> L11 Exception -> L13
        r8.write(r7);     // Catch: Throwable -> L11 Exception -> L13
        r8.flush();     // Catch: Throwable -> L11 Exception -> L13
        r8.close();     // Catch: Throwable -> L11 Exception -> L13
        return Boolean.TRUE;
    L13:
        return Boolean.FALSE;
    L11:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);     // Catch: Throwable -> L17
        return null;
    }

    protected void onPostExecute(boolean r3) {
        if (CrashShieldHandler.isObjectCrashing(this) == true) goto L23;
    L14:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);
        return;
    L6:
        if (CrashShieldHandler.isObjectCrashing(this) == true) goto L24;
        if (r3 == true) goto L19;
        return;
    L19:
        this.onSuccess.onComplete(this.destFile);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        CrashShieldHandler.handleThrowable(th, this);     // Catch: Throwable -> L14
        return;
    L24:
        return;
    }
}
