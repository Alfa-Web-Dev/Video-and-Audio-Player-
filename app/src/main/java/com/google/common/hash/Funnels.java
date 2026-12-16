package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
public final class Funnels {

    private static final enum ByteArrayFunnel extends Enum<ByteArrayFunnel> implements Funnel<byte[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ByteArrayFunnel f37445a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ ByteArrayFunnel[] f37446b = null;

        static {
            f37445a = new ByteArrayFunnel("INSTANCE", 0);
            f37446b = d();
        }

        private ByteArrayFunnel(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ ByteArrayFunnel[] d() {
            return new ByteArrayFunnel[]{f37445a};
        }

        public static ByteArrayFunnel valueOf(String r3) {
            return (ByteArrayFunnel) Enum.valueOf(ByteArrayFunnel.class, r3);
        }

        public static ByteArrayFunnel[] values() {
            return (ByteArrayFunnel[]) f37446b.clone();
        }

        public void f(byte[] r3, PrimitiveSink r4) {
            r4.b(r3);
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void l(Object r3, PrimitiveSink r4) {
            f((byte[]) r3, r4);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.byteArrayFunnel()";
        }
    }

    private static final enum IntegerFunnel extends Enum<IntegerFunnel> implements Funnel<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final IntegerFunnel f37447a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ IntegerFunnel[] f37448b = null;

        static {
            f37447a = new IntegerFunnel("INSTANCE", 0);
            f37448b = d();
        }

        private IntegerFunnel(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ IntegerFunnel[] d() {
            return new IntegerFunnel[]{f37447a};
        }

        public static IntegerFunnel valueOf(String r3) {
            return (IntegerFunnel) Enum.valueOf(IntegerFunnel.class, r3);
        }

        public static IntegerFunnel[] values() {
            return (IntegerFunnel[]) f37448b.clone();
        }

        public void f(Integer r3, PrimitiveSink r4) {
            r4.putInt(r3.intValue());
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void l(Object r3, PrimitiveSink r4) {
            f((Integer) r3, r4);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.integerFunnel()";
        }
    }

    private static final enum LongFunnel extends Enum<LongFunnel> implements Funnel<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LongFunnel f37449a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ LongFunnel[] f37450b = null;

        static {
            f37449a = new LongFunnel("INSTANCE", 0);
            f37450b = d();
        }

        private LongFunnel(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ LongFunnel[] d() {
            return new LongFunnel[]{f37449a};
        }

        public static LongFunnel valueOf(String r3) {
            return (LongFunnel) Enum.valueOf(LongFunnel.class, r3);
        }

        public static LongFunnel[] values() {
            return (LongFunnel[]) f37450b.clone();
        }

        public void f(Long r3, PrimitiveSink r4) {
            r4.putLong(r3.longValue());
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void l(Object r3, PrimitiveSink r4) {
            f((Long) r3, r4);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.longFunnel()";
        }
    }

    private static class SequentialFunnel<E> implements Funnel<Iterable<? extends E>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Funnel f37451a;

        public void a(Iterable r3, PrimitiveSink r4) {
            Iterator r5 = r3.iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            Object r6 = r5.next();
            this.f37451a.l(r6, r4);
            goto L4
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof SequentialFunnel) == true) goto L5;
            return false;
        L5:
            return this.f37451a.equals(((SequentialFunnel) r3).f37451a);
        }

        public int hashCode() {
            return SequentialFunnel.class.hashCode() ^ this.f37451a.hashCode();
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void l(Object r3, PrimitiveSink r4) {
            a((Iterable) r3, r4);
        }

        public String toString() {
            return "Funnels.sequentialFunnel(" + this.f37451a + ")";
        }
    }

    private static class SinkAsStream extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final PrimitiveSink f37452a;

        public String toString() {
            return "Funnels.asOutputStream(" + this.f37452a + ")";
        }

        @Override // java.io.OutputStream
        public void write(int r3) {
            this.f37452a.a((byte) r3);
        }

        @Override // java.io.OutputStream
        public void write(byte[] r3) {
            this.f37452a.b(r3);
        }

        @Override // java.io.OutputStream
        public void write(byte[] r3, int r4, int r5) {
            this.f37452a.d(r3, r4, r5);
        }
    }

    private static class StringCharsetFunnel implements Funnel<CharSequence>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Charset f37453a;

        private static class SerializedForm implements Serializable {
            private static final long serialVersionUID = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f37454a;

            SerializedForm(Charset r3) {
                this.f37454a = r3.name();
            }

            private Object readResolve() {
                return Funnels.a(Charset.forName(this.f37454a));
            }
        }

        StringCharsetFunnel(Charset r3) {
            this.f37453a = (Charset) Preconditions.t(r3);
        }

        private void readObject(ObjectInputStream r3) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        public void a(CharSequence r3, PrimitiveSink r4) {
            r4.e(r3, this.f37453a);
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof StringCharsetFunnel) == true) goto L5;
            return false;
        L5:
            return this.f37453a.equals(((StringCharsetFunnel) r3).f37453a);
        }

        public int hashCode() {
            return StringCharsetFunnel.class.hashCode() ^ this.f37453a.hashCode();
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void l(Object r3, PrimitiveSink r4) {
            a((CharSequence) r3, r4);
        }

        public String toString() {
            return "Funnels.stringFunnel(" + this.f37453a.name() + ")";
        }

        Object writeReplace() {
            return new SerializedForm(this.f37453a);
        }
    }

    private static final enum UnencodedCharsFunnel extends Enum<UnencodedCharsFunnel> implements Funnel<CharSequence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final UnencodedCharsFunnel f37455a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ UnencodedCharsFunnel[] f37456b = null;

        static {
            f37455a = new UnencodedCharsFunnel("INSTANCE", 0);
            f37456b = d();
        }

        private UnencodedCharsFunnel(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ UnencodedCharsFunnel[] d() {
            return new UnencodedCharsFunnel[]{f37455a};
        }

        public static UnencodedCharsFunnel valueOf(String r3) {
            return (UnencodedCharsFunnel) Enum.valueOf(UnencodedCharsFunnel.class, r3);
        }

        public static UnencodedCharsFunnel[] values() {
            return (UnencodedCharsFunnel[]) f37456b.clone();
        }

        public void f(CharSequence r3, PrimitiveSink r4) {
            r4.c(r3);
        }

        @Override // com.google.common.hash.Funnel
        public /* bridge */ /* synthetic */ void l(Object r3, PrimitiveSink r4) {
            f((CharSequence) r3, r4);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.unencodedCharsFunnel()";
        }
    }

    public static Funnel a(Charset r3) {
        return new StringCharsetFunnel(r3);
    }
}
