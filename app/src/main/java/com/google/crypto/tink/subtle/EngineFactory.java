package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.subtle.EngineWrapper;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class EngineFactory<T_WRAPPER extends EngineWrapper<JcePrimitiveT>, JcePrimitiveT> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EngineFactory f41517b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EngineFactory f41518c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EngineFactory f41519d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EngineFactory f41520e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EngineFactory f41521f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EngineFactory f41522g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EngineFactory f41523h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EngineWrapper f41524a;

    static {
        f41517b = new EngineFactory(new EngineWrapper.TCipher());
        f41518c = new EngineFactory(new EngineWrapper.TMac());
        f41519d = new EngineFactory(new EngineWrapper.TSignature());
        f41520e = new EngineFactory(new EngineWrapper.TMessageDigest());
        f41521f = new EngineFactory(new EngineWrapper.TKeyAgreement());
        f41522g = new EngineFactory(new EngineWrapper.TKeyPairGenerator());
        f41523h = new EngineFactory(new EngineWrapper.TKeyFactory());
    }

    public EngineFactory(EngineWrapper r3) {
        this.f41524a = r3;
    }

    private static List c(List r3) {
        if (TinkFipsUtil.c() == false) goto L7;
        return d(new String[]{"AndroidOpenSSL", "GmsCore_OpenSSL", "Conscrypt"});
    L7:
        if (SubtleUtil.c() == true) goto L9;
        return r3;
    L9:
        return d(new String[]{"AndroidOpenSSL", "GmsCore_OpenSSL"});
    }

    public static List d(String... r4) {
        ArrayList r3 = new ArrayList();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L8;
        Provider r7 = Security.getProvider(r4[r6]);
        if (r7 == null) goto L7;
        r3.add(r7);
    L7:
        r6 = r6 + 1;
        goto L3
    L8:
        return r3;
    }

    public Object a(String r3) {
        return b(r3, Collections.EMPTY_LIST);
    }

    Object b(String r5, List r6) {
        Iterator r7 = c(r6).iterator();
        GeneralSecurityException r3 = null;
    L4:
        if (r7.hasNext() == false) goto L12;
        return this.f41524a.a(r5, (Provider) r7.next());
    L8:
        e = move-exception;
        if (r3 != null) goto L4;
        r3 = e;
        goto L4
    L12:
        if (TinkFipsUtil.c() == true) goto L16;
        return this.f41524a.a(r5, null);
    L16:
        throw new GeneralSecurityException("No good Provider found.", r3);
    }
}
