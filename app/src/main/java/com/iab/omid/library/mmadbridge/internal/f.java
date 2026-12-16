package com.iab.omid.library.mmadbridge.internal;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f45793b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<e> f45794a;

    static {
        f45793b = Pattern.compile("^[a-zA-Z0-9 ]+$");
    }

    public f() {
        this.f45794a = new ArrayList();
    }

    private e b(View r4) {
        Iterator<e> r3 = this.f45794a.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        e r5 = r3.next();
        if (r5.c().get() != r4) goto L4;
        return r5;
    L8:
        return null;
    }

    public List<e> a() {
        return this.f45794a;
    }

    public void c(View r3) {
        a(r3);
        e r4 = b(r3);
        if (r4 == null) goto L6;
        this.f45794a.remove(r4);
        return;
    }

    private void a(View r3) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("FriendlyObstruction is null");
    }

    public void b() {
        this.f45794a.clear();
    }

    public void a(View r3, FriendlyObstructionPurpose r4, @Nullable String r5) {
        a(r3);
        a(r5);
        if (b(r3) != null) goto L6;
        this.f45794a.add(new e(r3, r4, r5));
        return;
    }

    private void a(String r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() > 50) goto L11;
        if (f45793b.matcher(r3).matches() == false) goto L9;
        return;
    L9:
        throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
    L11:
        throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
    }
}
