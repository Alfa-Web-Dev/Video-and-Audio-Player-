package com.rocks.music.chromecast.songs.model.folder;

import android.content.Context;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH\u0086@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/rocks/music/chromecast/songs/model/folder/SongFoldersRepository;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/util/ArrayList;", "Lcom/rocks/music/chromecast/songs/model/folder/SongFoldersDataClass;", "Lkotlin/collections/ArrayList;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongFoldersRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f62465a;

    public SongFoldersRepository(Context r3) {
        Intrinsics.h(r3, "context");
        this.f62465a = r3;
    }

    public final Object a(Continuation r3) {
        return new AudioFolderLoaderClass(this.f62465a).b(r3);
    }
}
