package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes8.dex */
@IgnoreJRERequirement
final class OptionalConverterFactory extends Converter.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Converter.Factory f99956a = null;

    @IgnoreJRERequirement
    static final class OptionalConverter<T> implements Converter<ResponseBody, Optional<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Converter f99957a;

        OptionalConverter(Converter r3) {
            this.f99957a = r3;
        }

        public Optional a(ResponseBody r3) {
            return Optional.ofNullable(this.f99957a.convert(r3));
        }

        @Override // retrofit2.Converter
        public /* bridge */ /* synthetic */ Object convert(Object r3) {
            return a((ResponseBody) r3);
        }
    }

    static {
        f99956a = new OptionalConverterFactory();
    }

    OptionalConverterFactory() {
    }

    @Override // retrofit2.Converter.Factory
    public Converter d(Type r3, Annotation[] r4, Retrofit r5) {
        if (Converter.Factory.b(r3) == Optional.class) goto L7;
        return null;
    L7:
        return new OptionalConverter(r5.h(Converter.Factory.a(0, (ParameterizedType) r3), r4));
    }
}
