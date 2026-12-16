package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    @NonNull
    public static final String ACTION_BENCHMARK_OPERATION = "androidx.profileinstaller.action.BENCHMARK_OPERATION";

    @NonNull
    public static final String ACTION_INSTALL_PROFILE = "androidx.profileinstaller.action.INSTALL_PROFILE";

    @NonNull
    public static final String ACTION_SAVE_PROFILE = "androidx.profileinstaller.action.SAVE_PROFILE";

    @NonNull
    public static final String ACTION_SKIP_FILE = "androidx.profileinstaller.action.SKIP_FILE";

    @NonNull
    private static final String EXTRA_BENCHMARK_OPERATION = "EXTRA_BENCHMARK_OPERATION";

    @NonNull
    private static final String EXTRA_BENCHMARK_OPERATION_DROP_SHADER_CACHE = "DROP_SHADER_CACHE";

    @NonNull
    private static final String EXTRA_SKIP_FILE_OPERATION = "EXTRA_SKIP_FILE_OPERATION";

    @NonNull
    private static final String EXTRA_SKIP_FILE_OPERATION_DELETE = "DELETE_SKIP_FILE";

    @NonNull
    private static final String EXTRA_SKIP_FILE_OPERATION_WRITE = "WRITE_SKIP_FILE";

    class ResultDiagnostics implements ProfileInstaller.DiagnosticsCallback {
        final /* synthetic */ ProfileInstallReceiver this$0;

        ResultDiagnostics(ProfileInstallReceiver r3) {
            this.this$0 = r3;
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public void onDiagnosticReceived(int r3, @Nullable Object r4) {
            ProfileInstaller.LOG_DIAGNOSTICS.onDiagnosticReceived(r3, r4);
        }

        @Override // androidx.profileinstaller.ProfileInstaller.DiagnosticsCallback
        public void onResultReceived(int r3, @Nullable Object r4) {
            ProfileInstaller.LOG_DIAGNOSTICS.onResultReceived(r3, r4);
            this.this$0.setResultCode(r3);
        }
    }

    public ProfileInstallReceiver() {
    }

    static void saveProfile(@NonNull ProfileInstaller.DiagnosticsCallback r3) {
        Process.sendSignal(Process.myPid(), 10);
        r3.onResultReceived(12, null);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context r3, @Nullable Intent r4) {
        if (r4 == null) goto L38;
        String r5 = r4.getAction();
        if (ACTION_INSTALL_PROFILE.equals(r5) == false) goto L9;
        ProfileInstaller.writeProfile(r3, new androidx.media3.exoplayer.dash.offline.b(), new ResultDiagnostics(this), true);
        return;
    L9:
        if (ACTION_SKIP_FILE.equals(r5) == false) goto L21;
        Bundle r6 = r4.getExtras();
        if (r6 == null) goto L34;
        String r7 = r6.getString(EXTRA_SKIP_FILE_OPERATION);
        if (EXTRA_SKIP_FILE_OPERATION_WRITE.equals(r7) == false) goto L17;
        ProfileInstaller.writeSkipFile(r3, new androidx.media3.exoplayer.dash.offline.b(), new ResultDiagnostics(this));
        return;
    L17:
        if (EXTRA_SKIP_FILE_OPERATION_DELETE.equals(r7) == false) goto L35;
        ProfileInstaller.deleteSkipFile(r3, new androidx.media3.exoplayer.dash.offline.b(), new ResultDiagnostics(this));
        return;
    L35:
        return;
    L34:
        return;
    L21:
        if (ACTION_SAVE_PROFILE.equals(r5) == false) goto L25;
        saveProfile(new ResultDiagnostics(this));
        return;
    L25:
        if (ACTION_BENCHMARK_OPERATION.equals(r5) == false) goto L36;
        Bundle r8 = r4.getExtras();
        if (r8 == null) goto L37;
        String r9 = r8.getString(EXTRA_BENCHMARK_OPERATION);
        ResultDiagnostics r10 = new ResultDiagnostics(this);
        if (EXTRA_BENCHMARK_OPERATION_DROP_SHADER_CACHE.equals(r9) == false) goto L32;
        BenchmarkOperation.dropShaderCache(r3, r10);
        return;
    L32:
        r10.onResultReceived(16, null);
        return;
    L37:
        return;
    L36:
        return;
    }
}
