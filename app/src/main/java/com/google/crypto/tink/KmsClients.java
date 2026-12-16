package com.google.crypto.tink;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class KmsClients {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CopyOnWriteArrayList f38426a = null;

    static {
        f38426a = new CopyOnWriteArrayList();
    }

    public static KmsClient a(String r3) {
        Iterator r4 = f38426a.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        KmsClient r5 = (KmsClient) r4.next();
        if (r5.a(r3) == false) goto L4;
        return r5;
    L9:
        throw new GeneralSecurityException("No KMS client does support: " + r3);
    }
}
