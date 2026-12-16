package androidx.transition;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Scene {
    private Context mContext;
    private Runnable mEnterAction;
    private Runnable mExitAction;
    private View mLayout;
    private int mLayoutId;
    private ViewGroup mSceneRoot;

    public Scene(@NonNull ViewGroup r3) {
        this.mLayoutId = -1;
        this.mSceneRoot = r3;
    }

    @Nullable
    public static Scene getCurrentScene(@NonNull ViewGroup r3) {
        return (Scene) r3.getTag(R.id.transition_current_scene);
    }

    @NonNull
    public static Scene getSceneForLayout(@NonNull ViewGroup r3, @LayoutRes int r4, @NonNull Context r5) {
        SparseArray r6 = (SparseArray) r3.getTag(R.id.transition_scene_layoutid_cache);
        if (r6 != null) goto L5;
        r6 = new SparseArray();
        r3.setTag(R.id.transition_scene_layoutid_cache, r6);
    L5:
        Scene r7 = (Scene) r6.get(r4);
        if (r7 == null) goto L8;
        return r7;
    L8:
        Scene r8 = new Scene(r3, r4, r5);
        r6.put(r4, r8);
        return r8;
    }

    static void setCurrentScene(@NonNull ViewGroup r3, @Nullable Scene r4) {
        r3.setTag(R.id.transition_current_scene, r4);
    }

    public void enter() {
        if (this.mLayoutId <= 0) goto L5;
    L6:
        getSceneRoot().removeAllViews();
        if (this.mLayoutId <= 0) goto L9;
        LayoutInflater.from(this.mContext).inflate(this.mLayoutId, this.mSceneRoot);
    L10:
        Runnable r3 = this.mEnterAction;
        if (r3 == null) goto L13;
        r3.run();
    L13:
        setCurrentScene(this.mSceneRoot, this);
        return;
    L9:
        this.mSceneRoot.addView(this.mLayout);
        goto L10
    L5:
        if (this.mLayout == null) goto L10;
        goto L6
    }

    public void exit() {
        if (getCurrentScene(this.mSceneRoot) != this) goto L8;
        Runnable r3 = this.mExitAction;
        if (r3 == null) goto L9;
        r3.run();
        return;
    L9:
        return;
    }

    @NonNull
    public ViewGroup getSceneRoot() {
        return this.mSceneRoot;
    }

    boolean isCreatedFromLayoutResource() {
        if (this.mLayoutId <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void setEnterAction(@Nullable Runnable r3) {
        this.mEnterAction = r3;
    }

    public void setExitAction(@Nullable Runnable r3) {
        this.mExitAction = r3;
    }

    private Scene(ViewGroup r3, int r4, Context r5) {
        this.mContext = r5;
        this.mSceneRoot = r3;
        this.mLayoutId = r4;
    }

    public Scene(@NonNull ViewGroup r3, @NonNull View r4) {
        this.mLayoutId = -1;
        this.mSceneRoot = r3;
        this.mLayout = r4;
    }
}
