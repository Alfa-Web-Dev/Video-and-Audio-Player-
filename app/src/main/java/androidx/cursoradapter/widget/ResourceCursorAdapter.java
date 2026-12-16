package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class ResourceCursorAdapter extends CursorAdapter {
    private int mDropDownLayout;
    private LayoutInflater mInflater;
    private int mLayout;

    @Deprecated
    public ResourceCursorAdapter(Context r3, int r4, Cursor r5) {
        super(r3, r5);
        this.mDropDownLayout = r4;
        this.mLayout = r4;
        this.mInflater = (LayoutInflater) r3.getSystemService("layout_inflater");
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public View newDropDownView(Context r3, Cursor r4, ViewGroup r5) {
        return this.mInflater.inflate(this.mDropDownLayout, r5, false);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public View newView(Context r3, Cursor r4, ViewGroup r5) {
        return this.mInflater.inflate(this.mLayout, r5, false);
    }

    public void setDropDownViewResource(int r3) {
        this.mDropDownLayout = r3;
    }

    public void setViewResource(int r3) {
        this.mLayout = r3;
    }

    @Deprecated
    public ResourceCursorAdapter(Context r3, int r4, Cursor r5, boolean r6) {
        super(r3, r5, r6);
        this.mDropDownLayout = r4;
        this.mLayout = r4;
        this.mInflater = (LayoutInflater) r3.getSystemService("layout_inflater");
    }

    public ResourceCursorAdapter(Context r3, int r4, Cursor r5, int r6) {
        super(r3, r5, r6);
        this.mDropDownLayout = r4;
        this.mLayout = r4;
        this.mInflater = (LayoutInflater) r3.getSystemService("layout_inflater");
    }
}
