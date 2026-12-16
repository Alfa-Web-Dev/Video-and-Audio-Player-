package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> extends AbstractMessageLite<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Class<?>, GeneratedMessageLite<?, ?>> defaultInstanceMap;
    private int memoizedSerializedSize;
    protected UnknownFieldSetLite unknownFields;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f40454a = null;

        static {
            int[] r3 = new int[WireFormat.JavaType.values().length];
            f40454a = r3;
            r3[WireFormat.JavaType.f40788j.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f40454a[WireFormat.JavaType.f40787i.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static abstract class Builder<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> extends AbstractMessageLite.Builder<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final GeneratedMessageLite f40455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected GeneratedMessageLite f40456b;

        protected Builder(GeneratedMessageLite r3) {
            this.f40455a = r3;
            if (r3.C() == true) goto L7;
            this.f40456b = A();
            return;
        L7:
            throw new IllegalArgumentException("Default instance must be immutable.");
        }

        private GeneratedMessageLite A() {
            return this.f40455a.I();
        }

        private static void z(Object r3, Object r4) {
            Protobuf.a().d(r3).mergeFrom(r3, r4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite build() {
            return n();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite buildPartial() {
            return o();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
            return q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ Object clone() {
            return q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        protected /* bridge */ /* synthetic */ AbstractMessageLite.Builder f(AbstractMessageLite r3) {
            return u((GeneratedMessageLite) r3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return t();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ AbstractMessageLite.Builder h(CodedInputStream r3, ExtensionRegistryLite r4) {
            return v(r3, r4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return GeneratedMessageLite.i(this.f40456b, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite.Builder k(CodedInputStream r3, ExtensionRegistryLite r4) {
            return v(r3, r4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ AbstractMessageLite.Builder l(byte[] r3, int r4, int r5) {
            return x(r3, r4, r5);
        }

        public final GeneratedMessageLite n() {
            GeneratedMessageLite r3 = o();
            if (r3.isInitialized() == false) goto L6;
            return r3;
        L6:
            throw AbstractMessageLite.Builder.m(r3);
        }

        public GeneratedMessageLite o() {
            if (this.f40456b.C() == false) goto L5;
            this.f40456b.D();
            return this.f40456b;
        L5:
            return this.f40456b;
        }

        public Builder q() {
            Builder r3 = t().G();
            r3.f40456b = o();
            return r3;
        }

        protected final void r() {
            if (this.f40456b.C() == true) goto L6;
            s();
            return;
        }

        protected void s() {
            GeneratedMessageLite r3 = A();
            z(r3, this.f40456b);
            this.f40456b = r3;
        }

        public GeneratedMessageLite t() {
            return this.f40455a;
        }

        protected Builder u(GeneratedMessageLite r3) {
            return w(r3);
        }

        public Builder v(CodedInputStream r3, ExtensionRegistryLite r4) {
            r();
            Protobuf.a().d(this.f40456b).b(this.f40456b, CodedInputStreamReader.h(r3), r4);     // Catch: RuntimeException -> L5
            return this;
        L5:
            e = move-exception;
            if ((e.getCause() instanceof IOException) == true) goto L9;
            throw e;
        L9:
            throw ((IOException) e.getCause());
        }

        public Builder w(GeneratedMessageLite r3) {
            if (t().equals(r3) == false) goto L5;
            return this;
        L5:
            r();
            z(this.f40456b, r3);
            return this;
        }

        public Builder x(byte[] r3, int r4, int r5) {
            return y(r3, r4, r5, ExtensionRegistryLite.b());
        }

        public Builder y(byte[] r9, int r10, int r11, ExtensionRegistryLite r12) {
            r();
            Protobuf.a().d(this.f40456b).a(this.f40456b, r9, r10, r10 + r11, new ArrayDecoders.Registers(r12));     // Catch: IOException -> L5 InvalidProtocolBufferException -> L7 IndexOutOfBoundsException -> L11
            return this;
        L7:
            e = move-exception;
            throw e;
        L5:
            e = move-exception;
            throw new RuntimeException("Reading from byte array should not throw IOException.", e);
        L12:
            throw InvalidProtocolBufferException.s();
        }
    }

    protected static class DefaultInstanceBasedParser<T extends GeneratedMessageLite<T, ?>> extends AbstractParser<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final GeneratedMessageLite f40457b;

        public DefaultInstanceBasedParser(GeneratedMessageLite r3) {
            this.f40457b = r3;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Parser
        public /* bridge */ /* synthetic */ Object b(CodedInputStream r3, ExtensionRegistryLite r4) {
            return g(r3, r4);
        }

        public GeneratedMessageLite g(CodedInputStream r3, ExtensionRegistryLite r4) {
            return GeneratedMessageLite.O(this.f40457b, r3, r4);
        }
    }

    public static abstract class ExtendableBuilder<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType, BuilderType> {
        protected ExtendableBuilder(ExtendableMessage r3) {
            super(r3);
        }

        public final ExtendableMessage B() {
            if (((ExtendableMessage) this.f40456b).C() == false) goto L5;
            ((ExtendableMessage) this.f40456b).extensions.u();
            return (ExtendableMessage) super.o();
        L5:
            return (ExtendableMessage) this.f40456b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite buildPartial() {
            return B();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder
        public /* bridge */ /* synthetic */ GeneratedMessageLite o() {
            return B();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder
        protected void s() {
            super.s();
            if (((ExtendableMessage) this.f40456b).extensions == FieldSet.h()) goto L6;
            GeneratedMessageLite r3 = this.f40456b;
            ExtendableMessage r4 = (ExtendableMessage) r3;
            r4.extensions = ((ExtendableMessage) r3).extensions.b();
            return;
        }
    }

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends GeneratedMessageLite<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType, BuilderType> {
        protected FieldSet<ExtensionDescriptor> extensions;

        protected class ExtensionWriter {
        }

        public ExtendableMessage() {
            this.extensions = FieldSet.h();
        }

        FieldSet T() {
            if (this.extensions.o() == false) goto L6;
            this.extensions = this.extensions.b();
        L6:
            return this.extensions;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return super.x();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return super.G();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return super.S();
        }
    }

    public interface ExtendableMessageOrBuilder<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends MessageLiteOrBuilder {
    }

    static final class ExtensionDescriptor implements FieldSet.FieldDescriptorLite<ExtensionDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Internal.EnumLiteMap f40458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f40459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WireFormat.FieldType f40460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f40461d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f40462e;

        ExtensionDescriptor(Internal.EnumLiteMap r3, int r4, WireFormat.FieldType r5, boolean r6, boolean r7) {
            this.f40458a = r3;
            this.f40459b = r4;
            this.f40460c = r5;
            this.f40461d = r6;
            this.f40462e = r7;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public boolean K0(Object r3) {
            return r3 instanceof MessageLite;
        }

        public int a(ExtensionDescriptor r3) {
            return this.f40459b - r3.f40459b;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r3) {
            return a((ExtensionDescriptor) r3);
        }

        public Internal.EnumLiteMap d() {
            return this.f40458a;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public WireFormat.JavaType getLiteJavaType() {
            return this.f40460c.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public WireFormat.FieldType getLiteType() {
            return this.f40460c;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public int getNumber() {
            return this.f40459b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public boolean isPacked() {
            return this.f40462e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public boolean isRepeated() {
            return this.f40461d;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public void y(Object r3, Object r4) {
            ((Builder) r3).w((GeneratedMessageLite) r4);
        }
    }

    public static class GeneratedExtension<ContainingType extends MessageLite, Type> extends ExtensionLite<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageLite f40463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f40464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final MessageLite f40465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final ExtensionDescriptor f40466d;

        GeneratedExtension(MessageLite r3, Object r4, MessageLite r5, ExtensionDescriptor r6, Class r7) {
            if (r3 == null) goto L13;
            if (r6.getLiteType() != WireFormat.FieldType.f40769m) goto L10;
            if (r5 != null) goto L10;
            throw new IllegalArgumentException("Null messageDefaultInstance");
        L10:
            this.f40463a = r3;
            this.f40464b = r4;
            this.f40465c = r5;
            this.f40466d = r6;
            return;
        L13:
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }

        public WireFormat.FieldType a() {
            return this.f40466d.getLiteType();
        }

        public MessageLite b() {
            return this.f40465c;
        }

        public int c() {
            return this.f40466d.getNumber();
        }

        public boolean d() {
            return this.f40466d.f40461d;
        }
    }

    public static final enum MethodToInvoke extends java.lang.Enum<MethodToInvoke> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final MethodToInvoke f40467a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final MethodToInvoke f40468b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final MethodToInvoke f40469c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final MethodToInvoke f40470d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final MethodToInvoke f40471e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final MethodToInvoke f40472f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final MethodToInvoke f40473g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ MethodToInvoke[] f40474h = null;

        static {
            f40467a = new MethodToInvoke("GET_MEMOIZED_IS_INITIALIZED", 0);
            f40468b = new MethodToInvoke("SET_MEMOIZED_IS_INITIALIZED", 1);
            f40469c = new MethodToInvoke("BUILD_MESSAGE_INFO", 2);
            f40470d = new MethodToInvoke("NEW_MUTABLE_INSTANCE", 3);
            f40471e = new MethodToInvoke("NEW_BUILDER", 4);
            f40472f = new MethodToInvoke("GET_DEFAULT_INSTANCE", 5);
            f40473g = new MethodToInvoke("GET_PARSER", 6);
            f40474h = d();
        }

        private MethodToInvoke(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ MethodToInvoke[] d() {
            return new MethodToInvoke[]{f40467a, f40468b, f40469c, f40470d, f40471e, f40472f, f40473g};
        }

        public static MethodToInvoke valueOf(String r3) {
            return (MethodToInvoke) java.lang.Enum.valueOf(MethodToInvoke.class, r3);
        }

        public static MethodToInvoke[] values() {
            return (MethodToInvoke[]) f40474h.clone();
        }
    }

    protected static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f40475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f40476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f40477c;

        private Class d() {
            Class r3 = this.f40475a;
            if (r3 != null) goto L9;
            Class<?> r4 = Class.forName(this.f40476b, false, SerializedForm.class.getClassLoader());
            if (MessageLite.class.isAssignableFrom(r4) == false) goto L8;
            return r4;
        L8:
            throw new ClassNotFoundException();
        L9:
            return r3;
        }

        protected Object readResolve() throws ObjectStreamException {
            java.lang.reflect.Field r3 = d().getDeclaredField("DEFAULT_INSTANCE");     // Catch: InvalidProtocolBufferException -> L4 IllegalAccessException -> L6 SecurityException -> L8 NoSuchFieldException -> L10 ClassNotFoundException -> L12
            r3.setAccessible(true);     // Catch: InvalidProtocolBufferException -> L4 IllegalAccessException -> L6 SecurityException -> L8 NoSuchFieldException -> L10 ClassNotFoundException -> L12
            MessageLite.Builder r4 = ((MessageLite) r3.get(null)).newBuilderForType();     // Catch: InvalidProtocolBufferException -> L4 IllegalAccessException -> L6 SecurityException -> L8 NoSuchFieldException -> L10 ClassNotFoundException -> L12
            r4.mergeFrom(this.f40477c);     // Catch: InvalidProtocolBufferException -> L4 IllegalAccessException -> L6 SecurityException -> L8 NoSuchFieldException -> L10 ClassNotFoundException -> L12
            return r4.buildPartial();
        L4:
            e = move-exception;
            throw new RuntimeException("Unable to understand proto buffer", e);
        L12:
            e = move-exception;
            throw new RuntimeException("Unable to find proto buffer class: " + this.f40476b, e);
        L6:
            e = move-exception;
            throw new RuntimeException("Unable to call parsePartialFrom", e);
        L10:
            e = move-exception;
            throw new RuntimeException("Unable to find DEFAULT_INSTANCE in " + this.f40476b, e);
        L8:
            e = move-exception;
            throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.f40476b, e);
        }
    }

    static {
        defaultInstanceMap = new ConcurrentHashMap();
    }

    public GeneratedMessageLite() {
        this.memoizedSerializedSize = -1;
        this.unknownFields = UnknownFieldSetLite.c();
    }

    static Object A(java.lang.reflect.Method r3, Object r4, Object... r5) {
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

    private static final boolean B(GeneratedMessageLite r3, boolean r4) {
        byte r5 = ((Byte) r3.t(MethodToInvoke.f40467a, null, null)).byteValue();
        if (r5 != 1) goto L5;
        return true;
    L5:
        if (r5 != 0) goto L8;
        return false;
    L8:
        boolean r6 = Protobuf.a().d(r3).isInitialized(r3);
        if (r4 == false) goto L15;
        MethodToInvoke r7 = MethodToInvoke.f40468b;
        if (r6 == false) goto L13;
        Object r8 = r3;
    L14:
        r3.t(r7, r8, null);
        goto L15
    L13:
        r8 = null;
    L15:
        return r6;
    }

    protected static Internal.ProtobufList F(Internal.ProtobufList r3) {
        return r3.mutableCopyWithCapacity(r3.size() * 2);
    }

    protected static Object H(MessageLite r3, String r4, Object[] r5) {
        return new RawMessageInfo(r3, r4, r5);
    }

    public static GeneratedExtension J(MessageLite r6, Object r7, MessageLite r8, Internal.EnumLiteMap r9, int r10, WireFormat.FieldType r11, Class r12) {
        return new GeneratedExtension(r6, r7, r8, new ExtensionDescriptor(r9, r10, r11, false, false), r12);
    }

    protected static GeneratedMessageLite K(GeneratedMessageLite r3, ByteString r4, ExtensionRegistryLite r5) {
        return l(N(r3, r4, r5));
    }

    protected static GeneratedMessageLite L(GeneratedMessageLite r3, InputStream r4, ExtensionRegistryLite r5) {
        return l(O(r3, CodedInputStream.h(r4), r5));
    }

    protected static GeneratedMessageLite M(GeneratedMessageLite r3, byte[] r4, ExtensionRegistryLite r5) {
        return l(P(r3, r4, 0, r4.length, r5));
    }

    private static GeneratedMessageLite N(GeneratedMessageLite r3, ByteString r4, ExtensionRegistryLite r5) {
        CodedInputStream r6 = r4.H();
        GeneratedMessageLite r7 = O(r3, r6, r5);
        r6.a(0);     // Catch: InvalidProtocolBufferException -> L5
        return r7;
    L5:
        e = move-exception;
        throw e.q(r7);
    }

    static GeneratedMessageLite O(GeneratedMessageLite r3, CodedInputStream r4, ExtensionRegistryLite r5) {
        GeneratedMessageLite r6 = r3.I();
        Schema r7 = Protobuf.a().d(r6);     // Catch: IOException -> L5 UninitializedMessageException -> L7 InvalidProtocolBufferException -> L9 RuntimeException -> L11
        r7.b(r6, CodedInputStreamReader.h(r4), r5);     // Catch: IOException -> L5 UninitializedMessageException -> L7 InvalidProtocolBufferException -> L9 RuntimeException -> L11
        r7.makeImmutable(r6);     // Catch: IOException -> L5 UninitializedMessageException -> L7 InvalidProtocolBufferException -> L9 RuntimeException -> L11
        return r6;
    L9:
        e = e;
        if (e.d() == false) goto L29;
        e = new InvalidProtocolBufferException(e);
    L29:
        throw e.q(r6);
    L7:
        e = move-exception;
        throw e.d().q(r6);
    L5:
        e = move-exception;
        if ((e.getCause() instanceof InvalidProtocolBufferException) == false) goto L22;
        throw ((InvalidProtocolBufferException) e.getCause());
    L22:
        throw new InvalidProtocolBufferException(e).q(r6);
    L11:
        e = move-exception;
        if ((e.getCause() instanceof InvalidProtocolBufferException) == true) goto L15;
        throw e;
    L15:
        throw ((InvalidProtocolBufferException) e.getCause());
    }

    private static GeneratedMessageLite P(GeneratedMessageLite r6, byte[] r7, int r8, int r9, ExtensionRegistryLite r10) {
        if (r9 != 0) goto L4;
        return r6;
    L4:
        GeneratedMessageLite r3 = r6.I();
        Schema r4 = Protobuf.a().d(r3);     // Catch: IOException -> L7 UninitializedMessageException -> L9 InvalidProtocolBufferException -> L11 IndexOutOfBoundsException -> L13
        r4.a(r3, r7, r8, r8 + r9, new ArrayDecoders.Registers(r10));     // Catch: IOException -> L7 UninitializedMessageException -> L9 InvalidProtocolBufferException -> L11 IndexOutOfBoundsException -> L13
        r4.makeImmutable(r3);     // Catch: IOException -> L7 UninitializedMessageException -> L9 InvalidProtocolBufferException -> L11 IndexOutOfBoundsException -> L13
        return r3;
    L11:
        e = move-exception;
        InvalidProtocolBufferException r11 = e;
        if (r11.d() == false) goto L27;
        r11 = new InvalidProtocolBufferException(r11);
    L27:
        throw r11.q(r3);
    L9:
        e = move-exception;
        throw e.d().q(r3);
    L7:
        e = move-exception;
        if ((e.getCause() instanceof InvalidProtocolBufferException) == false) goto L20;
        throw ((InvalidProtocolBufferException) e.getCause());
    L20:
        throw new InvalidProtocolBufferException(e).q(r3);
    L14:
        throw InvalidProtocolBufferException.s().q(r3);
    }

    protected static void Q(Class r3, GeneratedMessageLite r4) {
        r4.E();
        defaultInstanceMap.put(r3, r4);
    }

    static /* bridge */ /* synthetic */ boolean i(GeneratedMessageLite r3, boolean r4) {
        return B(r3, r4);
    }

    private static GeneratedMessageLite l(GeneratedMessageLite r3) {
        if (r3 != null) goto L4;
    L8:
        return r3;
    L4:
        if (r3.isInitialized() == true) goto L8;
        throw r3.e().d().q(r3);
    }

    private int q(Schema r3) {
        if (r3 != null) goto L6;
        return Protobuf.a().d(this).getSerializedSize(this);
    L6:
        return r3.getSerializedSize(this);
    }

    protected static Internal.IntList u() {
        return IntArrayList.h();
    }

    protected static Internal.ProtobufList v() {
        return ProtobufArrayList.f();
    }

    static GeneratedMessageLite w(Class r3) {
        GeneratedMessageLite<?, ?> r4 = defaultInstanceMap.get(r3);
        if (r4 == null) goto L17;
    L9:
        if (r4 != null) goto L16;
        GeneratedMessageLite<?, ?> r5 = ((GeneratedMessageLite) UnsafeUtil.l(r3)).x();
        if (r5 == null) goto L15;
        defaultInstanceMap.put(r3, r5);
        return r5;
    L15:
        throw new IllegalStateException();
    L16:
        return r4;
    L17:
        Class.forName(r3.getName(), true, r3.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r4 = defaultInstanceMap.get(r3);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    boolean C() {
        if ((this.memoizedSerializedSize & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected void D() {
        Protobuf.a().d(this).makeImmutable(this);
        E();
    }

    void E() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final Builder G() {
        return (Builder) t(MethodToInvoke.f40471e, null, null);
    }

    GeneratedMessageLite I() {
        return (GeneratedMessageLite) t(MethodToInvoke.f40470d, null, null);
    }

    void R(int r3) {
        this.memoizedHashCode = r3;
    }

    public final Builder S() {
        return ((Builder) t(MethodToInvoke.f40471e, null, null)).w(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    int a() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public void b(CodedOutputStream r3) {
        Protobuf.a().d(this).c(this, CodedOutputStreamWriter.g(r3));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    int c(Schema r4) {
        if (C() == false) goto L10;
        int r5 = q(r4);
        if (r5 < 0) goto L8;
        return r5;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r5);
    L10:
        if (a() != Integer.MAX_VALUE) goto L12;
        int r6 = q(r4);
        f(r6);
        return r6;
    L12:
        return a();
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if (getClass() == r4.getClass()) goto L12;
        return false;
    L12:
        return Protobuf.a().d(this).equals(this, (GeneratedMessageLite) r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    void f(int r4) {
        if (r4 < 0) goto L6;
        this.memoizedSerializedSize = (r4 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        return;
    L6:
        throw new IllegalStateException("serialized size must be non-negative, was " + r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
        return x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public final Parser getParserForType() {
        return (Parser) t(MethodToInvoke.f40473g, null, null);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        return c(null);
    }

    public int hashCode() {
        if (C() == false) goto L7;
        return o();
    L7:
        if (z() == false) goto L10;
        R(o());
    L10:
        return y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return B(this, true);
    }

    Object j() {
        return t(MethodToInvoke.f40469c, null, null);
    }

    void m() {
        this.memoizedHashCode = 0;
    }

    void n() {
        f(Integer.MAX_VALUE);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
        return G();
    }

    int o() {
        return Protobuf.a().d(this).hashCode(this);
    }

    protected final Builder r() {
        return (Builder) t(MethodToInvoke.f40471e, null, null);
    }

    protected final Builder s(GeneratedMessageLite r3) {
        return r().w(r3);
    }

    protected abstract Object t(MethodToInvoke r3, Object r4, Object r5);

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
        return S();
    }

    public String toString() {
        return MessageLiteToString.f(this, super.toString());
    }

    public final GeneratedMessageLite x() {
        return (GeneratedMessageLite) t(MethodToInvoke.f40472f, null, null);
    }

    int y() {
        return this.memoizedHashCode;
    }

    boolean z() {
        if (y() != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
