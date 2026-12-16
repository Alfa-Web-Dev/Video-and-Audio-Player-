package com.example.common_player.subtitle_translation;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/example/common_player/subtitle_translation/TextRecResult;", "", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "OnSuccess", "OnFailure", "OnCanceled", "Lcom/example/common_player/subtitle_translation/TextRecResult$OnCanceled;", "Lcom/example/common_player/subtitle_translation/TextRecResult$OnFailure;", "Lcom/example/common_player/subtitle_translation/TextRecResult$OnSuccess;", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class TextRecResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29952a;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/example/common_player/subtitle_translation/TextRecResult$OnCanceled;", "Lcom/example/common_player/subtitle_translation/TextRecResult;", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OnCanceled extends TextRecResult {
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/example/common_player/subtitle_translation/TextRecResult$OnFailure;", "Lcom/example/common_player/subtitle_translation/TextRecResult;", PglCryptUtils.KEY_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OnFailure extends TextRecResult {
        public OnFailure(String r3) {
            Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
            super(r3, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/example/common_player/subtitle_translation/TextRecResult$OnSuccess;", "Lcom/example/common_player/subtitle_translation/TextRecResult;", "", "text", "detectedSourceLang", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "getDetectedSourceLang", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OnSuccess extends TextRecResult {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f29953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f29954c;

        public OnSuccess(String r3, String r4) {
            Intrinsics.h(r3, "text");
            super(r3, null);
            this.f29953b = r3;
            this.f29954c = r4;
        }

        public final String b() {
            return this.f29953b;
        }

        public /* synthetic */ OnSuccess(String r3, String r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 2) == 0) goto L5;
            r4 = "";
        L5:
            this(r3, r4);
        }
    }

    public /* synthetic */ TextRecResult(String r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    public final String a() {
        return this.f29952a;
    }

    private TextRecResult(String r3) {
        this.f29952a = r3;
    }
}
