package com.google.j2objc.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes4.dex */
@Target({ElementType.LOCAL_VARIABLE})
@Retention(RetentionPolicy.SOURCE)
public @interface LoopTranslation {

    public static final enum LoopStyle extends Enum<LoopStyle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LoopStyle f45070a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final LoopStyle f45071b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ LoopStyle[] f45072c = null;

        static {
            LoopStyle r3 = new LoopStyle("JAVA_ITERATOR", 0);
            f45070a = r3;
            LoopStyle r4 = new LoopStyle("FAST_ENUMERATION", 1);
            f45071b = r4;
            f45072c = new LoopStyle[]{r3, r4};
        }

        private LoopStyle(String r3, int r4) {
            super(r3, r4);
        }

        public static LoopStyle valueOf(String r3) {
            return (LoopStyle) Enum.valueOf(LoopStyle.class, r3);
        }

        public static LoopStyle[] values() {
            return (LoopStyle[]) f45072c.clone();
        }
    }
}
