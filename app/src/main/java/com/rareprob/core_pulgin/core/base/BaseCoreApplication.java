package com.rareprob.core_pulgin.core.base;

import android.app.Application;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00032\u00020\u0001:\u0001\u0006J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/rareprob/core_pulgin/core/base/BaseCoreApplication;", "Landroid/app/Application;", "", "a", "()V", "onCreate", "Companion", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseCoreApplication extends Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f58906a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static BaseCoreApplication f58907b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/rareprob/core_pulgin/core/base/BaseCoreApplication$Companion;", "", "<init>", "()V", "Lcom/rareprob/core_pulgin/core/base/BaseCoreApplication;", "_instance", "Lcom/rareprob/core_pulgin/core/base/BaseCoreApplication;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f58906a = new Companion(null);
    }

    private final void a() {
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f58907b = this;
        a();
    }
}
