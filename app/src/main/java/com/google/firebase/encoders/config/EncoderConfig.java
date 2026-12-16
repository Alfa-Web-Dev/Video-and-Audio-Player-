package com.google.firebase.encoders.config;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.config.EncoderConfig;

/* JADX INFO: loaded from: classes4.dex */
public interface EncoderConfig<T extends EncoderConfig<T>> {
    EncoderConfig registerEncoder(Class r3, ObjectEncoder r4);
}
