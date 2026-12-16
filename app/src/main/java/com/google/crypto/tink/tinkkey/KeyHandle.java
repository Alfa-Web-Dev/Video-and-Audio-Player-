package com.google.crypto.tink.tinkkey;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public class KeyHandle {

    public static final enum KeyStatusType extends Enum<KeyStatusType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final KeyStatusType f41671a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final KeyStatusType f41672b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final KeyStatusType f41673c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ KeyStatusType[] f41674d = null;

        static {
            f41671a = new KeyStatusType("ENABLED", 0);
            f41672b = new KeyStatusType("DISABLED", 1);
            f41673c = new KeyStatusType("DESTROYED", 2);
            f41674d = d();
        }

        private KeyStatusType(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ KeyStatusType[] d() {
            return new KeyStatusType[]{f41671a, f41672b, f41673c};
        }

        public static KeyStatusType valueOf(String r3) {
            return (KeyStatusType) Enum.valueOf(KeyStatusType.class, r3);
        }

        public static KeyStatusType[] values() {
            return (KeyStatusType[]) f41674d.clone();
        }
    }
}
