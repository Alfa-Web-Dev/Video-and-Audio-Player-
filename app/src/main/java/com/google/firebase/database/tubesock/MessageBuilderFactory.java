package com.google.firebase.database.tubesock;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class MessageBuilderFactory {

    static class BinaryBuilder implements Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f43681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f43682b;

        BinaryBuilder() {
            this.f43682b = 0;
            this.f43681a = new ArrayList();
        }

        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        public boolean a(byte[] r3) {
            this.f43681a.add(r3);
            this.f43682b += r3.length;
            return true;
        }

        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        public WebSocketMessage b() {
            byte[] r3 = new byte[this.f43682b];
            int r4 = 0;
            int r5 = 0;
        L4:
            if (r4 >= this.f43681a.size()) goto L7;
            byte[] r6 = (byte[]) this.f43681a.get(r4);
            System.arraycopy(r6, 0, r3, r5, r6.length);
            r5 = r5 + r6.length;
            r4 = r4 + 1;
            goto L4
        L7:
            return new WebSocketMessage(r3);
        }
    }

    interface Builder {
        boolean a(byte[] r3);

        WebSocketMessage b();
    }

    static class TextBuilder implements Builder {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static ThreadLocal f43683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static ThreadLocal f43684d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private StringBuilder f43685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteBuffer f43686b;

        static {
            f43683c = new AnonymousClass1();
            f43684d = new AnonymousClass2();
        }

        TextBuilder() {
            this.f43685a = new StringBuilder();
        }

        private String c(byte[] r3) {
            ByteBuffer r4 = ByteBuffer.wrap(r3);     // Catch: CharacterCodingException -> L4
            return ((CharsetDecoder) f43683c.get()).decode(r4).toString();
        L4:
            return null;
        }

        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        public boolean a(byte[] r3) {
            String r4 = c(r3);
            if (r4 == null) goto L6;
            this.f43685a.append(r4);
            return true;
        L6:
            return false;
        }

        @Override // com.google.firebase.database.tubesock.MessageBuilderFactory.Builder
        public WebSocketMessage b() {
            if (this.f43686b == null) goto L7;
            return null;
        L7:
            return new WebSocketMessage(this.f43685a.toString());
        }
    }

    static Builder a(byte r3) {
        if (r3 != 2) goto L7;
        return new BinaryBuilder();
    L7:
        return new TextBuilder();
    }
}
