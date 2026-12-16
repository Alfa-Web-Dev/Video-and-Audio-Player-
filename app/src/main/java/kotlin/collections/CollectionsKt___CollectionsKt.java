package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\u001a-\u0010\u0005\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001aF\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u000b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0014\u0010\u0010\u001a\u001f\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0015\u0010\u0013\u001a'\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a*\u0010\u0018\u001a\u00020\u0007\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a*\u0010\u001a\u001a\u00020\u0007\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u001c\u0010\u0010\u001a\u001d\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u001d\u0010\u0013\u001a\u001f\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u001e\u0010\u0010\u001a\u001f\u0010\u001f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u001f\u0010\u0013\u001a'\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b%\u0010\u0010\u001a\u001d\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b&\u0010\u0013\u001a\u001f\u0010'\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b'\u0010\u0010\u001a\u001f\u0010(\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b(\u0010\u0013\u001a+\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010)\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+\u001a+\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010)\u001a\u00020\u0007¢\u0006\u0004\b,\u0010-\u001a=\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a)\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\u0001*\u000201*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b2\u00103\u001a=\u00107\u001a\u00028\u0000\"\u0010\b\u0000\u00105*\n\u0012\u0006\b\u0000\u0012\u00028\u000104\"\b\b\u0001\u0010\u0001*\u000201*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00022\u0006\u00106\u001a\u00028\u0000¢\u0006\u0004\b7\u00108\u001a+\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<\u001a+\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010)\u001a\u00020\u0007¢\u0006\u0004\b=\u0010+\u001a+\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010)\u001a\u00020\u0007¢\u0006\u0004\b>\u0010-\u001a#\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b?\u00103\u001a'\u0010C\u001a\u00020B\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000@*\b\u0012\u0004\u0012\u00028\u00000A¢\u0006\u0004\bC\u0010D\u001a-\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000@*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bE\u00103\u001a?\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\u0010H\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Fj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`G¢\u0006\u0004\bI\u0010J\u001a\u0017\u0010L\u001a\u00020K*\b\u0012\u0004\u0012\u00020\u00040 ¢\u0006\u0004\bL\u0010M\u001a\u0017\u0010P\u001a\u00020O*\b\u0012\u0004\u0012\u00020N0 ¢\u0006\u0004\bP\u0010Q\u001a\u0017\u0010T\u001a\u00020S*\b\u0012\u0004\u0012\u00020R0 ¢\u0006\u0004\bT\u0010U\u001a\u0017\u0010W\u001a\u00020V*\b\u0012\u0004\u0012\u00020\u00070 ¢\u0006\u0004\bW\u0010X\u001a\u0017\u0010[\u001a\u00020Z*\b\u0012\u0004\u0012\u00020Y0 ¢\u0006\u0004\b[\u0010\\\u001a7\u0010]\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u0010\b\u0001\u00105*\n\u0012\u0006\b\u0000\u0012\u00028\u000004*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u00106\u001a\u00028\u0001¢\u0006\u0004\b]\u00108\u001a-\u0010`\u001a\u0012\u0012\u0004\u0012\u00028\u00000^j\b\u0012\u0004\u0012\u00028\u0000`_\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b`\u0010a\u001a#\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bb\u00103\u001a#\u0010c\u001a\b\u0012\u0004\u0012\u00028\u00000A\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bc\u00103\u001a#\u0010d\u001a\b\u0012\u0004\u0012\u00028\u00000A\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000 ¢\u0006\u0004\bd\u0010e\u001a#\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000f\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bg\u0010h\u001aC\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010i*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010j\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\bk\u00100\u001a)\u0010m\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000l0\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bm\u0010n\u001a#\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bo\u00103\u001a4\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000f\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0004¢\u0006\u0004\bq\u0010r\u001a#\u0010t\u001a\b\u0012\u0004\u0012\u00028\u00000s\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bt\u0010h\u001a4\u0010u\u001a\b\u0012\u0004\u0012\u00028\u00000f\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0004¢\u0006\u0004\bu\u0010r\u001a7\u0010v\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\bv\u0010w\u001a+\u0010x\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000@*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\bx\u0010y\u001a3\u0010{\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010z\u001a\u00020\u0007H\u0007¢\u0006\u0004\b{\u0010+\u001a.\u0010|\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b|\u0010}\u001a5\u0010\u007f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010~\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001\u001a0\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0005\b\u0081\u0001\u0010}\u001a1\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a7\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010~\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0080\u0001\u001a7\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000 2\f\u0010~\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001\u001aL\u0010\u0089\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010z\u001a\u00020\u00072\t\b\u0002\u0010\u0087\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001\u001aJ\u0010\u008c\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u008b\u00010\u0011\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010i*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0086\u0004¢\u0006\u0006\b\u008c\u0001\u0010\u0080\u0001\u001a4\u0010\u008d\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u008b\u00010\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0005\b\u008d\u0001\u00103\u001a\u008e\u0001\u0010\u0098\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u000f\b\u0001\u0010\u0090\u0001*\b0\u008e\u0001j\u0003`\u008f\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0007\u0010\u0091\u0001\u001a\u00028\u00012\n\b\u0002\u0010\u0093\u0001\u001a\u00030\u0092\u00012\n\b\u0002\u0010\u0094\u0001\u001a\u00030\u0092\u00012\n\b\u0002\u0010\u0095\u0001\u001a\u00030\u0092\u00012\t\b\u0002\u0010\u0096\u0001\u001a\u00020\u00072\n\b\u0002\u0010\u0097\u0001\u001a\u00030\u0092\u00012\u0017\b\u0002\u0010j\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0092\u0001\u0018\u00010\u000b¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001\u001au\u0010\u009b\u0001\u001a\u00030\u009a\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u0093\u0001\u001a\u00030\u0092\u00012\n\b\u0002\u0010\u0094\u0001\u001a\u00030\u0092\u00012\n\b\u0002\u0010\u0095\u0001\u001a\u00030\u0092\u00012\t\b\u0002\u0010\u0096\u0001\u001a\u00020\u00072\n\b\u0002\u0010\u0097\u0001\u001a\u00030\u0092\u00012\u0017\b\u0002\u0010j\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0092\u0001\u0018\u00010\u000b¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a'\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u009d\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u001d\u0010¡\u0001\u001a\u00030 \u0001*\b\u0012\u0004\u0012\u00020R0\u0002H\u0007¢\u0006\u0006\b¡\u0001\u0010¢\u0001\u001a\u001e\u0010£\u0001\u001a\u00030 \u0001*\t\u0012\u0005\u0012\u00030 \u00010\u0002H\u0007¢\u0006\u0006\b£\u0001\u0010¢\u0001\u001a\u001c\u0010¤\u0001\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0006\b¤\u0001\u0010¥\u0001\u001a\u001c\u0010¦\u0001\u001a\u00020Y*\b\u0012\u0004\u0012\u00020Y0\u0002H\u0007¢\u0006\u0006\b¦\u0001\u0010§\u0001\u001a\u001c\u0010¨\u0001\u001a\u00020R*\b\u0012\u0004\u0012\u00020R0\u0002H\u0007¢\u0006\u0006\b¨\u0001\u0010©\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006ª\u0001"}, d2 = {"Lkotlin/internal/OnlyInputTypes;", "T", "", "element", "", "g0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Z", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "k0", "(Ljava/lang/Iterable;I)Ljava/lang/Object;", "Lkotlin/Function1;", "defaultValue", "m0", "(Ljava/lang/Iterable;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "q0", "(Ljava/lang/Iterable;)Ljava/lang/Object;", "", "r0", "(Ljava/util/List;)Ljava/lang/Object;", "s0", "t0", "u0", "(Ljava/util/List;I)Ljava/lang/Object;", "v0", "(Ljava/lang/Iterable;Ljava/lang/Object;)I", "w0", "(Ljava/util/List;Ljava/lang/Object;)I", "C0", "D0", "E0", "F0", "", "Lkotlin/random/Random;", "random", "O0", "(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;", "Q0", "R0", "S0", "T0", "n", "i0", "(Ljava/lang/Iterable;I)Ljava/util/List;", "j0", "(Ljava/util/List;I)Ljava/util/List;", "predicate", "n0", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "o0", "(Ljava/lang/Iterable;)Ljava/util/List;", "", "C", "destination", "p0", "(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;", "Lkotlin/ranges/IntRange;", "indices", "U0", "(Ljava/util/List;Lkotlin/ranges/IntRange;)Ljava/util/List;", "b1", "c1", "P0", "", "", "", "V0", "(Ljava/util/List;)V", "W0", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "X0", "(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;", "", "d1", "(Ljava/util/Collection;)[Z", "", "", "e1", "(Ljava/util/Collection;)[B", "", "", "g1", "(Ljava/util/Collection;)[F", "", "i1", "(Ljava/util/Collection;)[I", "", "", "k1", "(Ljava/util/Collection;)[J", "f1", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "h1", "(Ljava/lang/Iterable;)Ljava/util/HashSet;", "j1", "l1", "m1", "(Ljava/util/Collection;)Ljava/util/List;", "", "o1", "(Ljava/lang/Iterable;)Ljava/util/Set;", "R", "transform", "G0", "Lkotlin/collections/IndexedValue;", "r1", "(Ljava/lang/Iterable;)Ljava/lang/Iterable;", "h0", "other", "x0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;", "", "n1", "p1", "b0", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z", "H0", "(Ljava/lang/Iterable;)Ljava/lang/Comparable;", "size", "f0", "J0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;", "elements", "I0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;", "L0", "N0", "(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;", "K0", "M0", "(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;", "step", "partialWindows", "q1", "(Ljava/lang/Iterable;IIZ)Ljava/util/List;", "Lkotlin/Pair;", "t1", "u1", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "y0", "(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "A0", "(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "Lkotlin/sequences/Sequence;", "c0", "(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;", "", "e0", "(Ljava/lang/Iterable;)D", "d0", "Z0", "(Ljava/lang/Iterable;)I", "a1", "(Ljava/lang/Iterable;)J", "Y0", "(Ljava/lang/Iterable;)F", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
@SourceDebugExtension
class CollectionsKt___CollectionsKt extends CollectionsKt___CollectionsJvmKt {
    public static final String A0(Iterable r9, CharSequence r10, CharSequence r11, CharSequence r12, int r13, CharSequence r14, Function1 r15) {
        Intrinsics.h(r9, "<this>");
        Intrinsics.h(r10, "separator");
        Intrinsics.h(r11, "prefix");
        Intrinsics.h(r12, "postfix");
        Intrinsics.h(r14, "truncated");
        return ((StringBuilder) y0(r9, new StringBuilder(), r10, r11, r12, r13, r14, r15)).toString();
    }

    public static /* synthetic */ String B0(Iterable r3, CharSequence r4, CharSequence r5, CharSequence r6, int r7, CharSequence r8, Function1 r9, int r10, Object r11) {
        if ((r10 & 1) == 0) goto L6;
        r4 = ", ";
    L6:
        if ((r10 & 2) == 0) goto L9;
        r5 = "";
    L9:
        if ((r10 & 4) == 0) goto L12;
        r6 = "";
    L12:
        if ((r10 & 8) == 0) goto L15;
        r7 = -1;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r8 = "...";
    L18:
        if ((r10 & 32) == 0) goto L20;
        r9 = null;
    L20:
        CharSequence r12 = r8;
        Function1 r13 = r9;
        CharSequence r14 = r6;
        int r15 = r7;
        return A0(r3, r4, r5, r14, r15, r12, r13);
    }

    public static Object C0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof List) == true) goto L5;
        Iterator r4 = r3.iterator();
        if (r4.hasNext() == false) goto L14;
        Object r5 = r4.next();
    L10:
        if (r4.hasNext() == false) goto L12;
        r5 = r4.next();
        goto L10
    L12:
        return r5;
    L14:
        throw new NoSuchElementException("Collection is empty.");
    L5:
        return D0((List) r3);
    }

    public static Object D0(List r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.isEmpty() == true) goto L7;
        return r3.get(CollectionsKt__CollectionsKt.p(r3));
    L7:
        throw new NoSuchElementException("List is empty.");
    }

    public static Object E0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof List) == false) goto L9;
        List r4 = (List) r3;
        if (r4.isEmpty() == false) goto L8;
        return null;
    L8:
        return r4.get(r4.size() - 1);
    L9:
        Iterator r5 = r3.iterator();
        if (r5.hasNext() == true) goto L12;
        return null;
    L12:
        Object r6 = r5.next();
    L14:
        if (r5.hasNext() == false) goto L16;
        r6 = r5.next();
        goto L14
    L16:
        return r6;
    }

    public static Object F0(List r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.isEmpty() == false) goto L7;
        return null;
    L7:
        return r3.get(r3.size() - 1);
    }

    public static List G0(Iterable r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "transform");
        ArrayList r5 = new ArrayList(CollectionsKt__IterablesKt.y(r3, 10));
        Iterator r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r5.add(r4.invoke(r6.next()));
        goto L4
    L6:
        return r5;
    }

    public static Comparable H0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        Iterator r4 = r3.iterator();
        if (r4.hasNext() == true) goto L6;
        return null;
    L6:
        Comparable r5 = (Comparable) r4.next();
    L8:
        if (r4.hasNext() == false) goto L12;
        Comparable r6 = (Comparable) r4.next();
        if (r5.compareTo(r6) <= 0) goto L8;
        r5 = r6;
        goto L8
    L12:
        return r5;
    }

    public static List I0(Iterable r3, Iterable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "elements");
        Collection r5 = CollectionsKt__MutableCollectionsKt.F(r4);
        if (r5.isEmpty() == true) goto L5;
        ArrayList r6 = new ArrayList();
        Iterator r7 = r3.iterator();
    L8:
        if (r7.hasNext() == false) goto L12;
        Object r8 = r7.next();
        if (r5.contains(r8) == true) goto L8;
        r6.add(r8);
        goto L8
    L12:
        return r6;
    L5:
        return j1(r3);
    }

    public static List J0(Iterable r6, Object r7) {
        Intrinsics.h(r6, "<this>");
        ArrayList r3 = new ArrayList(CollectionsKt__IterablesKt.y(r6, 10));
        Iterator r8 = r6.iterator();
        boolean r4 = false;
    L4:
        if (r8.hasNext() == false) goto L12;
        Object r5 = r8.next();
        boolean r9 = true;
        if (r4 == false) goto L8;
    L10:
        if (r9 == false) goto L4;
        r3.add(r5);
        goto L4
    L8:
        if (Intrinsics.c(r5, r7) == false) goto L10;
        r4 = true;
        r9 = false;
        goto L10
    L12:
        return r3;
    }

    public static List K0(Iterable r3, Iterable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "elements");
        if ((r3 instanceof Collection) == true) goto L5;
        ArrayList r5 = new ArrayList();
        CollectionsKt__MutableCollectionsKt.D(r5, r3);
        CollectionsKt__MutableCollectionsKt.D(r5, r4);
        return r5;
    L5:
        return M0((Collection) r3, r4);
    }

    public static List L0(Iterable r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == true) goto L5;
        ArrayList r5 = new ArrayList();
        CollectionsKt__MutableCollectionsKt.D(r5, r3);
        r5.add(r4);
        return r5;
    L5:
        return N0((Collection) r3, r4);
    }

    public static List M0(Collection r3, Iterable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "elements");
        if ((r4 instanceof Collection) == false) goto L6;
        Collection r5 = (Collection) r4;
        ArrayList r6 = new ArrayList(r3.size() + r5.size());
        r6.addAll(r3);
        r6.addAll(r5);
        return r6;
    L6:
        ArrayList r7 = new ArrayList(r3);
        CollectionsKt__MutableCollectionsKt.D(r7, r4);
        return r7;
    }

    public static List N0(Collection r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        ArrayList r5 = new ArrayList(r3.size() + 1);
        r5.addAll(r3);
        r5.add(r4);
        return r5;
    }

    public static Object O0(Collection r3, Random r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "random");
        if (r3.isEmpty() == true) goto L7;
        return k0(r3, r4.p(r3.size()));
    L7:
        throw new NoSuchElementException("Collection is empty.");
    }

    public static List P0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == true) goto L5;
    L8:
        List r4 = l1(r3);
        CollectionsKt___CollectionsJvmKt.Y(r4);
        return r4;
    L5:
        if (((Collection) r3).size() > 1) goto L8;
        return j1(r3);
    }

    public static Object Q0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof List) == true) goto L5;
        Iterator r4 = r3.iterator();
        if (r4.hasNext() == false) goto L14;
        Object r5 = r4.next();
        if (r4.hasNext() == true) goto L12;
        return r5;
    L12:
        throw new IllegalArgumentException("Collection has more than one element.");
    L14:
        throw new NoSuchElementException("Collection is empty.");
    L5:
        return R0((List) r3);
    }

    public static Object R0(List r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.size();
        if (r4 == 0) goto L11;
        if (r4 != 1) goto L9;
        return r3.get(0);
    L9:
        throw new IllegalArgumentException("List has more than one element.");
    L11:
        throw new NoSuchElementException("List is empty.");
    }

    public static Object S0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof List) == false) goto L9;
        List r4 = (List) r3;
        if (r4.size() == 1) goto L7;
        return null;
    L7:
        return r4.get(0);
    L9:
        Iterator r5 = r3.iterator();
        if (r5.hasNext() == true) goto L12;
        return null;
    L12:
        Object r6 = r5.next();
        if (r5.hasNext() == false) goto L15;
        return null;
    L15:
        return r6;
    }

    public static Object T0(List r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.size() == 1) goto L5;
        return null;
    L5:
        return r3.get(0);
    }

    public static List U0(List r3, IntRange r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "indices");
        if (r4.isEmpty() == false) goto L7;
        return CollectionsKt__CollectionsKt.n();
    L7:
        return j1(r3.subList(r4.p().intValue(), r4.o().intValue() + 1));
    }

    public static void V0(List r3) {
        Intrinsics.h(r3, "<this>");
        CollectionsKt__MutableCollectionsJVMKt.C(r3, ComparisonsKt.h());
    }

    public static List W0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L10;
        Collection r4 = (Collection) r3;
        if (r4.size() <= 1) goto L7;
        Object[] r5 = r4.toArray(new Comparable[0]);
        ArraysKt___ArraysJvmKt.H((Comparable[]) r5);
        return ArraysKt___ArraysJvmKt.h(r5);
    L7:
        return j1(r3);
    L10:
        List r6 = l1(r3);
        CollectionsKt__MutableCollectionsJVMKt.B(r6);
        return r6;
    }

    public static List X0(Iterable r3, Comparator r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "comparator");
        if ((r3 instanceof Collection) == false) goto L10;
        Collection r5 = (Collection) r3;
        if (r5.size() <= 1) goto L7;
        Object[] r6 = r5.toArray(new Object[0]);
        ArraysKt___ArraysJvmKt.I(r6, r4);
        return ArraysKt___ArraysJvmKt.h(r6);
    L7:
        return j1(r3);
    L10:
        List r7 = l1(r3);
        CollectionsKt__MutableCollectionsJVMKt.C(r7, r4);
        return r7;
    }

    public static float Y0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        Iterator r4 = r3.iterator();
        float r5 = 0.0f;
    L4:
        if (r4.hasNext() == false) goto L6;
        r5 = r5 + ((Number) r4.next()).floatValue();
        goto L4
    L6:
        return r5;
    }

    public static /* synthetic */ Object Z(int r3, int r4) {
        return l0(r3, r4);
    }

    public static int Z0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        Iterator r4 = r3.iterator();
        int r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L6;
        r5 = r5 + ((Number) r4.next()).intValue();
        goto L4
    L6:
        return r5;
    }

    public static /* synthetic */ Iterator a0(Iterable r3) {
        return s1(r3);
    }

    public static long a1(Iterable r4) {
        Intrinsics.h(r4, "<this>");
        Iterator r5 = r4.iterator();
        long r3 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r3 = r3 + ((Number) r5.next()).longValue();
        goto L4
    L6:
        return r3;
    }

    public static boolean b0(Iterable r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "predicate");
        if ((r3 instanceof Collection) == true) goto L5;
    L7:
        Iterator r5 = r3.iterator();
    L9:
        if (r5.hasNext() == false) goto L14;
        if (((Boolean) r4.invoke(r5.next())).booleanValue() == true) goto L9;
        return false;
    L14:
        return true;
    L5:
        if (((Collection) r3).isEmpty() == false) goto L7;
        return true;
    }

    public static List b1(Iterable r4, int r5) {
        Intrinsics.h(r4, "<this>");
        if (r5 < 0) goto L24;
        if (r5 != 0) goto L8;
        return CollectionsKt__CollectionsKt.n();
    L8:
        if ((r4 instanceof Collection) == true) goto L10;
    L16:
        ArrayList r3 = new ArrayList(r5);
        Iterator r6 = r4.iterator();
        int r7 = 0;
    L18:
        if (r6.hasNext() == false) goto L22;
        r3.add(r6.next());
        r7 = r7 + 1;
        if (r7 != r5) goto L18;
    L22:
        return CollectionsKt__CollectionsKt.u(r3);
    L10:
        if (r5 >= ((Collection) r4).size()) goto L12;
        if (r5 != 1) goto L16;
        return CollectionsKt__CollectionsJVMKt.e(q0(r4));
    L12:
        return j1(r4);
    L24:
        throw new IllegalArgumentException(("Requested element count " + r5 + " is less than zero.").toString());
    }

    public static Sequence c0(final Iterable r3) {
        Intrinsics.h(r3, "<this>");
        return new CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1(r3);
    }

    public static List c1(List r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 < 0) goto L26;
        if (r4 == 0) goto L6;
        int r5 = r3.size();
        if (r4 < r5) goto L12;
        return j1(r3);
    L12:
        if (r4 == 1) goto L14;
        ArrayList r6 = new ArrayList(r4);
        if ((r3 instanceof RandomAccess) == false) goto L20;
        int r7 = r5 - r4;
    L18:
        if (r7 >= r5) goto L24;
        r6.add(r3.get(r7));
        r7 = r7 + 1;
    L24:
        return r6;
    L20:
        ListIterator r8 = r3.listIterator(r5 - r4);
    L22:
        if (r8.hasNext() == false) goto L24;
        r6.add(r8.next());
        goto L22
    L14:
        return CollectionsKt__CollectionsJVMKt.e(D0(r3));
    L6:
        return CollectionsKt__CollectionsKt.n();
    L26:
        throw new IllegalArgumentException(("Requested element count " + r4 + " is less than zero.").toString());
    }

    public static double d0(Iterable r5) {
        Intrinsics.h(r5, "<this>");
        Iterator r6 = r5.iterator();
        double r3 = 0.0d;
        int r4 = 0;
    L4:
        if (r6.hasNext() == false) goto L8;
        r3 = r3 + ((Number) r6.next()).doubleValue();
        r4 = r4 + 1;
        if (r4 >= 0) goto L4;
        CollectionsKt__CollectionsKt.w();
        goto L4
    L8:
        if (r4 != 0) goto L12;
        return Double.NaN;
    L12:
        return r3 / ((double) r4);
    }

    public static boolean[] d1(Collection r4) {
        Intrinsics.h(r4, "<this>");
        boolean[] r3 = new boolean[r4.size()];
        Iterator r5 = r4.iterator();
        int r6 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r3[r6] = ((Boolean) r5.next()).booleanValue();
        r6 = r6 + 1;
        goto L4
    L6:
        return r3;
    }

    public static double e0(Iterable r5) {
        Intrinsics.h(r5, "<this>");
        Iterator r6 = r5.iterator();
        double r3 = 0.0d;
        int r4 = 0;
    L4:
        if (r6.hasNext() == false) goto L8;
        r3 = r3 + ((double) ((Number) r6.next()).floatValue());
        r4 = r4 + 1;
        if (r4 >= 0) goto L4;
        CollectionsKt__CollectionsKt.w();
        goto L4
    L8:
        if (r4 != 0) goto L12;
        return Double.NaN;
    L12:
        return r3 / ((double) r4);
    }

    public static byte[] e1(Collection r4) {
        Intrinsics.h(r4, "<this>");
        byte[] r3 = new byte[r4.size()];
        Iterator r5 = r4.iterator();
        int r6 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r3[r6] = ((Number) r5.next()).byteValue();
        r6 = r6 + 1;
        goto L4
    L6:
        return r3;
    }

    public static List f0(Iterable r3, int r4) {
        Intrinsics.h(r3, "<this>");
        return q1(r3, r4, r4, true);
    }

    public static Collection f1(Iterable r3, Collection r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(r5.next());
        goto L4
    L6:
        return r4;
    }

    public static boolean g0(Iterable r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L7;
        return ((Collection) r3).contains(r4);
    L7:
        if (v0(r3, r4) < 0) goto L10;
        return true;
    L10:
        return false;
    }

    public static float[] g1(Collection r4) {
        Intrinsics.h(r4, "<this>");
        float[] r3 = new float[r4.size()];
        Iterator r5 = r4.iterator();
        int r6 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r3[r6] = ((Number) r5.next()).floatValue();
        r6 = r6 + 1;
        goto L4
    L6:
        return r3;
    }

    public static List h0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        return j1(n1(r3));
    }

    public static HashSet h1(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        return (HashSet) f1(r3, new HashSet(MapsKt__MapsJVMKt.e(CollectionsKt__IterablesKt.y(r3, 12))));
    }

    public static List i0(Iterable r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 < 0) goto L40;
        if (r4 != 0) goto L8;
        return j1(r3);
    L8:
        if ((r3 instanceof Collection) == false) goto L29;
        int r5 = ((Collection) r3).size() - r4;
        if (r5 > 0) goto L14;
        return CollectionsKt__CollectionsKt.n();
    L14:
        if (r5 == 1) goto L16;
        ArrayList r6 = new ArrayList(r5);
        if ((r3 instanceof List) == true) goto L20;
    L30:
        Iterator r7 = r3.iterator();
        int r8 = 0;
    L32:
        if (r7.hasNext() == false) goto L38;
        Object r9 = r7.next();
        if (r8 >= r4) goto L35;
        r8 = r8 + 1;
        goto L32
    L35:
        r6.add(r9);
        goto L32
    L38:
        return CollectionsKt__CollectionsKt.u(r6);
    L20:
        if ((r3 instanceof RandomAccess) == false) goto L24;
        List r10 = (List) r3;
        int r11 = r10.size();
    L22:
        if (r4 >= r11) goto L28;
        r6.add(r10.get(r4));
        r4 = r4 + 1;
    L28:
        return r6;
    L24:
        ListIterator r12 = ((List) r3).listIterator(r4);
    L26:
        if (r12.hasNext() == false) goto L28;
        r6.add(r12.next());
        goto L26
    L16:
        return CollectionsKt__CollectionsJVMKt.e(C0(r3));
    L29:
        r6 = new ArrayList();
        goto L30
    L40:
        throw new IllegalArgumentException(("Requested element count " + r4 + " is less than zero.").toString());
    }

    public static int[] i1(Collection r4) {
        Intrinsics.h(r4, "<this>");
        int[] r3 = new int[r4.size()];
        Iterator r5 = r4.iterator();
        int r6 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r3[r6] = ((Number) r5.next()).intValue();
        r6 = r6 + 1;
        goto L4
    L6:
        return r3;
    }

    public static List j0(List r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 < 0) goto L7;
        return b1(r3, RangesKt.e(r3.size() - r4, 0));
    L7:
        throw new IllegalArgumentException(("Requested element count " + r4 + " is less than zero.").toString());
    }

    public static List j1(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L19;
        Collection r4 = (Collection) r3;
        int r5 = r4.size();
        if (r5 == 0) goto L17;
        if (r5 == 1) goto L11;
        return m1(r4);
    L11:
        if ((r3 instanceof List) == false) goto L13;
        Object r6 = ((List) r3).get(0);
    L15:
        return CollectionsKt__CollectionsJVMKt.e(r6);
    L13:
        r6 = r4.iterator().next();
        goto L15
    L17:
        return CollectionsKt__CollectionsKt.n();
    L19:
        return CollectionsKt__CollectionsKt.u(l1(r3));
    }

    public static Object k0(Iterable r3, final int r4) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof List) == false) goto L7;
        return ((List) r3).get(r4);
    L7:
        return m0(r3, r4, new e(r4));
    }

    public static long[] k1(Collection r5) {
        Intrinsics.h(r5, "<this>");
        long[] r3 = new long[r5.size()];
        Iterator r6 = r5.iterator();
        int r4 = 0;
    L4:
        if (r6.hasNext() == false) goto L6;
        r3[r4] = ((Number) r6.next()).longValue();
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    private static final Object l0(int r3, int r4) {
        throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + r3 + '.');
    }

    public static final List l1(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L7;
        return m1((Collection) r3);
    L7:
        return (List) f1(r3, new ArrayList());
    }

    public static final Object m0(Iterable r3, int r4, Function1 r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r5, "defaultValue");
        if ((r3 instanceof List) == false) goto L12;
        List r6 = (List) r3;
        if (r4 < 0) goto L11;
        if (r4 >= r6.size()) goto L11;
        return r6.get(r4);
    L11:
        return r5.invoke(Integer.valueOf(r4));
    L12:
        if (r4 < 0) goto L14;
        Iterator r7 = r3.iterator();
        int r8 = 0;
    L17:
        if (r7.hasNext() == false) goto L23;
        Object r9 = r7.next();
        int r10 = r8 + 1;
        if (r4 == r8) goto L20;
        r8 = r10;
        goto L17
    L20:
        return r9;
    L23:
        return r5.invoke(Integer.valueOf(r4));
    L14:
        return r5.invoke(Integer.valueOf(r4));
    }

    public static List m1(Collection r3) {
        Intrinsics.h(r3, "<this>");
        return new ArrayList(r3);
    }

    public static List n0(Iterable r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "predicate");
        ArrayList r5 = new ArrayList();
        Iterator r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        Object r7 = r6.next();
        if (((Boolean) r4.invoke(r7)).booleanValue() == false) goto L4;
        r5.add(r7);
        goto L4
    L8:
        return r5;
    }

    public static Set n1(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L7;
        return new LinkedHashSet((Collection) r3);
    L7:
        return (Set) f1(r3, new LinkedHashSet());
    }

    public static List o0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        return (List) p0(r3, new ArrayList());
    }

    public static Set o1(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L19;
        Collection r4 = (Collection) r3;
        int r5 = r4.size();
        if (r5 == 0) goto L17;
        if (r5 == 1) goto L11;
        return (Set) f1(r3, new LinkedHashSet(MapsKt__MapsJVMKt.e(r4.size())));
    L11:
        if ((r3 instanceof List) == false) goto L13;
        Object r6 = ((List) r3).get(0);
    L15:
        return SetsKt__SetsJVMKt.d(r6);
    L13:
        r6 = r4.iterator().next();
        goto L15
    L17:
        return SetsKt__SetsKt.e();
    L19:
        return SetsKt__SetsKt.i((Set) f1(r3, new LinkedHashSet()));
    }

    public static final Collection p0(Iterable r3, Collection r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Object r6 = r5.next();
        if (r6 == null) goto L4;
        r4.add(r6);
        goto L4
    L8:
        return r4;
    }

    public static Set p1(Iterable r3, Iterable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "other");
        Set r5 = n1(r3);
        CollectionsKt__MutableCollectionsKt.D(r5, r4);
        return r5;
    }

    public static Object q0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof List) == true) goto L5;
        Iterator r4 = r3.iterator();
        if (r4.hasNext() == false) goto L11;
        return r4.next();
    L11:
        throw new NoSuchElementException("Collection is empty.");
    L5:
        return r0((List) r3);
    }

    public static final List q1(Iterable r8, int r9, int r10, boolean r11) {
        Intrinsics.h(r8, "<this>");
        SlidingWindowKt.a(r9, r10);
        if ((r8 instanceof RandomAccess) == true) goto L5;
    L23:
        ArrayList r3 = new ArrayList();
        Iterator r12 = SlidingWindowKt.b(r8.iterator(), r9, r10, r11, false);
    L25:
        if (r12.hasNext() == false) goto L27;
        r3.add((List) r12.next());
        goto L25
    L27:
        return r3;
    L5:
        if ((r8 instanceof List) == false) goto L23;
        List r13 = (List) r8;
        int r4 = r13.size();
        int r5 = r4 / r10;
        if ((r4 % r10) != 0) goto L9;
        int r6 = 0;
    L10:
        ArrayList r7 = new ArrayList(r5 + r6);
        int r14 = 0;
    L11:
        if (r14 < 0) goto L22;
        if (r14 >= r4) goto L22;
        int r15 = RangesKt.h(r9, r4 - r14);
        if (r15 >= r9) goto L18;
        if (r11 == true) goto L18;
        return r7;
    L18:
        ArrayList r16 = new ArrayList(r15);
        int r17 = 0;
    L19:
        if (r17 >= r15) goto L21;
        r16.add(r13.get(r17 + r14));
        r17 = r17 + 1;
        goto L19
    L21:
        r7.add(r16);
        r14 = r14 + r10;
    L22:
        return r7;
    L9:
        r6 = 1;
        goto L10
    }

    public static Object r0(List r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.isEmpty() == true) goto L7;
        return r3.get(0);
    L7:
        throw new NoSuchElementException("List is empty.");
    }

    public static Iterable r1(final Iterable r3) {
        Intrinsics.h(r3, "<this>");
        return new IndexingIterable(new d(r3));
    }

    public static Object s0(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof List) == false) goto L9;
        List r4 = (List) r3;
        if (r4.isEmpty() == false) goto L8;
        return null;
    L8:
        return r4.get(0);
    L9:
        Iterator r5 = r3.iterator();
        if (r5.hasNext() == true) goto L13;
        return null;
    L13:
        return r5.next();
    }

    private static final Iterator s1(Iterable r3) {
        return r3.iterator();
    }

    public static Object t0(List r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.isEmpty() == false) goto L7;
        return null;
    L7:
        return r3.get(0);
    }

    public static List t1(Iterable r4, Iterable r5) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, "other");
        Iterator r3 = r4.iterator();
        Iterator r6 = r5.iterator();
        ArrayList r7 = new ArrayList(Math.min(CollectionsKt__IterablesKt.y(r4, 10), CollectionsKt__IterablesKt.y(r5, 10)));
    L4:
        if (r3.hasNext() == false) goto L8;
        if (r6.hasNext() == false) goto L8;
        r7.add(TuplesKt.a(r3.next(), r6.next()));
    L8:
        return r7;
    }

    public static Object u0(List r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 >= 0) goto L5;
        return null;
    L5:
        if (r4 < r3.size()) goto L7;
        return null;
    L7:
        return r3.get(r4);
    }

    public static List u1(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        Iterator r4 = r3.iterator();
        if (r4.hasNext() == false) goto L5;
        ArrayList r5 = new ArrayList();
        Object r6 = r4.next();
    L8:
        if (r4.hasNext() == false) goto L10;
        Object r7 = r4.next();
        r5.add(TuplesKt.a(r6, r7));
        r6 = r7;
        goto L8
    L10:
        return r5;
    L5:
        return CollectionsKt__CollectionsKt.n();
    }

    public static final int v0(Iterable r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof List) == true) goto L5;
        Iterator r5 = r3.iterator();
        int r6 = 0;
    L8:
        if (r5.hasNext() == false) goto L16;
        Object r7 = r5.next();
        if (r6 >= 0) goto L13;
        CollectionsKt__CollectionsKt.x();
    L13:
        if (Intrinsics.c(r4, r7) == true) goto L14;
        r6 = r6 + 1;
        goto L8
    L14:
        return r6;
    L16:
        return -1;
    L5:
        return ((List) r3).indexOf(r4);
    }

    public static int w0(List r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        return r3.indexOf(r4);
    }

    public static Set x0(Iterable r3, Iterable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "other");
        Set r5 = n1(r3);
        CollectionsKt__MutableCollectionsKt.P(r5, r4);
        return r5;
    }

    public static final Appendable y0(Iterable r3, Appendable r4, CharSequence r5, CharSequence r6, CharSequence r7, int r8, CharSequence r9, Function1 r10) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "buffer");
        Intrinsics.h(r5, "separator");
        Intrinsics.h(r6, "prefix");
        Intrinsics.h(r7, "postfix");
        Intrinsics.h(r9, "truncated");
        r4.append(r6);
        Iterator r11 = r3.iterator();
        int r12 = 0;
    L4:
        if (r11.hasNext() == false) goto L11;
        Object r13 = r11.next();
        r12 = r12 + 1;
        if (r12 <= 1) goto L8;
        r4.append(r5);
    L8:
        if (r8 < 0) goto L10;
        if (r12 > r8) goto L11;
    L10:
        StringsKt.a(r4, r13, r10);
    L11:
        if (r8 < 0) goto L14;
        if (r12 <= r8) goto L14;
        r4.append(r9);
    L14:
        r4.append(r7);
        return r4;
    }

    public static /* synthetic */ Appendable z0(Iterable r6, Appendable r7, CharSequence r8, CharSequence r9, CharSequence r10, int r11, CharSequence r12, Function1 r13, int r14, Object r15) {
        if ((r14 & 2) == 0) goto L5;
        CharSequence r3 = ", ";
    L6:
        CharSequence r4 = "";
        if ((r14 & 4) == 0) goto L9;
        CharSequence r5 = "";
    L11:
        if ((r14 & 8) != 0) goto L15;
        r4 = r10;
    L15:
        if ((r14 & 16) == 0) goto L17;
        int r16 = -1;
    L19:
        if ((r14 & 32) == 0) goto L21;
        CharSequence r17 = "...";
    L23:
        if ((r14 & 64) == 0) goto L26;
        Function1 r18 = null;
    L28:
        return y0(r6, r7, r3, r5, r4, r16, r17, r18);
    L26:
        r18 = r13;
        goto L28
    L21:
        r17 = r12;
        goto L23
    L17:
        r16 = r11;
        goto L19
    L9:
        r5 = r9;
        goto L11
    L5:
        r3 = r8;
        goto L6
    }
}
