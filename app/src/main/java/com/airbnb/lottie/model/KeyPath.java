package com.airbnb.lottie.model;

import androidx.webkit.ProxyConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPath {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KeyPath f22821c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f22822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private KeyPathElement f22823b;

    static {
        f22821c = new KeyPath(new String[]{"COMPOSITION"});
    }

    public KeyPath(String... r3) {
        this.f22822a = Arrays.asList(r3);
    }

    private boolean b() {
        List r3 = this.f22822a;
        return ((String) r3.get(r3.size() - 1)).equals("**");
    }

    private boolean f(String r3) {
        return "__container".equals(r3);
    }

    public KeyPath a(String r3) {
        KeyPath r4 = new KeyPath(this);
        r4.f22822a.add(r3);
        return r4;
    }

    public boolean c(String r6, int r7) {
        if (r7 < this.f22822a.size()) goto L6;
        return false;
    L6:
        if (r7 != (this.f22822a.size() - 1)) goto L8;
        boolean r3 = true;
    L9:
        String r4 = (String) this.f22822a.get(r7);
        if (r4.equals("**") == false) goto L12;
        if (r3 == false) goto L28;
    L38:
        if (r3 == false) goto L40;
        return true;
    L40:
        int r8 = r7 + 1;
        if (r8 >= (this.f22822a.size() - 1)) goto L44;
        return false;
    L44:
        return ((String) this.f22822a.get(r8)).equals(r6);
    L28:
        if (((String) this.f22822a.get(r7 + 1)).equals(r6) == false) goto L38;
        if (r7 != (this.f22822a.size() - 2)) goto L32;
    L37:
        return true;
    L32:
        if (r7 == (this.f22822a.size() - 3)) goto L34;
    L36:
        return false;
    L34:
        if (b() == false) goto L36;
    L12:
        if (r4.equals(r6) == false) goto L14;
    L17:
        boolean r9 = true;
    L18:
        if (r3 == false) goto L20;
    L23:
        if (r9 == false) goto L25;
        return true;
    L25:
        return false;
    L20:
        if (r7 != (this.f22822a.size() - 2)) goto L25;
        if (b() == false) goto L25;
    L14:
        if (r4.equals(ProxyConfig.MATCH_ALL_SCHEMES) == true) goto L17;
        r9 = false;
        goto L18
    L8:
        r3 = false;
        goto L9
    }

    public KeyPathElement d() {
        return this.f22823b;
    }

    public int e(String r4, int r5) {
        if (f(r4) == false) goto L6;
        return 0;
    L6:
        if (((String) this.f22822a.get(r5)).equals("**") == true) goto L9;
        return 1;
    L9:
        if (r5 != (this.f22822a.size() - 1)) goto L12;
        return 0;
    L12:
        if (((String) this.f22822a.get(r5 + 1)).equals(r4) == false) goto L15;
        return 2;
    L15:
        return 0;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L19;
        KeyPath r6 = (KeyPath) r5;
        if (this.f22822a.equals(r6.f22822a) == true) goto L13;
        return false;
    L13:
        KeyPathElement r3 = this.f22823b;
        KeyPathElement r7 = r6.f22823b;
        if (r3 != null) goto L16;
        if (r7 != null) goto L19;
        return true;
    L16:
        return r3.equals(r7);
    }

    public boolean g(String r4, int r5) {
        if (f(r4) == false) goto L6;
        return true;
    L6:
        if (r5 < this.f22822a.size()) goto L9;
        return false;
    L9:
        if (((String) this.f22822a.get(r5)).equals(r4) == false) goto L11;
    L16:
        return true;
    L11:
        if (((String) this.f22822a.get(r5)).equals("**") == true) goto L16;
        if (((String) this.f22822a.get(r5)).equals(ProxyConfig.MATCH_ALL_SCHEMES) == true) goto L16;
        return false;
    }

    public boolean h(String r3, int r4) {
        if ("__container".equals(r3) == false) goto L6;
        return true;
    L6:
        if (r4 >= (this.f22822a.size() - 1)) goto L8;
    L12:
        return true;
    L8:
        if (((String) this.f22822a.get(r4)).equals("**") == true) goto L12;
        return false;
    }

    public int hashCode() {
        int r3 = this.f22822a.hashCode() * 31;
        KeyPathElement r4 = this.f22823b;
        if (r4 == null) goto L5;
        int r5 = r4.hashCode();
    L7:
        return r3 + r5;
    L5:
        r5 = 0;
        goto L7
    }

    public KeyPath i(KeyPathElement r3) {
        KeyPath r4 = new KeyPath(this);
        r4.f22823b = r3;
        return r4;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("KeyPath{keys=");
        r3.append(this.f22822a);
        r3.append(",resolved=");
        if (this.f22823b == null) goto L5;
        boolean r4 = true;
    L6:
        r3.append(r4);
        r3.append('}');
        return r3.toString();
    L5:
        r4 = false;
        goto L6
    }

    private KeyPath(KeyPath r3) {
        this.f22822a = new ArrayList(r3.f22822a);
        this.f22823b = r3.f22823b;
    }
}
