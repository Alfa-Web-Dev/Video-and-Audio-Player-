package com.google.api.client.googleapis.extensions.android.gms.auth;

import android.content.Intent;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.api.client.util.Beta;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class UserRecoverableAuthIOException extends GoogleAuthIOException {
    private static final long serialVersionUID = 1;

    public UserRecoverableAuthIOException(UserRecoverableAuthException r3) {
        super(r3);
    }

    @Override // com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAuthIOException
    public /* bridge */ /* synthetic */ GoogleAuthException d() {
        return g();
    }

    public UserRecoverableAuthException g() {
        return (UserRecoverableAuthException) super.d();
    }

    @Override // com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAuthIOException, java.lang.Throwable
    public /* bridge */ /* synthetic */ Throwable getCause() {
        return g();
    }

    public final Intent h() {
        return g().getIntent();
    }
}
