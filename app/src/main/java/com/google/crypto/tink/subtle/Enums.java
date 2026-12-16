package com.google.crypto.tink.subtle;

/* JADX INFO: loaded from: classes4.dex */
public final class Enums {

    public static final enum HashType extends Enum<HashType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final HashType f41525a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f41526b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f41527c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HashType f41528d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final HashType f41529e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ HashType[] f41530f = null;

        static {
            f41525a = new HashType("SHA1", 0);
            f41526b = new HashType("SHA224", 1);
            f41527c = new HashType("SHA256", 2);
            f41528d = new HashType("SHA384", 3);
            f41529e = new HashType("SHA512", 4);
            f41530f = d();
        }

        private HashType(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ HashType[] d() {
            return new HashType[]{f41525a, f41526b, f41527c, f41528d, f41529e};
        }

        public static HashType valueOf(String r3) {
            return (HashType) Enum.valueOf(HashType.class, r3);
        }

        public static HashType[] values() {
            return (HashType[]) f41530f.clone();
        }
    }
}
