package com.google.crypto.tink;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class ProtoKeySerialization {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f38447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteString f38448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KeyMaterialType f38449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final OutputPrefixType f38450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f38451e;

    @Immutable
    public static final class KeyMaterialType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final KeyMaterialType f38452b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final KeyMaterialType f38453c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final KeyMaterialType f38454d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final KeyMaterialType f38455e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final KeyMaterialType f38456f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38457a;

        static {
            f38452b = new KeyMaterialType("UNKNOWN_KEYMATERIAL");
            f38453c = new KeyMaterialType("SYMMETRIC");
            f38454d = new KeyMaterialType("ASYMMETRIC_PRIVATE");
            f38455e = new KeyMaterialType("ASYMMETRIC_PUBLIC");
            f38456f = new KeyMaterialType("REMOTE");
        }

        private KeyMaterialType(String r3) {
            this.f38457a = r3;
        }

        public String toString() {
            return this.f38457a;
        }
    }

    @Immutable
    public static final class OutputPrefixType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final OutputPrefixType f38458b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final OutputPrefixType f38459c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final OutputPrefixType f38460d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final OutputPrefixType f38461e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final OutputPrefixType f38462f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final OutputPrefixType f38463g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38464a;

        static {
            f38458b = new OutputPrefixType("UNKNOWN_PREFIX");
            f38459c = new OutputPrefixType("TINK");
            f38460d = new OutputPrefixType("LEGACY");
            f38461e = new OutputPrefixType("RAW");
            f38462f = new OutputPrefixType("CRUNCHY");
            f38463g = new OutputPrefixType("WITH_ID_REQUIREMENT");
        }

        private OutputPrefixType(String r3) {
            this.f38464a = r3;
        }

        public String toString() {
            return this.f38464a;
        }
    }

    private ProtoKeySerialization(String r3, ByteString r4, KeyMaterialType r5, OutputPrefixType r6, Integer r7) {
        this.f38447a = r3;
        this.f38448b = r4;
        this.f38449c = r5;
        this.f38450d = r6;
        this.f38451e = r7;
    }

    public static ProtoKeySerialization a(String r6, ByteString r7, KeyMaterialType r8, OutputPrefixType r9, Integer r10) {
        if (r10 != null) goto L4;
    L8:
        if (r10 == null) goto L10;
    L14:
        int r3 = 0;
    L16:
        if (r3 >= r6.length()) goto L25;
        char r4 = r6.charAt(r3);
        if (r4 < '!') goto L23;
        if (r4 > '~') goto L23;
        r3 = r3 + 1;
    L23:
        throw new GeneralSecurityException("typeURL " + r6 + " contains non-ascii character at position " + r3);
    L25:
        return new ProtoKeySerialization(r6, r7, r8, r9, r10);
    L10:
        if (r9.equals(OutputPrefixType.f38461e) == true) goto L14;
        throw new GeneralSecurityException("Cannot have null idRequirement unless OutputPrefixType is RAW");
    L4:
        if (r9.equals(OutputPrefixType.f38461e) == false) goto L8;
        throw new GeneralSecurityException("Cannot set idRequirement for OutputPrefixType RAW");
    }

    public Integer b() {
        return this.f38451e;
    }

    public KeyMaterialType c() {
        return this.f38449c;
    }

    public OutputPrefixType d() {
        return this.f38450d;
    }

    public String e() {
        return this.f38447a;
    }

    public ByteString f() {
        return this.f38448b;
    }
}
