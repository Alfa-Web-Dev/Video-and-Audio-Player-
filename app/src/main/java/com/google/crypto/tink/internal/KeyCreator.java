package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;

/* JADX INFO: loaded from: classes4.dex */
public interface KeyCreator<ParametersT extends Parameters> {
    Key a(Parameters r3, Integer r4);
}
