package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ValueEncoderContext;

/* JADX INFO: loaded from: classes4.dex */
class ProtobufValueEncoderContext implements ValueEncoderContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f43848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f43849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FieldDescriptor f43850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ProtobufDataEncoderContext f43851d;

    ProtobufValueEncoderContext(ProtobufDataEncoderContext r3) {
        this.f43848a = false;
        this.f43849b = false;
        this.f43851d = r3;
    }

    private void a() {
        if (this.f43848a == true) goto L7;
        this.f43848a = true;
        return;
    L7:
        throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public ValueEncoderContext add(String r4) {
        a();
        this.f43851d.d(this.f43850c, r4, this.f43849b);
        return this;
    }

    void b(FieldDescriptor r3, boolean r4) {
        this.f43848a = false;
        this.f43850c = r3;
        this.f43849b = r4;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public ValueEncoderContext add(boolean r4) {
        a();
        this.f43851d.j(this.f43850c, r4, this.f43849b);
        return this;
    }
}
