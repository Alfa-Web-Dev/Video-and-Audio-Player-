package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class SignedBytes {

    private static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<byte[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LexicographicalComparator f37880a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ LexicographicalComparator[] f37881b = null;

        static {
            f37880a = new LexicographicalComparator("INSTANCE", 0);
            f37881b = d();
        }

        private LexicographicalComparator(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LexicographicalComparator[] d() {
            return new LexicographicalComparator[]{f37880a};
        }

        public static LexicographicalComparator valueOf(String r3) {
            return (LexicographicalComparator) Enum.valueOf(LexicographicalComparator.class, r3);
        }

        public static LexicographicalComparator[] values() {
            return (LexicographicalComparator[]) f37881b.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(byte[] r3, byte[] r4) {
            return f(r3, r4);
        }

        public int f(byte[] r5, byte[] r6) {
            int r3 = Math.min(r5.length, r6.length);
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L9;
            int r7 = SignedBytes.a(r5[r4], r6[r4]);
            if (r7 != 0) goto L6;
            r4 = r4 + 1;
            goto L3
        L6:
            return r7;
        L9:
            return r5.length - r6.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "SignedBytes.lexicographicalComparator()";
        }
    }

    public static int a(byte r3, byte r4) {
        return r3 - r4;
    }
}
