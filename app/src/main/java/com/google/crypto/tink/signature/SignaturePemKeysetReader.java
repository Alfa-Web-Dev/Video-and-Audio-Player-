package com.google.crypto.tink.signature;

import com.google.crypto.tink.KeysetReader;
import com.google.crypto.tink.PemKeyType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.subtle.Hex;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class SignaturePemKeysetReader implements KeysetReader {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f41072c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final MlDsaParameters f41073d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f41074e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final MlDsaParameters f41075f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f41076g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final MlDsaParameters f41077h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f41078i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Keyset f41079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IOException f41080b;

    /* JADX INFO: renamed from: com.google.crypto.tink.signature.SignaturePemKeysetReader$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41081a = null;

        static {
            int[] r3 = new int[PemKeyType.values().length];
            f41081a = r3;
            r3[PemKeyType.f38431i.ordinal()] = 1;     // Catch: NoSuchFieldError -> L19
        L54:
            f41081a[PemKeyType.f38432j.ordinal()] = 2;     // Catch: NoSuchFieldError -> L20
        L38:
            f41081a[PemKeyType.f38433k.ordinal()] = 3;     // Catch: NoSuchFieldError -> L21
        L50:
            f41081a[PemKeyType.f38434l.ordinal()] = 4;     // Catch: NoSuchFieldError -> L22
        L56:
            f41081a[PemKeyType.f38427e.ordinal()] = 5;     // Catch: NoSuchFieldError -> L23
        L40:
            f41081a[PemKeyType.f38428f.ordinal()] = 6;     // Catch: NoSuchFieldError -> L24
        L44:
            f41081a[PemKeyType.f38429g.ordinal()] = 7;     // Catch: NoSuchFieldError -> L25
        L62:
            f41081a[PemKeyType.f38430h.ordinal()] = 8;     // Catch: NoSuchFieldError -> L26
        L34:
            f41081a[PemKeyType.f38435m.ordinal()] = 9;     // Catch: NoSuchFieldError -> L27
        L58:
            f41081a[PemKeyType.f38436n.ordinal()] = 10;     // Catch: NoSuchFieldError -> L28
        L60:
            f41081a[PemKeyType.f38437o.ordinal()] = 11;     // Catch: NoSuchFieldError -> L29
        L46:
            f41081a[PemKeyType.f38438p.ordinal()] = 12;     // Catch: NoSuchFieldError -> L30
        L52:
            f41081a[PemKeyType.f38439q.ordinal()] = 13;     // Catch: NoSuchFieldError -> L31
        L36:
            f41081a[PemKeyType.f38440r.ordinal()] = 14;     // Catch: NoSuchFieldError -> L32
        L42:
            f41081a[PemKeyType.f38441s.ordinal()] = 15;     // Catch: NoSuchFieldError -> L33
            return;
        }
    }

    public static final class Builder {
    }

    private static final class PemKey {
    }

    static {
        f41072c = Hex.a("302a300506032b6570032100");
        MlDsaParameters.MlDsaInstance r3 = MlDsaParameters.MlDsaInstance.f40904b;
        MlDsaParameters.Variant r4 = MlDsaParameters.Variant.f40909c;
        f41073d = MlDsaParameters.b(r3, r4);
        f41074e = Hex.a("30820532300b06096086480165030403110382052100");
        f41075f = MlDsaParameters.b(MlDsaParameters.MlDsaInstance.f40905c, r4);
        f41076g = Hex.a("308207b2300b0609608648016503040312038207a100");
        f41077h = MlDsaParameters.b(MlDsaParameters.MlDsaInstance.f40906d, r4);
        f41078i = Hex.a("30820a32300b060960864801650304031303820a2100");
    }

    @Override // com.google.crypto.tink.KeysetReader
    public Keyset read() {
        IOException r3 = this.f41080b;
        if (r3 == null) goto L5;
        throw r3;
    L5:
        return this.f41079a;
    }
}
