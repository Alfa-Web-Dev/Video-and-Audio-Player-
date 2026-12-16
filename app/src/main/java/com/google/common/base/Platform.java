package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.Locale;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Platform {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f35748a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PatternCompiler f35749b = null;

    /* JADX INFO: renamed from: com.google.common.base.Platform$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class JdkPatternCompiler implements PatternCompiler {
        private JdkPatternCompiler() {
        }

        @Override // com.google.common.base.PatternCompiler
        public CommonPattern a(String r3) {
            return new JdkPattern(Pattern.compile(r3));
        }

        /* synthetic */ JdkPatternCompiler(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        f35748a = Logger.getLogger(Platform.class.getName());
        f35749b = d();
    }

    static CommonPattern a(String r3) {
        Preconditions.t(r3);
        return f35749b.a(r3);
    }

    static String b(String r3) {
        if (f(r3) == false) goto L6;
        return null;
    L6:
        return r3;
    }

    static String c(double r3) {
        return String.format(Locale.ROOT, "%.4g", new Object[]{Double.valueOf(r3)});
    }

    private static PatternCompiler d() {
        return new JdkPatternCompiler(null);
    }

    static String e(String r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3;
    }

    static boolean f(String r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.isEmpty() == true) goto L10;
        return false;
    L10:
        return true;
    }
}
