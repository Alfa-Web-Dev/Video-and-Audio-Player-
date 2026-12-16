package org.apache.http.impl.auth;

import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.Locale;
import java.util.StringTokenizer;
import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.NameValuePair;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.auth.params.AuthParams;
import org.apache.http.message.BasicHeaderValueFormatter;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.util.EncodingUtils;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class DigestScheme extends RFC2617Scheme {
    private static final char[] HEXADECIMAL = null;
    private static final int QOP_AUTH = 2;
    private static final int QOP_AUTH_INT = 1;
    private static final int QOP_MISSING = 0;
    private static final int QOP_UNKNOWN = -1;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private String f97465a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private String f97466a2;
    private String cnonce;
    private boolean complete;
    private String lastNonce;
    private long nounceCount;

    static {
        HEXADECIMAL = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public DigestScheme() {
        this.complete = false;
    }

    public static String createCnonce() {
        byte[] r3 = new byte[8];
        new SecureRandom().nextBytes(r3);
        return encode(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private Header createDigestHeader(Credentials r28) throws AuthenticationException {
        String r3 = getParameter("uri");
        String r4 = getParameter("realm");
        String r6 = getParameter("nonce");
        String r8 = getParameter("opaque");
        String r9 = getParameter("methodname");
        String r11 = getParameter("algorithm");
        if (r3 == null) goto L98;
        if (r4 == null) goto L96;
        if (r6 == null) goto L94;
        String r13 = getParameter("qop");
        if (r13 == null) goto L16;
        String r18 = r11;
        StringTokenizer r15 = new StringTokenizer(r13, ",");
    L10:
        if (r15.hasMoreTokens() == false) goto L14;
        if (r15.nextToken().trim().equals("auth") == false) goto L10;
        byte r12 = 2;
    L17:
        if (r12 == (-1)) goto L92;
        if (r18 != null) goto L21;
        String r16 = SameMD5.TAG;
        String r17 = r16;
    L22:
        String r14 = getParameter("charset");
        if (r14 != null) goto L26;
        r14 = "ISO-8859-1";
    L26:
        if (r16.equalsIgnoreCase("MD5-sess") == true) goto L99;
        r17 = r16;
    L99:
        MessageDigest r7 = createMessageDigest(r17);     // Catch: UnsupportedDigestAlgorithmException -> L89
        String r10 = r28.getUserPrincipal().getName();
        String r19 = r28.getPassword();
        if (r6.equals(this.lastNonce) == false) goto L33;
        this.nounceCount++;
    L34:
        StringBuilder r5 = new StringBuilder(256);
        byte r25 = r12;
        new Formatter(r5, Locale.US).format("%08x", new Object[]{Long.valueOf(this.nounceCount)});
        String r20 = r5.toString();
        if (this.cnonce != null) goto L37;
        this.cnonce = createCnonce();
    L37:
        this.f97465a1 = null;
        this.f97466a2 = null;
        if (r16.equalsIgnoreCase("MD5-sess") == false) goto L40;
        r5.setLength(0);
        r5.append(r10);
        r5.append(':');
        r5.append(r4);
        r5.append(':');
        r5.append(r19);
        String r110 = encode(r7.digest(EncodingUtils.getBytes(r5.toString(), r14)));
        r5.setLength(0);
        r5.append(r110);
        r5.append(':');
        r5.append(r6);
        r5.append(':');
        r5.append(this.cnonce);
        this.f97465a1 = r5.toString();
    L41:
        String r111 = encode(r7.digest(EncodingUtils.getBytes(this.f97465a1, r14)));
        if (r25 != 2) goto L44;
        this.f97466a2 = r9 + ':' + r3;
        String r112 = r3;
    L47:
        String r21 = encode(r7.digest(EncodingUtils.getBytes(this.f97466a2, r14)));
        if (r25 != 0) goto L50;
        int r113 = 0;
        r5.setLength(0);
        r5.append(r111);
        r5.append(':');
        r5.append(r6);
        r5.append(':');
        r5.append(r21);
        String r22 = r5.toString();
        String r114 = "auth-int";
    L55:
        String r23 = encode(r7.digest(EncodingUtils.getAsciiBytes(r22)));
        CharArrayBuffer r24 = new CharArrayBuffer(128);
        if (isProxy() == false) goto L58;
        r24.append("Proxy-Authorization");
    L59:
        r24.append(": Digest ");
        ArrayList r26 = new ArrayList(20);
        r26.add(new BasicNameValuePair("username", r10));
        r26.add(new BasicNameValuePair("realm", r4));
        r26.add(new BasicNameValuePair("nonce", r6));
        r26.add(new BasicNameValuePair("uri", r112));
        r26.add(new BasicNameValuePair("response", r23));
        if (r25 != 0) goto L62;
        String r27 = "qop";
    L68:
        r26.add(new BasicNameValuePair("algorithm", r16));
        if (r8 == null) goto L71;
        r26.add(new BasicNameValuePair("opaque", r8));
    L71:
        int r115 = r113;
    L73:
        if (r115 >= r26.size()) goto L86;
        NameValuePair r29 = (BasicNameValuePair) r26.get(r115);
        if (r115 <= 0) goto L78;
        r24.append(", ");
    L78:
        if (ResourceManager.KEY_MD5CHECK.equals(r29.getName()) == false) goto L80;
    L83:
        int r30 = 1;
    L84:
        BasicHeaderValueFormatter.DEFAULT.formatNameValuePair(r24, r29, r30 ^ 1);
        r115 = r115 + 1;
        goto L73
    L80:
        if (r27.equals(r29.getName()) == true) goto L83;
        r30 = r113;
        goto L84
    L86:
        return new BufferedHeader(r24);
    L62:
        if (r25 != 1) goto L65;
        String r116 = r114;
    L64:
        r27 = "qop";
        r26.add(new BasicNameValuePair(r27, r116));
        r26.add(new BasicNameValuePair(ResourceManager.KEY_MD5CHECK, r20));
        r26.add(new BasicNameValuePair("cnonce", this.cnonce));
        goto L68
    L65:
        r116 = "auth";
        goto L64
    L58:
        r24.append("Authorization");
        goto L59
    L50:
        r114 = "auth-int";
        r113 = 0;
        r5.setLength(0);
        r5.append(r111);
        r5.append(':');
        r5.append(r6);
        r5.append(':');
        r5.append(r20);
        r5.append(':');
        r5.append(this.cnonce);
        r5.append(':');
        if (r25 != 1) goto L53;
        String r117 = r114;
    L54:
        r5.append(r117);
        r5.append(':');
        r5.append(r21);
        r22 = r5.toString();
        goto L55
    L53:
        r117 = "auth";
        goto L54
    L44:
        r112 = r3;
        if (r25 == 1) goto L88;
        this.f97466a2 = r9 + ':' + r112;
        goto L47
    L88:
        throw new AuthenticationException("qop-int method is not suppported");
    L40:
        r5.setLength(0);
        r5.append(r10);
        r5.append(':');
        r5.append(r4);
        r5.append(':');
        r5.append(r19);
        this.f97465a1 = r5.toString();
        goto L41
    L33:
        this.nounceCount = 1;
        this.cnonce = null;
        this.lastNonce = r6;
    L90:
        throw new AuthenticationException("Unsuppported digest algorithm: " + r17);
    L21:
        r17 = SameMD5.TAG;
        r16 = r18;
        goto L22
    L92:
        throw new AuthenticationException("None of the qop methods is supported: " + r13);
    L14:
        r12 = -1;
        goto L17
    L16:
        r18 = r11;
        r12 = 0;
        goto L17
    L94:
        throw new IllegalStateException("Nonce may not be null");
    L96:
        throw new IllegalStateException("Realm may not be null");
    L98:
        throw new IllegalStateException("URI may not be null");
    }

    private static MessageDigest createMessageDigest(String r3) throws UnsupportedDigestAlgorithmException {
        return MessageDigest.getInstance(r3);
    L5:
        throw new UnsupportedDigestAlgorithmException("Unsupported algorithm in HTTP Digest authentication: " + r3);
    }

    private static String encode(byte[] r7) {
        int r3 = r7.length;
        char[] r4 = new char[r3 * 2];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L6;
        byte r6 = r7[r5];
        int r8 = r6 & 15;
        int r9 = r5 * 2;
        char[] r10 = HEXADECIMAL;
        r4[r9] = r10[(r6 & 240) >> 4];
        r4[r9 + 1] = r10[r8];
        r5 = r5 + 1;
        goto L3
    L6:
        return new String(r4);
    }

    @Override // org.apache.http.auth.AuthScheme
    public Header authenticate(Credentials r4, HttpRequest r5) throws AuthenticationException {
        if (r4 == null) goto L12;
        if (r5 == null) goto L10;
        getParameters().put("methodname", r5.getRequestLine().getMethod());
        getParameters().put("uri", r5.getRequestLine().getUri());
        if (getParameter("charset") != null) goto L8;
        String r6 = AuthParams.getCredentialCharset(r5.getParams());
        getParameters().put("charset", r6);
    L8:
        return createDigestHeader(r4);
    L10:
        throw new IllegalArgumentException("HTTP request may not be null");
    L12:
        throw new IllegalArgumentException("Credentials may not be null");
    }

    String getA1() {
        return this.f97465a1;
    }

    String getA2() {
        return this.f97466a2;
    }

    String getCnonce() {
        return this.cnonce;
    }

    @Override // org.apache.http.auth.AuthScheme
    public String getSchemeName() {
        return "digest";
    }

    @Override // org.apache.http.auth.AuthScheme
    public boolean isComplete() {
        if ("true".equalsIgnoreCase(getParameter("stale")) == false) goto L7;
        return false;
    L7:
        return this.complete;
    }

    @Override // org.apache.http.auth.AuthScheme
    public boolean isConnectionBased() {
        return false;
    }

    public void overrideParamter(String r3, String r4) {
        getParameters().put(r3, r4);
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase, org.apache.http.auth.AuthScheme
    public void processChallenge(Header r3) throws MalformedChallengeException {
        super.processChallenge(r3);
        if (getParameter("realm") == null) goto L11;
        if (getParameter("nonce") == null) goto L9;
        this.complete = true;
        return;
    L9:
        throw new MalformedChallengeException("missing nonce in challenge");
    L11:
        throw new MalformedChallengeException("missing realm in challenge");
    }
}
