package androidx.test.platform.concurrent;

import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final enum DirectExecutor extends Enum<DirectExecutor> implements Executor {
    private static final /* synthetic */ DirectExecutor[] $VALUES = null;
    public static final DirectExecutor INSTANCE = null;

    static {
        DirectExecutor r3 = new DirectExecutor("INSTANCE", 0);
        INSTANCE = r3;
        $VALUES = new DirectExecutor[]{r3};
    }

    private DirectExecutor(String r3, int r4) {
        super(r3, r4);
    }

    public static DirectExecutor valueOf(String r3) {
        return (DirectExecutor) Enum.valueOf(DirectExecutor.class, r3);
    }

    public static DirectExecutor[] values() {
        return (DirectExecutor[]) $VALUES.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        r3.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "DirectExecutor";
    }
}
