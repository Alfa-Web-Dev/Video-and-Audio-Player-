package com.example.game_lib.database;

import androidx.room.Entity;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Entity
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0015\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, d2 = {"Lcom/example/game_lib/database/GameEntity;", "", "", "id", "", "title", "url", "icon", "version", "", "timesTamp", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setId", "(I)V", "Ljava/lang/String;", "d", "c", "e", "f", "J", "()J", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GameEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f31295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f31297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f31298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f31299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f31300f;

    public GameEntity(int r3, String r4, String r5, String r6, String r7, long r8) {
        Intrinsics.h(r4, "title");
        Intrinsics.h(r5, "url");
        Intrinsics.h(r6, "icon");
        this.f31295a = r3;
        this.f31296b = r4;
        this.f31297c = r5;
        this.f31298d = r6;
        this.f31299e = r7;
        this.f31300f = r8;
    }

    public final String a() {
        return this.f31298d;
    }

    public final int b() {
        return this.f31295a;
    }

    public final long c() {
        return this.f31300f;
    }

    public final String d() {
        return this.f31296b;
    }

    public final String e() {
        return this.f31297c;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof GameEntity) == true) goto L8;
        return false;
    L8:
        GameEntity r9 = (GameEntity) r8;
        if (this.f31295a == r9.f31295a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f31296b, r9.f31296b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f31297c, r9.f31297c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f31298d, r9.f31298d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f31299e, r9.f31299e) == true) goto L24;
        return false;
    L24:
        if (this.f31300f == r9.f31300f) goto L26;
        return false;
    L26:
        return true;
    }

    public final String f() {
        return this.f31299e;
    }

    public int hashCode() {
        int r3 = ((((((Integer.hashCode(this.f31295a) * 31) + this.f31296b.hashCode()) * 31) + this.f31297c.hashCode()) * 31) + this.f31298d.hashCode()) * 31;
        String r4 = this.f31299e;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return ((r3 + r5) * 31) + Long.hashCode(this.f31300f);
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "GameEntity(id=" + this.f31295a + ", title=" + this.f31296b + ", url=" + this.f31297c + ", icon=" + this.f31298d + ", version=" + this.f31299e + ", timesTamp=" + this.f31300f + ")";
    }

    public /* synthetic */ GameEntity(int r3, String r4, String r5, String r6, String r7, long r8, int r9, DefaultConstructorMarker r10) {
        if ((r9 & 1) == 0) goto L5;
        r3 = 0;
    L5:
        this(r3, r4, r5, r6, r7, r8);
    }
}
