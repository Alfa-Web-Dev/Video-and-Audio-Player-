package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;

/* JADX INFO: loaded from: classes3.dex */
public final class zaac extends RemoteCreator {
    private static final zaac zaa = null;

    static {
        zaa = new zaac();
    }

    private zaac() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    public static View zaa(Context r4, int r5, int r6) throws RemoteCreator.RemoteCreatorException {
        zaac r3 = zaa;
        zaaa r7 = new zaaa(1, r5, r6, null);     // Catch: Exception -> L5
        IObjectWrapper r8 = ObjectWrapper.wrap(r4);     // Catch: Exception -> L5
        return (View) ObjectWrapper.unwrap(((zap) r3.getRemoteCreatorInstance(r4)).zae(r8, r7));
    L5:
        e = move-exception;
        int r9 = String.valueOf(r5).length();
        StringBuilder r10 = new StringBuilder((r9 + 42) + String.valueOf(r6).length());
        r10.append("Could not get button with size ");
        r10.append(r5);
        r10.append(" and color ");
        r10.append(r6);
        throw new RemoteCreator.RemoteCreatorException(r10.toString(), e);
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    public final /* synthetic */ Object getRemoteCreator(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        if ((r4 instanceof zap) == false) goto L10;
        return (zap) r4;
    L10:
        return new zap(r3);
    }
}
