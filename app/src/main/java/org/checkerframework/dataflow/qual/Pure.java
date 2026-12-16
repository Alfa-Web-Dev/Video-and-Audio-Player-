package org.checkerframework.dataflow.qual;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets/audience_network/classes.dex
  classes7.dex
 */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface Pure {

    public static final enum Kind extends Enum<Kind> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Kind f97513a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Kind f97514b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Kind[] f97515c = null;

        static {
            f97513a = new Kind("SIDE_EFFECT_FREE", 0);
            f97514b = new Kind("DETERMINISTIC", 1);
            f97515c = d();
        }

        private Kind(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Kind[] d() {
            return new Kind[]{f97513a, f97514b};
        }

        public static Kind valueOf(String r3) {
            return (Kind) Enum.valueOf(Kind.class, r3);
        }

        public static Kind[] values() {
            return (Kind[]) f97515c.clone();
        }
    }
}
