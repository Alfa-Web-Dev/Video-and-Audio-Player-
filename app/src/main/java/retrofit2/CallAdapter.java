package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes8.dex */
public interface CallAdapter<R, T> {

    public static abstract class Factory {
        public Factory() {
        }

        protected static Type b(int r3, ParameterizedType r4) {
            return Utils.g(r3, r4);
        }

        protected static Class c(Type r3) {
            return Utils.h(r3);
        }

        public abstract CallAdapter a(Type r3, Annotation[] r4, Retrofit r5);
    }

    Type a();

    Object b(Call r3);
}
