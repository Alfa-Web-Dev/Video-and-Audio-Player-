package com.rocks.widgets;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/rocks/widgets/WidgetItem;", "", "", "imageResId", "name", "", "size", "Ljava/lang/Class;", "Landroid/appwidget/AppWidgetProvider;", "providerClass", "<init>", "(IILjava/lang/String;Ljava/lang/Class;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Ljava/lang/String;", "d", "Ljava/lang/Class;", "()Ljava/lang/Class;", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WidgetItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f78438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f78439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f78440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f78441d;

    public WidgetItem(int r3, int r4, String r5, Class r6) {
        Intrinsics.h(r5, "size");
        Intrinsics.h(r6, "providerClass");
        this.f78438a = r3;
        this.f78439b = r4;
        this.f78440c = r5;
        this.f78441d = r6;
    }

    public final int a() {
        return this.f78438a;
    }

    public final int b() {
        return this.f78439b;
    }

    public final Class c() {
        return this.f78441d;
    }

    public final String d() {
        return this.f78440c;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof WidgetItem) == true) goto L8;
        return false;
    L8:
        WidgetItem r6 = (WidgetItem) r5;
        if (this.f78438a == r6.f78438a) goto L12;
        return false;
    L12:
        if (this.f78439b == r6.f78439b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f78440c, r6.f78440c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f78441d, r6.f78441d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f78438a) * 31) + Integer.hashCode(this.f78439b)) * 31) + this.f78440c.hashCode()) * 31) + this.f78441d.hashCode();
    }

    public String toString() {
        return "WidgetItem(imageResId=" + this.f78438a + ", name=" + this.f78439b + ", size=" + this.f78440c + ", providerClass=" + this.f78441d + ")";
    }
}
