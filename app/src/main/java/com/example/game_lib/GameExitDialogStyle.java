package com.example.game_lib;

import android.graphics.Color;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/example/game_lib/GameExitDialogStyle;", "", "<init>", "()V", "Landroid/view/View;", "ribbon", "moreGamesTag", "exitButton", "keepPlayingButton", "", "a", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GameExitDialogStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final GameExitDialogStyle f30895a = null;

    static {
        f30895a = new GameExitDialogStyle();
    }

    private GameExitDialogStyle() {
    }

    public final void a(View r19, View r20, View r21, View r22) {
        if (r19 == null) goto L5;
        r19.setBackground(new ArcadeShapeDrawable(Color.parseColor("#F06268"), Color.parseColor("#DD4A55"), null, 0.0f, 8.0f, 10.0f, Integer.valueOf(Color.parseColor("#9A2B35")), 3.0f, 12, null));
    L5:
        if (r20 == null) goto L7;
        r20.setBackground(new ArcadeShapeDrawable(Color.parseColor("#FFE04A"), Color.parseColor("#FFCC1F"), null, 0.0f, 4.0f, 10.0f, null, 0.0f, 204, null));
    L7:
        if (r21 == null) goto L9;
        r21.setBackground(new ArcadeShapeDrawable(Color.parseColor("#23405A"), Color.parseColor("#1A2C44"), Integer.valueOf(Color.parseColor("#4FE3D6")), 2.5f, 12.0f, 14.0f, Integer.valueOf(Color.parseColor("#0E1A2A")), 4.0f));
    L9:
        if (r22 == null) goto L12;
        r22.setBackground(new ArcadeShapeDrawable(Color.parseColor("#FFE45C"), Color.parseColor("#FFB800"), null, 0.0f, 12.0f, 14.0f, Integer.valueOf(Color.parseColor("#B27100")), 4.0f, 12, null));
        return;
    }
}
