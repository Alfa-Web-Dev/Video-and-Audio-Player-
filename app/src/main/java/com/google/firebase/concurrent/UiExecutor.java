package com.google.firebase.concurrent;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final enum UiExecutor extends Enum<UiExecutor> implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UiExecutor f41917a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Handler f41918b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ UiExecutor[] f41919c = null;

    static {
        f41917a = new UiExecutor("INSTANCE", 0);
        f41919c = d();
        f41918b = new Handler(Looper.getMainLooper());
    }

    private UiExecutor(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ UiExecutor[] d() {
        return new UiExecutor[]{f41917a};
    }

    public static UiExecutor valueOf(String r3) {
        return (UiExecutor) Enum.valueOf(UiExecutor.class, r3);
    }

    public static UiExecutor[] values() {
        return (UiExecutor[]) f41919c.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        f41918b.post(r3);
    }
}
