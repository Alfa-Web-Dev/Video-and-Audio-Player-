package com.google.firebase.functions;

import android.content.Context;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.functions.dagger.Component;
import com.google.firebase.functions.dagger.Module;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.Executor;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Component
@Singleton
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\ba\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/google/firebase/functions/FunctionsComponent;", "", "Lcom/google/firebase/functions/FunctionsMultiResourceComponent;", "a", "()Lcom/google/firebase/functions/FunctionsMultiResourceComponent;", "multiResourceComponent", "Builder", "MainModule", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FunctionsComponent {

    @Component.Builder
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH'¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fH'¢\u0006\u0004\b\u0016\u0010\u0013J\u001d\u0010\u001a\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/google/firebase/functions/FunctionsComponent$Builder;", "", "Landroid/content/Context;", "applicationContext", "a", "(Landroid/content/Context;)Lcom/google/firebase/functions/FunctionsComponent$Builder;", "Lcom/google/firebase/FirebaseOptions;", "options", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/firebase/FirebaseOptions;)Lcom/google/firebase/functions/FunctionsComponent$Builder;", "Ljava/util/concurrent/Executor;", "executor", "e", "(Ljava/util/concurrent/Executor;)Lcom/google/firebase/functions/FunctionsComponent$Builder;", "c", "Lcom/google/firebase/inject/Provider;", "Lcom/google/firebase/auth/internal/InternalAuthProvider;", "auth", "f", "(Lcom/google/firebase/inject/Provider;)Lcom/google/firebase/functions/FunctionsComponent$Builder;", "Lcom/google/firebase/iid/internal/FirebaseInstanceIdInternal;", "iid", "g", "Lcom/google/firebase/inject/Deferred;", "Lcom/google/firebase/appcheck/interop/InteropAppCheckTokenProvider;", "appCheck", "d", "(Lcom/google/firebase/inject/Deferred;)Lcom/google/firebase/functions/FunctionsComponent$Builder;", "Lcom/google/firebase/functions/FunctionsComponent;", InAppPurchaseConstants.METHOD_BUILD, "()Lcom/google/firebase/functions/FunctionsComponent;", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Builder {
        Builder a(Context r3);

        Builder b(FirebaseOptions r3);

        FunctionsComponent build();

        Builder c(Executor r3);

        Builder d(Deferred r3);

        Builder e(Executor r3);

        Builder f(Provider r3);

        Builder g(Provider r3);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/firebase/functions/FunctionsComponent$MainModule;", "", "a", "Companion", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public interface MainModule {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Companion f43918a = null;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/google/firebase/functions/FunctionsComponent$MainModule$Companion;", "", "<init>", "()V", "Lcom/google/firebase/FirebaseOptions;", "options", "", "a", "(Lcom/google/firebase/FirebaseOptions;)Ljava/lang/String;", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f43919a = null;

            static {
                f43919a = new Companion();
            }

            private Companion() {
            }

            public final String a(FirebaseOptions r3) {
                Intrinsics.h(r3, "options");
                return r3.f();
            }
        }

        static {
            f43918a = Companion.f43919a;
        }
    }

    FunctionsMultiResourceComponent a();
}
