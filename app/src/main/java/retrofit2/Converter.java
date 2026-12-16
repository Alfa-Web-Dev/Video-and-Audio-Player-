package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes8.dex */
public interface Converter<F, T> {

    public static abstract class Factory {
        public Factory() {
        }

        protected static Type a(int r3, ParameterizedType r4) {
            return Utils.g(r3, r4);
        }

        protected static Class b(Type r3) {
            return Utils.h(r3);
        }

        public Converter c(Type r3, Annotation[] r4, Annotation[] r5, Retrofit r6) {
            return null;
        }

        public Converter d(Type r3, Annotation[] r4, Retrofit r5) {
            return null;
        }

        public Converter e(Type r3, Annotation[] r4, Retrofit r5) {
            return null;
        }
    }

    Object convert(Object r3);
}
