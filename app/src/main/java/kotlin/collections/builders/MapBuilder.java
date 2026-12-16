package kotlin.collections.builders;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u000b\b\u0000\u0018\u0000 \u001d*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005:\f\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001BG\b\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u0011J\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0013J\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0013J\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0002¢\u0006\u0004\b\u001d\u0010%J\u0017\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00028\u0000H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00192\u0006\u0010)\u001a\u00020 H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\u0013J\u0017\u0010/\u001a\u00020 2\u0006\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u0010\"J\u0017\u00100\u001a\u00020\f2\u0006\u0010&\u001a\u00028\u0000H\u0002¢\u0006\u0004\b0\u0010(J\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u00028\u0001H\u0002¢\u0006\u0004\b2\u0010(J\u0017\u00104\u001a\u00020\u00192\u0006\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u0010\u0013J\u0017\u00106\u001a\u00020\u00192\u0006\u00105\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u0010\u0013J\u001f\u00109\u001a\u00020 2\u000e\u00108\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u000307H\u0002¢\u0006\u0004\b9\u0010:J#\u0010\u0001\u001a\u00020 2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010;H\u0002¢\u0006\u0004\b\u0001\u0010=J)\u0010@\u001a\u00020 2\u0018\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010;0>H\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000107¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020 H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020 2\u0006\u0010&\u001a\u00028\u0000H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020 2\u0006\u00101\u001a\u00028\u0001H\u0016¢\u0006\u0004\bH\u0010GJ\u001a\u0010I\u001a\u0004\u0018\u00018\u00012\u0006\u0010&\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u0004\u0018\u00018\u00012\u0006\u0010&\u001a\u00028\u00002\u0006\u00101\u001a\u00028\u0001H\u0016¢\u0006\u0004\bK\u0010LJ%\u0010M\u001a\u00020\u00192\u0014\u0010?\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000107H\u0016¢\u0006\u0004\bM\u0010NJ\u0019\u0010O\u001a\u0004\u0018\u00018\u00012\u0006\u0010&\u001a\u00028\u0000H\u0016¢\u0006\u0004\bO\u0010JJ\u000f\u0010P\u001a\u00020\u0019H\u0016¢\u0006\u0004\bP\u0010\u0011J\u001a\u0010Q\u001a\u00020 2\b\u00108\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\bQ\u0010GJ\u000f\u0010R\u001a\u00020\fH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0019H\u0000¢\u0006\u0004\bW\u0010\u0011J\u0017\u0010X\u001a\u00020\f2\u0006\u0010&\u001a\u00028\u0000H\u0000¢\u0006\u0004\bX\u0010(J\u0017\u0010Y\u001a\u00020 2\u0006\u0010&\u001a\u00028\u0000H\u0000¢\u0006\u0004\bY\u0010GJ#\u0010Z\u001a\u00020 2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010;H\u0000¢\u0006\u0004\bZ\u0010=J\u001b\u0010[\u001a\u00020 2\n\u0010X\u001a\u0006\u0012\u0002\b\u00030>H\u0000¢\u0006\u0004\b[\u0010AJ#\u0010\\\u001a\u00020 2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010;H\u0000¢\u0006\u0004\b\\\u0010=J\u0017\u0010^\u001a\u00020 2\u0006\u0010]\u001a\u00028\u0001H\u0000¢\u0006\u0004\b^\u0010GJ\u001b\u0010`\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010_H\u0000¢\u0006\u0004\b`\u0010aJ\u001b\u0010c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010bH\u0000¢\u0006\u0004\bc\u0010dJ\u001b\u0010f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010eH\u0000¢\u0006\u0004\bf\u0010gR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010iR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010lR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010@R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010@R\u0016\u0010q\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010@R\u0016\u0010s\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010@R$\u0010u\u001a\u00020\f2\u0006\u00101\u001a\u00020\f8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b.\u0010@\u001a\u0004\bt\u0010SR\u001e\u0010y\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u001e\u0010}\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R&\u0010\u0081\u0001\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R'\u0010\u0084\u0001\u001a\u00020 2\u0006\u00101\u001a\u00020 8\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\bX\u0010\u0082\u0001\u001a\u0005\b\u0083\u0001\u0010ER\u0016\u0010\u0086\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010SR\u001e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0087\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008b\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R+\u0010\u0091\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u008f\u00010\u0087\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0089\u0001R\u0016\u0010\u0093\u0001\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010S¨\u0006\u009a\u0001"}, d2 = {"Lkotlin/collections/builders/MapBuilder;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "keysArray", "valuesArray", "", "presenceArray", "hashArray", "", "maxProbeDistance", "length", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;[I[III)V", "()V", "initialCapacity", "(I)V", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "M", "n", "v", "extraCapacity", "", "T", "(I)Z", "minCapacity", "u", "()[Ljava/lang/Object;", "key", "F", "(Ljava/lang/Object;)I", "updateHashArray", CampaignEx.JSON_KEY_AD_Q, "(Z)V", "newHashSize", "N", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "L", "x", "value", "y", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "P", "removedHash", "Q", "", "other", "t", "(Ljava/util/Map;)Z", "", "entry", "(Ljava/util/Map$Entry;)Z", "", TypedValues.TransitionType.S_FROM, "I", "(Ljava/util/Collection;)Z", "o", "()Ljava/util/Map;", "isEmpty", "()Z", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "(Ljava/util/Map;)V", "remove", "clear", "equals", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "p", CmcdData.OBJECT_TYPE_MANIFEST, "R", CmcdData.STREAMING_FORMAT_SS, "r", "O", "element", ExifInterface.LATITUDE_SOUTH, "Lkotlin/collections/builders/MapBuilder$KeysItr;", "H", "()Lkotlin/collections/builders/MapBuilder$KeysItr;", "Lkotlin/collections/builders/MapBuilder$ValuesItr;", "U", "()Lkotlin/collections/builders/MapBuilder$ValuesItr;", "Lkotlin/collections/builders/MapBuilder$EntriesItr;", "w", "()Lkotlin/collections/builders/MapBuilder$EntriesItr;", "a", "[Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "[I", "d", "e", "f", "g", "hashShift", CmcdData.STREAMING_FORMAT_HLS, "modCount", "D", "size", "Lkotlin/collections/builders/MapBuilderKeys;", "j", "Lkotlin/collections/builders/MapBuilderKeys;", "keysView", "Lkotlin/collections/builders/MapBuilderValues;", CampaignEx.JSON_KEY_AD_K, "Lkotlin/collections/builders/MapBuilderValues;", "valuesView", "Lkotlin/collections/builders/MapBuilderEntries;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/collections/builders/MapBuilderEntries;", "entriesView", "Z", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "isReadOnly", "B", "hashSize", "", "C", "()Ljava/util/Set;", "keys", "", ExifInterface.LONGITUDE_EAST, "()Ljava/util/Collection;", "values", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "entries", "z", "capacity", "Companion", "Itr", "KeysItr", "ValuesItr", "EntriesItr", "EntryRef", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, KMutableMap {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Companion f86310n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final MapBuilder f86311o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f86312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f86313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f86314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f86315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f86316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f86317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f86318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f86319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f86320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MapBuilderKeys f86321j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MapBuilderValues f86322k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MapBuilderEntries f86323l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f86324m;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\n\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007R&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, d2 = {"Lkotlin/collections/builders/MapBuilder$Companion;", "", "<init>", "()V", "", "capacity", "c", "(I)I", "hashSize", "d", "Lkotlin/collections/builders/MapBuilder;", "", "Empty", "Lkotlin/collections/builders/MapBuilder;", "e", "()Lkotlin/collections/builders/MapBuilder;", "MAGIC", "I", "INITIAL_CAPACITY", "INITIAL_MAX_PROBE_DISTANCE", "TOMBSTONE", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ int a(Companion r3, int r4) {
            return r3.c(r4);
        }

        public static final /* synthetic */ int b(Companion r3, int r4) {
            return r3.d(r4);
        }

        private final int c(int r3) {
            return Integer.highestOneBit(RangesKt.e(r3, 1) * 3);
        }

        private final int d(int r3) {
            return Integer.numberOfLeadingZeros(r3) + 1;
        }

        public final MapBuilder e() {
            return MapBuilder.d();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00050\u0004B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0014\u001a\u00020\u00132\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lkotlin/collections/builders/MapBuilder$EntriesItr;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlin/collections/builders/MapBuilder$Itr;", "", "", "Lkotlin/collections/builders/MapBuilder;", "map", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "Lkotlin/collections/builders/MapBuilder$EntryRef;", "j", "()Lkotlin/collections/builders/MapBuilder$EntryRef;", "", CmcdData.STREAM_TYPE_LIVE, "()I", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/StringBuilder;)V", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EntriesItr<K, V> extends Itr<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {
        public EntriesItr(MapBuilder r3) {
            Intrinsics.h(r3, "map");
            super(r3);
        }

        public EntryRef j() {
            c();
            if (d() >= MapBuilder.g(f())) goto L7;
            int r3 = d();
            h(r3 + 1);
            i(r3);
            EntryRef r4 = new EntryRef(f(), e());
            g();
            return r4;
        L7:
            throw new NoSuchElementException();
        }

        public final void k(StringBuilder r4) {
            Intrinsics.h(r4, "sb");
            if (d() >= MapBuilder.g(f())) goto L15;
            int r3 = d();
            h(r3 + 1);
            i(r3);
            Object r5 = MapBuilder.f(f())[e()];
            if (r5 != f()) goto L7;
            r4.append("(this Map)");
        L8:
            r4.append('=');
            Object[] r6 = MapBuilder.j(f());
            Intrinsics.e(r6);
            Object r7 = r6[e()];
            if (r7 != f()) goto L11;
            r4.append("(this Map)");
        L12:
            g();
            return;
        L11:
            r4.append(r7);
            goto L12
        L7:
            r4.append(r5);
            goto L8
        L15:
            throw new NoSuchElementException();
        }

        public final int l() {
            if (d() >= MapBuilder.g(f())) goto L14;
            int r3 = d();
            h(r3 + 1);
            i(r3);
            Object r4 = MapBuilder.f(f())[e()];
            int r5 = 0;
            if (r4 == null) goto L7;
            int r6 = r4.hashCode();
        L8:
            Object[] r7 = MapBuilder.j(f());
            Intrinsics.e(r7);
            Object r8 = r7[e()];
            if (r8 == null) goto L11;
            r5 = r8.hashCode();
        L11:
            int r9 = r6 ^ r5;
            g();
            return r9;
        L7:
            r6 = 0;
            goto L8
        L14:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return j();
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00028\u00032\u0006\u0010\r\u001a\u00028\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010!\u001a\u00028\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006$"}, d2 = {"Lkotlin/collections/builders/MapBuilder$EntryRef;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "Lkotlin/collections/builders/MapBuilder;", "map", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "<init>", "(Lkotlin/collections/builders/MapBuilder;I)V", "", "a", "()V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "Lkotlin/collections/builders/MapBuilder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "expectedModCount", "getKey", "()Ljava/lang/Object;", "key", "getValue", "value", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EntryRef<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MapBuilder f86325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f86326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f86327c;

        public EntryRef(MapBuilder r3, int r4) {
            Intrinsics.h(r3, "map");
            this.f86325a = r3;
            this.f86326b = r4;
            this.f86327c = MapBuilder.h(r3);
        }

        private final void a() {
            if (MapBuilder.h(this.f86325a) != this.f86327c) goto L6;
            return;
        L6:
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r3) {
            if ((r3 instanceof Map.Entry) == false) goto L10;
            Map.Entry r4 = (Map.Entry) r3;
            if (Intrinsics.c(r4.getKey(), getKey()) == true) goto L7;
            return false;
        L7:
            if (Intrinsics.c(r4.getValue(), getValue()) == false) goto L13;
            return true;
        L13:
            return false;
        L10:
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            a();
            return MapBuilder.f(this.f86325a)[this.f86326b];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            a();
            Object[] r3 = MapBuilder.j(this.f86325a);
            Intrinsics.e(r3);
            return r3[this.f86326b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object r3 = getKey();
            int r4 = 0;
            if (r3 == null) goto L5;
            int r5 = r3.hashCode();
        L6:
            Object r6 = getValue();
            if (r6 == null) goto L10;
            r4 = r6.hashCode();
        L10:
            return r5 ^ r4;
        L5:
            r5 = 0;
            goto L6
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object r4) {
            a();
            this.f86325a.p();
            Object[] r3 = MapBuilder.a(this.f86325a);
            int r5 = this.f86326b;
            Object r6 = r3[r5];
            r3[r5] = r4;
            return r6;
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder();
            r3.append(getKey());
            r3.append('=');
            r3.append(getValue());
            return r3.toString();
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\nR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001e\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006 "}, d2 = {"Lkotlin/collections/builders/MapBuilder$Itr;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "Lkotlin/collections/builders/MapBuilder;", "map", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "", "g", "()V", "", "hasNext", "()Z", "remove", "c", "a", "Lkotlin/collections/builders/MapBuilder;", "f", "()Lkotlin/collections/builders/MapBuilder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "d", "()I", CmcdData.STREAMING_FORMAT_HLS, "(I)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "lastIndex", "expectedModCount", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension
    public static class Itr<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MapBuilder f86328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f86329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f86330c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f86331d;

        public Itr(MapBuilder r3) {
            Intrinsics.h(r3, "map");
            this.f86328a = r3;
            this.f86330c = -1;
            this.f86331d = MapBuilder.h(r3);
            g();
        }

        public final void c() {
            if (MapBuilder.h(this.f86328a) != this.f86331d) goto L6;
            return;
        L6:
            throw new ConcurrentModificationException();
        }

        public final int d() {
            return this.f86329b;
        }

        public final int e() {
            return this.f86330c;
        }

        public final MapBuilder f() {
            return this.f86328a;
        }

        public final void g() {
        L3:
            if (this.f86329b >= MapBuilder.g(this.f86328a)) goto L7;
            int[] r3 = MapBuilder.i(this.f86328a);
            int r4 = this.f86329b;
            if (r3[r4] >= 0) goto L10;
            this.f86329b = r4 + 1;
            goto L3
        L10:
            return;
        }

        public final void h(int r3) {
            this.f86329b = r3;
        }

        public final boolean hasNext() {
            if (this.f86329b >= MapBuilder.g(this.f86328a)) goto L6;
            return true;
        L6:
            return false;
        }

        public final void i(int r3) {
            this.f86330c = r3;
        }

        public final void remove() {
            c();
            if (this.f86330c == (-1)) goto L7;
            this.f86328a.p();
            MapBuilder.k(this.f86328a, this.f86330c);
            this.f86330c = -1;
            this.f86331d = MapBuilder.h(this.f86328a);
            return;
        L7:
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/collections/builders/MapBuilder$KeysItr;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KeysItr<K, V> extends Itr<K, V> implements Iterator<K>, KMutableIterator {
        public KeysItr(MapBuilder r3) {
            Intrinsics.h(r3, "map");
            super(r3);
        }

        @Override // java.util.Iterator
        public Object next() {
            c();
            if (d() >= MapBuilder.g(f())) goto L7;
            int r3 = d();
            h(r3 + 1);
            i(r3);
            Object r4 = MapBuilder.f(f())[e()];
            g();
            return r4;
        L7:
            throw new NoSuchElementException();
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00028\u0003H\u0096\u0002¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/collections/builders/MapBuilder$ValuesItr;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ValuesItr<K, V> extends Itr<K, V> implements Iterator<V>, KMutableIterator {
        public ValuesItr(MapBuilder r3) {
            Intrinsics.h(r3, "map");
            super(r3);
        }

        @Override // java.util.Iterator
        public Object next() {
            c();
            if (d() >= MapBuilder.g(f())) goto L7;
            int r3 = d();
            h(r3 + 1);
            i(r3);
            Object[] r4 = MapBuilder.j(f());
            Intrinsics.e(r4);
            Object r5 = r4[e()];
            g();
            return r5;
        L7:
            throw new NoSuchElementException();
        }
    }

    static {
        f86310n = new Companion(null);
        MapBuilder r3 = new MapBuilder(0);
        r3.f86324m = true;
        f86311o = r3;
    }

    private MapBuilder(Object[] r3, Object[] r4, int[] r5, int[] r6, int r7, int r8) {
        this.f86312a = r3;
        this.f86313b = r4;
        this.f86314c = r5;
        this.f86315d = r6;
        this.f86316e = r7;
        this.f86317f = r8;
        this.f86318g = Companion.b(f86310n, B());
    }

    private final int B() {
        return this.f86315d.length;
    }

    private final int F(Object r3) {
        if (r3 == null) goto L4;
        int r4 = r3.hashCode();
    L6:
        return (r4 * (-1640531527)) >>> this.f86318g;
    L4:
        r4 = 0;
        goto L6
    }

    private final boolean I(Collection r3) {
        boolean r4 = false;
        if (r3.isEmpty() == false) goto L5;
        return false;
    L5:
        v(r3.size());
        Iterator r5 = r3.iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        if (K((Map.Entry) r5.next()) == false) goto L7;
        r4 = true;
        goto L7
    L11:
        return r4;
    }

    private final boolean K(Map.Entry r6) {
        int r3 = m(r6.getKey());
        Object[] r4 = n();
        if (r3 < 0) goto L6;
        r4[r3] = r6.getValue();
        return true;
    L6:
        int r5 = (-r3) - 1;
        Object r7 = r4[r5];
        if (Intrinsics.c(r6.getValue(), r7) == true) goto L10;
        r4[r5] = r6.getValue();
        return true;
    L10:
        return false;
    }

    private final boolean L(int r6) {
        int r3 = F(this.f86312a[r6]);
        int r4 = this.f86316e;
    L3:
        int[] r5 = this.f86315d;
        if (r5[r3] == 0) goto L5;
        r4 = r4 - 1;
        if (r4 < 0) goto L9;
        int r7 = r3 - 1;
        if (r3 == 0) goto L13;
        r3 = r7;
        goto L3
    L13:
        r3 = B() - 1;
        goto L3
    L9:
        return false;
    L5:
        r5[r3] = r6 + 1;
        this.f86314c[r6] = r3;
        return true;
    }

    private final void M() {
        this.f86319h++;
    }

    private final void N(int r4) {
        M();
        int r3 = 0;
        if (this.f86317f <= size()) goto L5;
        q(false);
    L5:
        this.f86315d = new int[r4];
        this.f86318g = Companion.b(f86310n, r4);
    L7:
        if (r3 >= this.f86317f) goto L13;
        int r5 = r3 + 1;
        if (L(r3) == false) goto L12;
        r3 = r5;
        goto L7
    L12:
        throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
    }

    private final void P(int r3) {
        ListBuilderKt.f(this.f86312a, r3);
        Object[] r4 = this.f86313b;
        if (r4 == null) goto L5;
        ListBuilderKt.f(r4, r3);
    L5:
        Q(this.f86314c[r3]);
        this.f86314c[r3] = -1;
        this.f86320i = size() - 1;
        M();
    }

    private final void Q(int r10) {
        int r3 = RangesKt.h(this.f86316e * 2, B() / 2);
        int r4 = 0;
        int r5 = r10;
    L3:
        int r6 = r10 - 1;
        if (r10 != 0) goto L6;
        r10 = B() - 1;
    L7:
        r4 = r4 + 1;
        if (r4 > this.f86316e) goto L9;
        int[] r7 = this.f86315d;
        int r8 = r7[r10];
        if (r8 == 0) goto L13;
        if (r8 >= 0) goto L19;
        r7[r5] = -1;
    L18:
        r5 = r10;
        r4 = 0;
    L22:
        r3 = r3 - 1;
        if (r3 >= 0) goto L3;
        this.f86315d[r5] = -1;
        return;
    L19:
        int r9 = r8 - 1;
        if (((F(this.f86312a[r9]) - r10) & (B() - 1)) < r4) goto L22;
        this.f86315d[r5] = r8;
        this.f86314c[r9] = r5;
        goto L18
    L13:
        r7[r5] = 0;
        return;
    L9:
        this.f86315d[r5] = 0;
        return;
    L6:
        r10 = r6;
        goto L7
    }

    private final boolean T(int r4) {
        int r3 = z();
        int r5 = this.f86317f;
        int r6 = r3 - r5;
        int r7 = r5 - size();
        if (r6 < r4) goto L5;
        return false;
    L5:
        if ((r6 + r7) >= r4) goto L7;
        return false;
    L7:
        if (r7 < (z() / 4)) goto L13;
        return true;
    L13:
        return false;
    }

    public static final /* synthetic */ Object[] a(MapBuilder r3) {
        return r3.n();
    }

    public static final /* synthetic */ MapBuilder d() {
        return f86311o;
    }

    public static final /* synthetic */ Object[] f(MapBuilder r3) {
        return r3.f86312a;
    }

    public static final /* synthetic */ int g(MapBuilder r3) {
        return r3.f86317f;
    }

    public static final /* synthetic */ int h(MapBuilder r3) {
        return r3.f86319h;
    }

    public static final /* synthetic */ int[] i(MapBuilder r3) {
        return r3.f86314c;
    }

    public static final /* synthetic */ Object[] j(MapBuilder r3) {
        return r3.f86313b;
    }

    public static final /* synthetic */ void k(MapBuilder r3, int r4) {
        r3.P(r4);
    }

    private final Object[] n() {
        Object[] r3 = this.f86313b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        Object[] r4 = ListBuilderKt.d(z());
        this.f86313b = r4;
        return r4;
    }

    private final void q(boolean r8) {
        Object[] r3 = this.f86313b;
        int r4 = 0;
        int r5 = 0;
    L3:
        int r6 = this.f86317f;
        if (r4 >= r6) goto L14;
        int[] r7 = this.f86314c;
        int r9 = r7[r4];
        if (r9 < 0) goto L13;
        Object[] r10 = this.f86312a;
        r10[r5] = r10[r4];
        if (r3 == null) goto L10;
        r3[r5] = r3[r4];
    L10:
        if (r8 == false) goto L12;
        r7[r5] = r9;
        this.f86315d[r9] = r5 + 1;
    L12:
        r5 = r5 + 1;
    L13:
        r4 = r4 + 1;
        goto L3
    L14:
        ListBuilderKt.g(this.f86312a, r5, r6);
        if (r3 == null) goto L17;
        ListBuilderKt.g(r3, r5, this.f86317f);
    L17:
        this.f86317f = r5;
    }

    private final void readObject(ObjectInputStream r3) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final boolean t(Map r3) {
        if (size() == r3.size()) goto L5;
        return false;
    L5:
        if (r(r3.entrySet()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private final void u(int r3) {
        if (r3 < 0) goto L14;
        if (r3 <= z()) goto L15;
        int r4 = AbstractList.f86191a.e(z(), r3);
        this.f86312a = ListBuilderKt.e(this.f86312a, r4);
        Object[] r5 = this.f86313b;
        if (r5 == null) goto L8;
        Object[] r6 = ListBuilderKt.e(r5, r4);
    L9:
        this.f86313b = r6;
        int[] r7 = Arrays.copyOf(this.f86314c, r4);
        Intrinsics.g(r7, "copyOf(...)");
        this.f86314c = r7;
        int r8 = Companion.a(f86310n, r4);
        if (r8 <= B()) goto L16;
        N(r8);
        return;
    L16:
        return;
    L8:
        r6 = null;
        goto L9
    L15:
        return;
    L14:
        throw new OutOfMemoryError();
    }

    private final void v(int r3) {
        if (T(r3) == false) goto L6;
        q(true);
        return;
    L6:
        u(this.f86317f + r3);
    }

    private final Object writeReplace() {
        if (this.f86324m == false) goto L7;
        return new SerializedMap(this);
    L7:
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    private final int x(Object r6) {
        int r3 = F(r6);
        int r4 = this.f86316e;
    L3:
        int r5 = this.f86315d[r3];
        if (r5 == 0) goto L5;
        if (r5 <= 0) goto L10;
        int r7 = r5 - 1;
        if (Intrinsics.c(this.f86312a[r7], r6) == false) goto L10;
        return r7;
    L10:
        r4 = r4 - 1;
        if (r4 < 0) goto L12;
        int r8 = r3 - 1;
        if (r3 == 0) goto L15;
        r3 = r8;
        goto L3
    L15:
        r3 = B() - 1;
        goto L3
    L12:
        return -1;
    L5:
        return -1;
    }

    private final int y(Object r3) {
        int r4 = this.f86317f;
    L3:
        r4 = r4 - 1;
        if (r4 < 0) goto L10;
        if (this.f86314c[r4] < 0) goto L3;
        Object[] r5 = this.f86313b;
        Intrinsics.e(r5);
        if (Intrinsics.c(r5[r4], r3) == false) goto L3;
        return r4;
    L10:
        return -1;
    }

    public Set A() {
        MapBuilderEntries r3 = this.f86323l;
        if (r3 != null) goto L6;
        MapBuilderEntries r4 = new MapBuilderEntries(this);
        this.f86323l = r4;
        return r4;
    L6:
        return r3;
    }

    public Set C() {
        MapBuilderKeys r3 = this.f86321j;
        if (r3 != null) goto L6;
        MapBuilderKeys r4 = new MapBuilderKeys(this);
        this.f86321j = r4;
        return r4;
    L6:
        return r3;
    }

    public int D() {
        return this.f86320i;
    }

    public Collection E() {
        MapBuilderValues r3 = this.f86322k;
        if (r3 != null) goto L6;
        MapBuilderValues r4 = new MapBuilderValues(this);
        this.f86322k = r4;
        return r4;
    L6:
        return r3;
    }

    public final boolean G() {
        return this.f86324m;
    }

    public final KeysItr H() {
        return new KeysItr(this);
    }

    public final boolean O(Map.Entry r4) {
        Intrinsics.h(r4, "entry");
        p();
        int r3 = x(r4.getKey());
        if (r3 >= 0) goto L5;
        return false;
    L5:
        Object[] r5 = this.f86313b;
        Intrinsics.e(r5);
        if (Intrinsics.c(r5[r3], r4.getValue()) == true) goto L8;
        return false;
    L8:
        P(r3);
        return true;
    }

    public final boolean R(Object r3) {
        p();
        int r4 = x(r3);
        if (r4 >= 0) goto L6;
        return false;
    L6:
        P(r4);
        return true;
    }

    public final boolean S(Object r3) {
        p();
        int r4 = y(r3);
        if (r4 >= 0) goto L6;
        return false;
    L6:
        P(r4);
        return true;
    }

    public final ValuesItr U() {
        return new ValuesItr(this);
    }

    @Override // java.util.Map
    public void clear() {
        p();
        int r3 = this.f86317f - 1;
        if (r3 < 0) goto L10;
        int r4 = 0;
    L5:
        int[] r5 = this.f86314c;
        int r6 = r5[r4];
        if (r6 < 0) goto L8;
        this.f86315d[r6] = 0;
        r5[r4] = -1;
    L8:
        if (r4 == r3) goto L10;
        r4 = r4 + 1;
    L10:
        ListBuilderKt.g(this.f86312a, 0, this.f86317f);
        Object[] r7 = this.f86313b;
        if (r7 == null) goto L13;
        ListBuilderKt.g(r7, 0, this.f86317f);
    L13:
        this.f86320i = 0;
        this.f86317f = 0;
        M();
    }

    @Override // java.util.Map
    public boolean containsKey(Object r3) {
        if (x(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object r3) {
        if (y(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return A();
    }

    @Override // java.util.Map
    public boolean equals(Object r3) {
        if (r3 != this) goto L4;
        return true;
    L4:
        if ((r3 instanceof Map) == true) goto L6;
        return false;
    L6:
        if (t((Map) r3) == true) goto L13;
        return false;
    L13:
        return true;
    }

    @Override // java.util.Map
    public Object get(Object r3) {
        int r4 = x(r3);
        if (r4 >= 0) goto L6;
        return null;
    L6:
        Object[] r5 = this.f86313b;
        Intrinsics.e(r5);
        return r5[r4];
    }

    @Override // java.util.Map
    public int hashCode() {
        EntriesItr r3 = w();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r4 + r3.l();
        goto L4
    L6:
        return r4;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return C();
    }

    public final int m(Object r8) {
        p();
    L3:
        int r3 = F(r8);
        int r4 = RangesKt.h(this.f86316e * 2, B() / 2);
        int r5 = 0;
    L4:
        int r6 = this.f86315d[r3];
        if (r6 <= 0) goto L7;
        if (Intrinsics.c(this.f86312a[r6 - 1], r8) == true) goto L16;
        r5 = r5 + 1;
        if (r5 > r4) goto L19;
        int r7 = r3 - 1;
        if (r3 == 0) goto L22;
        r3 = r7;
        goto L4
    L22:
        r3 = B() - 1;
        goto L4
    L19:
        N(B() * 2);
        goto L3
    L16:
        return -r6;
    L7:
        if (this.f86317f < z()) goto L9;
        v(1);
        goto L3
    L9:
        int r9 = this.f86317f;
        int r10 = r9 + 1;
        this.f86317f = r10;
        this.f86312a[r9] = r8;
        this.f86314c[r9] = r3;
        this.f86315d[r3] = r10;
        this.f86320i = size() + 1;
        M();
        if (r5 <= this.f86316e) goto L12;
        this.f86316e = r5;
    L12:
        return r9;
    }

    public final Map o() {
        p();
        this.f86324m = true;
        if (size() <= 0) goto L5;
        return this;
    L5:
        MapBuilder r3 = f86311o;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return r3;
    }

    public final void p() {
        if (this.f86324m == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public Object put(Object r3, Object r4) {
        p();
        int r5 = m(r3);
        Object[] r6 = n();
        if (r5 >= 0) goto L6;
        int r7 = (-r5) - 1;
        Object r8 = r6[r7];
        r6[r7] = r4;
        return r8;
    L6:
        r6[r5] = r4;
        return null;
    }

    @Override // java.util.Map
    public void putAll(Map r3) {
        Intrinsics.h(r3, TypedValues.TransitionType.S_FROM);
        p();
        I(r3.entrySet());
    }

    public final boolean r(Collection r3) {
        Intrinsics.h(r3, CmcdData.OBJECT_TYPE_MANIFEST);
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        Object r5 = r4.next();
        if (r5 == null) goto L9;
        if (s((Map.Entry) r5) == true) goto L4;
    L9:
        return false;
    L10:
        return true;
    }

    @Override // java.util.Map
    public Object remove(Object r3) {
        p();
        int r4 = x(r3);
        if (r4 >= 0) goto L6;
        return null;
    L6:
        Object[] r5 = this.f86313b;
        Intrinsics.e(r5);
        Object r6 = r5[r4];
        P(r4);
        return r6;
    }

    public final boolean s(Map.Entry r3) {
        Intrinsics.h(r3, "entry");
        int r4 = x(r3.getKey());
        if (r4 >= 0) goto L6;
        return false;
    L6:
        Object[] r5 = this.f86313b;
        Intrinsics.e(r5);
        return Intrinsics.c(r5[r4], r3.getValue());
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return D();
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder((size() * 3) + 2);
        r3.append("{");
        EntriesItr r4 = w();
        int r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L8;
        if (r5 <= 0) goto L7;
        r3.append(", ");
    L7:
        r4.k(r3);
        r5 = r5 + 1;
        goto L4
    L8:
        r3.append("}");
        String r6 = r3.toString();
        Intrinsics.g(r6, "toString(...)");
        return r6;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return E();
    }

    public final EntriesItr w() {
        return new EntriesItr(this);
    }

    public final int z() {
        return this.f86312a.length;
    }

    public MapBuilder() {
        this(8);
    }

    public MapBuilder(int r8) {
        this(ListBuilderKt.d(r8), null, new int[r8], new int[Companion.a(f86310n, r8)], 2, 0);
    }
}
