package com.google.crypto.tink;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class KeyTemplate {

    /* JADX INFO: renamed from: com.google.crypto.tink.KeyTemplate$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f38395a = null;

        static {
            int[] r3 = new int[com.google.crypto.tink.proto.OutputPrefixType.values().length];
            f38395a = r3;
            r3[com.google.crypto.tink.proto.OutputPrefixType.f39942c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f38395a[com.google.crypto.tink.proto.OutputPrefixType.f39943d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f38395a[com.google.crypto.tink.proto.OutputPrefixType.f39944e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f38395a[com.google.crypto.tink.proto.OutputPrefixType.f39945f.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static final enum OutputPrefixType extends Enum<OutputPrefixType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final OutputPrefixType f38396a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final OutputPrefixType f38397b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final OutputPrefixType f38398c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final OutputPrefixType f38399d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ OutputPrefixType[] f38400e = null;

        static {
            f38396a = new OutputPrefixType("TINK", 0);
            f38397b = new OutputPrefixType("LEGACY", 1);
            f38398c = new OutputPrefixType("RAW", 2);
            f38399d = new OutputPrefixType("CRUNCHY", 3);
            f38400e = d();
        }

        private OutputPrefixType(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ OutputPrefixType[] d() {
            return new OutputPrefixType[]{f38396a, f38397b, f38398c, f38399d};
        }

        public static OutputPrefixType valueOf(String r3) {
            return (OutputPrefixType) Enum.valueOf(OutputPrefixType.class, r3);
        }

        public static OutputPrefixType[] values() {
            return (OutputPrefixType[]) f38400e.clone();
        }
    }
}
