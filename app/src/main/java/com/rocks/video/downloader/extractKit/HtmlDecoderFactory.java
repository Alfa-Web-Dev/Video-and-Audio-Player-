package com.rocks.video.downloader.extractKit;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/rocks/video/downloader/extractKit/HtmlDecoderFactory;", "", "<init>", "()V", "Lcom/rocks/video/downloader/extractKit/HtmlDecoder;", "a", "()Lcom/rocks/video/downloader/extractKit/HtmlDecoder;", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HtmlDecoderFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HtmlDecoderFactory f76811a = null;

    static {
        f76811a = new HtmlDecoderFactory();
    }

    private HtmlDecoderFactory() {
    }

    public final HtmlDecoder a() {
        return new HtmlDecoderFactory$createDecoderFactory$1();
    }
}
