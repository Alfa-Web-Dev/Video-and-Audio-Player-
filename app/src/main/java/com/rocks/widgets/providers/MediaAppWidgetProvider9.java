package com.rocks.widgets.providers;

import android.annotation.SuppressLint;
import com.rocks.music.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\tJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/rocks/widgets/providers/MediaAppWidgetProvider9;", "Lcom/rocks/widgets/providers/BaseMediaWidgetProvider;", "", "d", "()I", "", "e", "()Ljava/lang/String;", "f", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"RemoteViewLayout"})
public final class MediaAppWidgetProvider9 extends BaseMediaWidgetProvider {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f78517f = null;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/rocks/widgets/providers/MediaAppWidgetProvider9$Companion;", "", "<init>", "()V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f78517f = new Companion(null);
    }

    @Override // com.rocks.widgets.providers.BaseMediaWidgetProvider
    public int d() {
        return R.layout.app_widget_9;
    }

    @Override // com.rocks.widgets.providers.BaseMediaWidgetProvider
    public String e() {
        return "MediaAppWidgetProvider9";
    }
}
