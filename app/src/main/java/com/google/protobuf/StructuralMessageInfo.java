package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
final class StructuralMessageInfo implements MessageInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ProtoSyntax f45414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f45415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f45416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FieldInfo[] f45417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MessageLite f45418e;

    public static final class Builder {
        private int[] checkInitialized;
        private Object defaultInstance;
        private final List<FieldInfo> fields;
        private boolean messageSetWireFormat;
        private ProtoSyntax syntax;
        private boolean wasBuilt;

        public Builder() {
            this.checkInitialized = null;
            this.fields = new ArrayList();
        }

        public StructuralMessageInfo build() {
            if (this.wasBuilt == true) goto L11;
            if (this.syntax == null) goto L9;
            this.wasBuilt = true;
            Collections.sort(this.fields);
            return new StructuralMessageInfo(this.syntax, this.messageSetWireFormat, this.checkInitialized, (FieldInfo[]) this.fields.toArray(new FieldInfo[0]), this.defaultInstance);
        L9:
            throw new IllegalStateException("Must specify a proto syntax");
        L11:
            throw new IllegalStateException("Builder can only build once");
        }

        public void withCheckInitialized(int[] r3) {
            this.checkInitialized = r3;
        }

        public void withDefaultInstance(Object r3) {
            this.defaultInstance = r3;
        }

        public void withField(FieldInfo r3) {
            if (this.wasBuilt == true) goto L7;
            this.fields.add(r3);
            return;
        L7:
            throw new IllegalStateException("Builder can only build once");
        }

        public void withMessageSetWireFormat(boolean r3) {
            this.messageSetWireFormat = r3;
        }

        public void withSyntax(ProtoSyntax r3) {
            this.syntax = (ProtoSyntax) Internal.checkNotNull(r3, "syntax");
        }

        public Builder(int r3) {
            this.checkInitialized = null;
            this.fields = new ArrayList(r3);
        }
    }

    StructuralMessageInfo(ProtoSyntax r3, boolean r4, int[] r5, FieldInfo[] r6, Object r7) {
        this.f45414a = r3;
        this.f45415b = r4;
        this.f45416c = r5;
        this.f45417d = r6;
        this.f45418e = (MessageLite) Internal.checkNotNull(r7, "defaultInstance");
    }

    public int[] a() {
        return this.f45416c;
    }

    public FieldInfo[] b() {
        return this.f45417d;
    }

    @Override // com.google.protobuf.MessageInfo
    public MessageLite getDefaultInstance() {
        return this.f45418e;
    }

    @Override // com.google.protobuf.MessageInfo
    public ProtoSyntax getSyntax() {
        return this.f45414a;
    }

    @Override // com.google.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        return this.f45415b;
    }
}
