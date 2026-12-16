package com.google.crypto.tink;

import com.google.crypto.tink.prf.Prf;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class Registry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f38468a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentMap f38469b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f38470c = null;

    static {
        f38468a = Logger.getLogger(Registry.class.getName());
        f38469b = new ConcurrentHashMap();
        f38470c = Collections.unmodifiableSet(a());
    }

    private static Set a() {
        HashSet r3 = new HashSet();
        r3.add(Aead.class);
        r3.add(DeterministicAead.class);
        r3.add(StreamingAead.class);
        r3.add(HybridEncrypt.class);
        r3.add(HybridDecrypt.class);
        r3.add(Mac.class);
        r3.add(Prf.class);
        r3.add(PublicKeySign.class);
        r3.add(PublicKeyVerify.class);
        return r3;
    }
}
