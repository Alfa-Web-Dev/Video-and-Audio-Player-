package org.chromium.net.apihelpers;

import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class zzb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f97704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f97705b;

    zzb(String r3) {
        this.f97704a = r3;
        int r4 = r3.indexOf(59);
        if (r4 == (-1)) goto L5;
        int r5 = r4 + 1;
    L6:
        this.f97705b = r5;
        return;
    L5:
        r5 = r3.length();
        goto L6
    }

    private final char c() {
        if (b() == false) goto L7;
        return this.f97704a.charAt(this.f97705b);
    L7:
        throw new zza("End of header reached", this.f97705b);
    }

    private final String d() {
        int r3 = this.f97705b;
    L4:
        if (b() == false) goto L12;
        char r4 = c();
        if (r4 > 127) goto L12;
        if (Character.isLetterOrDigit(r4) == true) goto L11;
        if ("!#$%&'*+-.^_`|~".indexOf(r4) == (-1)) goto L12;
    L11:
        e();
    L12:
        int r5 = this.f97705b;
        if (r3 == r5) goto L17;
        return this.f97704a.substring(r3, r5);
    L17:
        throw new zza("Token not found at position " + r3 + ": [" + this.f97704a + ']', r3);
    }

    private final void e() {
        if (b() == false) goto L7;
        this.f97705b++;
        return;
    L7:
        throw new zza("End of header reached", this.f97705b);
    }

    private final void f() {
    L3:
        if (b() == false) goto L7;
        if (h(c()) == false) goto L10;
        e();
        goto L3
    L10:
        return;
    }

    private static boolean g(char r3) {
        if (h(r3) == false) goto L5;
        return true;
    L5:
        if (r3 >= '!') goto L7;
    L11:
        return false;
    L7:
        if (r3 > 255) goto L11;
        if (r3 == 127) goto L11;
        return true;
    }

    private static boolean h(char r3) {
        if (r3 != '\t') goto L5;
        return true;
    L5:
        if (r3 == ' ') goto L11;
        return false;
    L11:
        return true;
    }

    private static /* synthetic */ String i(zzb r3, byte r4, String r5) {
        return r5 + r3.f97705b + ": [" + r3.f97704a + ((char) r4);
    }

    final Map.Entry a() {
        f();
        String r3 = d();
        if (c() != '=') goto L48;
        e();
        if (c() != '\"') goto L37;
        int r4 = this.f97705b;
        if (c() != '\"') goto L36;
        e();
        StringBuilder r5 = new StringBuilder();
    L9:
        boolean r6 = false;
    L11:
        if (b() == false) goto L34;
        if (r6 == true) goto L15;
        if (c() == '\"') goto L21;
        if (c() == '\\') goto L24;
        char r8 = c();
        if (r8 == '\\') goto L32;
        if (r8 == '\"') goto L32;
        if (g(r8) == false) goto L32;
        r5.append(c());
        e();
    L32:
        throw new zza(i(this, (byte) 93, "Invalid character at "), this.f97705b);
    L24:
        e();
        r6 = true;
        goto L11
    L21:
        e();
        String r7 = r5.toString();
    L38:
        f();
        if (b() == false) goto L46;
        if (c() != ';') goto L44;
        e();
        goto L46
    L44:
        throw new zza(i(this, (byte) 93, "Invalid parameter format: expected ; at "), this.f97705b);
    L46:
        return new AbstractMap.SimpleEntry(r3, r7);
    L15:
        if (g(c()) == false) goto L18;
        r5.append(c());
        e();
        goto L9
    L18:
        throw new zza(i(this, (byte) 93, "Invalid character at "), this.f97705b);
    L34:
        throw new zza("Unterminated quoted string at " + r4 + ": [" + this.f97704a + ']', r4);
    L36:
        throw new zza(i(this, (byte) 93, "Not a quoted string: expected \" at "), this.f97705b);
    L37:
        r7 = d();
        goto L38
    L48:
        throw new zza(i(this, (byte) 93, "Invalid parameter format: expected = at "), this.f97705b);
    }

    final boolean b() {
        String r3 = this.f97704a;
        if (this.f97705b >= r3.length()) goto L6;
        return true;
    L6:
        return false;
    }
}
