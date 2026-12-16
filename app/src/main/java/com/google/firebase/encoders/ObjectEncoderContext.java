package com.google.firebase.encoders;

/* JADX INFO: loaded from: classes4.dex */
public interface ObjectEncoderContext {
    ObjectEncoderContext add(FieldDescriptor r3, double r4);

    ObjectEncoderContext add(FieldDescriptor r3, int r4);

    ObjectEncoderContext add(FieldDescriptor r3, long r4);

    ObjectEncoderContext add(FieldDescriptor r3, Object r4);

    ObjectEncoderContext add(FieldDescriptor r3, boolean r4);
}
