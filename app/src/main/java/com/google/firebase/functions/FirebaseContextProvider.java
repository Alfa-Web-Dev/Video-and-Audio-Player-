package com.google.firebase.functions;

import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B=\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/google/firebase/functions/FirebaseContextProvider;", "Lcom/google/firebase/functions/ContextProvider;", "Lcom/google/firebase/inject/Provider;", "Lcom/google/firebase/auth/internal/InternalAuthProvider;", "tokenProvider", "Lcom/google/firebase/iid/internal/FirebaseInstanceIdInternal;", "instanceId", "Lcom/google/firebase/inject/Deferred;", "Lcom/google/firebase/appcheck/interop/InteropAppCheckTokenProvider;", "appCheckDeferred", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Lcom/google/firebase/inject/Provider;Lcom/google/firebase/inject/Provider;Lcom/google/firebase/inject/Deferred;Ljava/util/concurrent/Executor;)V", "a", "Lcom/google/firebase/inject/Provider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Ljava/util/concurrent/Executor;", "", "d", "Ljava/lang/String;", AbstractID3v1Tag.TAG, "Ljava/util/concurrent/atomic/AtomicReference;", "e", "Ljava/util/concurrent/atomic/AtomicReference;", "appCheckRef", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FirebaseContextProvider implements ContextProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f43874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f43875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f43876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f43877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReference f43878e;

    public FirebaseContextProvider(Provider r3, Provider r4, Deferred r5, Executor r6) {
        Intrinsics.h(r3, "tokenProvider");
        Intrinsics.h(r4, "instanceId");
        Intrinsics.h(r5, "appCheckDeferred");
        Intrinsics.h(r6, "executor");
        this.f43874a = r3;
        this.f43875b = r4;
        this.f43876c = r6;
        this.f43877d = "FirebaseContextProvider";
        this.f43878e = new AtomicReference();
        r5.a(new a(this));
    }

    public static /* synthetic */ void a(FirebaseContextProvider r3, Provider r4) {
        b(r3, r4);
    }

    private static final void b(FirebaseContextProvider r3, Provider r4) {
        Intrinsics.h(r4, "p");
        InteropAppCheckTokenProvider r5 = (InteropAppCheckTokenProvider) r4.get();
        r3.f43878e.set(r5);
        r5.b(new b());
    }
}
