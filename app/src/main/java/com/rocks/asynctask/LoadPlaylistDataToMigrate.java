package com.rocks.asynctask;

import android.content.Context;
import com.rocks.music.playlist.PlaylistLoader;
import com.rocks.themelibrary.AppThemePrefrences;
import com.rocks.themelibrary.ThemeAppContextImpl;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/rocks/asynctask/LoadPlaylistDataToMigrate;", "", "<init>", "()V", "", "a", "", "Z", "migrated", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoadPlaylistDataToMigrate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f60665a;

    public LoadPlaylistDataToMigrate() {
    }

    public final void a() {
        ThemeAppContextImpl.Companion r3 = ThemeAppContextImpl.f75108a;     // Catch: Throwable -> L8
        Context r4 = r3.a();     // Catch: Throwable -> L8
        if (r4 == null) goto L11;
        boolean r5 = PlaylistLoader.f67566a.c(r4);     // Catch: Throwable -> L8
        this.f60665a = r5;     // Catch: Throwable -> L8
        if (r5 == false) goto L12;
        AppThemePrefrences.s(r3.a(), "IS_PLAYLIST_DATA_RECOVER", true);     // Catch: Throwable -> L8
        return;
    L12:
        return;
    L11:
        return;
    }
}
