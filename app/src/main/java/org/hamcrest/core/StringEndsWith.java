package org.hamcrest.core;

/* JADX INFO: loaded from: classes7.dex */
public class StringEndsWith extends SubstringMatcher {
    @Override // org.hamcrest.core.SubstringMatcher
    protected boolean h(String r3) {
        return r3.endsWith(this.f98730c);
    }

    @Override // org.hamcrest.core.SubstringMatcher
    protected String j() {
        return "ending with";
    }
}
