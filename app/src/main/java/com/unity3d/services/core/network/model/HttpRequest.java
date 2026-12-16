package com.unity3d.services.core.network.model;

import androidx.profileinstaller.ProfileVerifier;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b9\b\u0086\b\u0018\u0000 S2\u00020\u0001:\u0001SBá\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n0\t\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0006HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001b\u0010?\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n0\tHÆ\u0003J\u0015\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010.J\t\u0010E\u001a\u00020\u0011HÆ\u0003J\t\u0010F\u001a\u00020\u0011HÆ\u0003J\t\u0010G\u001a\u00020\u0011HÆ\u0003J\t\u0010H\u001a\u00020\u0011HÆ\u0003J\t\u0010I\u001a\u00020\u0017HÆ\u0003J\t\u0010J\u001a\u00020\u0019HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\t\u0010L\u001a\u00020\u0011HÆ\u0003Jè\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n0\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0011HÆ\u0001¢\u0006\u0002\u0010NJ\u0013\u0010O\u001a\u00020\u00172\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Q\u001a\u00020\u0011HÖ\u0001J\t\u0010R\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R#\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n0\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0013\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0011\u0010\u0015\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u00105R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u001c\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b:\u00101¨\u0006T"}, d2 = {"Lcom/unity3d/services/core/network/model/HttpRequest;", "", "baseURL", "", "path", "method", "Lcom/unity3d/services/core/network/model/RequestType;", "body", "headers", "", "", "parameters", "bodyType", "Lcom/unity3d/services/core/network/model/BodyType;", DataTypes.OBJ_CONTENT_TYPE, "scheme", "port", "", "connectTimeout", "readTimeout", "writeTimeout", "callTimeout", "isProtobuf", "", "operationType", "Lcom/unity3d/ads/core/data/model/OperationType;", "downloadDestination", "Ljava/io/File;", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/services/core/network/model/RequestType;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/services/core/network/model/BodyType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IIIIZLcom/unity3d/ads/core/data/model/OperationType;Ljava/io/File;I)V", "getBaseURL", "()Ljava/lang/String;", "getPath", "getMethod", "()Lcom/unity3d/services/core/network/model/RequestType;", "getBody", "()Ljava/lang/Object;", "getHeaders", "()Ljava/util/Map;", "getParameters", "getBodyType", "()Lcom/unity3d/services/core/network/model/BodyType;", "getContentType", "getScheme", "getPort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getConnectTimeout", "()I", "getReadTimeout", "getWriteTimeout", "getCallTimeout", "()Z", "getOperationType", "()Lcom/unity3d/ads/core/data/model/OperationType;", "getDownloadDestination", "()Ljava/io/File;", "getPriority", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/services/core/network/model/RequestType;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/services/core/network/model/BodyType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IIIIZLcom/unity3d/ads/core/data/model/OperationType;Ljava/io/File;I)Lcom/unity3d/services/core/network/model/HttpRequest;", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpRequest {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    public static final String DEFAULT_SCHEME = "https";
    public static final int DEFAULT_TIMEOUT = 30000;

    @NotNull
    private final String baseURL;

    @Nullable
    private final Object body;

    @NotNull
    private final BodyType bodyType;
    private final int callTimeout;
    private final int connectTimeout;

    @Nullable
    private final String contentType;

    @Nullable
    private final File downloadDestination;

    @NotNull
    private final Map<String, List<String>> headers;
    private final boolean isProtobuf;

    @NotNull
    private final RequestType method;

    @NotNull
    private final OperationType operationType;

    @NotNull
    private final Map<String, String> parameters;

    @NotNull
    private final String path;

    @Nullable
    private final Integer port;
    private final int priority;
    private final int readTimeout;

    @NotNull
    private final String scheme;
    private final int writeTimeout;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/unity3d/services/core/network/model/HttpRequest$Companion;", "", "<init>", "()V", "DEFAULT_TIMEOUT", "", "DEFAULT_SCHEME", "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23) {
        Intrinsics.h(r23, "baseURL");
        String r3 = null;
        RequestType r4 = null;
        Object r5 = null;
        Map r6 = null;
        Map r7 = null;
        BodyType r8 = null;
        String r9 = null;
        String r10 = null;
        Integer r11 = null;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, 262142, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpRequest copy$default(HttpRequest r17, String r18, String r19, RequestType r20, Object r21, Map r22, Map r23, BodyType r24, String r25, String r26, Integer r27, int r28, int r29, int r30, int r31, boolean r32, OperationType r33, File r34, int r35, int r36, Object r37) {
        if ((r36 & 1) == 0) goto L5;
        String r3 = r17.baseURL;
    L7:
        if ((r36 & 2) == 0) goto L9;
        String r4 = r17.path;
    L11:
        if ((r36 & 4) == 0) goto L13;
        RequestType r5 = r17.method;
    L15:
        if ((r36 & 8) == 0) goto L17;
        Object r6 = r17.body;
    L19:
        if ((r36 & 16) == 0) goto L21;
        Map r7 = r17.headers;
    L23:
        if ((r36 & 32) == 0) goto L25;
        Map r8 = r17.parameters;
    L27:
        if ((r36 & 64) == 0) goto L29;
        BodyType r9 = r17.bodyType;
    L31:
        if ((r36 & 128) == 0) goto L33;
        String r10 = r17.contentType;
    L35:
        if ((r36 & 256) == 0) goto L37;
        String r11 = r17.scheme;
    L39:
        if ((r36 & 512) == 0) goto L41;
        Integer r12 = r17.port;
    L43:
        if ((r36 & 1024) == 0) goto L45;
        int r13 = r17.connectTimeout;
    L47:
        if ((r36 & 2048) == 0) goto L49;
        int r14 = r17.readTimeout;
    L51:
        if ((r36 & 4096) == 0) goto L53;
        int r15 = r17.writeTimeout;
    L55:
        if ((r36 & 8192) == 0) goto L57;
        int r16 = r17.callTimeout;
    L58:
        String r110 = r3;
        if ((r36 & 16384) == 0) goto L61;
        boolean r38 = r17.isProtobuf;
    L63:
        if ((r36 & 32768) == 0) goto L65;
        OperationType r39 = r17.operationType;
    L66:
        OperationType r111 = r39;
        if ((r36 & 65536) == 0) goto L69;
        File r40 = r17.downloadDestination;
    L71:
        if ((r36 & 131072) == 0) goto L74;
        File r210 = r40;
        File r310 = r210;
        int r311 = r17.priority;
    L76:
        return r17.copy(r110, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r38, r111, r310, r311);
    L74:
        r311 = r35;
        r310 = r40;
        goto L76
    L69:
        r40 = r34;
        goto L71
    L65:
        r39 = r33;
        goto L66
    L61:
        r38 = r32;
        goto L63
    L57:
        r16 = r31;
        goto L58
    L53:
        r15 = r30;
        goto L55
    L49:
        r14 = r29;
        goto L51
    L45:
        r13 = r28;
        goto L47
    L41:
        r12 = r27;
        goto L43
    L37:
        r11 = r26;
        goto L39
    L33:
        r10 = r25;
        goto L35
    L29:
        r9 = r24;
        goto L31
    L25:
        r8 = r23;
        goto L27
    L21:
        r7 = r22;
        goto L23
    L17:
        r6 = r21;
        goto L19
    L13:
        r5 = r20;
        goto L15
    L9:
        r4 = r19;
        goto L11
    L5:
        r3 = r18;
        goto L7
    }

    @NotNull
    public final String component1() {
        return this.baseURL;
    }

    @Nullable
    public final Integer component10() {
        return this.port;
    }

    public final int component11() {
        return this.connectTimeout;
    }

    public final int component12() {
        return this.readTimeout;
    }

    public final int component13() {
        return this.writeTimeout;
    }

    public final int component14() {
        return this.callTimeout;
    }

    public final boolean component15() {
        return this.isProtobuf;
    }

    @NotNull
    public final OperationType component16() {
        return this.operationType;
    }

    @Nullable
    public final File component17() {
        return this.downloadDestination;
    }

    public final int component18() {
        return this.priority;
    }

    @NotNull
    public final String component2() {
        return this.path;
    }

    @NotNull
    public final RequestType component3() {
        return this.method;
    }

    @Nullable
    public final Object component4() {
        return this.body;
    }

    @NotNull
    public final Map<String, List<String>> component5() {
        return this.headers;
    }

    @NotNull
    public final Map<String, String> component6() {
        return this.parameters;
    }

    @NotNull
    public final BodyType component7() {
        return this.bodyType;
    }

    @Nullable
    public final String component8() {
        return this.contentType;
    }

    @NotNull
    public final String component9() {
        return this.scheme;
    }

    @NotNull
    public final HttpRequest copy(@NotNull String r21, @NotNull String r22, @NotNull RequestType r23, @Nullable Object r24, @NotNull Map<String, ? extends List<String>> r25, @NotNull Map<String, String> r26, @NotNull BodyType r27, @Nullable String r28, @NotNull String r29, @Nullable Integer r30, int r31, int r32, int r33, int r34, boolean r35, @NotNull OperationType r36, @Nullable File r37, int r38) {
        Intrinsics.h(r21, "baseURL");
        Intrinsics.h(r22, "path");
        Intrinsics.h(r23, "method");
        Intrinsics.h(r25, "headers");
        Intrinsics.h(r26, "parameters");
        Intrinsics.h(r27, "bodyType");
        Intrinsics.h(r29, "scheme");
        Intrinsics.h(r36, "operationType");
        return new HttpRequest(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HttpRequest) == true) goto L8;
        return false;
    L8:
        HttpRequest r6 = (HttpRequest) r5;
        if (Intrinsics.c(this.baseURL, r6.baseURL) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.path, r6.path) == true) goto L15;
        return false;
    L15:
        if (this.method == r6.method) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.body, r6.body) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.headers, r6.headers) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.parameters, r6.parameters) == true) goto L27;
        return false;
    L27:
        if (this.bodyType == r6.bodyType) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.contentType, r6.contentType) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.scheme, r6.scheme) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.port, r6.port) == true) goto L39;
        return false;
    L39:
        if (this.connectTimeout == r6.connectTimeout) goto L42;
        return false;
    L42:
        if (this.readTimeout == r6.readTimeout) goto L45;
        return false;
    L45:
        if (this.writeTimeout == r6.writeTimeout) goto L48;
        return false;
    L48:
        if (this.callTimeout == r6.callTimeout) goto L51;
        return false;
    L51:
        if (this.isProtobuf == r6.isProtobuf) goto L54;
        return false;
    L54:
        if (this.operationType == r6.operationType) goto L57;
        return false;
    L57:
        if (Intrinsics.c(this.downloadDestination, r6.downloadDestination) == true) goto L60;
        return false;
    L60:
        if (this.priority == r6.priority) goto L62;
        return false;
    L62:
        return true;
    }

    @NotNull
    public final String getBaseURL() {
        return this.baseURL;
    }

    @Nullable
    public final Object getBody() {
        return this.body;
    }

    @NotNull
    public final BodyType getBodyType() {
        return this.bodyType;
    }

    public final int getCallTimeout() {
        return this.callTimeout;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    @Nullable
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    public final File getDownloadDestination() {
        return this.downloadDestination;
    }

    @NotNull
    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    @NotNull
    public final RequestType getMethod() {
        return this.method;
    }

    @NotNull
    public final OperationType getOperationType() {
        return this.operationType;
    }

    @NotNull
    public final Map<String, String> getParameters() {
        return this.parameters;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @Nullable
    public final Integer getPort() {
        return this.port;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    @NotNull
    public final String getScheme() {
        return this.scheme;
    }

    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    public int hashCode() {
        int r3 = ((((this.baseURL.hashCode() * 31) + this.path.hashCode()) * 31) + this.method.hashCode()) * 31;
        Object r4 = this.body;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (((((((r3 + r6) * 31) + this.headers.hashCode()) * 31) + this.parameters.hashCode()) * 31) + this.bodyType.hashCode()) * 31;
        String r8 = this.contentType;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (((r7 + r9) * 31) + this.scheme.hashCode()) * 31;
        Integer r11 = this.port;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (((((((((((((r10 + r12) * 31) + Integer.hashCode(this.connectTimeout)) * 31) + Integer.hashCode(this.readTimeout)) * 31) + Integer.hashCode(this.writeTimeout)) * 31) + Integer.hashCode(this.callTimeout)) * 31) + Boolean.hashCode(this.isProtobuf)) * 31) + this.operationType.hashCode()) * 31;
        File r14 = this.downloadDestination;
        if (r14 == null) goto L19;
        r5 = r14.hashCode();
    L19:
        return ((r13 + r5) * 31) + Integer.hashCode(this.priority);
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final boolean isProtobuf() {
        return this.isProtobuf;
    }

    @NotNull
    public String toString() {
        return "HttpRequest(baseURL=" + this.baseURL + ", path=" + this.path + ", method=" + this.method + ", body=" + this.body + ", headers=" + this.headers + ", parameters=" + this.parameters + ", bodyType=" + this.bodyType + ", contentType=" + this.contentType + ", scheme=" + this.scheme + ", port=" + this.port + ", connectTimeout=" + this.connectTimeout + ", readTimeout=" + this.readTimeout + ", writeTimeout=" + this.writeTimeout + ", callTimeout=" + this.callTimeout + ", isProtobuf=" + this.isProtobuf + ", operationType=" + this.operationType + ", downloadDestination=" + this.downloadDestination + ", priority=" + this.priority + ')';
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        RequestType r4 = null;
        Object r5 = null;
        Map r6 = null;
        Map r7 = null;
        BodyType r8 = null;
        String r9 = null;
        String r10 = null;
        Integer r11 = null;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, 262140, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Object r5 = null;
        Map r6 = null;
        Map r7 = null;
        BodyType r8 = null;
        String r9 = null;
        String r10 = null;
        Integer r11 = null;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, 262136, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Map r6 = null;
        Map r7 = null;
        BodyType r8 = null;
        String r9 = null;
        String r10 = null;
        Integer r11 = null;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, 262128, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Map r7 = null;
        BodyType r8 = null;
        String r9 = null;
        String r10 = null;
        Integer r11 = null;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, 262112, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        BodyType r8 = null;
        String r9 = null;
        String r10 = null;
        Integer r11 = null;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, 262080, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28, @NotNull BodyType r29) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        Intrinsics.h(r29, "bodyType");
        String r9 = null;
        String r10 = null;
        Integer r11 = null;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r29, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, 262016, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28, @NotNull BodyType r29, @Nullable String r30) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        Intrinsics.h(r29, "bodyType");
        String r10 = null;
        Integer r11 = null;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r29, r30, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, 261888, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28, @NotNull BodyType r29, @Nullable String r30, @NotNull String r31) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        Intrinsics.h(r29, "bodyType");
        Intrinsics.h(r31, "scheme");
        Integer r11 = null;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r29, r30, r31, r11, r12, r13, r14, r15, r16, r17, r18, r19, 261632, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28, @NotNull BodyType r29, @Nullable String r30, @NotNull String r31, @Nullable Integer r32) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        Intrinsics.h(r29, "bodyType");
        Intrinsics.h(r31, "scheme");
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r12, r13, r14, r15, r16, r17, r18, r19, 261120, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28, @NotNull BodyType r29, @Nullable String r30, @NotNull String r31, @Nullable Integer r32, int r33) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        Intrinsics.h(r29, "bodyType");
        Intrinsics.h(r31, "scheme");
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r13, r14, r15, r16, r17, r18, r19, 260096, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28, @NotNull BodyType r29, @Nullable String r30, @NotNull String r31, @Nullable Integer r32, int r33, int r34) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        Intrinsics.h(r29, "bodyType");
        Intrinsics.h(r31, "scheme");
        int r14 = 0;
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r14, r15, r16, r17, r18, r19, 258048, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28, @NotNull BodyType r29, @Nullable String r30, @NotNull String r31, @Nullable Integer r32, int r33, int r34, int r35) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        Intrinsics.h(r29, "bodyType");
        Intrinsics.h(r31, "scheme");
        int r15 = 0;
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r15, r16, r17, r18, r19, 253952, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28, @NotNull BodyType r29, @Nullable String r30, @NotNull String r31, @Nullable Integer r32, int r33, int r34, int r35, int r36) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        Intrinsics.h(r29, "bodyType");
        Intrinsics.h(r31, "scheme");
        boolean r16 = false;
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r16, r17, r18, r19, 245760, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28, @NotNull BodyType r29, @Nullable String r30, @NotNull String r31, @Nullable Integer r32, int r33, int r34, int r35, int r36, boolean r37) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        Intrinsics.h(r29, "bodyType");
        Intrinsics.h(r31, "scheme");
        OperationType r17 = null;
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r17, r18, r19, 229376, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28, @NotNull BodyType r29, @Nullable String r30, @NotNull String r31, @Nullable Integer r32, int r33, int r34, int r35, int r36, boolean r37, @NotNull OperationType r38) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        Intrinsics.h(r29, "bodyType");
        Intrinsics.h(r31, "scheme");
        Intrinsics.h(r38, "operationType");
        File r18 = null;
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r18, r19, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, null);
    }

    @JvmOverloads
    public HttpRequest(@NotNull String r23, @NotNull String r24, @NotNull RequestType r25, @Nullable Object r26, @NotNull Map<String, ? extends List<String>> r27, @NotNull Map<String, String> r28, @NotNull BodyType r29, @Nullable String r30, @NotNull String r31, @Nullable Integer r32, int r33, int r34, int r35, int r36, boolean r37, @NotNull OperationType r38, @Nullable File r39) {
        Intrinsics.h(r23, "baseURL");
        Intrinsics.h(r24, "path");
        Intrinsics.h(r25, "method");
        Intrinsics.h(r27, "headers");
        Intrinsics.h(r28, "parameters");
        Intrinsics.h(r29, "bodyType");
        Intrinsics.h(r31, "scheme");
        Intrinsics.h(r38, "operationType");
        int r19 = 0;
        this(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r19, 131072, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public HttpRequest(@NotNull String r3, @NotNull String r4, @NotNull RequestType r5, @Nullable Object r6, @NotNull Map<String, ? extends List<String>> r7, @NotNull Map<String, String> r8, @NotNull BodyType r9, @Nullable String r10, @NotNull String r11, @Nullable Integer r12, int r13, int r14, int r15, int r16, boolean r17, @NotNull OperationType r18, @Nullable File r19, int r20) {
        Intrinsics.h(r3, "baseURL");
        Intrinsics.h(r4, "path");
        Intrinsics.h(r5, "method");
        Intrinsics.h(r7, "headers");
        Intrinsics.h(r8, "parameters");
        Intrinsics.h(r9, "bodyType");
        Intrinsics.h(r11, "scheme");
        Intrinsics.h(r18, "operationType");
        this.baseURL = r3;
        this.path = r4;
        this.method = r5;
        this.body = r6;
        this.headers = r7;
        this.parameters = r8;
        this.bodyType = r9;
        this.contentType = r10;
        this.scheme = r11;
        this.port = r12;
        this.connectTimeout = r13;
        this.readTimeout = r14;
        this.writeTimeout = r15;
        this.callTimeout = r16;
        this.isProtobuf = r17;
        this.operationType = r18;
        this.downloadDestination = r19;
        this.priority = r20;
    }

    public /* synthetic */ HttpRequest(String r20, String r21, RequestType r22, Object r23, Map r24, Map r25, BodyType r26, String r27, String r28, Integer r29, int r30, int r31, int r32, int r33, boolean r34, OperationType r35, File r36, int r37, int r38, DefaultConstructorMarker r39) {
        if ((r38 & 2) == 0) goto L5;
        String r3 = "";
    L7:
        if ((r38 & 4) == 0) goto L9;
        RequestType r4 = RequestType.GET;
    L10:
        File r5 = null;
        if ((r38 & 8) == 0) goto L13;
        Object r6 = null;
    L15:
        if ((r38 & 16) == 0) goto L17;
        Map r7 = MapsKt.j();
    L19:
        if ((r38 & 32) == 0) goto L21;
        Map r8 = MapsKt.j();
    L23:
        if ((r38 & 64) == 0) goto L25;
        BodyType r9 = BodyType.UNKNOWN;
    L27:
        if ((r38 & 128) == 0) goto L29;
        String r10 = null;
    L31:
        if ((r38 & 256) == 0) goto L33;
        String r11 = "https";
    L35:
        if ((r38 & 512) == 0) goto L37;
        Integer r12 = null;
    L38:
        int r13 = 30000;
        if ((r38 & 1024) == 0) goto L41;
        int r14 = 30000;
    L43:
        if ((r38 & 2048) == 0) goto L45;
        int r15 = 30000;
    L47:
        if ((r38 & 4096) == 0) goto L49;
        int r16 = 30000;
    L51:
        if ((r38 & 8192) != 0) goto L55;
        r13 = r33;
    L55:
        if ((r38 & 16384) == 0) goto L57;
        boolean r17 = false;
    L59:
        if ((r38 & 32768) == 0) goto L61;
        OperationType r18 = OperationType.UNKNOWN;
    L63:
        if ((r38 & 65536) != 0) goto L67;
        r5 = r36;
    L67:
        if ((r38 & 131072) == 0) goto L70;
        int r310 = 0;
    L71:
        this(r20, r3, r4, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r13, r17, r18, r5, r310);
        return;
    L70:
        r310 = r37;
        goto L71
    L61:
        r18 = r35;
        goto L63
    L57:
        r17 = r34;
        goto L59
    L49:
        r16 = r32;
        goto L51
    L45:
        r15 = r31;
        goto L47
    L41:
        r14 = r30;
        goto L43
    L37:
        r12 = r29;
        goto L38
    L33:
        r11 = r28;
        goto L35
    L29:
        r10 = r27;
        goto L31
    L25:
        r9 = r26;
        goto L27
    L21:
        r8 = r25;
        goto L23
    L17:
        r7 = r24;
        goto L19
    L13:
        r6 = r23;
        goto L15
    L9:
        r4 = r22;
        goto L10
    L5:
        r3 = r21;
        goto L7
    }
}
