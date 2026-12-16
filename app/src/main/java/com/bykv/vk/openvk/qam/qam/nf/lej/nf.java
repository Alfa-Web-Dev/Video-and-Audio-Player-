package com.bykv.vk.openvk.qam.qam.nf.lej;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.vungle.ads.internal.protos.Sdk;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends com.bykv.vk.openvk.qam.qam.nf.lej.qam {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaPlayer f25841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final qam f25842j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.bykv.vk.openvk.qam.qam.nf.qam.qam f25843k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Surface f25844l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f25845m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f25846n;

    private static class qam implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f25847a;

        public qam(nf r3) {
            this.f25847a = new WeakReference(r3);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer r4, int r5) {
            nf r6 = (nf) this.f25847a.get();     // Catch: Throwable -> L6
            if (r6 == null) goto L8;
            r6.o(r5);     // Catch: Throwable -> L6
            return;
        L8:
            return;
        L6:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAPgAW6bNWJRNBonBWhPF4=", 433);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer r5) {
            nf r6 = (nf) this.f25847a.get();     // Catch: Throwable -> L6
            if (r6 == null) goto L8;
            r6.k();     // Catch: Throwable -> L6
            return;
        L8:
            return;
        L6:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAOmg6sZcKUQ9hT", 445);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer r4, int r5, int r6) {
            nf r3 = (nf) this.f25847a.get();     // Catch: Throwable -> L9
            if (r3 == null) goto L11;
            if (r3.q(r5, r6) == false) goto L11;
            return true;
        L11:
            return false;
        L9:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAIhxGzew==", 395);
            return false;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer r4, int r5, int r6) {
            nf r3 = (nf) this.f25847a.get();     // Catch: Throwable -> L9
            if (r3 == null) goto L11;
            if (r3.m(r5, r6) == false) goto L11;
            return true;
        L11:
            return false;
        L9:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAEmwWz", 382);
            return false;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer r5) {
            nf r6 = (nf) this.f25847a.get();     // Catch: Throwable -> L6
            if (r6 == null) goto L8;
            r6.l();     // Catch: Throwable -> L6
            return;
        L8:
            return;
        L6:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAdhwasaNWFTg==", 457);
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer r5) {
            nf r6 = (nf) this.f25847a.get();     // Catch: Throwable -> L6
            if (r6 == null) goto L8;
            r6.r();     // Catch: Throwable -> L6
            return;
        L8:
            return;
        L6:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAekAa3SsiNWttYmBQ=", 421);
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer r3, int r4, int r5) {
            nf r6 = (nf) this.f25847a.get();     // Catch: Throwable -> L6
            if (r6 == null) goto L8;
            r6.p(r4, r5, 1, 1);     // Catch: Throwable -> L6
            return;
        L8:
            return;
        L6:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAbnAe5ZvSJUNJ+hBCuL17q", 409);
        }
    }

    public nf() {
        Object r3 = new Object();
        this.f25845m = r3;
        monitor-enter(r3);
        MediaPlayer r4 = new MediaPlayer();     // Catch: Throwable -> L13
        this.f25841i = r4;     // Catch: Throwable -> L13
        monitor-exit(r3);     // Catch: Throwable -> L13
        s(r4);
        r4.setAudioStreamType(3);     // Catch: Throwable -> L9
    L11:
        this.f25842j = new qam(this);
        v();
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "B+cjnBfi", 67);
    L13:
        th = move-exception;
        throw th;
    }

    private void s(MediaPlayer r11) {
        if (Build.VERSION.SDK_INT >= 28) goto L27;
        Class<?> r3 = Class.forName("android.media.MediaTimeProvider");     // Catch: Throwable -> L10
        Class<?> r4 = Class.forName("android.media.SubtitleController");     // Catch: Throwable -> L10
        Class<?> r5 = Class.forName("android.media.SubtitleController$Anchor");     // Catch: Throwable -> L10
        Object r6 = r4.getConstructor(new Class[]{Context.class, r3, Class.forName("android.media.SubtitleController$Listener")}).newInstance(new Object[]{com.bykv.vk.openvk.qam.qam.qam.lej.c(), null, null});     // Catch: Throwable -> L10
        Field r7 = r4.getDeclaredField("mHandler");     // Catch: Throwable -> L10
        r7.setAccessible(true);     // Catch: Throwable -> L10
        r7.set(r6, new Handler());     // Catch: Throwable -> L12
        r7.setAccessible(false);     // Catch: Throwable -> L10
        r11.getClass().getMethod("setSubtitleAnchor", new Class[]{r4, r5}).invoke(r11, new Object[]{r6, null});     // Catch: Throwable -> L10
        return;
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "SOs5pha+fc6URtJ+gx+0OlTiIZAR", 92);     // Catch: Throwable -> L17
        r7.setAccessible(false);     // Catch: Throwable -> L10
        return;
    L17:
        th = move-exception;
        r7.setAccessible(false);     // Catch: Throwable -> L10
        throw th;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "SOs5pha+fc6URtJ+gx+0OlTiIZAR", 100);
        return;
    }

    private void t() {
        Surface r3 = this.f25844l;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        r3.release();     // Catch: Throwable -> L6
        this.f25844l = null;     // Catch: Throwable -> L6
        return;
    L8:
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "SeshkAKvbPSVWNFcjxQ=", 475);
    }

    private void u() {
        com.bykv.vk.openvk.qam.qam.nf.qam.qam r3 = this.f25843k;
        if (r3 == null) goto L12;
        r3.close();     // Catch: Throwable -> L6
    L8:
        this.f25843k = null;
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "SeshkAKvbOqFTt5cqBC0KWjhOIcAuQ==", 180);
        goto L8
    }

    private void v() {
        this.f25841i.setOnPreparedListener(this.f25842j);
        this.f25841i.setOnBufferingUpdateListener(this.f25842j);
        this.f25841i.setOnCompletionListener(this.f25842j);
        this.f25841i.setOnSeekCompleteListener(this.f25842j);
        this.f25841i.setOnVideoSizeChangedListener(this.f25842j);
        this.f25841i.setOnErrorListener(this.f25842j);
        this.f25841i.setOnInfoListener(this.f25842j);
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public int cd() {
        MediaPlayer r3 = this.f25841i;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.getVideoWidth();
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void d(com.bykv.vk.openvk.qam.qam.qam.nf r3) {
        PlaybackParams r4 = this.f25841i.getPlaybackParams().setSpeed(r3.a());
        this.f25841i.setPlaybackParams(r4);
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public long dvi() {
        return this.f25841i.getDuration();
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "XOs5sRauaNOJRdk=", 254);
        return 0;
    }

    protected void finalize() {
        super.finalize();
        t();
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void g(Surface r3) {
        t();
        this.f25844l = r3;
        this.f25841i.setSurface(r3);
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void i(FileDescriptor r3) {
        this.f25841i.setDataSource(r3);
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public PlaybackParams jdl() {
        return this.f25841i.getPlaybackParams();
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void lej(boolean r3) {
        this.f25841i.setLooping(r3);
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void mug() {
        this.f25841i.reset();     // Catch: Throwable -> L4
    L6:
        u();
        n();
        v();
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "Ses+kBc=", 278);
        goto L6
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void nf(boolean r3) {
        this.f25841i.setScreenOnWhilePlaying(r3);
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public long nih() {
        return this.f25841i.getCurrentPosition();
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "XOs5thaue8KOXudSnxi0IVTg", IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE);
        return 0;
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void no() {
        this.f25841i.stop();
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void oe() {
        Object r3 = this.f25845m;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f25846n == true) goto L9;
        this.f25841i.release();     // Catch: Throwable -> L7
        this.f25846n = true;     // Catch: Throwable -> L7
        t();     // Catch: Throwable -> L7
        u();     // Catch: Throwable -> L7
        n();     // Catch: Throwable -> L7
        v();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void qam(SurfaceHolder r6) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            java.lang.Object r0 = r5.f25845m
            monitor-enter(r0)
            boolean r1 = r5.f25846n     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L25
            if (r6 == 0) goto L25
            android.view.Surface r1 = r6.getSurface()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L25
            boolean r1 = r5.f25855h     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L25
            android.media.MediaPlayer r1 = r5.f25841i     // Catch: java.lang.Throwable -> L19
            r1.setDisplay(r6)     // Catch: java.lang.Throwable -> L19
            goto L25
        L19:
            r6 = move-exception
            java.lang.String r1 = "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw=="
            java.lang.String r2 = "euAphwy1beqFTt5cvB2hMV78"
            java.lang.String r3 = "SOs5sQqvecuBUw=="
            r4 = 112(0x70, float:1.57E-43)
            com.bytedance.sdk.openadsdk.gow.lej.qam(r6, r1, r2, r3, r4)     // Catch: java.lang.Throwable -> L27
        L25:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            return
        L27:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.qam.qam.nf.lej.nf.qam(android.view.SurfaceHolder):void");
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void qgq() {
        this.f25841i.pause();
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public int qi() {
        MediaPlayer r3 = this.f25841i;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.getVideoHeight();
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void sh(boolean r3) {
        MediaPlayer r4 = this.f25841i;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r3 == false) goto L8;
        r4.setVolume(0.0f, 0.0f);
        return;
    L8:
        r4.setVolume(1.0f, 1.0f);
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void wc() {
        this.f25841i.start();
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void xi() {
        MediaPlayer r3 = this.f25841i;
        if (r3 == null) goto L6;
        r3.prepareAsync();
        return;
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void qam(String r4) {
        Uri r3 = Uri.parse(r4);
        String r5 = r3.getScheme();
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L8:
        this.f25841i.setDataSource(r4);
        return;
    L5:
        if (r5.equalsIgnoreCase("file") == false) goto L8;
        this.f25841i.setDataSource(r3.getPath());
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public synchronized void qam(com.bykv.vk.openvk.qam.qam.qam.lej.lej r3) {
        monitor-enter(this);
        this.f25843k = com.bykv.vk.openvk.qam.qam.nf.qam.qam.a(com.bykv.vk.openvk.qam.qam.qam.lej.c(), r3);     // Catch: Throwable -> L6
        com.bykv.vk.openvk.qam.qam.nf.qam.nf.lej.b(r3);     // Catch: Throwable -> L6
        this.f25841i.setDataSource(this.f25843k);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej
    public void qam(long r3, int r5) {
        if (Build.VERSION.SDK_INT < 26) goto L21;
        if (r5 != 0) goto L6;
        a.a(this.f25841i, (int) r3, 0);
        return;
    L6:
        if (r5 != 1) goto L8;
        a.a(this.f25841i, (int) r3, 1);
        return;
    L8:
        if (r5 != 2) goto L10;
        a.a(this.f25841i, (int) r3, 2);
        return;
    L10:
        if (r5 == 3) goto L13;
        this.f25841i.seekTo((int) r3);
        return;
    L13:
        a.a(this.f25841i, (int) r3, 3);
        return;
    L21:
        this.f25841i.seekTo((int) r3);
    }
}
