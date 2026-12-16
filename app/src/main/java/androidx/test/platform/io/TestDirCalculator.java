package androidx.test.platform.io;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.annotation.RestrictTo;
import androidx.test.platform.app.InstrumentationRegistry;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006¨\u0006\u000f"}, d2 = {"Landroidx/test/platform/io/TestDirCalculator;", "", "()V", "inputDir", "Ljava/io/File;", "getInputDir", "()Ljava/io/File;", "inputDir$delegate", "Lkotlin/Lazy;", "outputDir", "getOutputDir", "outputDir$delegate", "calculateDefaultRootDir", "calculateInputDir", "calculateOutputDir", "runner_monitor_java_androidx_test-monitor_kt"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class TestDirCalculator {

    @NotNull
    private final Lazy inputDir$delegate;

    @NotNull
    private final Lazy outputDir$delegate;

    public TestDirCalculator() {
        this.outputDir$delegate = LazyKt.b(new TestDirCalculator$outputDir$2(this));
        this.inputDir$delegate = LazyKt.b(new TestDirCalculator$inputDir$2(this));
    }

    public static final /* synthetic */ File access$calculateInputDir(TestDirCalculator r3) {
        return r3.calculateInputDir();
    }

    public static final /* synthetic */ File access$calculateOutputDir(TestDirCalculator r3) {
        return r3.calculateOutputDir();
    }

    private final File calculateDefaultRootDir() {
        Context r3 = InstrumentationRegistry.getInstrumentation().getTargetContext();
        if (Build.VERSION.SDK_INT < 29) goto L12;
        File[] r4 = r3.getExternalMediaDirs();
        Intrinsics.g(r4, "context.externalMediaDirs");
        int r5 = r4.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L12;
        File r7 = r4[r6];
        if (Intrinsics.c(Environment.getExternalStorageState(r7), "mounted") == true) goto L8;
        r6 = r6 + 1;
        goto L5
    L8:
        Intrinsics.g(r7, "mediaDir");
        return r7;
    L12:
        if (r3.getExternalCacheDir() == null) goto L15;
        File r8 = r3.getExternalCacheDir();
        Intrinsics.e(r8);
        return r8;
    L15:
        File r9 = r3.getCacheDir();
        Intrinsics.g(r9, "context.cacheDir");
        return r9;
    }

    private final File calculateInputDir() {
        String r3 = InstrumentationRegistry.getArguments().getString("testInputDir");
        if (r3 == null) goto L7;
        return new File(r3);
    L7:
        return new File(calculateDefaultRootDir(), "testInputDir");
    }

    private final File calculateOutputDir() {
        String r3 = InstrumentationRegistry.getArguments().getString("additionalTestOutputDir");
        if (r3 == null) goto L7;
        return new File(r3);
    L7:
        return new File(calculateDefaultRootDir(), "additionalTestOutputDir");
    }

    @NotNull
    public final File getInputDir() {
        return (File) this.inputDir$delegate.getValue();
    }

    @NotNull
    public final File getOutputDir() {
        return (File) this.outputDir$delegate.getValue();
    }
}
