package com.rocks.widgets.providers;

import com.rocks.music.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/rocks/widgets/providers/MediaAppWidgetProvider2;", "Lcom/rocks/widgets/providers/BaseMediaWidgetProvider;", "<init>", "()V", "", "d", "()I", "", "e", "()Ljava/lang/String;", "f", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaAppWidgetProvider2 extends BaseMediaWidgetProvider {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f78503f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static MediaAppWidgetProvider2 f78504g;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/rocks/widgets/providers/MediaAppWidgetProvider2$Companion;", "", "<init>", "()V", "Lcom/rocks/widgets/providers/MediaAppWidgetProvider2;", "a", "()Lcom/rocks/widgets/providers/MediaAppWidgetProvider2;", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final MediaAppWidgetProvider2 a() {
            MediaAppWidgetProvider2 r3 = MediaAppWidgetProvider2.x();
            if (r3 != null) goto L6;
            MediaAppWidgetProvider2 r4 = new MediaAppWidgetProvider2();
            MediaAppWidgetProvider2.y(r4);
            return r4;
        L6:
            return r3;
        }

        private Companion() {
        }
    }

    static {
        f78503f = new Companion(null);
    }

    public MediaAppWidgetProvider2() {
    }

    public static final /* synthetic */ MediaAppWidgetProvider2 x() {
        return f78504g;
    }

    public static final /* synthetic */ void y(MediaAppWidgetProvider2 r3) {
        f78504g = r3;
    }

    @Override // com.rocks.widgets.providers.BaseMediaWidgetProvider
    public int d() {
        return R.layout.album_appwidget;
    }

    @Override // com.rocks.widgets.providers.BaseMediaWidgetProvider
    public String e() {
        return "MediaAppWidgetProvider2";
    }
}
