package okio;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\f\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001:B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b%\u0010&R\u0013\u0010(\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b'\u0010\u0013R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0011\u0010-\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0013\u00102\u001a\u0004\u0018\u00010/8G¢\u0006\u0006\u001a\u0004\b0\u00101R\u0011\u00104\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b3\u0010&R\u0011\u00106\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b5\u0010#R\u0013\u00108\u001a\u0004\u0018\u00010\u00008G¢\u0006\u0006\u001a\u0004\b7\u0010\u0013¨\u0006;"}, d2 = {"Lokio/Path;", "", "Lokio/ByteString;", "bytes", "<init>", "(Lokio/ByteString;)V", "", "child", "p", "(Ljava/lang/String;)Lokio/Path;", CmcdData.STREAMING_FORMAT_SS, "(Lokio/Path;)Lokio/Path;", "", "normalize", "t", "(Lokio/Path;Z)Lokio/Path;", "other", "o", CampaignEx.JSON_KEY_AD_K, "()Lokio/Path;", "Ljava/io/File;", "toFile", "()Ljava/io/File;", "Ljava/nio/file/Path;", "v", "()Ljava/nio/file/Path;", "", "a", "(Lokio/Path;)I", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "Lokio/ByteString;", "d", "()Lokio/ByteString;", "e", "root", "", "f", "()Ljava/util/List;", "segmentsBytes", "isAbsolute", "()Z", "", "w", "()Ljava/lang/Character;", "volumeLetter", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "nameBytes", CmcdData.STREAMING_FORMAT_HLS, "name", CmcdData.STREAM_TYPE_LIVE, "parent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension
public final class Path implements Comparable<Path> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f97340b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f97341c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteString f97342a;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u0007*\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u0007*\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokio/Path$Companion;", "", "<init>", "()V", "", "", "normalize", "Lokio/Path;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Z)Lokio/Path;", "Ljava/io/File;", "a", "(Ljava/io/File;Z)Lokio/Path;", "Ljava/nio/file/Path;", "c", "(Ljava/nio/file/Path;Z)Lokio/Path;", "DIRECTORY_SEPARATOR", "Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static /* synthetic */ Path d(Companion r3, File r4, boolean r5, int r6, Object r7) {
            if ((r6 & 1) == 0) goto L6;
            r5 = false;
        L6:
            return r3.a(r4, r5);
        }

        public static /* synthetic */ Path e(Companion r3, String r4, boolean r5, int r6, Object r7) {
            if ((r6 & 1) == 0) goto L6;
            r5 = false;
        L6:
            return r3.b(r4, r5);
        }

        public static /* synthetic */ Path f(Companion r3, java.nio.file.Path r4, boolean r5, int r6, Object r7) {
            if ((r6 & 1) == 0) goto L6;
            r5 = false;
        L6:
            return r3.c(r4, r5);
        }

        public final Path a(File r3, boolean r4) {
            Intrinsics.h(r3, "<this>");
            String r5 = r3.toString();
            Intrinsics.g(r5, "toString(...)");
            return b(r5, r4);
        }

        public final Path b(String r3, boolean r4) {
            Intrinsics.h(r3, "<this>");
            return okio.internal.Path.k(r3, r4);
        }

        public final Path c(java.nio.file.Path r3, boolean r4) {
            Intrinsics.h(r3, "<this>");
            return b(r3.toString(), r4);
        }

        private Companion() {
        }
    }

    static {
        f97340b = new Companion(null);
        String r3 = File.separator;
        Intrinsics.g(r3, "separator");
        f97341c = r3;
    }

    public Path(ByteString r3) {
        Intrinsics.h(r3, "bytes");
        this.f97342a = r3;
    }

    public static /* synthetic */ Path u(Path r3, Path r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = false;
    L6:
        return r3.t(r4, r5);
    }

    public int a(Path r3) {
        Intrinsics.h(r3, "other");
        return d().f(r3.d());
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Path r3) {
        return a(r3);
    }

    public final ByteString d() {
        return this.f97342a;
    }

    public final Path e() {
        int r3 = okio.internal.Path.h(this);
        if (r3 != (-1)) goto L7;
        return null;
    L7:
        return new Path(d().T(0, r3));
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Path) == true) goto L5;
        return false;
    L5:
        if (Intrinsics.c(((Path) r3).d(), d()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final List f() {
        ArrayList r3 = new ArrayList();
        int r4 = okio.internal.Path.h(this);
        if (r4 != (-1)) goto L6;
        r4 = 0;
    L10:
        int r5 = d().Q();
        int r6 = r4;
    L11:
        if (r4 >= r5) goto L19;
        if (d().p(r4) != 47) goto L15;
    L16:
        r3.add(d().T(r6, r4));
        r6 = r4 + 1;
    L17:
        r4 = r4 + 1;
        goto L11
    L15:
        if (d().p(r4) != 92) goto L17;
    L19:
        if (r6 >= d().Q()) goto L21;
        r3.add(d().T(r6, d().Q()));
    L21:
        return r3;
    L6:
        if (r4 >= d().Q()) goto L10;
        if (d().p(r4) != 92) goto L10;
        r4 = r4 + 1;
        goto L10
    }

    public final String h() {
        return i().Y();
    }

    public int hashCode() {
        return d().hashCode();
    }

    public final ByteString i() {
        int r3 = okio.internal.Path.d(this);
        if (r3 == (-1)) goto L7;
        return ByteString.V(d(), r3 + 1, 0, 2, null);
    L7:
        if (w() == null) goto L13;
        if (d().Q() != 2) goto L13;
        return ByteString.f97266e;
    L13:
        return d();
    }

    public final boolean isAbsolute() {
        if (okio.internal.Path.h(this) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public final Path k() {
        return f97340b.b(toString(), true);
    }

    public final Path l() {
        if (Intrinsics.c(d(), okio.internal.Path.b()) == false) goto L5;
    L41:
        return null;
    L5:
        if (Intrinsics.c(d(), okio.internal.Path.e()) == true) goto L41;
        if (Intrinsics.c(d(), okio.internal.Path.a()) == true) goto L41;
        if (okio.internal.Path.g(this) == true) goto L41;
        int r3 = okio.internal.Path.d(this);
        if (r3 == 2) goto L14;
    L20:
        if (r3 != 1) goto L25;
        if (d().R(okio.internal.Path.a()) == false) goto L25;
        return null;
    L25:
        if (r3 == (-1)) goto L27;
    L33:
        if (r3 == (-1)) goto L35;
        if (r3 != 0) goto L40;
        return new Path(ByteString.V(d(), 0, 1, 1, null));
    L40:
        return new Path(ByteString.V(d(), 0, r3, 1, null));
    L35:
        return new Path(okio.internal.Path.b());
    L27:
        if (w() == null) goto L33;
        if (d().Q() != 2) goto L32;
        return null;
    L32:
        return new Path(ByteString.V(d(), 0, 2, 1, null));
    L14:
        if (w() == null) goto L20;
        if (d().Q() != 3) goto L19;
        return null;
    L19:
        return new Path(ByteString.V(d(), 0, 3, 1, null));
    }

    public final Path o(Path r9) {
        Intrinsics.h(r9, "other");
        if (Intrinsics.c(e(), r9.e()) == false) goto L32;
        List r3 = f();
        List r4 = r9.f();
        int r5 = Math.min(r3.size(), r4.size());
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L9;
        if (Intrinsics.c(r3.get(r6), r4.get(r6)) == false) goto L9;
        r6 = r6 + 1;
    L9:
        if (r6 != r5) goto L15;
        if (d().Q() != r9.d().Q()) goto L15;
        return Companion.e(f97340b, ".", false, 1, null);
    L15:
        if (r4.subList(r6, r4.size()).indexOf(okio.internal.Path.c()) != (-1)) goto L30;
        Buffer r7 = new Buffer();
        ByteString r10 = okio.internal.Path.f(r9);
        if (r10 != null) goto L21;
        r10 = okio.internal.Path.f(this);
        if (r10 != null) goto L21;
        r10 = okio.internal.Path.i(f97341c);
    L21:
        int r8 = r4.size();
        int r11 = r6;
    L22:
        if (r11 >= r8) goto L24;
        r7.E0(okio.internal.Path.c());
        r7.E0(r10);
        r11 = r11 + 1;
        goto L22
    L24:
        int r12 = r3.size();
    L25:
        if (r6 >= r12) goto L28;
        r7.E0((ByteString) r3.get(r6));
        r7.E0(r10);
        r6 = r6 + 1;
        goto L25
    L28:
        return okio.internal.Path.q(r7, false);
    L30:
        throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + r9).toString());
    L32:
        throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + r9).toString());
    }

    public final Path p(String r3) {
        Intrinsics.h(r3, "child");
        return okio.internal.Path.j(this, okio.internal.Path.q(new Buffer().c1(r3), false), false);
    }

    public final Path s(Path r3) {
        Intrinsics.h(r3, "child");
        return okio.internal.Path.j(this, r3, false);
    }

    public final Path t(Path r3, boolean r4) {
        Intrinsics.h(r3, "child");
        return okio.internal.Path.j(this, r3, r4);
    }

    public final File toFile() {
        return new File(toString());
    }

    public String toString() {
        return d().Y();
    }

    public final java.nio.file.Path v() {
        java.nio.file.Path r3 = com.google.common.io.a.a(toString(), new String[0]);
        Intrinsics.g(r3, "get(...)");
        return r3;
    }

    public final Character w() {
        if (ByteString.A(d(), okio.internal.Path.e(), 0, 2, null) == (-1)) goto L6;
        return null;
    L6:
        if (d().Q() >= 2) goto L9;
        return null;
    L9:
        if (d().p(1) == 58) goto L11;
        return null;
    L11:
        char r3 = (char) d().p(0);
        if ('a' > r3) goto L17;
        if (r3 >= '{') goto L17;
    L21:
        return Character.valueOf(r3);
    L17:
        if ('A' <= r3) goto L19;
    L22:
        return null;
    L19:
        if (r3 >= '[') goto L22;
        goto L22
    }
}
