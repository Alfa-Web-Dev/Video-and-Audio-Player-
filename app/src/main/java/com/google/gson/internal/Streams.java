package com.google.gson.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Streams {

    /* JADX INFO: renamed from: com.google.gson.internal.Streams$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class AppendableWriter extends Writer {
        private final Appendable appendable;
        private final CurrentWrite currentWrite;

        private static class CurrentWrite implements CharSequence {
            private String cachedString;
            private char[] chars;

            private CurrentWrite() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int r3) {
                return this.chars[r3];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.chars.length;
            }

            void setChars(char[] r3) {
                this.chars = r3;
                this.cachedString = null;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int r3, int r4) {
                return new String(this.chars, r3, r4 - r3);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.cachedString != null) goto L6;
                this.cachedString = new String(this.chars);
            L6:
                return this.cachedString;
            }

            /* synthetic */ CurrentWrite(AnonymousClass1 r3) {
                this();
            }
        }

        AppendableWriter(Appendable r3) {
            this.currentWrite = new CurrentWrite(null);
            this.appendable = r3;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(CharSequence r3) throws IOException {
            return append(r3);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] r3, int r4, int r5) throws IOException {
            this.currentWrite.setChars(r3);
            this.appendable.append(this.currentWrite, r4, r5 + r4);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(CharSequence r3, int r4, int r5) throws IOException {
            return append(r3, r4, r5);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence r3) throws IOException {
            this.appendable.append(r3);
            return this;
        }

        @Override // java.io.Writer
        public void write(int r3) throws IOException {
            this.appendable.append((char) r3);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence r3, int r4, int r5) throws IOException {
            this.appendable.append(r3, r4, r5);
            return this;
        }

        @Override // java.io.Writer
        public void write(String r3, int r4, int r5) throws IOException {
            Objects.requireNonNull(r3);
            this.appendable.append(r3, r4, r5 + r4);
        }
    }

    private Streams() {
        throw new UnsupportedOperationException();
    }

    public static JsonElement parse(JsonReader r3) throws JsonParseException {
        r3.peek();     // Catch: NumberFormatException -> L8 IOException -> L11 MalformedJsonException -> L14 EOFException -> L17
        boolean r4 = false;
        return TypeAdapters.JSON_ELEMENT.read(r3);
    L6:
        e = e;
    L19:
        if (r4 == false) goto L23;
        return JsonNull.INSTANCE;
    L23:
        throw new JsonSyntaxException(e);
    L17:
        e = e;
        r4 = true;
    L14:
        e = move-exception;
        throw new JsonSyntaxException(e);
    L11:
        e = move-exception;
        throw new JsonIOException(e);
    L8:
        e = move-exception;
        throw new JsonSyntaxException(e);
    }

    public static void write(JsonElement r3, JsonWriter r4) throws IOException {
        TypeAdapters.JSON_ELEMENT.write(r4, r3);
    }

    public static Writer writerForAppendable(Appendable r3) {
        if ((r3 instanceof Writer) == false) goto L7;
        return (Writer) r3;
    L7:
        return new AppendableWriter(r3);
    }
}
