package retrofit2.converter.scalars;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class ScalarsConverterFactory extends Converter.Factory {
    private ScalarsConverterFactory() {
    }

    public static ScalarsConverterFactory f() {
        return new ScalarsConverterFactory();
    }

    @Override // retrofit2.Converter.Factory
    public Converter c(Type r3, Annotation[] r4, Annotation[] r5, Retrofit r6) {
        if (r3 == String.class) goto L40;
        if (r3 == Boolean.TYPE) goto L40;
        if (r3 == Boolean.class) goto L40;
        if (r3 == Byte.TYPE) goto L40;
        if (r3 == Byte.class) goto L40;
        if (r3 == Character.TYPE) goto L40;
        if (r3 == Character.class) goto L40;
        if (r3 == Double.TYPE) goto L40;
        if (r3 == Double.class) goto L40;
        if (r3 == Float.TYPE) goto L40;
        if (r3 == Float.class) goto L40;
        if (r3 == Integer.TYPE) goto L40;
        if (r3 == Integer.class) goto L40;
        if (r3 == Long.TYPE) goto L40;
        if (r3 == Long.class) goto L40;
        if (r3 == Short.TYPE) goto L40;
        if (r3 == Short.class) goto L40;
        return null;
    L40:
        return ScalarRequestBodyConverter.f100100a;
    }

    @Override // retrofit2.Converter.Factory
    public Converter d(Type r3, Annotation[] r4, Retrofit r5) {
        if (r3 != String.class) goto L7;
        return ScalarResponseBodyConverters.StringResponseBodyConverter.f100110a;
    L7:
        if (r3 == Boolean.class) goto L63;
        if (r3 == Boolean.TYPE) goto L63;
        if (r3 == Byte.class) goto L61;
        if (r3 == Byte.TYPE) goto L61;
        if (r3 == Character.class) goto L59;
        if (r3 == Character.TYPE) goto L59;
        if (r3 == Double.class) goto L57;
        if (r3 == Double.TYPE) goto L57;
        if (r3 == Float.class) goto L55;
        if (r3 == Float.TYPE) goto L55;
        if (r3 == Integer.class) goto L53;
        if (r3 == Integer.TYPE) goto L53;
        if (r3 == Long.class) goto L51;
        if (r3 == Long.TYPE) goto L51;
        if (r3 == Short.class) goto L49;
        if (r3 == Short.TYPE) goto L49;
        return null;
    L49:
        return ScalarResponseBodyConverters.ShortResponseBodyConverter.f100109a;
    L51:
        return ScalarResponseBodyConverters.LongResponseBodyConverter.f100108a;
    L53:
        return ScalarResponseBodyConverters.IntegerResponseBodyConverter.f100107a;
    L55:
        return ScalarResponseBodyConverters.FloatResponseBodyConverter.f100106a;
    L57:
        return ScalarResponseBodyConverters.DoubleResponseBodyConverter.f100105a;
    L59:
        return ScalarResponseBodyConverters.CharacterResponseBodyConverter.f100104a;
    L61:
        return ScalarResponseBodyConverters.ByteResponseBodyConverter.f100103a;
    L63:
        return ScalarResponseBodyConverters.BooleanResponseBodyConverter.f100102a;
    }
}
