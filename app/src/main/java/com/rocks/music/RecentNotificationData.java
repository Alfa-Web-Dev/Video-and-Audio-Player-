package com.rocks.music;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Parcelize
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R6\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b\u001d\u0010 \"\u0004\b)\u0010\"R6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010$\u001a\u0004\b(\u0010%\"\u0004\b*\u0010'¨\u0006+"}, d2 = {"Lcom/rocks/music/RecentNotificationData;", "Landroid/os/Parcelable;", "", "type", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "pathList", "count", "Lcom/rocks/photosgallery/mediadatastore/MediaStoreData;", "photoItemsList", "<init>", "(Ljava/lang/Integer;Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/util/ArrayList;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/Integer;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "f", "(Ljava/util/ArrayList;)V", "c", "e", "g", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentNotificationData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RecentNotificationData> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f61857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f61858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f61859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList f61860d;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RecentNotificationData> {
        public Creator() {
        }

        public final RecentNotificationData a(Parcel r8) {
            Intrinsics.h(r8, "parcel");
            ArrayList r3 = null;
            if (r8.readInt() != 0) goto L5;
            Integer r4 = null;
        L6:
            ArrayList<String> r5 = r8.createStringArrayList();
            if (r8.readInt() != 0) goto L9;
            Integer r6 = null;
        L11:
            if (r8.readInt() == 0) goto L18;
            int r7 = r8.readInt();
            ArrayList r9 = new ArrayList(r7);
            int r10 = 0;
        L14:
            if (r10 == r7) goto L16;
            r9.add(r8.readSerializable());
            r10 = r10 + 1;
            goto L14
        L16:
            r3 = r9;
        L18:
            return new RecentNotificationData(r4, r5, r6, r3);
        L9:
            r6 = Integer.valueOf(r8.readInt());
            goto L11
        L5:
            r4 = Integer.valueOf(r8.readInt());
            goto L6
        }

        public final RecentNotificationData[] b(int r3) {
            return new RecentNotificationData[r3];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ RecentNotificationData createFromParcel(Parcel r3) {
            return a(r3);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ RecentNotificationData[] newArray(int r3) {
            return b(r3);
        }
    }

    static {
        CREATOR = new Creator();
    }

    public RecentNotificationData(Integer r3, ArrayList r4, Integer r5, ArrayList r6) {
        this.f61857a = r3;
        this.f61858b = r4;
        this.f61859c = r5;
        this.f61860d = r6;
    }

    public final Integer a() {
        return this.f61859c;
    }

    public final ArrayList b() {
        return this.f61858b;
    }

    public final ArrayList c() {
        return this.f61860d;
    }

    public final Integer d() {
        return this.f61857a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(Integer r3) {
        this.f61859c = r3;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecentNotificationData) == true) goto L8;
        return false;
    L8:
        RecentNotificationData r6 = (RecentNotificationData) r5;
        if (Intrinsics.c(this.f61857a, r6.f61857a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f61858b, r6.f61858b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f61859c, r6.f61859c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f61860d, r6.f61860d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final void f(ArrayList r3) {
        this.f61858b = r3;
    }

    public final void g(ArrayList r3) {
        this.f61860d = r3;
    }

    public int hashCode() {
        Integer r3 = this.f61857a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        ArrayList r7 = this.f61858b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        Integer r10 = this.f61859c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        ArrayList r13 = this.f61860d;
        if (r13 == null) goto L19;
        r4 = r13.hashCode();
    L19:
        return r12 + r4;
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

    public final void i(Integer r3) {
        this.f61857a = r3;
    }

    public String toString() {
        return "RecentNotificationData(type=" + this.f61857a + ", pathList=" + this.f61858b + ", count=" + this.f61859c + ", photoItemsList=" + this.f61860d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        Intrinsics.h(r3, "dest");
        Integer r5 = this.f61857a;
        if (r5 != null) goto L5;
        r3.writeInt(0);
    L6:
        r3.writeStringList(this.f61858b);
        Integer r6 = this.f61859c;
        if (r6 != null) goto L9;
        r3.writeInt(0);
    L10:
        ArrayList r7 = this.f61860d;
        if (r7 != null) goto L14;
        r3.writeInt(0);
        return;
    L14:
        r3.writeInt(1);
        r3.writeInt(r7.size());
        Iterator r8 = r7.iterator();
    L16:
        if (r8.hasNext() == false) goto L18;
        r3.writeSerializable((Serializable) r8.next());
        goto L16
    L18:
        return;
    L9:
        r3.writeInt(1);
        r3.writeInt(r6.intValue());
        goto L10
    L5:
        r3.writeInt(1);
        r3.writeInt(r5.intValue());
        goto L6
    }
}
