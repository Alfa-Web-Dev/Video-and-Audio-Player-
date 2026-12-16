package org.jetbrains.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX WARN: Method from annotation default annotation not found: capitalization */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE, ElementType.TYPE, ElementType.PACKAGE})
@Documented
@Retention(RetentionPolicy.CLASS)
public @interface Nls {

    public static final enum Capitalization extends Enum<Capitalization> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Capitalization f98959a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Capitalization f98960b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Capitalization f98961c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Capitalization[] f98962d = null;

        static {
            Capitalization r3 = new Capitalization("NotSpecified", 0);
            f98959a = r3;
            Capitalization r4 = new Capitalization("Title", 1);
            f98960b = r4;
            Capitalization r5 = new Capitalization("Sentence", 2);
            f98961c = r5;
            f98962d = new Capitalization[]{r3, r4, r5};
        }

        private Capitalization(String r3, int r4) {
            super(r3, r4);
        }

        public static Capitalization valueOf(String r3) {
            return (Capitalization) Enum.valueOf(Capitalization.class, r3);
        }

        public static Capitalization[] values() {
            return (Capitalization[]) f98962d.clone();
        }
    }
}
