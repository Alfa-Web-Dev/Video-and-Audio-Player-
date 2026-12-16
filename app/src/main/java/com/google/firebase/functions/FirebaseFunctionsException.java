package com.google.firebase.functions;

import android.util.SparseArray;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.firebase.FirebaseException;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u000e\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0017B#\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB-\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/functions/FirebaseFunctionsException;", "Lcom/google/firebase/FirebaseException;", "", PglCryptUtils.KEY_MESSAGE, "Lcom/google/firebase/functions/FirebaseFunctionsException$Code;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", "details", "<init>", "(Ljava/lang/String;Lcom/google/firebase/functions/FirebaseFunctionsException$Code;Ljava/lang/Object;)V", "", "cause", "(Ljava/lang/String;Lcom/google/firebase/functions/FirebaseFunctionsException$Code;Ljava/lang/Object;Ljava/lang/Throwable;)V", "a", "Lcom/google/firebase/functions/FirebaseFunctionsException$Code;", "getCode", "()Lcom/google/firebase/functions/FirebaseFunctionsException$Code;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "getDetails", "()Ljava/lang/Object;", "c", "Code", "Companion", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FirebaseFunctionsException extends FirebaseException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f43888c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Code f43889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f43890b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Lcom/google/firebase/functions/FirebaseFunctionsException$Code;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CampaignEx.JSON_KEY_AD_K, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "p", CampaignEx.JSON_KEY_AD_Q, "r", CmcdData.STREAMING_FORMAT_SS, "t", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final enum Code extends Enum<Code> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Companion f43891b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final SparseArray f43892c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Code f43893d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Code f43894e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Code f43895f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Code f43896g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Code f43897h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Code f43898i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Code f43899j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final Code f43900k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final Code f43901l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final Code f43902m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final Code f43903n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final Code f43904o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Code f43905p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Code f43906q = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final Code f43907r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final Code f43908s = null;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final Code f43909t = null;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ Code[] f43910u = null;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f43911v = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f43912a;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/google/firebase/functions/FirebaseFunctionsException$Code$Companion;", "", "<init>", "()V", "Landroid/util/SparseArray;", "Lcom/google/firebase/functions/FirebaseFunctionsException$Code;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroid/util/SparseArray;", "", "status", "c", "(I)Lcom/google/firebase/functions/FirebaseFunctionsException$Code;", "STATUS_LIST", "Landroid/util/SparseArray;", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            public static final /* synthetic */ SparseArray a(Companion r3) {
                return r3.b();
            }

            private final SparseArray b() {
                SparseArray r3 = new SparseArray();
                Code[] r4 = Code.values();
                int r5 = r4.length;
                int r6 = 0;
            L3:
                if (r6 >= r5) goto L9;
                Code r7 = r4[r6];
                Code r8 = (Code) r3.get(r7.ordinal());
                if (r8 != null) goto L8;
                r3.put(r7.ordinal(), r7);
                r6 = r6 + 1;
                goto L3
            L8:
                throw new IllegalStateException(("Code value duplication between " + r8 + '&' + r7.name()).toString());
            L9:
                return r3;
            }

            public final Code c(int r3) {
                if (r3 == 200) goto L46;
                if (r3 == 409) goto L44;
                if (r3 == 429) goto L42;
                if (r3 == 400) goto L40;
                if (r3 == 401) goto L38;
                if (r3 == 403) goto L36;
                if (r3 == 404) goto L34;
                if (r3 == 503) goto L32;
                if (r3 == 504) goto L30;
                switch(r3) {
                    case 499: goto L28;
                    case 500: goto L26;
                    case 501: goto L24;
                    default: goto L22;
                };
            L22:
                return Code.f43895f;
            L24:
                return Code.f43905p;
            L26:
                return Code.f43906q;
            L28:
                return Code.f43894e;
            L30:
                return Code.f43897h;
            L32:
                return Code.f43907r;
            L34:
                return Code.f43898i;
            L36:
                return Code.f43900k;
            L38:
                return Code.f43909t;
            L40:
                return Code.f43896g;
            L42:
                return Code.f43901l;
            L44:
                return Code.f43903n;
            L46:
                return Code.f43893d;
            }

            private Companion() {
            }
        }

        static {
            f43893d = new Code("OK", 0, 0);
            f43894e = new Code("CANCELLED", 1, 1);
            f43895f = new Code("UNKNOWN", 2, 2);
            f43896g = new Code("INVALID_ARGUMENT", 3, 3);
            f43897h = new Code("DEADLINE_EXCEEDED", 4, 4);
            f43898i = new Code("NOT_FOUND", 5, 5);
            f43899j = new Code("ALREADY_EXISTS", 6, 6);
            f43900k = new Code("PERMISSION_DENIED", 7, 7);
            f43901l = new Code("RESOURCE_EXHAUSTED", 8, 8);
            f43902m = new Code("FAILED_PRECONDITION", 9, 9);
            f43903n = new Code("ABORTED", 10, 10);
            f43904o = new Code("OUT_OF_RANGE", 11, 11);
            f43905p = new Code("UNIMPLEMENTED", 12, 12);
            f43906q = new Code("INTERNAL", 13, 13);
            f43907r = new Code("UNAVAILABLE", 14, 14);
            f43908s = new Code("DATA_LOSS", 15, 15);
            f43909t = new Code("UNAUTHENTICATED", 16, 16);
            Code[] r3 = d();
            f43910u = r3;
            f43911v = EnumEntriesKt.a(r3);
            Companion r4 = new Companion(null);
            f43891b = r4;
            f43892c = Companion.a(r4);
        }

        private Code(String r3, int r4, int r5) {
            super(r3, r4);
            this.f43912a = r5;
        }

        private static final /* synthetic */ Code[] d() {
            return new Code[]{f43893d, f43894e, f43895f, f43896g, f43897h, f43898i, f43899j, f43900k, f43901l, f43902m, f43903n, f43904o, f43905p, f43906q, f43907r, f43908s, f43909t};
        }

        public static Code valueOf(String r3) {
            return (Code) Enum.valueOf(Code.class, r3);
        }

        public static Code[] values() {
            return (Code[]) f43910u.clone();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/google/firebase/functions/FirebaseFunctionsException$Companion;", "", "<init>", "()V", "Lcom/google/firebase/functions/FirebaseFunctionsException$Code;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", "body", "Lcom/google/firebase/functions/Serializer;", "serializer", "Lcom/google/firebase/functions/FirebaseFunctionsException;", "a", "(Lcom/google/firebase/functions/FirebaseFunctionsException$Code;Ljava/lang/String;Lcom/google/firebase/functions/Serializer;)Lcom/google/firebase/functions/FirebaseFunctionsException;", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final FirebaseFunctionsException a(Code r7, String r8, Serializer r9) {
            /*  JADX ERROR: Simple mode code generation failed
                java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
                	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
                	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
                	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
                	at java.base/java.util.Objects.checkIndex(Objects.java:385)
                	at java.base/java.util.ArrayList.get(ArrayList.java:427)
                	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
                	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                */
            /*
                this = this;
                java.lang.String r0 = "status"
                java.lang.String r1 = "message"
                java.lang.String r2 = "code"
                kotlin.jvm.internal.Intrinsics.h(r7, r2)
                java.lang.String r2 = "serializer"
                kotlin.jvm.internal.Intrinsics.h(r9, r2)
                java.lang.String r2 = r7.name()
                r3 = 0
                org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                if (r8 != 0) goto L1e
                java.lang.String r8 = ""
                goto L1e
            L1a:
                r8 = r3
                goto L6d
            L1c:
                r8 = r3
                goto L67
            L1e:
                r4.<init>(r8)     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                java.lang.String r8 = "error"
                org.json.JSONObject r8 = r4.getJSONObject(r8)     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                java.lang.Object r4 = r8.opt(r0)     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                boolean r4 = r4 instanceof java.lang.String     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                java.lang.String r5 = "getString(...)"
                if (r4 == 0) goto L40
                java.lang.String r0 = r8.getString(r0)     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                kotlin.jvm.internal.Intrinsics.g(r0, r5)     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                com.google.firebase.functions.FirebaseFunctionsException$Code r7 = com.google.firebase.functions.FirebaseFunctionsException.Code.valueOf(r0)     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                java.lang.String r2 = r7.name()     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
            L40:
                java.lang.Object r0 = r8.opt(r1)     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                boolean r0 = r0 instanceof java.lang.String     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                if (r0 == 0) goto L5a
                java.lang.String r0 = r8.getString(r1)     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                kotlin.jvm.internal.Intrinsics.g(r0, r5)     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                int r0 = r0.length()     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                if (r0 <= 0) goto L5a
                java.lang.String r0 = r8.getString(r1)     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                r2 = r0
            L5a:
                java.lang.String r0 = "details"
                java.lang.Object r8 = r8.opt(r0)     // Catch: org.json.JSONException -> L1a java.lang.IllegalArgumentException -> L1c
                if (r8 == 0) goto L6d
                java.lang.Object r8 = r9.a(r8)     // Catch: java.lang.IllegalArgumentException -> L67 org.json.JSONException -> L6d
                goto L6d
            L67:
                com.google.firebase.functions.FirebaseFunctionsException$Code r7 = com.google.firebase.functions.FirebaseFunctionsException.Code.f43906q
                java.lang.String r2 = r7.name()
            L6d:
                com.google.firebase.functions.FirebaseFunctionsException$Code r9 = com.google.firebase.functions.FirebaseFunctionsException.Code.f43893d
                if (r7 != r9) goto L72
                goto L77
            L72:
                com.google.firebase.functions.FirebaseFunctionsException r3 = new com.google.firebase.functions.FirebaseFunctionsException
                r3.<init>(r2, r7, r8)
            L77:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.functions.FirebaseFunctionsException.Companion.a(com.google.firebase.functions.FirebaseFunctionsException$Code, java.lang.String, com.google.firebase.functions.Serializer):com.google.firebase.functions.FirebaseFunctionsException");
        }

        private Companion() {
        }
    }

    static {
        f43888c = new Companion(null);
    }

    public FirebaseFunctionsException(String r3, Code r4, Object r5) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r4, TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE);
        super(r3);
        this.f43889a = r4;
        this.f43890b = r5;
    }

    public FirebaseFunctionsException(String r3, Code r4, Object r5, Throwable r6) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r4, TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE);
        Intrinsics.e(r6);
        super(r3, r6);
        this.f43889a = r4;
        this.f43890b = r5;
    }
}
