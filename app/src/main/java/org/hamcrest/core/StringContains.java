package org.hamcrest.core;

/* JADX INFO: loaded from: classes7.dex */
public class StringContains extends SubstringMatcher {
    @Override // org.hamcrest.core.SubstringMatcher
    protected boolean h(String r3) {
        if (r3.indexOf(this.f98730c) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.hamcrest.core.SubstringMatcher
    protected String j() {
        return "containing";
    }
}
