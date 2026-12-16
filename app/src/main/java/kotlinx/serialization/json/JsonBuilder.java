package kotlinx.serialization.json;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\"\u0010\u0017\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\"\u0010\u0019\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\"\u0010\u001d\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\n\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u000eR(\u0010&\u001a\u00020\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\u001f\u0012\u0004\b$\u0010%\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010)\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\n\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010\u000eR\"\u0010,\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R(\u00104\u001a\u00020-8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010.\u0012\u0004\b3\u0010%\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00108\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\n\u001a\u0004\b6\u0010\f\"\u0004\b7\u0010\u000eR*\u0010A\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b:\u0010;\u0012\u0004\b@\u0010%\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R(\u0010F\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bB\u0010\n\u0012\u0004\bE\u0010%\u001a\u0004\bC\u0010\f\"\u0004\bD\u0010\u000eR(\u0010K\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bG\u0010\n\u0012\u0004\bJ\u0010%\u001a\u0004\bH\u0010\f\"\u0004\bI\u0010\u000eR(\u0010P\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bL\u0010\n\u0012\u0004\bO\u0010%\u001a\u0004\bM\u0010\f\"\u0004\bN\u0010\u000eR\"\u0010S\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010\n\u001a\u0004\bR\u0010\f\"\u0004\b\u0014\u0010\u000eR\"\u0010V\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010\n\u001a\u0004\bU\u0010\f\"\u0004\b\u0018\u0010\u000eR\"\u0010Y\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010\n\u001a\u0004\bX\u0010\f\"\u0004\b5\u0010\u000eR\"\u0010`\u001a\u00020Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b\u0010\u0010]\"\u0004\b^\u0010_¨\u0006a"}, d2 = {"Lkotlinx/serialization/json/JsonBuilder;", "", "Lkotlinx/serialization/json/Json;", "json", "<init>", "(Lkotlinx/serialization/json/Json;)V", "Lkotlinx/serialization/json/JsonConfiguration;", "a", "()Lkotlinx/serialization/json/JsonConfiguration;", "", "Z", "getEncodeDefaults", "()Z", "e", "(Z)V", "encodeDefaults", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getExplicitNulls", "f", "explicitNulls", "c", "getIgnoreUnknownKeys", "g", "ignoreUnknownKeys", "d", "isLenient", CmcdData.STREAMING_FORMAT_HLS, "getPrettyPrint", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "prettyPrint", "", "Ljava/lang/String;", "getPrettyPrintIndent", "()Ljava/lang/String;", "setPrettyPrintIndent", "(Ljava/lang/String;)V", "getPrettyPrintIndent$annotations", "()V", "prettyPrintIndent", "getCoerceInputValues", "setCoerceInputValues", "coerceInputValues", "getClassDiscriminator", "setClassDiscriminator", "classDiscriminator", "Lkotlinx/serialization/json/ClassDiscriminatorMode;", "Lkotlinx/serialization/json/ClassDiscriminatorMode;", "getClassDiscriminatorMode", "()Lkotlinx/serialization/json/ClassDiscriminatorMode;", "setClassDiscriminatorMode", "(Lkotlinx/serialization/json/ClassDiscriminatorMode;)V", "getClassDiscriminatorMode$annotations", "classDiscriminatorMode", "j", "getUseAlternativeNames", "setUseAlternativeNames", "useAlternativeNames", "Lkotlinx/serialization/json/JsonNamingStrategy;", CampaignEx.JSON_KEY_AD_K, "Lkotlinx/serialization/json/JsonNamingStrategy;", "getNamingStrategy", "()Lkotlinx/serialization/json/JsonNamingStrategy;", "setNamingStrategy", "(Lkotlinx/serialization/json/JsonNamingStrategy;)V", "getNamingStrategy$annotations", "namingStrategy", CmcdData.STREAM_TYPE_LIVE, "getDecodeEnumsCaseInsensitive", "setDecodeEnumsCaseInsensitive", "getDecodeEnumsCaseInsensitive$annotations", "decodeEnumsCaseInsensitive", CmcdData.OBJECT_TYPE_MANIFEST, "getAllowTrailingComma", "setAllowTrailingComma", "getAllowTrailingComma$annotations", "allowTrailingComma", "n", "getAllowComments", "setAllowComments", "getAllowComments$annotations", "allowComments", "o", "getAllowSpecialFloatingPointValues", "allowSpecialFloatingPointValues", "p", "getAllowStructuredMapKeys", "allowStructuredMapKeys", CampaignEx.JSON_KEY_AD_Q, "getUseArrayPolymorphism", "useArrayPolymorphism", "Lkotlinx/serialization/modules/SerializersModule;", "r", "Lkotlinx/serialization/modules/SerializersModule;", "()Lkotlinx/serialization/modules/SerializersModule;", "setSerializersModule", "(Lkotlinx/serialization/modules/SerializersModule;)V", "serializersModule", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class JsonBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f93175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f93176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f93177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f93178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f93179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f93180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f93181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f93182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ClassDiscriminatorMode f93183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f93184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private JsonNamingStrategy f93185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f93186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f93187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f93188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f93189o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f93190p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f93191q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SerializersModule f93192r;

    public JsonBuilder(Json r3) {
        Intrinsics.h(r3, "json");
        this.f93175a = r3.d().i();
        this.f93176b = r3.d().j();
        this.f93177c = r3.d().k();
        this.f93178d = r3.d().q();
        this.f93179e = r3.d().m();
        this.f93180f = r3.d().n();
        this.f93181g = r3.d().g();
        this.f93182h = r3.d().e();
        this.f93183i = r3.d().f();
        this.f93184j = r3.d().o();
        this.f93185k = r3.d().l();
        this.f93186l = r3.d().h();
        this.f93187m = r3.d().d();
        this.f93188n = r3.d().a();
        this.f93189o = r3.d().b();
        this.f93190p = r3.d().c();
        this.f93191q = r3.d().p();
        this.f93192r = r3.getSerializersModule();
    }

    public final JsonConfiguration a() {
        if (this.f93191q == false) goto L14;
        if (Intrinsics.c(this.f93182h, "type") == false) goto L12;
        if (this.f93183i == ClassDiscriminatorMode.f93157c) goto L14;
        throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
    L12:
        throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
    L14:
        if (this.f93179e == true) goto L21;
        if (Intrinsics.c(this.f93180f, "    ") == true) goto L38;
        throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
    L38:
        return new JsonConfiguration(this.f93175a, this.f93177c, this.f93178d, this.f93190p, this.f93179e, this.f93176b, this.f93180f, this.f93181g, this.f93191q, this.f93182h, this.f93189o, this.f93184j, this.f93185k, this.f93186l, this.f93187m, this.f93188n, this.f93183i);
    L21:
        if (Intrinsics.c(this.f93180f, "    ") == true) goto L38;
        String r3 = this.f93180f;
        int r4 = 0;
    L24:
        if (r4 >= r3.length()) goto L38;
        char r5 = r3.charAt(r4);
        if (r5 == ' ') goto L36;
        if (r5 == '\t') goto L36;
        if (r5 == '\r') goto L36;
        if (r5 == '\n') goto L36;
        throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.f93180f).toString());
    L36:
        r4 = r4 + 1;
        goto L24
    }

    public final SerializersModule b() {
        return this.f93192r;
    }

    public final void c(boolean r3) {
        this.f93189o = r3;
    }

    public final void d(boolean r3) {
        this.f93190p = r3;
    }

    public final void e(boolean r3) {
        this.f93175a = r3;
    }

    public final void f(boolean r3) {
        this.f93176b = r3;
    }

    public final void g(boolean r3) {
        this.f93177c = r3;
    }

    public final void h(boolean r3) {
        this.f93178d = r3;
    }

    public final void i(boolean r3) {
        this.f93179e = r3;
    }

    public final void j(boolean r3) {
        this.f93191q = r3;
    }
}
