package com.rock.premium;

import androidx.recyclerview.widget.DiffUtil;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/rock/premium/ScrollableItem;", "", "", "name", "", "resId", "bg", "<init>", "(Ljava/lang/String;II)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "getBg", "d", "Companion", "premium_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScrollableItem {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f59813d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final DiffUtil.ItemCallback f59814e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f59816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f59817c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/rock/premium/ScrollableItem$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/rock/premium/ScrollableItem;", "DIFF_CALLBACK", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "a", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "premium_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final DiffUtil.ItemCallback a() {
            return ScrollableItem.a();
        }

        private Companion() {
        }
    }

    static {
        f59813d = new Companion(null);
        f59814e = new ScrollableItem$Companion$DIFF_CALLBACK$1();
    }

    public ScrollableItem(String r3, int r4, int r5) {
        Intrinsics.h(r3, "name");
        this.f59815a = r3;
        this.f59816b = r4;
        this.f59817c = r5;
    }

    public static final /* synthetic */ DiffUtil.ItemCallback a() {
        return f59814e;
    }

    public final String b() {
        return this.f59815a;
    }

    public final int c() {
        return this.f59816b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ScrollableItem) == true) goto L8;
        return false;
    L8:
        ScrollableItem r6 = (ScrollableItem) r5;
        if (Intrinsics.c(this.f59815a, r6.f59815a) == true) goto L12;
        return false;
    L12:
        if (this.f59816b == r6.f59816b) goto L15;
        return false;
    L15:
        if (this.f59817c == r6.f59817c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.f59815a.hashCode() * 31) + Integer.hashCode(this.f59816b)) * 31) + Integer.hashCode(this.f59817c);
    }

    public String toString() {
        return "ScrollableItem(name=" + this.f59815a + ", resId=" + this.f59816b + ", bg=" + this.f59817c + ")";
    }

    public /* synthetic */ ScrollableItem(String r3, int r4, int r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L5;
        r5 = 0;
    L5:
        this(r3, r4, r5);
    }
}
