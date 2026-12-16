package org.hamcrest.core;

/* JADX INFO: loaded from: classes7.dex */
public class StringStartsWith extends SubstringMatcher {
    @Override // org.hamcrest.core.SubstringMatcher
    protected boolean h(String r3) {
        return r3.startsWith(this.f98730c);
    }

    @Override // org.hamcrest.core.SubstringMatcher
    protected String j() {
        return "starting with";
    }
}
