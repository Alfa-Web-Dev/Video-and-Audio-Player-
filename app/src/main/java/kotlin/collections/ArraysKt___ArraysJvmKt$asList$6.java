package kotlin.collections;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"kotlin/collections/ArraysKt___ArraysJvmKt$asList$6", "Lkotlin/collections/AbstractList;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "isEmpty", "()Z", "element", "g", "(D)Z", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, CmcdData.STREAMING_FORMAT_HLS, "(I)Ljava/lang/Double;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(D)I", CampaignEx.JSON_KEY_AD_K, "d", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class ArraysKt___ArraysJvmKt$asList$6 extends AbstractList<Double> implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ double[] f86218b;

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object r3) {
        if ((r3 instanceof Double) == true) goto L7;
        return false;
    L7:
        return g(((Number) r3).doubleValue());
    }

    @Override // kotlin.collections.AbstractCollection
    public int d() {
        return this.f86218b.length;
    }

    public boolean g(double r9) {
        double[] r3 = this.f86218b;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        if (Double.doubleToLongBits(r3[r5]) == Double.doubleToLongBits(r9)) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return h(r3);
    }

    public Double h(int r4) {
        return Double.valueOf(this.f86218b[r4]);
    }

    public int i(double r8) {
        double[] r3 = this.f86218b;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        if (Double.doubleToLongBits(r3[r5]) == Double.doubleToLongBits(r8)) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r5;
    L8:
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object r3) {
        if ((r3 instanceof Double) == true) goto L7;
        return -1;
    L7:
        return i(((Number) r3).doubleValue());
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        if (this.f86218b.length != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public int k(double r9) {
        double[] r3 = this.f86218b;
        int r4 = r3.length - 1;
        if (r4 < 0) goto L10;
    L4:
        int r5 = r4 - 1;
        if (Double.doubleToLongBits(r3[r4]) == Double.doubleToLongBits(r9)) goto L6;
        if (r5 < 0) goto L10;
        r4 = r5;
        goto L4
    L6:
        return r4;
    L10:
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object r3) {
        if ((r3 instanceof Double) == true) goto L7;
        return -1;
    L7:
        return k(((Number) r3).doubleValue());
    }
}
