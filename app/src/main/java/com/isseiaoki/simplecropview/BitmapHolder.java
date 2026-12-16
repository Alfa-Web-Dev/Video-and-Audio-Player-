package com.isseiaoki.simplecropview;

import android.graphics.Bitmap;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0006j\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/isseiaoki/simplecropview/BitmapHolder;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/graphics/Bitmap;", "a", "Landroid/graphics/Bitmap;", "bitmapNew", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "filterBitmap", "c", "adjustFilter", "d", "Companion", "e", "cropLibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum BitmapHolder extends Enum<BitmapHolder> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f49795d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BitmapHolder f49796e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ BitmapHolder[] f49797f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f49798g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap f49799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f49800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f49801c;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003¨\u0006\n"}, d2 = {"Lcom/isseiaoki/simplecropview/BitmapHolder$Companion;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Bitmap;)V", "a", "cropLibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final void a() {
            BitmapHolder r3 = BitmapHolder.f49796e;
            BitmapHolder.f(r3, null);
            BitmapHolder.h(r3, null);
            BitmapHolder.i(r3, null);
        }

        public final void b(Bitmap r3) {
            BitmapHolder.h(BitmapHolder.f49796e, r3);
        }

        private Companion() {
        }
    }

    static {
        f49796e = new BitmapHolder("INSTANCE", 0);
        BitmapHolder[] r3 = d();
        f49797f = r3;
        f49798g = EnumEntriesKt.a(r3);
        f49795d = new Companion(null);
    }

    private BitmapHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ BitmapHolder[] d() {
        return new BitmapHolder[]{f49796e};
    }

    public static final /* synthetic */ void f(BitmapHolder r3, Bitmap r4) {
        r3.f49801c = r4;
    }

    public static final /* synthetic */ void h(BitmapHolder r3, Bitmap r4) {
        r3.f49799a = r4;
    }

    public static final /* synthetic */ void i(BitmapHolder r3, Bitmap r4) {
        r3.f49800b = r4;
    }

    public static BitmapHolder valueOf(String r3) {
        return (BitmapHolder) Enum.valueOf(BitmapHolder.class, r3);
    }

    public static BitmapHolder[] values() {
        return (BitmapHolder[]) f49797f.clone();
    }
}
