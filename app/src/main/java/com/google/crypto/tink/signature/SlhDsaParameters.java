package com.google.crypto.tink.signature;

import androidx.exifinterface.media.ExifInterface;
import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SlhDsaParameters extends SignatureParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashType f41082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SignatureType f41083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Variant f41084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41085d;

    @Immutable
    public static final class HashType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f41086b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f41087c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f41088a;

        static {
            f41086b = new HashType("SHA2");
            f41087c = new HashType("SHAKE");
        }

        private HashType(String r3) {
            this.f41088a = r3;
        }

        public String toString() {
            return this.f41088a;
        }
    }

    @Immutable
    public static final class SignatureType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final SignatureType f41089b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final SignatureType f41090c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f41091a;

        static {
            f41089b = new SignatureType("F");
            f41090c = new SignatureType(ExifInterface.LATITUDE_SOUTH);
        }

        private SignatureType(String r3) {
            this.f41091a = r3;
        }

        public String toString() {
            return this.f41091a;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f41092b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f41093c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f41094a;

        static {
            f41092b = new Variant("TINK");
            f41093c = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f41094a = r3;
        }

        public String toString() {
            return this.f41094a;
        }
    }

    private SlhDsaParameters(HashType r3, int r4, SignatureType r5, Variant r6) {
        this.f41082a = r3;
        this.f41085d = r4;
        this.f41083b = r5;
        this.f41084c = r6;
    }

    public static SlhDsaParameters b(Variant r4) {
        return new SlhDsaParameters(HashType.f41086b, 64, SignatureType.f41090c, r4);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f41084c == Variant.f41093c) goto L6;
        return true;
    L6:
        return false;
    }

    public HashType c() {
        return this.f41082a;
    }

    public int d() {
        return this.f41085d;
    }

    public SignatureType e() {
        return this.f41083b;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof SlhDsaParameters) == true) goto L5;
        return false;
    L5:
        SlhDsaParameters r5 = (SlhDsaParameters) r4;
        if (r5.c() == c()) goto L8;
    L15:
        return false;
    L8:
        if (r5.e() != e()) goto L15;
        if (r5.f() != f()) goto L15;
        if (r5.d() != d()) goto L15;
        return true;
    }

    public Variant f() {
        return this.f41084c;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{SlhDsaParameters.class, this.f41082a, Integer.valueOf(this.f41085d), this.f41083b, this.f41084c});
    }

    public String toString() {
        return "SLH-DSA-" + this.f41082a.toString() + "-" + (this.f41085d * 2) + String.valueOf(this.f41083b) + " instance, variant: " + String.valueOf(this.f41084c);
    }
}
