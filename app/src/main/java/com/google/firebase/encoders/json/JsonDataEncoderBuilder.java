package com.google.firebase.encoders.json;

import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class JsonDataEncoderBuilder implements EncoderConfig<JsonDataEncoderBuilder> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ObjectEncoder f43805e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ValueEncoder f43806f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ValueEncoder f43807g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final TimestampEncoder f43808h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f43809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f43810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectEncoder f43811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f43812d;

    private static final class TimestampEncoder implements ValueEncoder<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f43814a = null;

        static {
            SimpleDateFormat r3 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f43814a = r3;
            r3.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private TimestampEncoder() {
        }

        public void a(Date r3, ValueEncoderContext r4) {
            r4.add(f43814a.format(r3));
        }

        @Override // com.google.firebase.encoders.ValueEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((Date) r3, (ValueEncoderContext) r4);
        }

        /* synthetic */ TimestampEncoder(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        f43805e = new a();
        f43806f = new b();
        f43807g = new c();
        f43808h = new TimestampEncoder(null);
    }

    public JsonDataEncoderBuilder() {
        this.f43809a = new HashMap();
        this.f43810b = new HashMap();
        this.f43811c = f43805e;
        this.f43812d = false;
        l(String.class, f43806f);
        l(Boolean.class, f43807g);
        l(Date.class, f43808h);
    }

    public static /* synthetic */ void a(Boolean r3, ValueEncoderContext r4) {
        r4.add(r3.booleanValue());
    }

    public static /* synthetic */ void b(Object r3, ObjectEncoderContext r4) {
        throw new EncodingException("Couldn't find encoder for type " + r3.getClass().getCanonicalName());
    }

    public static /* synthetic */ void c(String r3, ValueEncoderContext r4) {
        r4.add(r3);
    }

    static /* synthetic */ Map d(JsonDataEncoderBuilder r3) {
        return r3.f43809a;
    }

    static /* synthetic */ Map e(JsonDataEncoderBuilder r3) {
        return r3.f43810b;
    }

    static /* synthetic */ ObjectEncoder f(JsonDataEncoderBuilder r3) {
        return r3.f43811c;
    }

    static /* synthetic */ boolean g(JsonDataEncoderBuilder r3) {
        return r3.f43812d;
    }

    public DataEncoder h() {
        return new AnonymousClass1(this);
    }

    public JsonDataEncoderBuilder i(Configurator r3) {
        r3.configure(this);
        return this;
    }

    public JsonDataEncoderBuilder j(boolean r3) {
        this.f43812d = r3;
        return this;
    }

    public JsonDataEncoderBuilder k(Class r3, ObjectEncoder r4) {
        this.f43809a.put(r3, r4);
        this.f43810b.remove(r3);
        return this;
    }

    public JsonDataEncoderBuilder l(Class r3, ValueEncoder r4) {
        this.f43810b.put(r3, r4);
        this.f43809a.remove(r3);
        return this;
    }

    @Override // com.google.firebase.encoders.config.EncoderConfig
    public /* bridge */ /* synthetic */ EncoderConfig registerEncoder(Class r3, ObjectEncoder r4) {
        return k(r3, r4);
    }
}
