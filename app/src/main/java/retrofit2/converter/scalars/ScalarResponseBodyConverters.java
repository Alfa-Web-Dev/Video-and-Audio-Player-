package retrofit2.converter.scalars;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes8.dex */
final class ScalarResponseBodyConverters {

    static final class BooleanResponseBodyConverter implements Converter<ResponseBody, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final BooleanResponseBodyConverter f100102a = null;

        static {
            f100102a = new BooleanResponseBodyConverter();
        }

        BooleanResponseBodyConverter() {
        }

        public Boolean a(ResponseBody r3) {
            return Boolean.valueOf(r3.string());
        }

        @Override // retrofit2.Converter
        public /* bridge */ /* synthetic */ Object convert(Object r3) {
            return a((ResponseBody) r3);
        }
    }

    static final class ByteResponseBodyConverter implements Converter<ResponseBody, Byte> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ByteResponseBodyConverter f100103a = null;

        static {
            f100103a = new ByteResponseBodyConverter();
        }

        ByteResponseBodyConverter() {
        }

        public Byte a(ResponseBody r3) {
            return Byte.valueOf(r3.string());
        }

        @Override // retrofit2.Converter
        public /* bridge */ /* synthetic */ Object convert(Object r3) {
            return a((ResponseBody) r3);
        }
    }

    static final class CharacterResponseBodyConverter implements Converter<ResponseBody, Character> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CharacterResponseBodyConverter f100104a = null;

        static {
            f100104a = new CharacterResponseBodyConverter();
        }

        CharacterResponseBodyConverter() {
        }

        public Character a(ResponseBody r4) {
            String r5 = r4.string();
            if (r5.length() != 1) goto L7;
            return Character.valueOf(r5.charAt(0));
        L7:
            throw new IOException("Expected body of length 1 for Character conversion but was " + r5.length());
        }

        @Override // retrofit2.Converter
        public /* bridge */ /* synthetic */ Object convert(Object r3) {
            return a((ResponseBody) r3);
        }
    }

    static final class DoubleResponseBodyConverter implements Converter<ResponseBody, Double> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final DoubleResponseBodyConverter f100105a = null;

        static {
            f100105a = new DoubleResponseBodyConverter();
        }

        DoubleResponseBodyConverter() {
        }

        public Double a(ResponseBody r3) {
            return Double.valueOf(r3.string());
        }

        @Override // retrofit2.Converter
        public /* bridge */ /* synthetic */ Object convert(Object r3) {
            return a((ResponseBody) r3);
        }
    }

    static final class FloatResponseBodyConverter implements Converter<ResponseBody, Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final FloatResponseBodyConverter f100106a = null;

        static {
            f100106a = new FloatResponseBodyConverter();
        }

        FloatResponseBodyConverter() {
        }

        public Float a(ResponseBody r3) {
            return Float.valueOf(r3.string());
        }

        @Override // retrofit2.Converter
        public /* bridge */ /* synthetic */ Object convert(Object r3) {
            return a((ResponseBody) r3);
        }
    }

    static final class IntegerResponseBodyConverter implements Converter<ResponseBody, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final IntegerResponseBodyConverter f100107a = null;

        static {
            f100107a = new IntegerResponseBodyConverter();
        }

        IntegerResponseBodyConverter() {
        }

        public Integer a(ResponseBody r3) {
            return Integer.valueOf(r3.string());
        }

        @Override // retrofit2.Converter
        public /* bridge */ /* synthetic */ Object convert(Object r3) {
            return a((ResponseBody) r3);
        }
    }

    static final class LongResponseBodyConverter implements Converter<ResponseBody, Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final LongResponseBodyConverter f100108a = null;

        static {
            f100108a = new LongResponseBodyConverter();
        }

        LongResponseBodyConverter() {
        }

        public Long a(ResponseBody r3) {
            return Long.valueOf(r3.string());
        }

        @Override // retrofit2.Converter
        public /* bridge */ /* synthetic */ Object convert(Object r3) {
            return a((ResponseBody) r3);
        }
    }

    static final class ShortResponseBodyConverter implements Converter<ResponseBody, Short> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ShortResponseBodyConverter f100109a = null;

        static {
            f100109a = new ShortResponseBodyConverter();
        }

        ShortResponseBodyConverter() {
        }

        public Short a(ResponseBody r3) {
            return Short.valueOf(r3.string());
        }

        @Override // retrofit2.Converter
        public /* bridge */ /* synthetic */ Object convert(Object r3) {
            return a((ResponseBody) r3);
        }
    }

    static final class StringResponseBodyConverter implements Converter<ResponseBody, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final StringResponseBodyConverter f100110a = null;

        static {
            f100110a = new StringResponseBodyConverter();
        }

        StringResponseBodyConverter() {
        }

        public String a(ResponseBody r3) {
            return r3.string();
        }

        @Override // retrofit2.Converter
        public /* bridge */ /* synthetic */ Object convert(Object r3) {
            return a((ResponseBody) r3);
        }
    }
}
