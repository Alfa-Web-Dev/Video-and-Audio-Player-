package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.SerializableString;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CharacterEscapes implements Serializable {
    private static final long serialVersionUID = 1;

    public abstract int[] d();

    public abstract SerializableString f(int r3);
}
