package com.google.api.client.json.webtoken;

import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.google.api.client.json.GenericJson;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Objects;
import com.google.api.client.util.Preconditions;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes4.dex */
public class JsonWebToken {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Header f35338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Payload f35339b;

    public static class Header extends GenericJson {

        @Key("cty")
        private String contentType;

        @Key(ClientData.KEY_TYPE)
        private String type;

        public Header() {
        }

        public Header b() {
            return (Header) super.clone();
        }

        public Header c(String r3, Object r4) {
            return (Header) super.set(r3, r4);
        }

        @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
        public /* bridge */ /* synthetic */ GenericJson clone() {
            return b();
        }

        public Header e(String r3) {
            this.type = r3;
            return this;
        }

        @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
        public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
            return c(r3, r4);
        }

        @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
        public /* bridge */ /* synthetic */ GenericData clone() {
            return b();
        }

        @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
        public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
            return c(r3, r4);
        }

        @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
        public /* bridge */ /* synthetic */ Object clone() {
            return b();
        }
    }

    public static class Payload extends GenericJson {

        @Key(AuthenticationTokenClaims.JSON_KEY_AUD)
        private Object audience;

        @Key(AuthenticationTokenClaims.JSON_KEY_EXP)
        private Long expirationTimeSeconds;

        @Key(AuthenticationTokenClaims.JSON_KEY_IAT)
        private Long issuedAtTimeSeconds;

        @Key(AuthenticationTokenClaims.JSON_KEY_ISS)
        private String issuer;

        @Key(AuthenticationTokenClaims.JSON_KEY_JIT)
        private String jwtId;

        @Key("nbf")
        private Long notBeforeTimeSeconds;

        @Key(AuthenticationTokenClaims.JSON_KEY_SUB)
        private String subject;

        @Key(ClientData.KEY_TYPE)
        private String type;

        public Payload() {
        }

        public Payload b() {
            return (Payload) super.clone();
        }

        public final String c() {
            return this.issuer;
        }

        @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
        public /* bridge */ /* synthetic */ GenericJson clone() {
            return b();
        }

        public Payload e(String r3, Object r4) {
            return (Payload) super.set(r3, r4);
        }

        public Payload f(Object r3) {
            this.audience = r3;
            return this;
        }

        public Payload g(Long r3) {
            this.expirationTimeSeconds = r3;
            return this;
        }

        public Payload h(Long r3) {
            this.issuedAtTimeSeconds = r3;
            return this;
        }

        public Payload i(String r3) {
            this.issuer = r3;
            return this;
        }

        public Payload j(String r3) {
            this.subject = r3;
            return this;
        }

        @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
        public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
            return e(r3, r4);
        }

        @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
        public /* bridge */ /* synthetic */ GenericData clone() {
            return b();
        }

        @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
        public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
            return e(r3, r4);
        }

        @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
        public /* bridge */ /* synthetic */ Object clone() {
            return b();
        }
    }

    public JsonWebToken(Header r3, Payload r4) {
        this.f35338a = (Header) Preconditions.d(r3);
        this.f35339b = (Payload) Preconditions.d(r4);
    }

    public Payload a() {
        return this.f35339b;
    }

    public String toString() {
        return Objects.b(this).a("header", this.f35338a).a(HandleInvocationsFromAdViewer.KEY_PAYLOAD, this.f35339b).toString();
    }
}
