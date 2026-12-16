package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34724a;

    public zzbs(Context r3) {
        this.f34724a = r3;
    }

    private static String b(Locale r3) {
        String r4 = r3.getLanguage();
        if (r3.getCountry().isEmpty() == false) goto L5;
        String r5 = "";
    L7:
        return String.valueOf(r4).concat(r5);
    L5:
        r5 = "_".concat(String.valueOf(r3.getCountry()));
        goto L7
    }

    public final List a() {
        LocaleList r3 = this.f34724a.getResources().getConfiguration().getLocales();
        ArrayList r4 = new ArrayList(r3.size());
        int r5 = 0;
    L4:
        if (r5 >= r3.size()) goto L6;
        r4.add(b(r3.get(r5)));
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }
}
