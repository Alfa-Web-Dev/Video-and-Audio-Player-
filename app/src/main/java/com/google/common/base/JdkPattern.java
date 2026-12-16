package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class JdkPattern extends CommonPattern implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f35725a;

    private static final class JdkMatcher extends CommonMatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matcher f35726a;

        JdkMatcher(Matcher r3) {
            this.f35726a = (Matcher) Preconditions.t(r3);
        }

        @Override // com.google.common.base.CommonMatcher
        public int a() {
            return this.f35726a.end();
        }

        @Override // com.google.common.base.CommonMatcher
        public boolean b() {
            return this.f35726a.find();
        }

        @Override // com.google.common.base.CommonMatcher
        public boolean c(int r3) {
            return this.f35726a.find(r3);
        }

        @Override // com.google.common.base.CommonMatcher
        public boolean d() {
            return this.f35726a.matches();
        }

        @Override // com.google.common.base.CommonMatcher
        public int e() {
            return this.f35726a.start();
        }
    }

    JdkPattern(Pattern r3) {
        this.f35725a = (Pattern) Preconditions.t(r3);
    }

    @Override // com.google.common.base.CommonPattern
    public int d() {
        return this.f35725a.flags();
    }

    @Override // com.google.common.base.CommonPattern
    public CommonMatcher f(CharSequence r3) {
        return new JdkMatcher(this.f35725a.matcher(r3));
    }

    @Override // com.google.common.base.CommonPattern
    public String g() {
        return this.f35725a.pattern();
    }

    public String toString() {
        return this.f35725a.toString();
    }
}
