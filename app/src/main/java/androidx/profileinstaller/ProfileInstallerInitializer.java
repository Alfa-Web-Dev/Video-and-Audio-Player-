package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class ProfileInstallerInitializer implements Initializer<Result> {
    private static final int DELAY_MS = 5000;

    @RequiresApi(28)
    private static class Handler28Impl {
        private Handler28Impl() {
        }

        public static Handler createAsync(Looper r3) {
            return androidx.emoji2.text.b.a(r3);
        }
    }

    public static class Result {
        public Result() {
        }
    }

    public ProfileInstallerInitializer() {
    }

    public static /* synthetic */ void a(Context r3) {
        ProfileInstaller.writeProfile(r3);
    }

    public static /* synthetic */ void b(Context r3) {
        writeInBackground(r3);
    }

    public static /* synthetic */ void c(ProfileInstallerInitializer r3, Context r4, long r5) {
        r3.installAfterDelay(r4);
    }

    private static void writeInBackground(@NonNull final Context r7) {
        new ThreadPoolExecutor(0, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new f(r7));
    }

    @Override // androidx.startup.Initializer
    @NonNull
    public /* bridge */ /* synthetic */ Result create(@NonNull Context r3) {
        return create(r3);
    }

    @Override // androidx.startup.Initializer
    @NonNull
    public List<Class<? extends Initializer<?>>> dependencies() {
        return Collections.EMPTY_LIST;
    }

    void installAfterDelay(@NonNull final Context r6) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        Handler r3 = Handler28Impl.createAsync(Looper.getMainLooper());
    L6:
        r3.postDelayed(new e(r6), new Random().nextInt(Math.max(1000, 1)) + 5000);
        return;
    L5:
        r3 = new Handler(Looper.getMainLooper());
        goto L6
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.startup.Initializer
    @NonNull
    public Result create(@NonNull Context r3) {
        final Context r4 = r3.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new d(this, r4));
        return new Result();
    }
}
