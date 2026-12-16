package kotlinx.serialization.descriptors;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010\u0015\u001a\u0004\b#\u0010\u0017R&\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b \u0010\u0017R \u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010\u0015\u001a\u0004\b&\u0010\u0017¨\u0006("}, d2 = {"Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "", "", "serialName", "<init>", "(Ljava/lang/String;)V", "elementName", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "", "", "annotations", "", "isOptional", "", "a", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;Ljava/util/List;Z)V", "Ljava/lang/String;", "getSerialName", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "c", "()Ljava/util/List;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)V", "getAnnotations$annotations", "()V", "", "f", "elementNames", "", "d", "Ljava/util/Set;", "uniqueNames", "e", "elementDescriptors", "elementAnnotations", "g", "elementOptionality", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public final class ClassSerialDescriptorBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f92917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f92918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f92919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f92920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f92921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f92922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f92923g;

    public ClassSerialDescriptorBuilder(String r3) {
        Intrinsics.h(r3, "serialName");
        this.f92917a = r3;
        this.f92918b = CollectionsKt.n();
        this.f92919c = new ArrayList();
        this.f92920d = new HashSet();
        this.f92921e = new ArrayList();
        this.f92922f = new ArrayList();
        this.f92923g = new ArrayList();
    }

    public static /* synthetic */ void b(ClassSerialDescriptorBuilder r3, String r4, SerialDescriptor r5, List r6, boolean r7, int r8, Object r9) {
        if ((r8 & 4) == 0) goto L6;
        r6 = CollectionsKt.n();
    L6:
        if ((r8 & 8) == 0) goto L8;
        r7 = false;
    L8:
        r3.a(r4, r5, r6, r7);
    }

    public final void a(String r3, SerialDescriptor r4, List r5, boolean r6) {
        Intrinsics.h(r3, "elementName");
        Intrinsics.h(r4, "descriptor");
        Intrinsics.h(r5, "annotations");
        if (this.f92920d.add(r3) == false) goto L7;
        this.f92919c.add(r3);
        this.f92921e.add(r4);
        this.f92922f.add(r5);
        this.f92923g.add(Boolean.valueOf(r6));
        return;
    L7:
        throw new IllegalArgumentException(("Element with name '" + r3 + "' is already registered in " + this.f92917a).toString());
    }

    public final List c() {
        return this.f92918b;
    }

    public final List d() {
        return this.f92922f;
    }

    public final List e() {
        return this.f92921e;
    }

    public final List f() {
        return this.f92919c;
    }

    public final List g() {
        return this.f92923g;
    }

    public final void h(List r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f92918b = r3;
    }
}
