package retrofit2.converter.scalars;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes8.dex */
final class ScalarRequestBodyConverter<T> implements Converter<T, RequestBody> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ScalarRequestBodyConverter f100100a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final MediaType f100101b = null;

    static {
        f100100a = new ScalarRequestBodyConverter();
        f100101b = MediaType.e("text/plain; charset=UTF-8");
    }

    private ScalarRequestBodyConverter() {
    }

    public RequestBody a(Object r3) {
        return RequestBody.create(f100101b, String.valueOf(r3));
    }

    @Override // retrofit2.Converter
    public /* bridge */ /* synthetic */ Object convert(Object r3) {
        return a(r3);
    }
}
