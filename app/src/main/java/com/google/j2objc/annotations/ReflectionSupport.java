package com.google.j2objc.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes4.dex */
@Target({ElementType.TYPE, ElementType.PACKAGE})
@Documented
@Retention(RetentionPolicy.CLASS)
public @interface ReflectionSupport {

    public static final enum Level extends Enum<Level> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Level f45073a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Level f45074b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Level[] f45075c = null;

        static {
            Level r3 = new Level("NATIVE_ONLY", 0);
            f45073a = r3;
            Level r4 = new Level("FULL", 1);
            f45074b = r4;
            f45075c = new Level[]{r3, r4};
        }

        private Level(String r3, int r4) {
            super(r3, r4);
        }

        public static Level valueOf(String r3) {
            return (Level) Enum.valueOf(Level.class, r3);
        }

        public static Level[] values() {
            return (Level[]) f45075c.clone();
        }
    }
}
