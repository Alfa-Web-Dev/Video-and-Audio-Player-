package io.ktor.utils.io.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0007\u0018\u0019\u001a\u001b\u001c\u001d\u001eB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\f\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014\u0082\u0001\u0007\u001f !\"#$%¨\u0006&"}, d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState;", "", "Ljava/nio/ByteBuffer;", "backingBuffer", "Lio/ktor/utils/io/internal/RingBufferCapacity;", "capacity", "<init>", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/internal/RingBufferCapacity;)V", "d", "()Lio/ktor/utils/io/internal/ReadWriteBufferState;", "e", "f", "g", "a", "Ljava/nio/ByteBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/internal/RingBufferCapacity;", "", "()Z", "idle", "()Ljava/nio/ByteBuffer;", "readBuffer", "c", "writeBuffer", "IdleEmpty", "IdleNonEmpty", "Initial", "Reading", "ReadingWriting", "Terminated", "Writing", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleEmpty;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Terminated;", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class ReadWriteBufferState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f84875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RingBufferCapacity f84876b;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleEmpty;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "<init>", "()V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "a", "()Z", "idle", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class IdleEmpty extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final IdleEmpty f84877c = null;

        static {
            f84877c = new IdleEmpty();
        }

        private IdleEmpty() {
            super(ReadWriteBufferStateKt.a(), ReadWriteBufferStateKt.b(), null);
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public boolean a() {
            return true;
        }

        public String toString() {
            return "IDLE(empty)";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "initial", "<init>", "(Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;)V", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "j", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "c", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", CmcdData.STREAMING_FORMAT_HLS, "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "", "a", "()Z", "idle", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class IdleNonEmpty extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Initial f84878c;

        public IdleNonEmpty(Initial r4) {
            Intrinsics.h(r4, "initial");
            super(r4.f84875a, r4.f84876b, null);
            this.f84878c = r4;
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public boolean a() {
            return true;
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public /* bridge */ /* synthetic */ ReadWriteBufferState d() {
            return i();
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public /* bridge */ /* synthetic */ ReadWriteBufferState e() {
            return j();
        }

        public final Initial h() {
            return this.f84878c;
        }

        public Reading i() {
            return this.f84878c.i();
        }

        public Writing j() {
            return this.f84878c.k();
        }

        public String toString() {
            return "IDLE(with buffer)";
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\u001d\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\nR\u001a\u0010%\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\rR\u001a\u0010*\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "Ljava/nio/ByteBuffer;", "backingBuffer", "", "reservedSize", "<init>", "(Ljava/nio/ByteBuffer;I)V", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", CmcdData.STREAM_TYPE_LIVE, "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "c", "Ljava/nio/ByteBuffer;", "()Ljava/nio/ByteBuffer;", "writeBuffer", "d", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "readBuffer", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "e", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", CmcdData.STREAMING_FORMAT_HLS, "()Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "idleState", "f", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "readingState", "g", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", CampaignEx.JSON_KEY_AD_K, "writingState", "Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "j", "()Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "readingWritingState", "", "a", "()Z", "idle", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Initial extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteBuffer f84879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ByteBuffer f84880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final IdleNonEmpty f84881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Reading f84882f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Writing f84883g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ReadingWriting f84884h;

        public /* synthetic */ Initial(ByteBuffer r3, int r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 2) == 0) goto L5;
            r4 = 8;
        L5:
            this(r3, r4);
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public boolean a() {
            throw new IllegalStateException("Not available for initial state");
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public ByteBuffer b() {
            return this.f84880d;
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public ByteBuffer c() {
            return this.f84879c;
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public /* bridge */ /* synthetic */ ReadWriteBufferState d() {
            return l();
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public /* bridge */ /* synthetic */ ReadWriteBufferState e() {
            return m();
        }

        public final IdleNonEmpty h() {
            return this.f84881e;
        }

        public final Reading i() {
            return this.f84882f;
        }

        public final ReadingWriting j() {
            return this.f84884h;
        }

        public final Writing k() {
            return this.f84883g;
        }

        public Reading l() {
            return this.f84882f;
        }

        public Writing m() {
            return this.f84883g;
        }

        public String toString() {
            return "Initial";
        }

        public Initial(ByteBuffer r3, int r4) {
            Intrinsics.h(r3, "backingBuffer");
            super(r3, new RingBufferCapacity(r3.capacity() - r4), null);
            if (r3.position() != 0) goto L11;
            if (r3.limit() != r3.capacity()) goto L9;
            ByteBuffer r5 = r3.duplicate();
            Intrinsics.g(r5, "backingBuffer.duplicate()");
            this.f84879c = r5;
            ByteBuffer r6 = r3.duplicate();
            Intrinsics.g(r6, "backingBuffer.duplicate()");
            this.f84880d = r6;
            this.f84881e = new IdleNonEmpty(this);
            this.f84882f = new Reading(this);
            this.f84883g = new Writing(this);
            this.f84884h = new ReadingWriting(this);
            return;
        L9:
            throw new IllegalArgumentException("Failed requirement.");
        L11:
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "initial", "<init>", "(Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;)V", "Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", CmcdData.STREAMING_FORMAT_HLS, "()Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "c", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "Ljava/nio/ByteBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/nio/ByteBuffer;", "readBuffer", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Reading extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Initial f84885c;

        public Reading(Initial r4) {
            Intrinsics.h(r4, "initial");
            super(r4.f84875a, r4.f84876b, null);
            this.f84885c = r4;
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public ByteBuffer b() {
            return this.f84885c.b();
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public /* bridge */ /* synthetic */ ReadWriteBufferState e() {
            return h();
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public /* bridge */ /* synthetic */ ReadWriteBufferState f() {
            return i();
        }

        public ReadingWriting h() {
            return this.f84885c.j();
        }

        public IdleNonEmpty i() {
            return this.f84885c.h();
        }

        public String toString() {
            return "Reading";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0013¨\u0006\u0016"}, d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "initial", "<init>", "(Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;)V", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", CmcdData.STREAMING_FORMAT_HLS, "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lio/ktor/utils/io/internal/ReadWriteBufferState$Reading;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "c", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "Ljava/nio/ByteBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/nio/ByteBuffer;", "readBuffer", "writeBuffer", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ReadingWriting extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Initial f84886c;

        public ReadingWriting(Initial r4) {
            Intrinsics.h(r4, "initial");
            super(r4.f84875a, r4.f84876b, null);
            this.f84886c = r4;
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public ByteBuffer b() {
            return this.f84886c.b();
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public ByteBuffer c() {
            return this.f84886c.c();
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public /* bridge */ /* synthetic */ ReadWriteBufferState f() {
            return h();
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public /* bridge */ /* synthetic */ ReadWriteBufferState g() {
            return i();
        }

        public Writing h() {
            return this.f84886c.k();
        }

        public Reading i() {
            return this.f84886c.i();
        }

        public String toString() {
            return "Reading+Writing";
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$Terminated;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "()V", InAppPurchaseConstants.METHOD_TO_STRING, "", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Terminated extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Terminated f84887c = null;

        static {
            f84887c = new Terminated();
        }

        private Terminated() {
            super(ReadWriteBufferStateKt.a(), ReadWriteBufferStateKt.b(), null);
        }

        public String toString() {
            return "Terminated";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, d2 = {"Lio/ktor/utils/io/internal/ReadWriteBufferState$Writing;", "Lio/ktor/utils/io/internal/ReadWriteBufferState;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "initial", "<init>", "(Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;)V", "Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", CmcdData.STREAMING_FORMAT_HLS, "()Lio/ktor/utils/io/internal/ReadWriteBufferState$ReadingWriting;", "Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lio/ktor/utils/io/internal/ReadWriteBufferState$IdleNonEmpty;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "c", "Lio/ktor/utils/io/internal/ReadWriteBufferState$Initial;", "Ljava/nio/ByteBuffer;", "()Ljava/nio/ByteBuffer;", "writeBuffer", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Writing extends ReadWriteBufferState {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Initial f84888c;

        public Writing(Initial r4) {
            Intrinsics.h(r4, "initial");
            super(r4.f84875a, r4.f84876b, null);
            this.f84888c = r4;
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public ByteBuffer c() {
            return this.f84888c.c();
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public /* bridge */ /* synthetic */ ReadWriteBufferState d() {
            return h();
        }

        @Override // io.ktor.utils.io.internal.ReadWriteBufferState
        public /* bridge */ /* synthetic */ ReadWriteBufferState g() {
            return i();
        }

        public ReadingWriting h() {
            return this.f84888c.j();
        }

        public IdleNonEmpty i() {
            return this.f84888c.h();
        }

        public String toString() {
            return "Writing";
        }
    }

    public /* synthetic */ ReadWriteBufferState(ByteBuffer r3, RingBufferCapacity r4, DefaultConstructorMarker r5) {
        this(r3, r4);
    }

    public boolean a() {
        return false;
    }

    public ByteBuffer b() {
        throw new IllegalStateException(("read buffer is not available in state " + this).toString());
    }

    public ByteBuffer c() {
        throw new IllegalStateException(("write buffer is not available in state " + this).toString());
    }

    public ReadWriteBufferState d() {
        throw new IllegalStateException(("ByteChannel[state: " + this + "] Concurrent reading is not supported").toString());
    }

    public ReadWriteBufferState e() {
        throw new IllegalStateException(("ByteChannel[state: " + this + "] Concurrent writing is not supported").toString());
    }

    public ReadWriteBufferState f() {
        throw new IllegalStateException(("Unable to stop reading in state " + this).toString());
    }

    public ReadWriteBufferState g() {
        throw new IllegalStateException(("Unable to stop writing in state " + this).toString());
    }

    private ReadWriteBufferState(ByteBuffer r3, RingBufferCapacity r4) {
        this.f84875a = r3;
        this.f84876b = r4;
    }
}
