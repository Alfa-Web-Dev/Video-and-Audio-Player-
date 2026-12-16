package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
abstract class ListFieldSchema {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ListFieldSchema f45303a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ListFieldSchema f45304b = null;

    /* JADX INFO: renamed from: com.google.protobuf.ListFieldSchema$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class ListFieldSchemaFull extends ListFieldSchema {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class f45305c = null;

        static {
            f45305c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();
        }

        private ListFieldSchemaFull() {
            super(null);
        }

        static List f(Object r3, long r4) {
            return (List) UnsafeUtil.H(r3, r4);
        }

        private static List g(Object r3, long r4, int r6) {
            List r5 = f(r3, r4);
            if (r5.isEmpty() == false) goto L16;
            if ((r5 instanceof LazyStringList) == false) goto L8;
            List r7 = new LazyStringArrayList(r6);
        L13:
            UnsafeUtil.Y(r3, r4, r7);
            return r7;
        L8:
            if ((r5 instanceof PrimitiveNonBoxingCollection) == true) goto L10;
        L12:
            r7 = new ArrayList(r6);
            goto L13
        L10:
            if ((r5 instanceof Internal.ProtobufList) == false) goto L12;
            r7 = ((Internal.ProtobufList) r5).mutableCopyWithCapacity(r6);
            goto L13
        L16:
            if (f45305c.isAssignableFrom(r5.getClass()) == false) goto L20;
            ArrayList r8 = new ArrayList(r5.size() + r6);
            r8.addAll(r5);
            UnsafeUtil.Y(r3, r4, r8);
            return r8;
        L20:
            if ((r5 instanceof UnmodifiableLazyStringList) == false) goto L24;
            LazyStringArrayList r9 = new LazyStringArrayList(r5.size() + r6);
            r9.addAll((UnmodifiableLazyStringList) r5);
            UnsafeUtil.Y(r3, r4, r9);
            return r9;
        L24:
            if ((r5 instanceof PrimitiveNonBoxingCollection) == true) goto L26;
        L31:
            return r5;
        L26:
            if ((r5 instanceof Internal.ProtobufList) == false) goto L31;
            Internal.ProtobufList r10 = (Internal.ProtobufList) r5;
            if (r10.isModifiable() == true) goto L31;
            Internal.ProtobufList r11 = r10.mutableCopyWithCapacity(r5.size() + r6);
            UnsafeUtil.Y(r3, r4, r11);
            return r11;
        }

        @Override // com.google.protobuf.ListFieldSchema
        void c(Object r4, long r5) {
            List r3 = (List) UnsafeUtil.H(r4, r5);
            if ((r3 instanceof LazyStringList) == false) goto L6;
            Object r6 = ((LazyStringList) r3).getUnmodifiableView();
        L17:
            UnsafeUtil.Y(r4, r5, r6);
            return;
        L6:
            if (f45305c.isAssignableFrom(r3.getClass()) == false) goto L9;
            return;
        L9:
            if ((r3 instanceof PrimitiveNonBoxingCollection) == true) goto L11;
        L16:
            r6 = Collections.unmodifiableList(r3);
            goto L17
        L11:
            if ((r3 instanceof Internal.ProtobufList) == false) goto L16;
            Internal.ProtobufList r7 = (Internal.ProtobufList) r3;
            if (r7.isModifiable() == false) goto L19;
            r7.makeImmutable();
            return;
        }

        @Override // com.google.protobuf.ListFieldSchema
        void d(Object r4, Object r5, long r6) {
            List r7 = f(r5, r6);
            List r3 = g(r4, r6, r7.size());
            int r8 = r3.size();
            int r9 = r7.size();
            if (r8 <= 0) goto L6;
            if (r9 <= 0) goto L6;
            r3.addAll(r7);
        L6:
            if (r8 <= 0) goto L8;
            r7 = r3;
        L8:
            UnsafeUtil.Y(r4, r6, r7);
        }

        @Override // com.google.protobuf.ListFieldSchema
        List e(Object r3, long r4) {
            return g(r3, r4, 10);
        }

        /* synthetic */ ListFieldSchemaFull(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class ListFieldSchemaLite extends ListFieldSchema {
        private ListFieldSchemaLite() {
            super(null);
        }

        static Internal.ProtobufList f(Object r3, long r4) {
            return (Internal.ProtobufList) UnsafeUtil.H(r3, r4);
        }

        @Override // com.google.protobuf.ListFieldSchema
        void c(Object r3, long r4) {
            f(r3, r4).makeImmutable();
        }

        @Override // com.google.protobuf.ListFieldSchema
        void d(Object r5, Object r6, long r7) {
            Internal.ProtobufList r3 = f(r5, r7);
            Internal.ProtobufList r8 = f(r6, r7);
            int r4 = r3.size();
            int r9 = r8.size();
            if (r4 <= 0) goto L9;
            if (r9 <= 0) goto L9;
            if (r3.isModifiable() == true) goto L8;
            r3 = r3.mutableCopyWithCapacity(r9 + r4);
        L8:
            r3.addAll(r8);
        L9:
            if (r4 <= 0) goto L11;
            r8 = r3;
        L11:
            UnsafeUtil.Y(r5, r7, r8);
        }

        @Override // com.google.protobuf.ListFieldSchema
        List e(Object r3, long r4) {
            Internal.ProtobufList r5 = f(r3, r4);
            if (r5.isModifiable() == true) goto L10;
            int r6 = r5.size();
            if (r6 != 0) goto L7;
            int r7 = 10;
        L8:
            Internal.ProtobufList r8 = r5.mutableCopyWithCapacity(r7);
            UnsafeUtil.Y(r3, r4, r8);
            return r8;
        L7:
            r7 = r6 * 2;
            goto L8
        L10:
            return r5;
        }

        /* synthetic */ ListFieldSchemaLite(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        AnonymousClass1 r3 = null;
        f45303a = new ListFieldSchemaFull(r3);
        f45304b = new ListFieldSchemaLite(r3);
    }

    /* synthetic */ ListFieldSchema(AnonymousClass1 r3) {
        this();
    }

    static ListFieldSchema a() {
        return f45303a;
    }

    static ListFieldSchema b() {
        return f45304b;
    }

    abstract void c(Object r3, long r4);

    abstract void d(Object r3, Object r4, long r5);

    abstract List e(Object r3, long r4);

    private ListFieldSchema() {
    }
}
