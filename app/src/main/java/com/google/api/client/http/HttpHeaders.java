package com.google.api.client.http;

import com.google.api.client.util.ArrayValueMap;
import com.google.api.client.util.Base64;
import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.Data;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StringUtils;
import com.google.api.client.util.Throwables;
import com.google.api.client.util.Types;
import com.loopj.android.http.AsyncHttpClient;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class HttpHeaders extends GenericData {

    @Key("Accept")
    private List<String> accept;

    @Key("Accept-Encoding")
    private List<String> acceptEncoding;

    @Key("Age")
    private List<Long> age;

    @Key("WWW-Authenticate")
    private List<String> authenticate;

    @Key("Authorization")
    private List<String> authorization;

    @Key("Cache-Control")
    private List<String> cacheControl;

    @Key("Content-Encoding")
    private List<String> contentEncoding;

    @Key("Content-Length")
    private List<Long> contentLength;

    @Key("Content-MD5")
    private List<String> contentMD5;

    @Key("Content-Range")
    private List<String> contentRange;

    @Key("Content-Type")
    private List<String> contentType;

    @Key("Cookie")
    private List<String> cookie;

    @Key("Date")
    private List<String> date;

    @Key("ETag")
    private List<String> etag;

    @Key("Expires")
    private List<String> expires;

    @Key("If-Match")
    private List<String> ifMatch;

    @Key("If-Modified-Since")
    private List<String> ifModifiedSince;

    @Key("If-None-Match")
    private List<String> ifNoneMatch;

    @Key("If-Range")
    private List<String> ifRange;

    @Key("If-Unmodified-Since")
    private List<String> ifUnmodifiedSince;

    @Key("Last-Modified")
    private List<String> lastModified;

    @Key("Location")
    private List<String> location;

    @Key("MIME-Version")
    private List<String> mimeVersion;

    @Key("Range")
    private List<String> range;

    @Key("Retry-After")
    private List<String> retryAfter;

    @Key("User-Agent")
    private List<String> userAgent;

    private static class HeaderParsingFakeLevelHttpRequest extends LowLevelHttpRequest {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final HttpHeaders f35191e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ParseHeaderState f35192f;

        HeaderParsingFakeLevelHttpRequest(HttpHeaders r3, ParseHeaderState r4) {
            this.f35191e = r3;
            this.f35192f = r4;
        }

        @Override // com.google.api.client.http.LowLevelHttpRequest
        public void a(String r3, String r4) {
            this.f35191e.s(r3, r4, this.f35192f);
        }

        @Override // com.google.api.client.http.LowLevelHttpRequest
        public LowLevelHttpResponse b() {
            throw new UnsupportedOperationException();
        }
    }

    private static final class ParseHeaderState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayValueMap f35193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final StringBuilder f35194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ClassInfo f35195c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final List f35196d;

        public ParseHeaderState(HttpHeaders r5, StringBuilder r6) {
            Class<?> r3 = r5.getClass();
            this.f35196d = Arrays.asList(new Type[]{r3});
            this.f35195c = ClassInfo.g(r3, true);
            this.f35194b = r6;
            this.f35193a = new ArrayValueMap(r5);
        }

        void a() {
            this.f35193a.b();
        }
    }

    public HttpHeaders() {
        super(EnumSet.of(GenericData.Flags.f35583a));
        this.acceptEncoding = new ArrayList(Collections.singleton(AsyncHttpClient.ENCODING_GZIP));
    }

    private static String Q(Object r3) {
        if ((r3 instanceof Enum) == false) goto L7;
        return FieldInfo.j((Enum) r3).e();
    L7:
        return r3.toString();
    }

    private static void b(Logger r3, StringBuilder r4, StringBuilder r5, LowLevelHttpRequest r6, String r7, Object r8, Writer r9) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (Data.c(r8) == true) goto L28;
        String r10 = Q(r8);
        if ("Authorization".equalsIgnoreCase(r7) == false) goto L9;
    L10:
        if (r3 != null) goto L12;
    L15:
        String r11 = "<Not Logged>";
    L17:
        if (r4 == null) goto L19;
        r4.append(r7);
        r4.append(": ");
        r4.append(r11);
        r4.append(StringUtils.f35607a);
    L19:
        if (r5 == null) goto L21;
        r5.append(" -H '");
        r5.append(r7);
        r5.append(": ");
        r5.append(r11);
        r5.append("'");
    L21:
        if (r6 == null) goto L23;
        r6.a(r7, r10);
    L23:
        if (r9 == null) goto L27;
        r9.write(r7);
        r9.write(": ");
        r9.write(r10);
        r9.write("\r\n");
        return;
    L27:
        return;
    L12:
        if (r3.isLoggable(Level.ALL) == false) goto L15;
    L14:
        r11 = r10;
        goto L17
    L9:
        if ("Cookie".equalsIgnoreCase(r7) == false) goto L14;
    }

    private List g(Object r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        ArrayList r4 = new ArrayList();
        r4.add(r3);
        return r4;
    }

    private Object o(List r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.get(0);
    }

    private static Object t(Type r3, List r4, String r5) {
        return Data.j(Data.k(r4, r3), r5);
    }

    static void u(HttpHeaders r6, StringBuilder r7, StringBuilder r8, Logger r9, LowLevelHttpRequest r10) {
        v(r6, r7, r8, r9, r10, null);
    }

    static void v(HttpHeaders r14, StringBuilder r15, StringBuilder r16, Logger r17, LowLevelHttpRequest r18, Writer r19) {
        HashSet r3 = new HashSet();
        Iterator<Map.Entry<String, Object>> r4 = r14.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L20;
        Map.Entry<String, Object> r5 = r4.next();
        String r6 = r5.getKey();
        Preconditions.c(r3.add(r6), "multiple headers of the same name (headers are case insensitive): %s", new Object[]{r6});
        Object r12 = r5.getValue();
        if (r12 == null) goto L4;
        FieldInfo r7 = r14.getClassInfo().b(r6);
        if (r7 == null) goto L10;
        r6 = r7.e();
    L10:
        String r11 = r6;
        Class<?> r8 = r12.getClass();
        if ((r12 instanceof Iterable) == true) goto L16;
        if (r8.isArray() == true) goto L16;
        b(r17, r15, r16, r18, r11, r12, r19);
    L16:
        Iterator r9 = Types.l(r12).iterator();
    L18:
        if (r9.hasNext() == false) goto L4;
        b(r17, r15, r16, r18, r11, r9.next(), r19);
        goto L18
    L20:
        if (r19 == null) goto L32;
        r19.flush();
        return;
    }

    public static void w(HttpHeaders r6, StringBuilder r7, Logger r8, Writer r9) {
        v(r6, r7, null, r8, null, r9);
    }

    public HttpHeaders A(List r3) {
        this.authorization = r3;
        return this;
    }

    public HttpHeaders B(String r4, String r5) {
        String r6 = String.valueOf((String) Preconditions.d(r4));
        String r7 = String.valueOf((String) Preconditions.d(r5));
        StringBuilder r3 = new StringBuilder((r6.length() + 1) + r7.length());
        r3.append(r6);
        r3.append(":");
        r3.append(r7);
        String r8 = String.valueOf(Base64.b(StringUtils.a(r3.toString())));
        if (r8.length() == 0) goto L5;
        String r9 = "Basic ".concat(r8);
    L7:
        return z(r9);
    L5:
        r9 = new String("Basic ");
        goto L7
    }

    public HttpHeaders C(String r3) {
        this.contentEncoding = g(r3);
        return this;
    }

    public HttpHeaders D(Long r3) {
        this.contentLength = g(r3);
        return this;
    }

    public HttpHeaders E(String r3) {
        this.contentRange = g(r3);
        return this;
    }

    public HttpHeaders F(String r3) {
        this.contentType = g(r3);
        return this;
    }

    public HttpHeaders G(String r3) {
        this.ifMatch = g(r3);
        return this;
    }

    public HttpHeaders K(String r3) {
        this.ifModifiedSince = g(r3);
        return this;
    }

    public HttpHeaders L(String r3) {
        this.ifNoneMatch = g(r3);
        return this;
    }

    public HttpHeaders M(String r3) {
        this.ifRange = g(r3);
        return this;
    }

    public HttpHeaders N(String r3) {
        this.ifUnmodifiedSince = g(r3);
        return this;
    }

    public HttpHeaders O(String r3) {
        this.range = g(r3);
        return this;
    }

    public HttpHeaders P(String r3) {
        this.userAgent = g(r3);
        return this;
    }

    public HttpHeaders c() {
        return (HttpHeaders) super.clone();
    }

    @Override // com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericData clone() {
        return c();
    }

    public final void e(HttpHeaders r4) {
        ParseHeaderState r3 = new ParseHeaderState(this, null);     // Catch: IOException -> L4
        u(r4, null, null, null, new HeaderParsingFakeLevelHttpRequest(this, r3));     // Catch: IOException -> L4
        r3.a();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw Throwables.a(e);
    }

    public final void f(LowLevelHttpResponse r5, StringBuilder r6) {
        clear();
        ParseHeaderState r3 = new ParseHeaderState(this, r6);
        int r7 = r5.e();
        int r4 = 0;
    L3:
        if (r4 >= r7) goto L5;
        s(r5.f(r4), r5.g(r4), r3);
        r4 = r4 + 1;
        goto L3
    L5:
        r3.a();
    }

    public final String getLocation() {
        return (String) o(this.location);
    }

    public final List i() {
        return this.authenticate;
    }

    public final List j() {
        return this.authorization;
    }

    public final Long l() {
        return (Long) o(this.contentLength);
    }

    public final String m() {
        return (String) o(this.contentRange);
    }

    public final String n() {
        return (String) o(this.contentType);
    }

    public final String q() {
        return (String) o(this.range);
    }

    public final String r() {
        return (String) o(this.userAgent);
    }

    void s(String r9, String r10, ParseHeaderState r11) {
        List r3 = r11.f35196d;
        ClassInfo r4 = r11.f35195c;
        ArrayValueMap r5 = r11.f35193a;
        StringBuilder r12 = r11.f35194b;
        if (r12 == null) goto L5;
        String r6 = String.valueOf(r9);
        String r7 = String.valueOf(r10);
        StringBuilder r8 = new StringBuilder((r6.length() + 2) + r7.length());
        r8.append(r6);
        r8.append(": ");
        r8.append(r7);
        r12.append(r8.toString());
        r12.append(StringUtils.f35607a);
    L5:
        FieldInfo r13 = r4.b(r9);
        if (r13 == null) goto L24;
        Type r14 = Data.k(r3, r13.d());
        if (Types.j(r14) == false) goto L12;
        Class r15 = Types.f(r3, Types.b(r14));
        r5.a(r13.b(), r15, t(r15, r3, r10));
        return;
    L12:
        if (Types.k(Types.f(r3, r14), Iterable.class) == false) goto L22;
        Collection r16 = (Collection) r13.g(this);
        if (r16 != null) goto L17;
        r16 = Data.g(r14);
        r13.m(this, r16);
    L17:
        if (r14 != Object.class) goto L19;
        Type r17 = null;
    L20:
        r16.add(t(r17, r3, r10));
        return;
    L19:
        r17 = Types.d(r14);
        goto L20
    L22:
        r13.m(this, t(r14, r3, r10));
        return;
    L24:
        ArrayList r18 = (ArrayList) get(r9);
        if (r18 != null) goto L27;
        r18 = new ArrayList();
        x(r9, r18);
    L27:
        r18.add(r10);
    }

    @Override // com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return x(r3, r4);
    }

    public HttpHeaders x(String r3, Object r4) {
        return (HttpHeaders) super.set(r3, r4);
    }

    public HttpHeaders y(String r3) {
        this.acceptEncoding = g(r3);
        return this;
    }

    public HttpHeaders z(String r3) {
        return A(g(r3));
    }

    @Override // com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ Object clone() {
        return c();
    }
}
