package com.example.game_lib;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u001b\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/example/game_lib/GameSaveDataClass;", "Ljava/io/Serializable;", "", "title", "fName", "id", "oldVersion", "zipUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "d", "c", "g", CmcdData.STREAMING_FORMAT_HLS, "e", "j", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GameSaveDataClass implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f31064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f31066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f31067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f31068e;

    public GameSaveDataClass(String r3, String r4, String r5, String r6, String r7) {
        this.f31064a = r3;
        this.f31065b = r4;
        this.f31066c = r5;
        this.f31067d = r6;
        this.f31068e = r7;
    }

    public final String d() {
        return this.f31065b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameSaveDataClass) == true) goto L8;
        return false;
    L8:
        GameSaveDataClass r6 = (GameSaveDataClass) r5;
        if (Intrinsics.c(this.f31064a, r6.f31064a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f31065b, r6.f31065b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f31066c, r6.f31066c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f31067d, r6.f31067d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f31068e, r6.f31068e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final String g() {
        return this.f31066c;
    }

    public final String h() {
        return this.f31067d;
    }

    public int hashCode() {
        String r3 = this.f31064a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f31065b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f31066c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.f31067d;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.f31068e;
        if (r16 == null) goto L23;
        r4 = r16.hashCode();
    L23:
        return r15 + r4;
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String i() {
        return this.f31064a;
    }

    public final String j() {
        return this.f31068e;
    }

    public String toString() {
        return "GameSaveDataClass(title=" + this.f31064a + ", fName=" + this.f31065b + ", id=" + this.f31066c + ", oldVersion=" + this.f31067d + ", zipUrl=" + this.f31068e + ")";
    }
}
