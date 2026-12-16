package com.google.protobuf;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
final class ExtensionSchemaLite extends ExtensionSchema<GeneratedMessageLite.ExtensionDescriptor> {

    /* JADX INFO: renamed from: com.google.protobuf.ExtensionSchemaLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45231a = null;

        static {
            int[] r3 = new int[WireFormat.FieldType.values().length];
            f45231a = r3;
            r3[WireFormat.FieldType.DOUBLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L22
        L62:
            f45231a[WireFormat.FieldType.FLOAT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L23
        L46:
            f45231a[WireFormat.FieldType.INT64.ordinal()] = 3;     // Catch: NoSuchFieldError -> L24
        L58:
            f45231a[WireFormat.FieldType.UINT64.ordinal()] = 4;     // Catch: NoSuchFieldError -> L25
        L64:
            f45231a[WireFormat.FieldType.INT32.ordinal()] = 5;     // Catch: NoSuchFieldError -> L26
        L48:
            f45231a[WireFormat.FieldType.FIXED64.ordinal()] = 6;     // Catch: NoSuchFieldError -> L27
        L52:
            f45231a[WireFormat.FieldType.FIXED32.ordinal()] = 7;     // Catch: NoSuchFieldError -> L28
        L74:
            f45231a[WireFormat.FieldType.BOOL.ordinal()] = 8;     // Catch: NoSuchFieldError -> L29
        L42:
            f45231a[WireFormat.FieldType.UINT32.ordinal()] = 9;     // Catch: NoSuchFieldError -> L30
        L68:
            f45231a[WireFormat.FieldType.SFIXED32.ordinal()] = 10;     // Catch: NoSuchFieldError -> L31
        L70:
            f45231a[WireFormat.FieldType.SFIXED64.ordinal()] = 11;     // Catch: NoSuchFieldError -> L32
        L54:
            f45231a[WireFormat.FieldType.SINT32.ordinal()] = 12;     // Catch: NoSuchFieldError -> L33
        L60:
            f45231a[WireFormat.FieldType.SINT64.ordinal()] = 13;     // Catch: NoSuchFieldError -> L34
        L44:
            f45231a[WireFormat.FieldType.ENUM.ordinal()] = 14;     // Catch: NoSuchFieldError -> L35
        L50:
            f45231a[WireFormat.FieldType.BYTES.ordinal()] = 15;     // Catch: NoSuchFieldError -> L36
        L72:
            f45231a[WireFormat.FieldType.STRING.ordinal()] = 16;     // Catch: NoSuchFieldError -> L37
        L40:
            f45231a[WireFormat.FieldType.GROUP.ordinal()] = 17;     // Catch: NoSuchFieldError -> L38
        L66:
            f45231a[WireFormat.FieldType.MESSAGE.ordinal()] = 18;     // Catch: NoSuchFieldError -> L39
            return;
        }
    }

    ExtensionSchemaLite() {
    }

    @Override // com.google.protobuf.ExtensionSchema
    int a(Map.Entry r3) {
        return ((GeneratedMessageLite.ExtensionDescriptor) r3.getKey()).getNumber();
    }

    @Override // com.google.protobuf.ExtensionSchema
    Object b(ExtensionRegistryLite r3, MessageLite r4, int r5) {
        return r3.findLiteExtensionByNumber(r4, r5);
    }

    @Override // com.google.protobuf.ExtensionSchema
    FieldSet c(Object r3) {
        return ((GeneratedMessageLite.ExtendableMessage) r3).extensions;
    }

    @Override // com.google.protobuf.ExtensionSchema
    FieldSet d(Object r3) {
        return ((GeneratedMessageLite.ExtendableMessage) r3).ensureExtensionsAreMutable();
    }

    @Override // com.google.protobuf.ExtensionSchema
    boolean e(MessageLite r3) {
        return r3 instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // com.google.protobuf.ExtensionSchema
    void f(Object r3) {
        c(r3).y();
    }

    @Override // com.google.protobuf.ExtensionSchema
    Object g(Object r7, Reader r8, Object r9, ExtensionRegistryLite r10, FieldSet r11, Object r12, UnknownFieldSchema r13) {
        GeneratedMessageLite.GeneratedExtension r14 = (GeneratedMessageLite.GeneratedExtension) r9;
        int r3 = r14.getNumber();
        if (r14.descriptor.isRepeated() == false) goto L27;
        if (r14.descriptor.isPacked() == false) goto L27;
        switch(AnonymousClass1.f45231a[r14.getLiteType().ordinal()]) {
            case 1: goto L23;
            case 2: goto L22;
            case 3: goto L21;
            case 4: goto L20;
            case 5: goto L19;
            case 6: goto L18;
            case 7: goto L17;
            case 8: goto L16;
            case 9: goto L15;
            case 10: goto L14;
            case 11: goto L13;
            case 12: goto L12;
            case 13: goto L11;
            case 14: goto L10;
            default: goto L9;
        };
    L10:
        ArrayList r4 = new ArrayList();
        r8.readEnumList(r4);
        r12 = SchemaUtil.z(r7, r3, r4, r14.descriptor.getEnumType(), r12, r13);
    L24:
        r11.D(r14.descriptor, r4);
        return r12;
    L11:
        r4 = new ArrayList();
        r8.readSInt64List(r4);
        goto L24
    L12:
        r4 = new ArrayList();
        r8.readSInt32List(r4);
        goto L24
    L13:
        r4 = new ArrayList();
        r8.readSFixed64List(r4);
        goto L24
    L14:
        r4 = new ArrayList();
        r8.readSFixed32List(r4);
        goto L24
    L15:
        r4 = new ArrayList();
        r8.readUInt32List(r4);
        goto L24
    L16:
        r4 = new ArrayList();
        r8.readBoolList(r4);
        goto L24
    L17:
        r4 = new ArrayList();
        r8.readFixed32List(r4);
        goto L24
    L18:
        r4 = new ArrayList();
        r8.readFixed64List(r4);
        goto L24
    L19:
        r4 = new ArrayList();
        r8.readInt32List(r4);
        goto L24
    L20:
        r4 = new ArrayList();
        r8.readUInt64List(r4);
        goto L24
    L21:
        r4 = new ArrayList();
        r8.readInt64List(r4);
        goto L24
    L22:
        r4 = new ArrayList();
        r8.readFloatList(r4);
        goto L24
    L23:
        r4 = new ArrayList();
        r8.readDoubleList(r4);
        goto L24
    L9:
        throw new IllegalStateException("Type cannot be packed: " + r14.descriptor.getLiteType());
    L27:
        if (r14.getLiteType() != WireFormat.FieldType.ENUM) goto L34;
        int r15 = r8.readInt32();
        if (r14.descriptor.getEnumType().findValueByNumber(r15) == null) goto L31;
        Object r16 = Integer.valueOf(r15);
    L74:
        if (r14.isRepeated() == false) goto L77;
        r11.a(r14.descriptor, r16);
        return r12;
    L77:
        int r17 = AnonymousClass1.f45231a[r14.getLiteType().ordinal()];
        if (r17 != 17) goto L80;
    L82:
        Object r18 = r11.j(r14.descriptor);
        if (r18 == null) goto L85;
        r16 = Internal.mergeMessage(r18, r16);
    L85:
        r11.D(r14.descriptor, r16);
        return r12;
    L80:
        if (r17 == 18) goto L82;
    L31:
        return SchemaUtil.J(r7, r3, r15, r12, r13);
    L34:
        switch(AnonymousClass1.f45231a[r14.getLiteType().ordinal()]) {
            case 1: goto L72;
            case 2: goto L71;
            case 3: goto L70;
            case 4: goto L69;
            case 5: goto L68;
            case 6: goto L67;
            case 7: goto L66;
            case 8: goto L65;
            case 9: goto L64;
            case 10: goto L63;
            case 11: goto L62;
            case 12: goto L61;
            case 13: goto L60;
            case 14: goto L59;
            case 15: goto L57;
            case 16: goto L56;
            case 17: goto L47;
            case 18: goto L37;
            default: goto L35;
        };
    L35:
        r16 = null;
        goto L74
    L56:
        r16 = r8.readString();
        goto L74
    L57:
        r16 = r8.readBytes();
        goto L74
    L60:
        r16 = Long.valueOf(r8.readSInt64());
        goto L74
    L61:
        r16 = Integer.valueOf(r8.readSInt32());
        goto L74
    L62:
        r16 = Long.valueOf(r8.readSFixed64());
        goto L74
    L63:
        r16 = Integer.valueOf(r8.readSFixed32());
        goto L74
    L64:
        r16 = Integer.valueOf(r8.readUInt32());
        goto L74
    L65:
        r16 = Boolean.valueOf(r8.readBool());
        goto L74
    L66:
        r16 = Integer.valueOf(r8.readFixed32());
        goto L74
    L67:
        r16 = Long.valueOf(r8.readFixed64());
        goto L74
    L68:
        r16 = Integer.valueOf(r8.readInt32());
        goto L74
    L69:
        r16 = Long.valueOf(r8.readUInt64());
        goto L74
    L70:
        r16 = Long.valueOf(r8.readInt64());
        goto L74
    L71:
        r16 = Float.valueOf(r8.readFloat());
        goto L74
    L72:
        r16 = Double.valueOf(r8.readDouble());
        goto L74
    L37:
        if (r14.isRepeated() == true) goto L45;
        Object r19 = r11.j(r14.descriptor);
        if ((r19 instanceof GeneratedMessageLite) == false) goto L45;
        Schema r110 = Protobuf.a().d(r19);
        if (((GeneratedMessageLite) r19).isMutable() == true) goto L43;
        Object r111 = r110.newInstance();
        r110.mergeFrom(r111, r19);
        r11.D(r14.descriptor, r111);
        r19 = r111;
    L43:
        r8.c(r19, r110, r10);
        return r12;
    L45:
        r16 = r8.g(r14.getMessageDefaultInstance().getClass(), r10);
        goto L74
    L47:
        if (r14.isRepeated() == true) goto L55;
        Object r20 = r11.j(r14.descriptor);
        if ((r20 instanceof GeneratedMessageLite) == false) goto L55;
        Schema r112 = Protobuf.a().d(r20);
        if (((GeneratedMessageLite) r20).isMutable() == true) goto L53;
        Object r113 = r112.newInstance();
        r112.mergeFrom(r113, r20);
        r11.D(r14.descriptor, r113);
        r20 = r113;
    L53:
        r8.b(r20, r112, r10);
        return r12;
    L55:
        r16 = r8.f(r14.getMessageDefaultInstance().getClass(), r10);
        goto L74
    L59:
        throw new IllegalStateException("Shouldn't reach here.");
    }

    @Override // com.google.protobuf.ExtensionSchema
    void h(Reader r3, Object r4, ExtensionRegistryLite r5, FieldSet r6) {
        GeneratedMessageLite.GeneratedExtension r7 = (GeneratedMessageLite.GeneratedExtension) r4;
        Object r8 = r3.g(r7.getMessageDefaultInstance().getClass(), r5);
        r6.D(r7.descriptor, r8);
    }

    @Override // com.google.protobuf.ExtensionSchema
    void i(ByteString r3, Object r4, ExtensionRegistryLite r5, FieldSet r6) {
        GeneratedMessageLite.GeneratedExtension r7 = (GeneratedMessageLite.GeneratedExtension) r4;
        MessageLite.Builder r8 = r7.getMessageDefaultInstance().newBuilderForType();
        CodedInputStream r9 = r3.newCodedInput();
        r8.mergeFrom(r9, r5);
        r6.D(r7.descriptor, r8.buildPartial());
        r9.checkLastTagWas(0);
    }

    @Override // com.google.protobuf.ExtensionSchema
    void j(Writer r5, Map.Entry r6) {
        GeneratedMessageLite.ExtensionDescriptor r3 = (GeneratedMessageLite.ExtensionDescriptor) r6.getKey();
        if (r3.isRepeated() == false) goto L52;
        switch(AnonymousClass1.f45231a[r3.getLiteType().ordinal()]) {
            case 1: goto L49;
            case 2: goto L47;
            case 3: goto L45;
            case 4: goto L43;
            case 5: goto L41;
            case 6: goto L39;
            case 7: goto L37;
            case 8: goto L35;
            case 9: goto L33;
            case 10: goto L31;
            case 11: goto L29;
            case 12: goto L27;
            case 13: goto L25;
            case 14: goto L23;
            case 15: goto L21;
            case 16: goto L19;
            case 17: goto L13;
            case 18: goto L7;
            default: goto L94;
        };
    L7:
        List r4 = (List) r6.getValue();
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.isEmpty() == true) goto L90;
        SchemaUtil.W(r3.getNumber(), (List) r6.getValue(), r5, Protobuf.a().c(r4.get(0).getClass()));
        return;
    L90:
        return;
    L13:
        List r7 = (List) r6.getValue();
        if (r7 != null) goto L16;
        return;
    L16:
        if (r7.isEmpty() == true) goto L92;
        SchemaUtil.T(r3.getNumber(), (List) r6.getValue(), r5, Protobuf.a().c(r7.get(0).getClass()));
        return;
    L92:
        return;
    L19:
        SchemaUtil.b0(r3.getNumber(), (List) r6.getValue(), r5);
        return;
    L21:
        SchemaUtil.N(r3.getNumber(), (List) r6.getValue(), r5);
        return;
    L23:
        SchemaUtil.U(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L25:
        SchemaUtil.a0(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L27:
        SchemaUtil.Z(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L29:
        SchemaUtil.Y(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L31:
        SchemaUtil.X(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L33:
        SchemaUtil.c0(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L35:
        SchemaUtil.M(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L37:
        SchemaUtil.Q(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L39:
        SchemaUtil.R(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L41:
        SchemaUtil.U(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L43:
        SchemaUtil.d0(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L45:
        SchemaUtil.V(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L47:
        SchemaUtil.S(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L49:
        SchemaUtil.O(r3.getNumber(), (List) r6.getValue(), r5, r3.isPacked());
        return;
    L94:
        return;
    L52:
        switch(AnonymousClass1.f45231a[r3.getLiteType().ordinal()]) {
            case 1: goto L88;
            case 2: goto L86;
            case 3: goto L84;
            case 4: goto L82;
            case 5: goto L80;
            case 6: goto L78;
            case 7: goto L76;
            case 8: goto L74;
            case 9: goto L72;
            case 10: goto L70;
            case 11: goto L68;
            case 12: goto L66;
            case 13: goto L64;
            case 14: goto L62;
            case 15: goto L60;
            case 16: goto L58;
            case 17: goto L56;
            case 18: goto L54;
            default: goto L93;
        };
    L54:
        r5.e(r3.getNumber(), r6.getValue(), Protobuf.a().c(r6.getValue().getClass()));
        return;
    L56:
        r5.c(r3.getNumber(), r6.getValue(), Protobuf.a().c(r6.getValue().getClass()));
        return;
    L58:
        r5.writeString(r3.getNumber(), (String) r6.getValue());
        return;
    L60:
        r5.writeBytes(r3.getNumber(), (ByteString) r6.getValue());
        return;
    L62:
        r5.writeInt32(r3.getNumber(), ((Integer) r6.getValue()).intValue());
        return;
    L64:
        r5.writeSInt64(r3.getNumber(), ((Long) r6.getValue()).longValue());
        return;
    L66:
        r5.writeSInt32(r3.getNumber(), ((Integer) r6.getValue()).intValue());
        return;
    L68:
        r5.writeSFixed64(r3.getNumber(), ((Long) r6.getValue()).longValue());
        return;
    L70:
        r5.writeSFixed32(r3.getNumber(), ((Integer) r6.getValue()).intValue());
        return;
    L72:
        r5.writeUInt32(r3.getNumber(), ((Integer) r6.getValue()).intValue());
        return;
    L74:
        r5.writeBool(r3.getNumber(), ((Boolean) r6.getValue()).booleanValue());
        return;
    L76:
        r5.writeFixed32(r3.getNumber(), ((Integer) r6.getValue()).intValue());
        return;
    L78:
        r5.writeFixed64(r3.getNumber(), ((Long) r6.getValue()).longValue());
        return;
    L80:
        r5.writeInt32(r3.getNumber(), ((Integer) r6.getValue()).intValue());
        return;
    L82:
        r5.writeUInt64(r3.getNumber(), ((Long) r6.getValue()).longValue());
        return;
    L84:
        r5.writeInt64(r3.getNumber(), ((Long) r6.getValue()).longValue());
        return;
    L86:
        r5.writeFloat(r3.getNumber(), ((Float) r6.getValue()).floatValue());
        return;
    L88:
        r5.writeDouble(r3.getNumber(), ((Double) r6.getValue()).doubleValue());
        return;
    }
}
