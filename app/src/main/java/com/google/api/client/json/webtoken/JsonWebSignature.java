package com.google.api.client.json.webtoken;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.Base64;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.SecurityUtils;
import com.google.api.client.util.StringUtils;
import java.io.ByteArrayInputStream;
import java.security.PrivateKey;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class JsonWebSignature extends JsonWebToken {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f35333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f35334d;

    public static class Header extends JsonWebToken.Header {

        @Key("alg")
        private String algorithm;

        @Key("crit")
        private List<String> critical;

        @Key("jwk")
        private String jwk;

        @Key("jku")
        private String jwkUrl;

        @Key("kid")
        private String keyId;

        @Key("x5c")
        private List<String> x509Certificates;

        @Key("x5t")
        private String x509Thumbprint;

        @Key("x5u")
        private String x509Url;

        public Header() {
        }

        @Override // com.google.api.client.json.webtoken.JsonWebToken.Header
        public /* bridge */ /* synthetic */ JsonWebToken.Header b() {
            return f();
        }

        @Override // com.google.api.client.json.webtoken.JsonWebToken.Header
        public /* bridge */ /* synthetic */ JsonWebToken.Header c(String r3, Object r4) {
            return h(r3, r4);
        }

        @Override // com.google.api.client.json.webtoken.JsonWebToken.Header, com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
        public /* bridge */ /* synthetic */ GenericJson clone() {
            return f();
        }

        public Header f() {
            return (Header) super.b();
        }

        public final String g() {
            return this.algorithm;
        }

        public Header h(String r3, Object r4) {
            return (Header) super.c(r3, r4);
        }

        public Header i(String r3) {
            this.algorithm = r3;
            return this;
        }

        public Header j(String r3) {
            this.keyId = r3;
            return this;
        }

        public Header l(String r3) {
            super.e(r3);
            return this;
        }

        @Override // com.google.api.client.json.webtoken.JsonWebToken.Header, com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
        public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
            return h(r3, r4);
        }

        @Override // com.google.api.client.json.webtoken.JsonWebToken.Header, com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
        public /* bridge */ /* synthetic */ GenericData clone() {
            return f();
        }

        @Override // com.google.api.client.json.webtoken.JsonWebToken.Header, com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
        public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
            return h(r3, r4);
        }

        @Override // com.google.api.client.json.webtoken.JsonWebToken.Header, com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
        public /* bridge */ /* synthetic */ Object clone() {
            return f();
        }
    }

    public static final class Parser {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JsonFactory f35335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Class f35336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class f35337c;

        public Parser(JsonFactory r3) {
            this.f35336b = Header.class;
            this.f35337c = JsonWebToken.Payload.class;
            this.f35335a = (JsonFactory) Preconditions.d(r3);
        }

        public JsonWebSignature a(String r9) {
            int r3 = r9.indexOf(46);
            boolean r4 = false;
            if (r3 == (-1)) goto L5;
            boolean r5 = true;
        L6:
            Preconditions.a(r5);
            byte[] r6 = Base64.a(r9.substring(0, r3));
            int r7 = r3 + 1;
            int r8 = r9.indexOf(46, r7);
            if (r8 == (-1)) goto L9;
            boolean r10 = true;
        L10:
            Preconditions.a(r10);
            int r11 = r8 + 1;
            if (r9.indexOf(46, r11) != (-1)) goto L13;
            boolean r12 = true;
        L14:
            Preconditions.a(r12);
            byte[] r13 = Base64.a(r9.substring(r7, r8));
            byte[] r14 = Base64.a(r9.substring(r11));
            byte[] r15 = StringUtils.a(r9.substring(0, r8));
            Header r16 = (Header) this.f35335a.fromInputStream(new ByteArrayInputStream(r6), this.f35336b);
            if (r16.g() == null) goto L17;
            r4 = true;
        L17:
            Preconditions.a(r4);
            return new JsonWebSignature(r16, (JsonWebToken.Payload) this.f35335a.fromInputStream(new ByteArrayInputStream(r13), this.f35337c), r14, r15);
        L13:
            r12 = false;
            goto L14
        L9:
            r10 = false;
            goto L10
        L5:
            r5 = false;
            goto L6
        }
    }

    public JsonWebSignature(Header r3, JsonWebToken.Payload r4, byte[] r5, byte[] r6) {
        super(r3, r4);
        this.f35333c = (byte[]) Preconditions.d(r5);
        this.f35334d = (byte[]) Preconditions.d(r6);
    }

    public static JsonWebSignature b(JsonFactory r3, String r4) {
        return c(r3).a(r4);
    }

    public static Parser c(JsonFactory r3) {
        return new Parser(r3);
    }

    public static String d(PrivateKey r3, JsonFactory r4, Header r5, JsonWebToken.Payload r6) {
        String r7 = String.valueOf(Base64.c(r4.toByteArray(r5)));
        String r8 = String.valueOf(Base64.c(r4.toByteArray(r6)));
        StringBuilder r9 = new StringBuilder((r7.length() + 1) + r8.length());
        r9.append(r7);
        r9.append(".");
        r9.append(r8);
        String r10 = r9.toString();
        byte[] r11 = StringUtils.a(r10);
        byte[] r12 = SecurityUtils.c(SecurityUtils.b(), r3, r11);
        String r13 = String.valueOf(r10);
        String r14 = String.valueOf(Base64.c(r12));
        StringBuilder r15 = new StringBuilder((r13.length() + 1) + r14.length());
        r15.append(r13);
        r15.append(".");
        r15.append(r14);
        return r15.toString();
    }
}
