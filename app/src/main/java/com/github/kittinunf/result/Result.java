package com.github.kittinunf.result;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.inmobi.unification.sdk.InitializationStatus;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.Exception;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \b*\u0006\b\u0000\u0010\u0001 \u0001*\u000e\b\u0001\u0010\u0004 \u0001*\u00060\u0002j\u0002`\u00032\u00020\u0005:\u0003\n\u000b\fB\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\t\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/github/kittinunf/result/Result;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Ljava/lang/Exception;", "Lkotlin/Exception;", ExifInterface.LONGITUDE_EAST, "", "<init>", "()V", "a", "()Ljava/lang/Object;", "Companion", "Failure", InitializationStatus.SUCCESS, "Lcom/github/kittinunf/result/Result$Success;", "Lcom/github/kittinunf/result/Result$Failure;", "result"}, k = 1, mv = {1, 4, 0})
public abstract class Result<V, E extends Exception> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f32485a = null;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\b\"\f\b\u0002\u0010\u0006*\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00028\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00020\r\"\u0004\b\u0002\u0010\u000b2\u0006\u0010\f\u001a\u00028\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0012\"\u0004\b\u0002\u0010\u000b\"\f\b\u0003\u0010\u0006*\u00060\u0004j\u0002`\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/github/kittinunf/result/Result$Companion;", "", "<init>", "()V", "Ljava/lang/Exception;", "Lkotlin/Exception;", ExifInterface.LONGITUDE_EAST, "ex", "Lcom/github/kittinunf/result/Result$Failure;", "a", "(Ljava/lang/Exception;)Lcom/github/kittinunf/result/Result$Failure;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "v", "Lcom/github/kittinunf/result/Result$Success;", "c", "(Ljava/lang/Object;)Lcom/github/kittinunf/result/Result$Success;", "Lkotlin/Function0;", "f", "Lcom/github/kittinunf/result/Result;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;)Lcom/github/kittinunf/result/Result;", "result"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public final Failure a(Exception r3) {
            Intrinsics.h(r3, "ex");
            return new Failure(r3);
        }

        public final Result b(Function0 r3) {
            Intrinsics.h(r3, "f");
            return c(r3.invoke());
        L5:
            e = move-exception;
            return a(e);
        }

        public final Success c(Object r3) {
            return new Success(r3);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000*\u000e\b\u0002\u0010\u0003 \u0001*\u00060\u0001j\u0002`\u00022\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00028\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/github/kittinunf/result/Result$Failure;", "Ljava/lang/Exception;", "Lkotlin/Exception;", ExifInterface.LONGITUDE_EAST, "Lcom/github/kittinunf/result/Result;", "", "error", "<init>", "(Ljava/lang/Exception;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Void;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Exception;", "c", "()Ljava/lang/Exception;", "result"}, k = 1, mv = {1, 4, 0})
    public static final class Failure<E extends Exception> extends Result {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Exception f32487b;

        public Failure(Exception r3) {
            Intrinsics.h(r3, "error");
            super(null);
            this.f32487b = r3;
        }

        @Override // com.github.kittinunf.result.Result
        public /* bridge */ /* synthetic */ Object a() {
            return b();
        }

        public Void b() {
            throw this.f32487b;
        }

        public final Exception c() {
            return this.f32487b;
        }

        public boolean equals(Object r3) {
            if (this != r3) goto L6;
            return true;
        L6:
            if ((r3 instanceof Failure) == true) goto L8;
            return false;
        L8:
            if (Intrinsics.c(this.f32487b, ((Failure) r3).f32487b) == false) goto L12;
            return true;
        L12:
            return false;
        }

        public int hashCode() {
            return this.f32487b.hashCode();
        }

        public String toString() {
            return "[Failure: " + this.f32487b + ']';
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000*\u0006\b\u0002\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/github/kittinunf/result/Result$Success;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/github/kittinunf/result/Result;", "", "value", "<init>", "(Ljava/lang/Object;)V", "a", "()Ljava/lang/Object;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "result"}, k = 1, mv = {1, 4, 0})
    public static final class Success<V> extends Result {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f32488b;

        public Success(Object r3) {
            super(null);
            this.f32488b = r3;
        }

        @Override // com.github.kittinunf.result.Result
        public Object a() {
            return this.f32488b;
        }

        public final Object b() {
            return this.f32488b;
        }

        public boolean equals(Object r3) {
            if (this != r3) goto L6;
            return true;
        L6:
            if ((r3 instanceof Success) == true) goto L8;
            return false;
        L8:
            if (Intrinsics.c(this.f32488b, ((Success) r3).f32488b) == false) goto L12;
            return true;
        L12:
            return false;
        }

        public int hashCode() {
            Object r3 = this.f32488b;
            if (r3 != null) goto L5;
            return 0;
        L5:
            return r3.hashCode();
        }

        public String toString() {
            return "[Success: " + this.f32488b + ']';
        }
    }

    static {
        f32485a = new Companion(null);
    }

    private Result() {
    }

    public abstract Object a();

    public /* synthetic */ Result(DefaultConstructorMarker r3) {
        this();
    }
}
