package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
abstract class LineBuffer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f37645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f37646b;

    LineBuffer() {
        this.f37645a = new StringBuilder();
    }

    private boolean c(boolean r3) {
        if (this.f37646b == false) goto L7;
        if (r3 == false) goto L6;
        String r4 = "\r\n";
    L10:
        d(this.f37645a.toString(), r4);
        this.f37645a = new StringBuilder();
        this.f37646b = false;
        return r3;
    L6:
        r4 = "\r";
        goto L10
    L7:
        if (r3 == false) goto L9;
        r4 = "\n";
        goto L10
    L9:
        r4 = "";
        goto L10
    }

    protected void a(char[] r7, int r8, int r9) {
        if (this.f37646b == false) goto L12;
        if (r9 <= 0) goto L12;
        if (r7[r8] != '\n') goto L8;
        boolean r3 = true;
    L10:
        if (c(r3) == false) goto L12;
        int r4 = r8 + 1;
    L13:
        int r10 = r8 + r9;
        int r11 = r4;
    L14:
        if (r4 >= r10) goto L32;
        char r5 = r7[r4];
        if (r5 != '\n') goto L18;
        this.f37645a.append(r7, r11, r4 - r11);
        c(true);
    L29:
        r11 = r4 + 1;
    L31:
        r4 = r4 + 1;
        goto L14
    L18:
        if (r5 != '\r') goto L31;
        this.f37645a.append(r7, r11, r4 - r11);
        this.f37646b = true;
        int r12 = r4 + 1;
        if (r12 >= r10) goto L29;
        if (r7[r12] != '\n') goto L25;
        boolean r6 = true;
    L27:
        if (c(r6) == false) goto L29;
        r4 = r12;
        goto L29
    L25:
        r6 = false;
        goto L27
    L32:
        this.f37645a.append(r7, r11, r10 - r11);
        return;
    L8:
        r3 = false;
    L12:
        r4 = r8;
        goto L13
    }

    protected void b() {
        if (this.f37646b == false) goto L5;
    L8:
        c(false);
        return;
    L5:
        if (this.f37645a.length() > 0) goto L8;
    }

    protected abstract void d(String r3, String r4);
}
