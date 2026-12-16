package io.ktor.http;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.webkit.ProxyConfig;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.loopj.android.http.AsyncHttpClient;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 !2\u00020\u0001:\b$%&'()*+B1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b#\u0010\"¨\u0006,"}, d2 = {"Lio/ktor/http/ContentType;", "Lio/ktor/http/HeaderValueWithParameters;", "", DataTypes.OBJ_CONTENT_TYPE, "contentSubtype", "existingContent", "", "Lio/ktor/http/HeaderValueParam;", "parameters", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "name", "value", "", "g", "(Ljava/lang/String;Ljava/lang/String;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)Lio/ktor/http/ContentType;", "j", "()Lio/ktor/http/ContentType;", "pattern", CmcdData.STREAMING_FORMAT_HLS, "(Lio/ktor/http/ContentType;)Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "e", "Application", "Audio", "Companion", "Image", "Message", "MultiPart", DataTypes.OBJ_TEXT, "Video", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ContentType extends HeaderValueWithParameters {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f83374f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ContentType f83375g = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f83376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f83377e;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bD\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010&\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b%\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u00102\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010;\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b:\u0010\bR\u0017\u0010>\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b=\u0010\bR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u0010\u0006\u001a\u0004\b@\u0010\bR\u0017\u0010D\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\bC\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\bF\u0010\b¨\u0006H"}, d2 = {"Lio/ktor/http/ContentType$Application;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getAtom", "Atom", "d", "getCbor", "Cbor", "e", "a", "Json", "f", "getHalJson", "HalJson", "g", "getJavaScript", "JavaScript", CmcdData.STREAMING_FORMAT_HLS, "OctetStream", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getFontWoff", "FontWoff", "j", "getRss", "Rss", CampaignEx.JSON_KEY_AD_K, "getXml", "Xml", CmcdData.STREAM_TYPE_LIVE, "getXml_Dtd", "Xml_Dtd", CmcdData.OBJECT_TYPE_MANIFEST, "getZip", "Zip", "n", "getGZip", "GZip", "o", "getFormUrlEncoded", "FormUrlEncoded", "p", "getPdf", "Pdf", CampaignEx.JSON_KEY_AD_Q, "getXlsx", "Xlsx", "r", "getDocx", "Docx", CmcdData.STREAMING_FORMAT_SS, "getPptx", "Pptx", "t", "getProtoBuf", "ProtoBuf", "u", "getWasm", "Wasm", "v", "getProblemJson", "ProblemJson", "w", "getProblemXml", "ProblemXml", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Application {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Application f83378a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ContentType f83379b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ContentType f83380c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ContentType f83381d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ContentType f83382e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ContentType f83383f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ContentType f83384g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final ContentType f83385h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final ContentType f83386i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final ContentType f83387j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final ContentType f83388k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final ContentType f83389l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final ContentType f83390m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final ContentType f83391n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final ContentType f83392o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final ContentType f83393p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final ContentType f83394q = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final ContentType f83395r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final ContentType f83396s = null;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final ContentType f83397t = null;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final ContentType f83398u = null;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final ContentType f83399v = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final ContentType f83400w = null;

        /* JADX WARN: Multi-variable type inference failed */
        static {
            f83378a = new Application();
            String r3 = "application";
            String r4 = ProxyConfig.MATCH_ALL_SCHEMES;
            List r5 = null;
            f83379b = new ContentType(r3, r4, r5, 4, null);
            String r6 = "application";
            String r7 = "atom+xml";
            List r8 = null;
            f83380c = new ContentType(r6, r7, r8, 4, null);
            String r9 = "application";
            String r10 = "cbor";
            List r11 = null;
            f83381d = new ContentType(r9, r10, r11, 4, null);
            String r12 = "application";
            String r13 = "json";
            List r14 = null;
            f83382e = new ContentType(r12, r13, r14, 4, null);
            String r15 = "application";
            String r16 = "hal+json";
            List r17 = null;
            f83383f = new ContentType(r15, r16, r17, 4, null);
            DefaultConstructorMarker r18 = null;
            String r19 = "application";
            String r20 = "javascript";
            List r21 = null;
            f83384g = new ContentType(r19, r20, r21, 4, r18);
            String r22 = "application";
            String r23 = "octet-stream";
            List r24 = null;
            f83385h = new ContentType(r22, r23, r24, 4, null);
            String r25 = "application";
            String r26 = "font-woff";
            List r27 = null;
            f83386i = new ContentType(r25, r26, r27, 4, null);
            String r28 = "application";
            String r29 = "rss+xml";
            List r30 = null;
            f83387j = new ContentType(r28, r29, r30, 4, null);
            String r31 = "application";
            String r32 = "xml";
            List r33 = null;
            f83388k = new ContentType(r31, r32, r33, 4, null);
            String r34 = "application";
            String r35 = "xml-dtd";
            List r36 = null;
            f83389l = new ContentType(r34, r35, r36, 4, 0 == true ? 1 : 0);
            String r37 = "application";
            String r38 = "zip";
            List r39 = null;
            f83390m = new ContentType(r37, r38, r39, 4, null);
            String r40 = "application";
            String r41 = AsyncHttpClient.ENCODING_GZIP;
            List r42 = null;
            f83391n = new ContentType(r40, r41, r42, 4, r18);
            String r43 = "application";
            String r44 = "x-www-form-urlencoded";
            List r45 = null;
            f83392o = new ContentType(r43, r44, r45, 4, null);
            String r46 = "application";
            String r47 = "pdf";
            List r48 = null;
            f83393p = new ContentType(r46, r47, r48, 4, null);
            String r49 = "application";
            String r50 = "vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            List r51 = null;
            f83394q = new ContentType(r49, r50, r51, 4, null);
            String r52 = "application";
            String r53 = "vnd.openxmlformats-officedocument.wordprocessingml.document";
            List r54 = null;
            f83395r = new ContentType(r52, r53, r54, 4, null);
            String r55 = "application";
            String r56 = "vnd.openxmlformats-officedocument.presentationml.presentation";
            List r57 = null;
            f83396s = new ContentType(r55, r56, r57, 4, 0 == true ? 1 : 0);
            String r58 = "application";
            String r59 = "protobuf";
            List r60 = null;
            f83397t = new ContentType(r58, r59, r60, 4, null);
            String r61 = "application";
            String r62 = "wasm";
            List r63 = null;
            f83398u = new ContentType(r61, r62, r63, 4, r18);
            String r64 = "application";
            String r65 = "problem+json";
            List r66 = null;
            f83399v = new ContentType(r64, r65, r66, 4, null);
            String r67 = "application";
            String r68 = "problem+xml";
            List r69 = null;
            f83400w = new ContentType(r67, r68, r69, 4, null);
        }

        private Application() {
        }

        public final ContentType a() {
            return f83382e;
        }

        public final ContentType b() {
            return f83385h;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b¨\u0006\u0013"}, d2 = {"Lio/ktor/http/ContentType$Audio;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getMP4", "MP4", "d", "getMPEG", "MPEG", "e", "getOGG", "OGG", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Audio {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Audio f83401a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ContentType f83402b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ContentType f83403c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ContentType f83404d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ContentType f83405e = null;

        static {
            f83401a = new Audio();
            String r3 = "audio";
            String r4 = ProxyConfig.MATCH_ALL_SCHEMES;
            List r5 = null;
            f83402b = new ContentType(r3, r4, r5, 4, null);
            String r6 = "audio";
            String r7 = "mp4";
            List r8 = null;
            f83403c = new ContentType(r6, r7, r8, 4, null);
            String r9 = "audio";
            String r10 = "mpeg";
            List r11 = null;
            f83404d = new ContentType(r9, r10, r11, 4, null);
            String r12 = "audio";
            String r13 = "ogg";
            List r14 = null;
            f83405e = new ContentType(r12, r13, r14, 4, null);
        }

        private Audio() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/ktor/http/ContentType$Companion;", "", "<init>", "()V", "", "value", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lio/ktor/http/ContentType;", "Any", "Lio/ktor/http/ContentType;", "a", "()Lio/ktor/http/ContentType;", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final ContentType a() {
            return ContentType.d();
        }

        public final ContentType b(String r9) {
            Intrinsics.h(r9, "value");
            if (StringsKt.w0(r9) == true) goto L5;
            HeaderValueWithParameters.Companion r3 = HeaderValueWithParameters.f83509c;
            HeaderValue r4 = (HeaderValue) CollectionsKt.R0(HttpHeaderValueParserKt.b(r9));
            String r5 = r4.c();
            List r6 = r4.a();
            int r7 = StringsKt.s0(r5, '/', 0, false, 6, null);
            if (r7 == (-1)) goto L9;
            String r8 = r5.substring(0, r7);
            Intrinsics.g(r8, "this as java.lang.String…ing(startIndex, endIndex)");
            String r10 = StringsKt.x1(r8).toString();
            if (r10.length() == 0) goto L31;
            String r11 = r5.substring(r7 + 1);
            Intrinsics.g(r11, "this as java.lang.String).substring(startIndex)");
            String r12 = StringsKt.x1(r11).toString();
            if (StringsKt.f0(r10, TokenParser.SP, false, 2, null) == true) goto L29;
            if (StringsKt.f0(r12, TokenParser.SP, false, 2, null) == true) goto L29;
            if (r12.length() == 0) goto L27;
            if (StringsKt.f0(r12, '/', false, 2, null) == true) goto L27;
            return new ContentType(r10, r12, r6);
        L27:
            throw new BadContentTypeFormatException(r9);
        L29:
            throw new BadContentTypeFormatException(r9);
        L31:
            throw new BadContentTypeFormatException(r9);
        L9:
            if (Intrinsics.c(StringsKt.x1(r5).toString(), ProxyConfig.MATCH_ALL_SCHEMES) == false) goto L13;
            return ContentType.f83374f.a();
        L13:
            throw new BadContentTypeFormatException(r9);
        L5:
            return a();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\b¨\u0006\u0019"}, d2 = {"Lio/ktor/http/ContentType$Image;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getGIF", ImageFormats.V22_GIF_FORMAT, "d", "getJPEG", "JPEG", "e", "getPNG", ImageFormats.V22_PNG_FORMAT, "f", "getSVG", "SVG", "g", "getXIcon", "XIcon", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Image {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Image f83406a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ContentType f83407b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ContentType f83408c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ContentType f83409d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ContentType f83410e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ContentType f83411f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ContentType f83412g = null;

        static {
            f83406a = new Image();
            String r3 = "image";
            String r4 = ProxyConfig.MATCH_ALL_SCHEMES;
            List r5 = null;
            f83407b = new ContentType(r3, r4, r5, 4, null);
            String r6 = "image";
            String r7 = "gif";
            List r8 = null;
            f83408c = new ContentType(r6, r7, r8, 4, null);
            String r9 = "image";
            String r10 = "jpeg";
            List r11 = null;
            f83409d = new ContentType(r9, r10, r11, 4, null);
            String r12 = "image";
            String r13 = "png";
            List r14 = null;
            f83410e = new ContentType(r12, r13, r14, 4, null);
            String r15 = "image";
            String r16 = "svg+xml";
            List r17 = null;
            f83411f = new ContentType(r15, r16, r17, 4, null);
            String r18 = "image";
            String r19 = "x-icon";
            List r20 = null;
            f83412g = new ContentType(r18, r19, r20, 4, null);
        }

        private Image() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Lio/ktor/http/ContentType$Message;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getHttp", "Http", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Message {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Message f83413a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ContentType f83414b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ContentType f83415c = null;

        static {
            f83413a = new Message();
            String r3 = PglCryptUtils.KEY_MESSAGE;
            String r4 = ProxyConfig.MATCH_ALL_SCHEMES;
            List r5 = null;
            f83414b = new ContentType(r3, r4, r5, 4, null);
            String r6 = PglCryptUtils.KEY_MESSAGE;
            String r7 = "http";
            List r8 = null;
            f83415c = new ContentType(r6, r7, r8, 4, null);
        }

        private Message() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\b¨\u0006\u001f"}, d2 = {"Lio/ktor/http/ContentType$MultiPart;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getMixed", "Mixed", "d", "getAlternative", "Alternative", "e", "getRelated", "Related", "f", "getFormData", "FormData", "g", "getSigned", "Signed", CmcdData.STREAMING_FORMAT_HLS, "getEncrypted", "Encrypted", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getByteRanges", "ByteRanges", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class MultiPart {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final MultiPart f83416a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ContentType f83417b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ContentType f83418c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ContentType f83419d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ContentType f83420e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ContentType f83421f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ContentType f83422g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final ContentType f83423h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final ContentType f83424i = null;

        static {
            f83416a = new MultiPart();
            String r3 = "multipart";
            String r4 = ProxyConfig.MATCH_ALL_SCHEMES;
            List r5 = null;
            f83417b = new ContentType(r3, r4, r5, 4, null);
            String r6 = "multipart";
            String r7 = "mixed";
            List r8 = null;
            f83418c = new ContentType(r6, r7, r8, 4, null);
            String r9 = "multipart";
            String r10 = "alternative";
            List r11 = null;
            f83419d = new ContentType(r9, r10, r11, 4, null);
            String r12 = "multipart";
            String r13 = "related";
            List r14 = null;
            f83420e = new ContentType(r12, r13, r14, 4, null);
            String r15 = "multipart";
            String r16 = "form-data";
            List r17 = null;
            f83421f = new ContentType(r15, r16, r17, 4, null);
            String r18 = "multipart";
            String r19 = "signed";
            List r20 = null;
            f83422g = new ContentType(r18, r19, r20, 4, null);
            String r21 = "multipart";
            String r22 = "encrypted";
            List r23 = null;
            f83423h = new ContentType(r21, r22, r23, 4, null);
            String r24 = "multipart";
            String r25 = "byteranges";
            List r26 = null;
            f83424i = new ContentType(r24, r25, r26, 4, null);
        }

        private MultiPart() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\b¨\u0006\""}, d2 = {"Lio/ktor/http/ContentType$Text;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "a", "Plain", "d", "getCSS", "CSS", "e", "getCSV", "CSV", "f", "getHtml", "Html", "g", "getJavaScript", "JavaScript", CmcdData.STREAMING_FORMAT_HLS, "getVCard", "VCard", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getXml", "Xml", "j", "getEventStream", "EventStream", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Text {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Text f83425a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ContentType f83426b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ContentType f83427c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ContentType f83428d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ContentType f83429e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ContentType f83430f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ContentType f83431g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final ContentType f83432h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final ContentType f83433i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final ContentType f83434j = null;

        static {
            f83425a = new Text();
            String r3 = "text";
            String r4 = ProxyConfig.MATCH_ALL_SCHEMES;
            List r5 = null;
            f83426b = new ContentType(r3, r4, r5, 4, null);
            String r6 = "text";
            String r7 = "plain";
            List r8 = null;
            f83427c = new ContentType(r6, r7, r8, 4, null);
            String r9 = "text";
            String r10 = "css";
            List r11 = null;
            f83428d = new ContentType(r9, r10, r11, 4, null);
            String r12 = "text";
            String r13 = "csv";
            List r14 = null;
            f83429e = new ContentType(r12, r13, r14, 4, null);
            String r15 = "text";
            String r16 = "html";
            List r17 = null;
            f83430f = new ContentType(r15, r16, r17, 4, null);
            String r18 = "text";
            String r19 = "javascript";
            List r20 = null;
            f83431g = new ContentType(r18, r19, r20, 4, null);
            String r21 = "text";
            String r22 = "vcard";
            List r23 = null;
            f83432h = new ContentType(r21, r22, r23, 4, null);
            String r24 = "text";
            String r25 = "xml";
            List r26 = null;
            f83433i = new ContentType(r24, r25, r26, 4, null);
            String r27 = "text";
            String r28 = "event-stream";
            List r29 = null;
            f83434j = new ContentType(r27, r28, r29, 4, null);
        }

        private Text() {
        }

        public final ContentType a() {
            return f83427c;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0016"}, d2 = {"Lio/ktor/http/ContentType$Video;", "", "<init>", "()V", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/ContentType;", "getAny", "()Lio/ktor/http/ContentType;", "Any", "c", "getMPEG", "MPEG", "d", "getMP4", "MP4", "e", "getOGG", "OGG", "f", "getQuickTime", "QuickTime", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Video {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Video f83435a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ContentType f83436b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ContentType f83437c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ContentType f83438d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ContentType f83439e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ContentType f83440f = null;

        static {
            f83435a = new Video();
            String r3 = "video";
            String r4 = ProxyConfig.MATCH_ALL_SCHEMES;
            List r5 = null;
            f83436b = new ContentType(r3, r4, r5, 4, null);
            String r6 = "video";
            String r7 = "mpeg";
            List r8 = null;
            f83437c = new ContentType(r6, r7, r8, 4, null);
            String r9 = "video";
            String r10 = "mp4";
            List r11 = null;
            f83438d = new ContentType(r9, r10, r11, 4, null);
            String r12 = "video";
            String r13 = "ogg";
            List r14 = null;
            f83439e = new ContentType(r12, r13, r14, 4, null);
            String r15 = "video";
            String r16 = "quicktime";
            List r17 = null;
            f83440f = new ContentType(r15, r16, r17, 4, null);
        }

        private Video() {
        }
    }

    static {
        f83374f = new Companion(null);
        String r3 = ProxyConfig.MATCH_ALL_SCHEMES;
        String r4 = ProxyConfig.MATCH_ALL_SCHEMES;
        List r5 = null;
        f83375g = new ContentType(r3, r4, r5, 4, null);
    }

    private ContentType(String r3, String r4, String r5, List r6) {
        super(r5, r6);
        this.f83376d = r3;
        this.f83377e = r4;
    }

    public static final /* synthetic */ ContentType d() {
        return f83375g;
    }

    private final boolean g(String r6, String r7) {
        int r3 = b().size();
        if (r3 != 0) goto L5;
    L25:
        return false;
    L5:
        if (r3 == 1) goto L20;
        List r4 = b();
        if ((r4 instanceof Collection) == true) goto L9;
    L11:
        Iterator r5 = r4.iterator();
    L13:
        if (r5.hasNext() == false) goto L19;
        HeaderValueParam r8 = (HeaderValueParam) r5.next();
        if (StringsKt.L(r8.c(), r6, true) == false) goto L13;
        if (StringsKt.L(r8.d(), r7, true) == false) goto L13;
        return true;
    L19:
        return false;
    L9:
        if (r4.isEmpty() == false) goto L11;
        return false;
    L20:
        HeaderValueParam r9 = (HeaderValueParam) b().get(0);
        if (StringsKt.L(r9.c(), r6, true) == false) goto L25;
        if (StringsKt.L(r9.d(), r7, true) == false) goto L25;
        return true;
    }

    public final String e() {
        return this.f83377e;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof ContentType) == false) goto L11;
        ContentType r5 = (ContentType) r4;
        if (StringsKt.L(this.f83376d, r5.f83376d, true) == true) goto L7;
        return false;
    L7:
        if (StringsKt.L(this.f83377e, r5.f83377e, true) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(b(), r5.b()) == false) goto L15;
        return true;
    L15:
        return false;
    L11:
        return false;
    }

    public final String f() {
        return this.f83376d;
    }

    public final boolean h(ContentType r7) {
        Intrinsics.h(r7, "pattern");
        if (Intrinsics.c(r7.f83376d, ProxyConfig.MATCH_ALL_SCHEMES) == true) goto L8;
        if (StringsKt.L(r7.f83376d, this.f83376d, true) == true) goto L8;
        return false;
    L8:
        if (Intrinsics.c(r7.f83377e, ProxyConfig.MATCH_ALL_SCHEMES) == false) goto L10;
    L12:
        Iterator r8 = r7.b().iterator();
    L14:
        if (r8.hasNext() == false) goto L38;
        HeaderValueParam r3 = (HeaderValueParam) r8.next();
        String r4 = r3.a();
        String r5 = r3.b();
        if (Intrinsics.c(r4, ProxyConfig.MATCH_ALL_SCHEMES) == true) goto L18;
        String r6 = c(r4);
        if (Intrinsics.c(r5, ProxyConfig.MATCH_ALL_SCHEMES) == false) goto L35;
        if (r6 != null) goto L19;
    L24:
        boolean r9 = false;
    L36:
        if (r9 == true) goto L14;
        return false;
    L19:
        r9 = true;
        goto L36
    L35:
        r9 = StringsKt.L(r6, r5, true);
        goto L36
    L18:
        if (Intrinsics.c(r5, ProxyConfig.MATCH_ALL_SCHEMES) == true) goto L19;
        List r10 = b();
        if ((r10 instanceof Collection) == true) goto L23;
    L25:
        Iterator r11 = r10.iterator();
    L27:
        if (r11.hasNext() == false) goto L24;
        if (StringsKt.L(((HeaderValueParam) r11.next()).d(), r5, true) == false) goto L27;
    L23:
        if (r10.isEmpty() == false) goto L25;
    L38:
        return true;
    L10:
        if (StringsKt.L(r7.f83377e, this.f83377e, true) == true) goto L12;
        return false;
    }

    public int hashCode() {
        String r3 = this.f83376d;
        Locale r4 = Locale.ROOT;
        String r5 = r3.toLowerCase(r4);
        Intrinsics.g(r5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int r6 = r5.hashCode();
        String r7 = this.f83377e.toLowerCase(r4);
        Intrinsics.g(r7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return (r6 + ((r6 * 31) + r7.hashCode())) + (b().hashCode() * 31);
    }

    public final ContentType i(String r7, String r8) {
        Intrinsics.h(r7, "name");
        Intrinsics.h(r8, "value");
        if (g(r7, r8) == false) goto L6;
        return this;
    L6:
        return new ContentType(this.f83376d, this.f83377e, a(), CollectionsKt.N0(b(), new HeaderValueParam(r7, r8)));
    }

    public final ContentType j() {
        if (b().isEmpty() == false) goto L5;
        return this;
    L5:
        List r4 = null;
        return new ContentType(this.f83376d, this.f83377e, r4, 4, null);
    }

    public /* synthetic */ ContentType(String r3, String r4, List r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L5;
        r5 = CollectionsKt.n();
    L5:
        this(r3, r4, r5);
    }

    public ContentType(String r3, String r4, List r5) {
        Intrinsics.h(r3, DataTypes.OBJ_CONTENT_TYPE);
        Intrinsics.h(r4, "contentSubtype");
        Intrinsics.h(r5, "parameters");
        this(r3, r4, r3 + '/' + r4, r5);
    }
}
