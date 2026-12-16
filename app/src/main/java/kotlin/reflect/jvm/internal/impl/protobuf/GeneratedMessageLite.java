package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public abstract class GeneratedMessageLite extends AbstractMessageLite implements Serializable {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f89432a = null;

        static {
            int[] r3 = new int[WireFormat.JavaType.values().length];
            f89432a = r3;
            r3[WireFormat.JavaType.f89545j.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f89432a[WireFormat.JavaType.f89544i.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static abstract class Builder<MessageType extends GeneratedMessageLite, BuilderType extends Builder> extends AbstractMessageLite.Builder<BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ByteString f89433a;

        protected Builder() {
            this.f89433a = ByteString.f89396a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
            return g();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ Object clone() {
            return g();
        }

        public Builder g() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public final ByteString i() {
            return this.f89433a;
        }

        public abstract Builder j(GeneratedMessageLite r3);

        public final Builder l(ByteString r3) {
            this.f89433a = r3;
            return this;
        }
    }

    public static abstract class ExtendableBuilder<MessageType extends ExtendableMessage<MessageType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private FieldSet f89434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f89435c;

        protected ExtendableBuilder() {
            this.f89434b = FieldSet.g();
        }

        static /* synthetic */ FieldSet m(ExtendableBuilder r3) {
            return r3.n();
        }

        private FieldSet n() {
            this.f89434b.q();
            this.f89435c = false;
            return this.f89434b;
        }

        private void q() {
            if (this.f89435c == true) goto L6;
            this.f89434b = this.f89434b.b();
            this.f89435c = true;
            return;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
            return o();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ Object clone() {
            return o();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
        public /* bridge */ /* synthetic */ Builder g() {
            return o();
        }

        public ExtendableBuilder o() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        protected final void r(ExtendableMessage r3) {
            q();
            this.f89434b.r(ExtendableMessage.p(r3));
        }
    }

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType>> extends GeneratedMessageLite implements ExtendableMessageOrBuilder<MessageType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FieldSet f89436b;

        protected class ExtensionWriter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator f89437a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Map.Entry f89438b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final boolean f89439c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ExtendableMessage f89440d;

            /* synthetic */ ExtensionWriter(ExtendableMessage r3, boolean r4, AnonymousClass1 r5) {
                this(r3, r4);
            }

            public void a(int r4, CodedOutputStream r5) {
            L2:
                Map.Entry r3 = this.f89438b;
                if (r3 == null) goto L18;
                if (((ExtensionDescriptor) r3.getKey()).getNumber() >= r4) goto L26;
                ExtensionDescriptor r6 = (ExtensionDescriptor) this.f89438b.getKey();
                if (this.f89439c == true) goto L9;
            L13:
                FieldSet.z(r6, this.f89438b.getValue(), r5);
            L15:
                if (this.f89437a.hasNext() == true) goto L16;
                this.f89438b = null;
                goto L2
            L16:
                this.f89438b = (Map.Entry) this.f89437a.next();
                goto L2
            L9:
                if (r6.getLiteJavaType() != WireFormat.JavaType.f89545j) goto L13;
                if (r6.isRepeated() == true) goto L13;
                r5.f0(r6.getNumber(), (MessageLite) this.f89438b.getValue());
                goto L15
            L26:
                return;
            }

            private ExtensionWriter(ExtendableMessage r3, boolean r4) {
                this.f89440d = r3;
                Iterator r5 = ExtendableMessage.p(r3).p();
                this.f89437a = r5;
                if (r5.hasNext() == false) goto L5;
                this.f89438b = (Map.Entry) r5.next();
            L5:
                this.f89439c = r4;
            }
        }

        protected ExtendableMessage() {
            this.f89436b = FieldSet.t();
        }

        static /* synthetic */ FieldSet p(ExtendableMessage r3) {
            return r3.f89436b;
        }

        private void x(GeneratedExtension r3) {
            if (r3.b() != getDefaultInstanceForType()) goto L6;
            return;
        L6:
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        protected void j() {
            this.f89436b.q();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        protected boolean n(CodedInputStream r7, CodedOutputStream r8, ExtensionRegistryLite r9, int r10) {
            return GeneratedMessageLite.g(this.f89436b, getDefaultInstanceForType(), r7, r8, r9, r10);
        }

        protected boolean q() {
            return this.f89436b.n();
        }

        protected int r() {
            return this.f89436b.k();
        }

        public final Object s(GeneratedExtension r3) {
            x(r3);
            Object r4 = this.f89436b.h(r3.f89449d);
            if (r4 != null) goto L7;
            return r3.f89447b;
        L7:
            return r3.a(r4);
        }

        public final Object t(GeneratedExtension r3, int r4) {
            x(r3);
            return r3.e(this.f89436b.i(r3.f89449d, r4));
        }

        public final int u(GeneratedExtension r3) {
            x(r3);
            return this.f89436b.j(r3.f89449d);
        }

        public final boolean v(GeneratedExtension r3) {
            x(r3);
            return this.f89436b.m(r3.f89449d);
        }

        protected ExtensionWriter w() {
            return new ExtensionWriter(this, false, null);
        }

        protected ExtendableMessage(ExtendableBuilder r3) {
            this.f89436b = ExtendableBuilder.m(r3);
        }
    }

    public interface ExtendableMessageOrBuilder<MessageType extends ExtendableMessage> extends MessageLiteOrBuilder {
    }

    static final class ExtensionDescriptor implements FieldSet.FieldDescriptorLite<ExtensionDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Internal.EnumLiteMap f89441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f89442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WireFormat.FieldType f89443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f89444d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f89445e;

        ExtensionDescriptor(Internal.EnumLiteMap r3, int r4, WireFormat.FieldType r5, boolean r6, boolean r7) {
            this.f89441a = r3;
            this.f89442b = r4;
            this.f89443c = r5;
            this.f89444d = r6;
            this.f89445e = r7;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public MessageLite.Builder D0(MessageLite.Builder r3, MessageLite r4) {
            return ((Builder) r3).j((GeneratedMessageLite) r4);
        }

        public int a(ExtensionDescriptor r3) {
            return this.f89442b - r3.f89442b;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r3) {
            return a((ExtensionDescriptor) r3);
        }

        public Internal.EnumLiteMap d() {
            return this.f89441a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public WireFormat.JavaType getLiteJavaType() {
            return this.f89443c.d();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public WireFormat.FieldType getLiteType() {
            return this.f89443c;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public int getNumber() {
            return this.f89442b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public boolean isPacked() {
            return this.f89445e;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public boolean isRepeated() {
            return this.f89444d;
        }
    }

    public static class GeneratedExtension<ContainingType extends MessageLite, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageLite f89446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f89447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final MessageLite f89448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final ExtensionDescriptor f89449d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Class f89450e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Method f89451f;

        GeneratedExtension(MessageLite r3, Object r4, MessageLite r5, ExtensionDescriptor r6, Class r7) {
            if (r3 == null) goto L17;
            if (r6.getLiteType() != WireFormat.FieldType.f89526m) goto L10;
            if (r5 != null) goto L10;
            throw new IllegalArgumentException("Null messageDefaultInstance");
        L10:
            this.f89446a = r3;
            this.f89447b = r4;
            this.f89448c = r5;
            this.f89449d = r6;
            this.f89450e = r7;
            if (Internal.EnumLite.class.isAssignableFrom(r7) == false) goto L14;
            this.f89451f = GeneratedMessageLite.h(r7, "valueOf", new Class[]{Integer.TYPE});
            return;
        L14:
            this.f89451f = null;
            return;
        L17:
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }

        Object a(Object r3) {
            if (this.f89449d.isRepeated() == false) goto L13;
            if (this.f89449d.getLiteJavaType() != WireFormat.JavaType.f89544i) goto L11;
            ArrayList r4 = new ArrayList();
            Iterator r5 = ((List) r3).iterator();
        L8:
            if (r5.hasNext() == false) goto L10;
            r4.add(e(r5.next()));
            goto L8
        L10:
            return r4;
        L11:
            return r3;
        L13:
            return e(r3);
        }

        public MessageLite b() {
            return this.f89446a;
        }

        public MessageLite c() {
            return this.f89448c;
        }

        public int d() {
            return this.f89449d.getNumber();
        }

        Object e(Object r3) {
            if (this.f89449d.getLiteJavaType() == WireFormat.JavaType.f89544i) goto L5;
            return r3;
        L5:
            return GeneratedMessageLite.i(this.f89451f, null, new Object[]{(Integer) r3});
        }

        Object f(Object r3) {
            if (this.f89449d.getLiteJavaType() == WireFormat.JavaType.f89544i) goto L5;
            return r3;
        L5:
            return Integer.valueOf(((Internal.EnumLite) r3).getNumber());
        }
    }

    protected GeneratedMessageLite() {
    }

    static /* synthetic */ boolean g(FieldSet r3, MessageLite r4, CodedInputStream r5, CodedOutputStream r6, ExtensionRegistryLite r7, int r8) {
        return o(r3, r4, r5, r6, r7, r8);
    }

    static Method h(Class r4, String r5, Class... r6) {
        return r4.getMethod(r5, r6);
    L4:
        e = move-exception;
        String r7 = r4.getName();
        String r8 = String.valueOf(r5);
        StringBuilder r3 = new StringBuilder((r7.length() + 45) + r8.length());
        r3.append("Generated message class \"");
        r3.append(r7);
        r3.append("\" missing method \"");
        r3.append(r8);
        r3.append("\".");
        throw new RuntimeException(r3.toString(), e);
    }

    static Object i(Method r3, Object r4, Object... r5) {
        return r3.invoke(r4, r5);
    L15:
        e = move-exception;
        throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
    L4:
        e = move-exception;
        Throwable r6 = e.getCause();
        if ((r6 instanceof RuntimeException) == true) goto L14;
        if ((r6 instanceof Error) == false) goto L12;
        throw ((Error) r6);
    L12:
        throw new RuntimeException("Unexpected exception thrown by generated accessor method.", r6);
    L14:
        throw ((RuntimeException) r6);
    }

    public static GeneratedExtension k(MessageLite r6, MessageLite r7, Internal.EnumLiteMap r8, int r9, WireFormat.FieldType r10, boolean r11, Class r12) {
        return new GeneratedExtension(r6, Collections.EMPTY_LIST, r7, new ExtensionDescriptor(r8, r9, r10, true, r11), r12);
    }

    public static GeneratedExtension m(MessageLite r6, Object r7, MessageLite r8, Internal.EnumLiteMap r9, int r10, WireFormat.FieldType r11, Class r12) {
        return new GeneratedExtension(r6, r7, r8, new ExtensionDescriptor(r9, r10, r11, false, false), r12);
    }

    private static boolean o(FieldSet r5, MessageLite r6, CodedInputStream r7, CodedOutputStream r8, ExtensionRegistryLite r9, int r10) {
        int r3 = WireFormat.b(r10);
        GeneratedExtension r11 = r9.b(r6, WireFormat.a(r10));
        if (r11 != null) goto L6;
    L4:
        boolean r4 = true;
        boolean r12 = false;
    L15:
        if (r4 == true) goto L17;
        if (r12 == false) goto L31;
        int r13 = r7.j(r7.A());
        if (r11.f89449d.getLiteType() != WireFormat.FieldType.f89529p) goto L28;
    L22:
        if (r7.e() <= 0) goto L30;
        Internal.EnumLite r14 = r11.f89449d.d().findValueByNumber(r7.n());
        if (r14 == null) goto L25;
        r5.a(r11.f89449d, r11.f(r14));
        goto L22
    L25:
        return true;
    L30:
        r7.i(r13);
    L58:
        return true;
    L28:
        if (r7.e() <= 0) goto L30;
        r5.a(r11.f89449d, FieldSet.u(r7, r11.f89449d.getLiteType(), false));
        goto L28
    L31:
        int r15 = AnonymousClass1.f89432a[r11.f89449d.getLiteJavaType().ordinal()];
        if (r15 == 1) goto L42;
        if (r15 == 2) goto L36;
        Object r16 = FieldSet.u(r7, r11.f89449d.getLiteType(), false);
    L55:
        if (r11.f89449d.isRepeated() == false) goto L57;
        r5.a(r11.f89449d, r11.f(r16));
        goto L58
    L57:
        r5.v(r11.f89449d, r11.f(r16));
        goto L58
    L36:
        int r17 = r7.n();
        Internal.EnumLite r18 = r11.f89449d.d().findValueByNumber(r17);
        if (r18 != null) goto L40;
        r8.o0(r10);
        r8.y0(r17);
        return true;
    L40:
        r16 = r18;
        goto L55
    L42:
        if (r11.f89449d.isRepeated() == true) goto L46;
        MessageLite r19 = (MessageLite) r5.h(r11.f89449d);
        if (r19 == null) goto L46;
        MessageLite.Builder r20 = r19.toBuilder();
    L47:
        if (r20 != null) goto L50;
        r20 = r11.c().newBuilderForType();
    L50:
        if (r11.f89449d.getLiteType() != WireFormat.FieldType.f89525l) goto L52;
        r7.r(r11.d(), r20, r9);
    L53:
        r16 = r20.build();
        goto L55
    L52:
        r7.v(r20, r9);
    L46:
        r20 = null;
        goto L47
    L17:
        return r7.P(r10, r8);
    L6:
        if (r3 != FieldSet.l(r11.f89449d.getLiteType(), false)) goto L8;
        r4 = false;
        r12 = false;
        goto L15
    L8:
        ExtensionDescriptor r21 = r11.f89449d;
        if (r21.f89444d == false) goto L4;
        if (r21.f89443c.i() == false) goto L4;
        if (r3 != FieldSet.l(r11.f89449d.getLiteType(), true)) goto L4;
        r12 = true;
        r4 = false;
        goto L15
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
    public Parser getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    protected void j() {
    }

    protected boolean n(CodedInputStream r3, CodedOutputStream r4, ExtensionRegistryLite r5, int r6) {
        return r3.P(r6, r4);
    }

    protected GeneratedMessageLite(Builder r3) {
    }
}
