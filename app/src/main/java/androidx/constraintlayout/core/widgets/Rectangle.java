package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes.dex */
public class Rectangle {
    public int height;
    public int width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f20394x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f20395y;

    public Rectangle() {
    }

    public boolean contains(int r3, int r4) {
        int r5 = this.f20394x;
        if (r3 >= r5) goto L5;
        return false;
    L5:
        if (r3 >= (r5 + this.width)) goto L14;
        int r6 = this.f20395y;
        if (r4 >= r6) goto L9;
        return false;
    L9:
        if (r4 >= (r6 + this.height)) goto L16;
        return true;
    L16:
        return false;
    L14:
        return false;
    }

    public int getCenterX() {
        return (this.f20394x + this.width) / 2;
    }

    public int getCenterY() {
        return (this.f20395y + this.height) / 2;
    }

    void grow(int r3, int r4) {
        this.f20394x -= r3;
        this.f20395y -= r4;
        this.width += r3 * 2;
        this.height += r4 * 2;
    }

    boolean intersects(Rectangle r4) {
        int r3 = this.f20394x;
        int r5 = r4.f20394x;
        if (r3 >= r5) goto L5;
        return false;
    L5:
        if (r3 >= (r5 + r4.width)) goto L14;
        int r6 = this.f20395y;
        int r7 = r4.f20395y;
        if (r6 >= r7) goto L9;
        return false;
    L9:
        if (r6 >= (r7 + r4.height)) goto L16;
        return true;
    L16:
        return false;
    L14:
        return false;
    }

    public void setBounds(int r3, int r4, int r5, int r6) {
        this.f20394x = r3;
        this.f20395y = r4;
        this.width = r5;
        this.height = r6;
    }
}
