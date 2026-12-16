package com.google.firebase.functions;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/google/firebase/functions/StreamResponse;", "", "<init>", "()V", "Message", "Result", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StreamResponse {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/firebase/functions/StreamResponse$Message;", "Lcom/google/firebase/functions/StreamResponse;", "Lcom/google/firebase/functions/HttpsCallableResult;", PglCryptUtils.KEY_MESSAGE, "<init>", "(Lcom/google/firebase/functions/HttpsCallableResult;)V", "a", "Lcom/google/firebase/functions/HttpsCallableResult;", "getMessage", "()Lcom/google/firebase/functions/HttpsCallableResult;", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Message extends StreamResponse {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpsCallableResult f43949a;

        public Message(HttpsCallableResult r3) {
            Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
            super(null);
            this.f43949a = r3;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/firebase/functions/StreamResponse$Result;", "Lcom/google/firebase/functions/StreamResponse;", "Lcom/google/firebase/functions/HttpsCallableResult;", "result", "<init>", "(Lcom/google/firebase/functions/HttpsCallableResult;)V", "a", "Lcom/google/firebase/functions/HttpsCallableResult;", "getResult", "()Lcom/google/firebase/functions/HttpsCallableResult;", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Result extends StreamResponse {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpsCallableResult f43950a;

        public Result(HttpsCallableResult r3) {
            Intrinsics.h(r3, "result");
            super(null);
            this.f43950a = r3;
        }
    }

    public /* synthetic */ StreamResponse(DefaultConstructorMarker r3) {
        this();
    }

    private StreamResponse() {
    }
}
