package org.hamcrest.core;

import java.util.regex.Pattern;
import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public class DescribedAs<T> extends BaseMatcher<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f98716d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f98717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matcher f98718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f98719c;

    static {
        f98716d = Pattern.compile("%([0-9]+)");
    }

    @Override // org.hamcrest.SelfDescribing
    public void a(Description r5) {
        java.util.regex.Matcher r3 = f98716d.matcher(this.f98717a);
        int r4 = 0;
    L4:
        if (r3.find() == false) goto L7;
        r5.b(this.f98717a.substring(r4, r3.start()));
        r5.c(this.f98719c[Integer.parseInt(r3.group(1))]);
        r4 = r3.end();
        goto L4
    L7:
        if (r4 >= this.f98717a.length()) goto L11;
        r5.b(this.f98717a.substring(r4));
        return;
    }

    @Override // org.hamcrest.BaseMatcher, org.hamcrest.Matcher
    public void b(Object r3, Description r4) {
        this.f98718b.b(r3, r4);
    }

    @Override // org.hamcrest.Matcher
    public boolean c(Object r3) {
        return this.f98718b.c(r3);
    }
}
