package com.google.android.datatransport.cct;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EncodedDestination;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class CCTDestination implements EncodedDestination {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f32817c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f32818d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f32819e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f32820f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CCTDestination f32821g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final CCTDestination f32822h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32824b;

    static {
        String r3 = StringMerger.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f32817c = r3;
        String r4 = StringMerger.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f32818d = r4;
        String r5 = StringMerger.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f32819e = r5;
        f32820f = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Encoding[]{Encoding.b("proto"), Encoding.b("json")})));
        f32821g = new CCTDestination(r3, null);
        f32822h = new CCTDestination(r4, r5);
    }

    public CCTDestination(String r3, String r4) {
        this.f32823a = r3;
        this.f32824b = r4;
    }

    public static CCTDestination c(byte[] r3) {
        String r4 = new String(r3, Charset.forName("UTF-8"));
        if (r4.startsWith("1$") == false) goto L18;
        String[] r5 = r4.substring(2).split(Pattern.quote("\\"), 2);
        if (r5.length != 2) goto L16;
        String r6 = r5[0];
        if (r6.isEmpty() == true) goto L14;
        String r7 = r5[1];
        if (r7.isEmpty() == false) goto L12;
        r7 = null;
    L12:
        return new CCTDestination(r6, r7);
    L14:
        throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
    L16:
        throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
    L18:
        throw new IllegalArgumentException("Version marker missing from extras");
    }

    @Override // com.google.android.datatransport.runtime.EncodedDestination
    public Set a() {
        return f32820f;
    }

    public byte[] b() {
        String r3 = this.f32824b;
        if (r3 == null) goto L5;
    L8:
        String r4 = this.f32823a;
        if (r3 != null) goto L12;
        r3 = "";
    L12:
        return String.format("%s%s%s%s", new Object[]{"1$", r4, "\\", r3}).getBytes(Charset.forName("UTF-8"));
    L5:
        if (this.f32823a != null) goto L8;
        return null;
    }

    public String d() {
        return this.f32824b;
    }

    public String e() {
        return this.f32823a;
    }

    @Override // com.google.android.datatransport.runtime.Destination
    public byte[] getExtras() {
        return b();
    }

    @Override // com.google.android.datatransport.runtime.Destination
    public String getName() {
        return "cct";
    }
}
