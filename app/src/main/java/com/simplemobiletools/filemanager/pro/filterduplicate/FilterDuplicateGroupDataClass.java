package com.simplemobiletools.filemanager.pro.filterduplicate;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R2\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/simplemobiletools/filemanager/pro/filterduplicate/FilterDuplicateGroupDataClass;", "", "Ljava/util/ArrayList;", "Lcom/simplemobiletools/filemanager/pro/models/ListItem;", "Lkotlin/collections/ArrayList;", "listOfItems", "", "isSelected", "", "selectedItemsCount", "<init>", "(Ljava/util/ArrayList;ZI)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "setListOfItems", "(Ljava/util/ArrayList;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "()Z", "d", "(Z)V", "I", "e", "(I)V", "file-manager_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FilterDuplicateGroupDataClass {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f79191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f79192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f79193c;

    public FilterDuplicateGroupDataClass(ArrayList r3, boolean r4, int r5) {
        Intrinsics.h(r3, "listOfItems");
        this.f79191a = r3;
        this.f79192b = r4;
        this.f79193c = r5;
    }

    public final ArrayList a() {
        return this.f79191a;
    }

    public final int b() {
        return this.f79193c;
    }

    public final boolean c() {
        return this.f79192b;
    }

    public final void d(boolean r3) {
        this.f79192b = r3;
    }

    public final void e(int r3) {
        this.f79193c = r3;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FilterDuplicateGroupDataClass) == true) goto L8;
        return false;
    L8:
        FilterDuplicateGroupDataClass r6 = (FilterDuplicateGroupDataClass) r5;
        if (Intrinsics.c(this.f79191a, r6.f79191a) == true) goto L12;
        return false;
    L12:
        if (this.f79192b == r6.f79192b) goto L15;
        return false;
    L15:
        if (this.f79193c == r6.f79193c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.f79191a.hashCode() * 31) + Boolean.hashCode(this.f79192b)) * 31) + Integer.hashCode(this.f79193c);
    }

    public String toString() {
        return "FilterDuplicateGroupDataClass(listOfItems=" + this.f79191a + ", isSelected=" + this.f79192b + ", selectedItemsCount=" + this.f79193c + ")";
    }
}
