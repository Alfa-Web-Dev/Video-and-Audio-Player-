package com.google.firebase.database.android;

import com.google.firebase.FirebaseApiNotAvailableException;
import com.google.firebase.auth.GetTokenResult;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.google.firebase.internal.api.FirebaseNoSignedInUserException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidAuthTokenProvider implements TokenProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deferred f42906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f42907b;

    public AndroidAuthTokenProvider(Deferred r3) {
        this.f42906a = r3;
        this.f42907b = new AtomicReference();
        r3.a(new g(this));
    }

    public static /* synthetic */ void c(TokenProvider.GetTokenCompletionListener r3, GetTokenResult r4) {
        r3.onSuccess(r4.a());
    }

    public static /* synthetic */ void d(AndroidAuthTokenProvider r3, Provider r4) {
        r3.f42907b.set((InternalAuthProvider) r4.get());
    }

    public static /* synthetic */ void e(final ExecutorService r3, final TokenProvider.TokenChangeListener r4, Provider r5) {
        ((InternalAuthProvider) r5.get()).b(new j(r3, r4));
    }

    public static /* synthetic */ void f(TokenProvider.GetTokenCompletionListener r3, Exception r4) {
        if (g(r4) == false) goto L6;
        r3.onSuccess(null);
        return;
    L6:
        r3.onError(r4.getMessage());
    }

    private static boolean g(Exception r3) {
        if ((r3 instanceof FirebaseApiNotAvailableException) == false) goto L5;
        return true;
    L5:
        if ((r3 instanceof FirebaseNoSignedInUserException) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.google.firebase.database.core.TokenProvider
    public void a(final ExecutorService r3, final TokenProvider.TokenChangeListener r4) {
        this.f42906a.a(new f(r3, r4));
    }

    @Override // com.google.firebase.database.core.TokenProvider
    public void b(boolean r3, final TokenProvider.GetTokenCompletionListener r4) {
        InternalAuthProvider r5 = (InternalAuthProvider) this.f42907b.get();
        if (r5 == null) goto L6;
        r5.a(r3).addOnSuccessListener(new h(r4)).addOnFailureListener(new i(r4));
        return;
    L6:
        r4.onSuccess(null);
    }
}
