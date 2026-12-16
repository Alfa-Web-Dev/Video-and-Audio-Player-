package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TypeAdapter<T> {

    /* JADX INFO: renamed from: com.google.gson.TypeAdapter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private final class NullSafeTypeAdapter extends TypeAdapter<T> {
        final /* synthetic */ TypeAdapter this$0;

        private NullSafeTypeAdapter(TypeAdapter r3) {
            this.this$0 = r3;
        }

        @Override // com.google.gson.TypeAdapter
        public T read(JsonReader r3) throws IOException {
            if (r3.peek() != JsonToken.NULL) goto L7;
            r3.nextNull();
            return null;
        L7:
            return (T) this.this$0.read(r3);
        }

        public String toString() {
            return "NullSafeTypeAdapter[" + this.this$0 + "]";
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter r3, T r4) throws IOException {
            if (r4 != null) goto L5;
            r3.nullValue();
            return;
        L5:
            this.this$0.write(r3, r4);
        }

        /* synthetic */ NullSafeTypeAdapter(TypeAdapter r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    public TypeAdapter() {
    }

    public final T fromJson(Reader r3) throws IOException {
        return read(new JsonReader(r3));
    }

    public final T fromJsonTree(JsonElement r3) {
        return read(new JsonTreeReader(r3));
    L4:
        e = move-exception;
        throw new JsonIOException(e);
    }

    public final TypeAdapter<T> nullSafe() {
        if ((this instanceof NullSafeTypeAdapter) == false) goto L5;
        return this;
    L5:
        return new NullSafeTypeAdapter(this, null);
    }

    public abstract T read(JsonReader r3) throws IOException;

    public final void toJson(Writer r3, T r4) throws IOException {
        write(new JsonWriter(r3), r4);
    }

    public final JsonElement toJsonTree(T r3) {
        JsonTreeWriter r4 = new JsonTreeWriter();     // Catch: IOException -> L4
        write(r4, r3);     // Catch: IOException -> L4
        return r4.get();
    L4:
        e = move-exception;
        throw new JsonIOException(e);
    }

    public abstract void write(JsonWriter r3, T r4) throws IOException;

    public final T fromJson(String r3) throws IOException {
        return fromJson(new StringReader(r3));
    }

    public final String toJson(T r3) {
        StringBuilder r4 = new StringBuilder();
        toJson(Streams.writerForAppendable(r4), r3);     // Catch: IOException -> L6
        return r4.toString();
    L6:
        e = move-exception;
        throw new JsonIOException(e);
    }
}
