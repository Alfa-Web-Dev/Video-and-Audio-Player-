package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class ProfileInstaller {
    public static final int DIAGNOSTIC_CURRENT_PROFILE_DOES_NOT_EXIST = 2;
    public static final int DIAGNOSTIC_CURRENT_PROFILE_EXISTS = 1;
    public static final int DIAGNOSTIC_PROFILE_IS_COMPRESSED = 5;
    public static final int DIAGNOSTIC_REF_PROFILE_DOES_NOT_EXIST = 4;
    public static final int DIAGNOSTIC_REF_PROFILE_EXISTS = 3;
    private static final DiagnosticsCallback EMPTY_DIAGNOSTICS = null;

    @NonNull
    static final DiagnosticsCallback LOG_DIAGNOSTICS = null;
    private static final String PROFILE_BASE_DIR = "/data/misc/profiles/cur/0";
    private static final String PROFILE_FILE = "primary.prof";
    private static final String PROFILE_INSTALLER_SKIP_FILE_NAME = "profileinstaller_profileWrittenFor_lastUpdateTime.dat";
    private static final String PROFILE_META_LOCATION = "dexopt/baseline.profm";
    static final String PROFILE_SOURCE_LOCATION = "dexopt/baseline.prof";
    public static final int RESULT_ALREADY_INSTALLED = 2;
    public static final int RESULT_BASELINE_PROFILE_NOT_FOUND = 6;
    public static final int RESULT_BENCHMARK_OPERATION_FAILURE = 15;
    public static final int RESULT_BENCHMARK_OPERATION_SUCCESS = 14;
    public static final int RESULT_BENCHMARK_OPERATION_UNKNOWN = 16;
    public static final int RESULT_DELETE_SKIP_FILE_SUCCESS = 11;
    public static final int RESULT_DESIRED_FORMAT_UNSUPPORTED = 5;
    public static final int RESULT_INSTALL_SKIP_FILE_SUCCESS = 10;
    public static final int RESULT_INSTALL_SUCCESS = 1;
    public static final int RESULT_IO_EXCEPTION = 7;
    public static final int RESULT_META_FILE_REQUIRED_BUT_NOT_FOUND = 9;
    public static final int RESULT_NOT_WRITABLE = 4;
    public static final int RESULT_PARSE_EXCEPTION = 8;
    public static final int RESULT_SAVE_PROFILE_SIGNALLED = 12;
    public static final int RESULT_SAVE_PROFILE_SKIPPED = 13;
    public static final int RESULT_UNSUPPORTED_ART_VERSION = 3;
    private static final String TAG = "ProfileInstaller";

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface DiagnosticCode {
    }

    public interface DiagnosticsCallback {
        void onDiagnosticReceived(int r3, @Nullable Object r4);

        void onResultReceived(int r3, @Nullable Object r4);
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ResultCode {
    }

    static {
        EMPTY_DIAGNOSTICS = new AnonymousClass1();
        LOG_DIAGNOSTICS = new AnonymousClass2();
    }

    private ProfileInstaller() {
    }

    public static /* synthetic */ void a(DiagnosticsCallback r3, int r4, Object r5) {
        r3.onResultReceived(r4, r5);
    }

    public static /* synthetic */ void b(DiagnosticsCallback r3, int r4, Object r5) {
        r3.onDiagnosticReceived(r4, r5);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    static boolean deleteProfileWrittenFor(@NonNull File r3) {
        return new File(r3, PROFILE_INSTALLER_SKIP_FILE_NAME).delete();
    }

    @WorkerThread
    static void deleteSkipFile(@NonNull Context r3, @NonNull Executor r4, @NonNull DiagnosticsCallback r5) {
        deleteProfileWrittenFor(r3.getFilesDir());
        result(r4, r5, 11, null);
    }

    static void diagnostic(@NonNull Executor r3, @NonNull final DiagnosticsCallback r4, final int r5, @Nullable final Object r6) {
        r3.execute(new c(r4, r5, r6));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @WorkerThread
    static boolean hasAlreadyWrittenProfileForThisInstall(PackageInfo r4, File r5, DiagnosticsCallback r6) {
        File r3 = new File(r5, PROFILE_INSTALLER_SKIP_FILE_NAME);
        boolean r7 = false;
        if (r3.exists() == true) goto L21;
        return false;
    L21:
        DataInputStream r8 = new DataInputStream(new FileInputStream(r3));     // Catch: IOException -> L20
        long r9 = r8.readLong();     // Catch: Throwable -> L14
        r8.close();     // Catch: IOException -> L20
        if (r9 != r4.lastUpdateTime) goto L11;
        r7 = true;
    L11:
        if (r7 == false) goto L13;
        r6.onResultReceived(2, null);
    L13:
        return r7;
    L14:
        th = move-exception;
        r8.close();     // Catch: Throwable -> L17
    L19:
        throw th;     // Catch: IOException -> L20
    L17:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L20
    L20:
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    static void noteProfileWrittenFor(@NonNull PackageInfo r3, @NonNull File r4) {
        DataOutputStream r5 = new DataOutputStream(new FileOutputStream(new File(r4, PROFILE_INSTALLER_SKIP_FILE_NAME)));     // Catch: IOException -> L13
        r5.writeLong(r3.lastUpdateTime);     // Catch: Throwable -> L7
        r5.close();     // Catch: IOException -> L13
        return;
    L7:
        th = move-exception;
        r5.close();     // Catch: Throwable -> L10
    L12:
        throw th;     // Catch: IOException -> L13
    L10:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L13
    }

    static void result(@NonNull Executor r3, @NonNull final DiagnosticsCallback r4, final int r5, @Nullable final Object r6) {
        r3.execute(new b(r4, r5, r6));
    }

    private static boolean transcodeAndWrite(@NonNull AssetManager r8, @NonNull String r9, @NonNull PackageInfo r10, @NonNull File r11, @NonNull String r12, @NonNull Executor r13, @NonNull DiagnosticsCallback r14) {
        DeviceProfileWriter r3 = new DeviceProfileWriter(r8, r13, r14, r12, PROFILE_SOURCE_LOCATION, PROFILE_META_LOCATION, new File(new File(PROFILE_BASE_DIR, r9), PROFILE_FILE));
        if (r3.deviceAllowsProfileInstallerAotWrites() == true) goto L6;
        return false;
    L6:
        boolean r15 = r3.read().transcodeIfNeeded().write();
        if (r15 == false) goto L9;
        noteProfileWrittenFor(r10, r11);
    L9:
        return r15;
    }

    @WorkerThread
    public static void writeProfile(@NonNull Context r3) {
        writeProfile(r3, new androidx.media3.exoplayer.dash.offline.b(), EMPTY_DIAGNOSTICS);
    }

    @WorkerThread
    static void writeSkipFile(@NonNull Context r3, @NonNull Executor r4, @NonNull DiagnosticsCallback r5) {
        String r6 = r3.getApplicationContext().getPackageName();
        PackageInfo r7 = r3.getPackageManager().getPackageInfo(r6, 0);     // Catch: PackageManager.NameNotFoundException -> L6
        noteProfileWrittenFor(r7, r3.getFilesDir());
        result(r4, r5, 10, null);
        return;
    L6:
        e = move-exception;
        result(r4, r5, 7, e);
    }

    @WorkerThread
    public static void writeProfile(@NonNull Context r3, @NonNull Executor r4, @NonNull DiagnosticsCallback r5) {
        writeProfile(r3, r4, r5, false);
    }

    @WorkerThread
    static void writeProfile(@NonNull Context r9, @NonNull Executor r10, @NonNull DiagnosticsCallback r11, boolean r12) {
        Context r3 = r9.getApplicationContext();
        String r4 = r3.getPackageName();
        ApplicationInfo r5 = r3.getApplicationInfo();
        AssetManager r6 = r3.getAssets();
        String r7 = new File(r5.sourceDir).getName();
        boolean r8 = false;
        PackageInfo r13 = r9.getPackageManager().getPackageInfo(r4, 0);     // Catch: PackageManager.NameNotFoundException -> L17
        File r14 = r9.getFilesDir();
        if (r12 == false) goto L7;
    L11:
        Log.d(TAG, "Installing profile for " + r9.getPackageName());
        if (transcodeAndWrite(r6, r4, r13, r14, r7, r10, r11) == false) goto L15;
        if (r12 == false) goto L15;
        r8 = true;
    L15:
        ProfileVerifier.writeProfileVerification(r9, r8);
        return;
    L7:
        if (hasAlreadyWrittenProfileForThisInstall(r13, r14, r11) == false) goto L11;
        Log.d(TAG, "Skipping profile installation for " + r9.getPackageName());
        ProfileVerifier.writeProfileVerification(r9, false);
        return;
    L17:
        e = move-exception;
        r11.onResultReceived(7, e);
        ProfileVerifier.writeProfileVerification(r9, false);
    }
}
