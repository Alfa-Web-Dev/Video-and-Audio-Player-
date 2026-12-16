package com.example.common_player.sync;

import androidx.annotation.OptIn;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.BaseAudioProcessor;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@OptIn(markerClass = {UnstableApi.class})
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0003R\u0016\u0010\u0019\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001aR\u0014\u0010&\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001d¨\u0006'"}, d2 = {"Lcom/example/common_player/sync/AudioDelayProcessor;", "Landroidx/media3/common/audio/BaseAudioProcessor;", "<init>", "()V", "", "c", "", "requiredCapacity", "a", "(I)V", "", "newDelayMs", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)V", "Landroidx/media3/common/audio/AudioProcessor$AudioFormat;", "inputAudioFormat", "onConfigure", "(Landroidx/media3/common/audio/AudioProcessor$AudioFormat;)Landroidx/media3/common/audio/AudioProcessor$AudioFormat;", "Ljava/nio/ByteBuffer;", "inputBuffer", "queueInput", "(Ljava/nio/ByteBuffer;)V", "onFlush", "onReset", "J", "delayMs", "I", "targetDelayBytes", "", "[B", "ringBuffer", "d", "ringWritePos", "e", "ringReadPos", "f", "ringAvailableBytes", "g", "silenceChunk", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioDelayProcessor extends BaseAudioProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile long f30052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f30054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f30058g;

    public AudioDelayProcessor() {
        this.f30054c = new byte[0];
        this.f30058g = new byte[4096];
    }

    private final void a(int r6) {
        byte[] r3 = this.f30054c;
        if (r3.length < r6) goto L5;
        return;
    L5:
        byte[] r4 = new byte[r6];
        int r5 = this.f30057f;
        if (r5 > 0) goto L8;
    L15:
        this.f30054c = r4;
        this.f30056e = 0;
        this.f30055d = this.f30057f % r6;
        return;
    L8:
        if (r3.length != 0) goto L10;
        boolean r7 = true;
    L11:
        if (r7 == true) goto L15;
        int r8 = Math.min(r5, r3.length - this.f30056e);
        System.arraycopy(this.f30054c, this.f30056e, r4, 0, r8);
        int r9 = this.f30057f;
        if (r8 >= r9) goto L15;
        System.arraycopy(this.f30054c, 0, r4, r8, r9 - r8);
        goto L15
    L10:
        r7 = false;
        goto L11
    }

    private final void c() {
        if (Intrinsics.c(this.inputAudioFormat, AudioProcessor.AudioFormat.NOT_SET) == true) goto L23;
        AudioProcessor.AudioFormat r3 = this.inputAudioFormat;
        int r4 = r3.bytesPerFrame;
        if (r4 <= 0) goto L26;
        int r5 = r3.sampleRate;
        if (r5 <= 0) goto L27;
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L11:
        if (this.f30052a <= 0) goto L17;
        int r6 = (((int) (((this.f30052a * ((long) r5)) * ((long) r4)) / 1000)) / r4) * r4;     // Catch: Throwable -> L15
        this.f30053b = r6;     // Catch: Throwable -> L15
        a(Math.max(r6 + 65536, 131072));     // Catch: Throwable -> L15
        int r7 = this.f30057f;     // Catch: Throwable -> L15
        int r8 = this.f30053b;     // Catch: Throwable -> L15
        if (r7 <= r8) goto L18;
        int r9 = ((r7 - r8) / r4) * r4;     // Catch: Throwable -> L15
        this.f30056e = (this.f30056e + r9) % this.f30054c.length;     // Catch: Throwable -> L15
        this.f30057f = r7 - r9;     // Catch: Throwable -> L15
    L18:
        Unit r10 = Unit.f86163a;     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L17:
        this.f30053b = 0;     // Catch: Throwable -> L15
        this.f30057f = 0;     // Catch: Throwable -> L15
        this.f30056e = 0;     // Catch: Throwable -> L15
        this.f30055d = 0;     // Catch: Throwable -> L15
        goto L18
    L27:
        return;
    L26:
        return;
    }

    public final void b(long r3) {
        long r4 = Math.max(0, r3);
        if (this.f30052a == r4) goto L6;
        this.f30052a = r4;
        c();
        return;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    protected AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat r3) {
        Intrinsics.h(r3, "inputAudioFormat");
        int r4 = r3.encoding;
        if (r4 != 2) goto L5;
        return r3;
    L5:
        if (r4 != 4) goto L7;
        return r3;
    L7:
        if (r4 != 21) goto L9;
        return r3;
    L9:
        if (r4 != 22) goto L11;
        return r3;
    L11:
        if (r4 == 3) goto L18;
        AudioProcessor.AudioFormat r5 = AudioProcessor.AudioFormat.NOT_SET;
        Intrinsics.g(r5, "NOT_SET");
        return r5;
    L18:
        return r3;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    protected void onFlush() {
        monitor-enter(this);
        this.f30057f = 0;     // Catch: Throwable -> L7
        this.f30056e = 0;     // Catch: Throwable -> L7
        this.f30055d = 0;     // Catch: Throwable -> L7
        c();     // Catch: Throwable -> L7
        Unit r3 = Unit.f86163a;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    protected void onReset() {
        monitor-enter(this);
        this.f30053b = 0;     // Catch: Throwable -> L7
        this.f30054c = new byte[0];     // Catch: Throwable -> L7
        this.f30057f = 0;     // Catch: Throwable -> L7
        this.f30056e = 0;     // Catch: Throwable -> L7
        this.f30055d = 0;     // Catch: Throwable -> L7
        Unit r3 = Unit.f86163a;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer r6) {
        Intrinsics.h(r6, "inputBuffer");
        int r3 = r6.remaining();
        if (r3 != 0) goto L5;
        return;
    L5:
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (this.inputAudioFormat.bytesPerFrame > 0) goto L9;
    L41:
        ByteBuffer r4 = replaceOutputBuffer(r3);     // Catch: Throwable -> L14
        Intrinsics.g(r4, "replaceOutputBuffer(...)");     // Catch: Throwable -> L14
        r4.put(r6);     // Catch: Throwable -> L14
        r4.flip();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L9:
        if (this.f30052a <= 0) goto L41;
        if (this.f30054c.length != 0) goto L16;
        c();     // Catch: Throwable -> L14
    L16:
        byte[] r5 = this.f30054c;     // Catch: Throwable -> L14
        if (r5.length != 0) goto L21;
        ByteBuffer r7 = replaceOutputBuffer(r3);     // Catch: Throwable -> L14
        Intrinsics.g(r7, "replaceOutputBuffer(...)");     // Catch: Throwable -> L14
        r7.put(r6);     // Catch: Throwable -> L14
        r7.flip();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L21:
        int r8 = this.f30057f;     // Catch: Throwable -> L14
        if ((r8 + r3) <= r5.length) goto L24;
        a((r8 + r3) + 65536);     // Catch: Throwable -> L14
    L24:
        ByteBuffer r9 = replaceOutputBuffer(r3);     // Catch: Throwable -> L14
        Intrinsics.g(r9, "replaceOutputBuffer(...)");     // Catch: Throwable -> L14
    L26:
        if (r6.hasRemaining() == false) goto L28;
        int r10 = Math.min(r6.remaining(), this.f30054c.length - this.f30055d);     // Catch: Throwable -> L14
        r6.get(this.f30054c, this.f30055d, r10);     // Catch: Throwable -> L14
        this.f30055d = (this.f30055d + r10) % this.f30054c.length;     // Catch: Throwable -> L14
        this.f30057f += r10;     // Catch: Throwable -> L14
        goto L26
    L28:
        int r11 = this.f30057f;     // Catch: Throwable -> L14
        int r12 = this.f30053b;     // Catch: Throwable -> L14
        if (r11 > r12) goto L32;
    L30:
        if (r3 <= 0) goto L38;
        int r13 = Math.min(r3, this.f30058g.length);     // Catch: Throwable -> L14
        r9.put(this.f30058g, 0, r13);     // Catch: Throwable -> L14
        r3 = r3 - r13;     // Catch: Throwable -> L14
    L38:
        r9.flip();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L32:
        int r14 = Math.min(r3, r11 - r12);     // Catch: Throwable -> L14
        int r15 = r3 - r14;     // Catch: Throwable -> L14
        if (r15 <= 0) goto L36;
    L34:
        if (r15 <= 0) goto L36;
        int r16 = Math.min(r15, this.f30058g.length);     // Catch: Throwable -> L14
        r9.put(this.f30058g, 0, r16);     // Catch: Throwable -> L14
        r15 = r15 - r16;     // Catch: Throwable -> L14
    L36:
        if (r14 <= 0) goto L38;
        int r17 = Math.min(r14, this.f30054c.length - this.f30056e);     // Catch: Throwable -> L14
        r9.put(this.f30054c, this.f30056e, r17);     // Catch: Throwable -> L14
        this.f30056e = (this.f30056e + r17) % this.f30054c.length;     // Catch: Throwable -> L14
        this.f30057f -= r17;     // Catch: Throwable -> L14
        r14 = r14 - r17;     // Catch: Throwable -> L14
        goto L36
    }
}
