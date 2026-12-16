package com.google.firebase.database.android;

import com.google.firebase.appcheck.AppCheckTokenResult;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidAppCheckTokenProvider implements TokenProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deferred f42904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f42905b;

    public AndroidAppCheckTokenProvider(Deferred r3) {
        this.f42904a = r3;
        this.f42905b = new AtomicReference();
        r3.a(new a(this));
    }

    public static /* synthetic */ void c(TokenProvider.GetTokenCompletionListener r3, Exception r4) {
        r3.onError(r4.getMessage());
    }

    public static /* synthetic */ void d(AndroidAppCheckTokenProvider r3, Provider r4) {
        r3.f42905b.set((InteropAppCheckTokenProvider) r4.get());
    }

    public static /* synthetic */ void e(TokenProvider.GetTokenCompletionListener r3, AppCheckTokenResult r4) {
        r3.onSuccess(r4.a());
    }

    public static /* synthetic */ void f(final ExecutorService r3, final TokenProvider.TokenChangeListener r4, Provider r5) {
        ((InteropAppCheckTokenProvider) r5.get()).b(new c(r3, r4));
    }

    @Override // com.google.firebase.database.core.TokenProvider
    public void a(final ExecutorService r3, final TokenProvider.TokenChangeListener r4) {
        this.f42904a.a(new b(r3, r4));
    }

    @Override // com.google.firebase.database.core.TokenProvider
    public void b(boolean r3, final TokenProvider.GetTokenCompletionListener r4) {
        InteropAppCheckTokenProvider r5 = (InteropAppCheckTokenProvider) this.f42905b.get();
        if (r5 == null) goto L6;
        r5.a(r3).addOnSuccessListener(new d(r4)).addOnFailureListener(new e(r4));
        return;
    L6:
        r4.onSuccess(null);
    }
}
