package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.SerializableString;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class SerializedString implements SerializableString, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f31933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected byte[] f31934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient String f31935c;

    public SerializedString(String r3) {
        if (r3 == null) goto L7;
        this.f31933a = r3;
        return;
    L7:
        throw new IllegalStateException("Null String illegal for SerializedString");
    }

    private void readObject(ObjectInputStream r3) throws IOException {
        this.f31935c = r3.readUTF();
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.writeUTF(this.f31933a);
    }

    @Override // com.fasterxml.jackson.core.SerializableString
    public final byte[] d() {
        byte[] r3 = this.f31934b;
        if (r3 != null) goto L6;
        byte[] r4 = JsonStringEncoder.d().c(this.f31933a);
        this.f31934b = r4;
        return r4;
    L6:
        return r3;
    }

    public final boolean equals(Object r3) {
        if (r3 != this) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (r3.getClass() == getClass()) goto L10;
        return false;
    L10:
        return this.f31933a.equals(((SerializedString) r3).f31933a);
    }

    @Override // com.fasterxml.jackson.core.SerializableString
    public final String getValue() {
        return this.f31933a;
    }

    public final int hashCode() {
        return this.f31933a.hashCode();
    }

    protected Object readResolve() {
        return new SerializedString(this.f31935c);
    }

    public final String toString() {
        return this.f31933a;
    }
}
