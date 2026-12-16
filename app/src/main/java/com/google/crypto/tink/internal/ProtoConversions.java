package com.google.crypto.tink.internal;

import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class ProtoConversions {

    /* JADX INFO: renamed from: com.google.crypto.tink.internal.ProtoConversions$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39190a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f39191b = null;

        static {
            int[] r3 = new int[OutputPrefixType.values().length];
            f39191b = r3;
            r3[OutputPrefixType.f39941b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L23
        L38:
            f39191b[OutputPrefixType.f39942c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L24
        L44:
            f39191b[OutputPrefixType.f39943d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L25
        L60:
            f39191b[OutputPrefixType.f39944e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L26
        L40:
            f39191b[OutputPrefixType.f39945f.ordinal()] = 5;     // Catch: NoSuchFieldError -> L27
        L48:
            f39191b[OutputPrefixType.f39946g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L28
        L50:
            f39191b[OutputPrefixType.f39947h.ordinal()] = 7;     // Catch: NoSuchFieldError -> L29
        L15:
            int[] r6 = new int[KeyData.KeyMaterialType.values().length];
            f39190a = r6;
            r6[KeyData.KeyMaterialType.f39901b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L30
        L42:
            f39190a[KeyData.KeyMaterialType.f39902c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L31
        L46:
            f39190a[KeyData.KeyMaterialType.f39903d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L32
        L58:
            f39190a[KeyData.KeyMaterialType.f39904e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L33
        L36:
            f39190a[KeyData.KeyMaterialType.f39905f.ordinal()] = 5;     // Catch: NoSuchFieldError -> L34
        L54:
            f39190a[KeyData.KeyMaterialType.f39906g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L35
            return;
        }
    }

    public static ProtoKeySerialization.KeyMaterialType a(KeyData.KeyMaterialType r3) {
        switch(AnonymousClass1.f39190a[r3.ordinal()]) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        throw new GeneralSecurityException("Unknown KeyMaterialType: " + String.valueOf(r3));
    L7:
        throw new GeneralSecurityException("Unknown KeyMaterialType: " + String.valueOf(r3));
    L9:
        return ProtoKeySerialization.KeyMaterialType.f38456f;
    L11:
        return ProtoKeySerialization.KeyMaterialType.f38455e;
    L13:
        return ProtoKeySerialization.KeyMaterialType.f38454d;
    L15:
        return ProtoKeySerialization.KeyMaterialType.f38453c;
    L17:
        return ProtoKeySerialization.KeyMaterialType.f38452b;
    }

    public static ProtoKeySerialization.OutputPrefixType b(OutputPrefixType r3) {
        switch(AnonymousClass1.f39191b[r3.ordinal()]) {
            case 1: goto L19;
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L9;
            case 7: goto L7;
            default: goto L5;
        };
    L5:
        throw new GeneralSecurityException("Unknown OutputPrefixType: " + String.valueOf(r3));
    L7:
        throw new GeneralSecurityException("Unknown OutputPrefixType: " + String.valueOf(r3));
    L9:
        return ProtoKeySerialization.OutputPrefixType.f38463g;
    L11:
        return ProtoKeySerialization.OutputPrefixType.f38462f;
    L13:
        return ProtoKeySerialization.OutputPrefixType.f38461e;
    L15:
        return ProtoKeySerialization.OutputPrefixType.f38460d;
    L17:
        return ProtoKeySerialization.OutputPrefixType.f38459c;
    L19:
        return ProtoKeySerialization.OutputPrefixType.f38458b;
    }

    public static Bytes c(ProtoKeySerialization.OutputPrefixType r3, Integer r4) {
        if (r3 != ProtoKeySerialization.OutputPrefixType.f38461e) goto L9;
        if (r4 != null) goto L8;
        return OutputPrefixUtil.f39147a;
    L8:
        throw new GeneralSecurityException("RAW output prefix type cannot have an id requirement");
    L9:
        if (r4 == null) goto L24;
        if (r3 != ProtoKeySerialization.OutputPrefixType.f38459c) goto L15;
        return OutputPrefixUtil.b(r4.intValue());
    L15:
        if (r3 == ProtoKeySerialization.OutputPrefixType.f38460d) goto L22;
        if (r3 == ProtoKeySerialization.OutputPrefixType.f38462f) goto L22;
        throw new GeneralSecurityException("Unknown OutputPrefixType: " + String.valueOf(r3));
    L22:
        return OutputPrefixUtil.a(r4.intValue());
    L24:
        throw new GeneralSecurityException("idRequirement must be non-null for " + String.valueOf(r3) + " type");
    }

    public static KeyData.KeyMaterialType d(ProtoKeySerialization.KeyMaterialType r3) {
        if (r3.equals(ProtoKeySerialization.KeyMaterialType.f38452b) == false) goto L7;
        return KeyData.KeyMaterialType.f39901b;
    L7:
        if (r3.equals(ProtoKeySerialization.KeyMaterialType.f38453c) == false) goto L11;
        return KeyData.KeyMaterialType.f39902c;
    L11:
        if (r3.equals(ProtoKeySerialization.KeyMaterialType.f38454d) == false) goto L15;
        return KeyData.KeyMaterialType.f39903d;
    L15:
        if (r3.equals(ProtoKeySerialization.KeyMaterialType.f38455e) == false) goto L19;
        return KeyData.KeyMaterialType.f39904e;
    L19:
        if (r3.equals(ProtoKeySerialization.KeyMaterialType.f38456f) == false) goto L23;
        return KeyData.KeyMaterialType.f39905f;
    L23:
        throw new GeneralSecurityException("Unknown KeyMaterialType: " + String.valueOf(r3));
    }

    public static OutputPrefixType e(ProtoKeySerialization.OutputPrefixType r3) {
        if (r3.equals(ProtoKeySerialization.OutputPrefixType.f38458b) == false) goto L7;
        return OutputPrefixType.f39941b;
    L7:
        if (r3.equals(ProtoKeySerialization.OutputPrefixType.f38459c) == false) goto L11;
        return OutputPrefixType.f39942c;
    L11:
        if (r3.equals(ProtoKeySerialization.OutputPrefixType.f38460d) == false) goto L15;
        return OutputPrefixType.f39943d;
    L15:
        if (r3.equals(ProtoKeySerialization.OutputPrefixType.f38461e) == false) goto L19;
        return OutputPrefixType.f39944e;
    L19:
        if (r3.equals(ProtoKeySerialization.OutputPrefixType.f38462f) == false) goto L23;
        return OutputPrefixType.f39945f;
    L23:
        if (r3.equals(ProtoKeySerialization.OutputPrefixType.f38463g) == false) goto L27;
        return OutputPrefixType.f39946g;
    L27:
        throw new GeneralSecurityException("Unknown OutputPrefixType: " + String.valueOf(r3));
    }
}
