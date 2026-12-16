package com.airbnb.lottie.animation.content;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(19)
public class MergePathsContent implements PathContent, GreedyContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f22610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f22611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f22612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f22613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f22614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MergePaths f22615f;

    /* JADX INFO: renamed from: com.airbnb.lottie.animation.content.MergePathsContent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22616a = null;

        static {
            int[] r3 = new int[MergePaths.MergePathsMode.values().length];
            f22616a = r3;
            r3[MergePaths.MergePathsMode.f22921a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            f22616a[MergePaths.MergePathsMode.f22922b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            f22616a[MergePaths.MergePathsMode.f22923c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            f22616a[MergePaths.MergePathsMode.f22924d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            f22616a[MergePaths.MergePathsMode.f22925e.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public MergePathsContent(MergePaths r3) {
        this.f22610a = new Path();
        this.f22611b = new Path();
        this.f22612c = new Path();
        this.f22614e = new ArrayList();
        this.f22613d = r3.c();
        this.f22615f = r3;
    }

    private void d() {
        int r3 = 0;
    L4:
        if (r3 >= this.f22614e.size()) goto L6;
        this.f22612c.addPath(((PathContent) this.f22614e.get(r3)).getPath());
        r3 = r3 + 1;
        goto L4
    }

    private void g(Path.Op r8) {
        this.f22611b.reset();
        this.f22610a.reset();
        int r3 = this.f22614e.size() - 1;
    L3:
        if (r3 < 1) goto L11;
        PathContent r4 = (PathContent) this.f22614e.get(r3);
        if ((r4 instanceof ContentGroup) == false) goto L9;
        ContentGroup r5 = (ContentGroup) r4;
        List r6 = r5.l();
        int r7 = r6.size() - 1;
    L7:
        if (r7 < 0) goto L10;
        Path r9 = ((PathContent) r6.get(r7)).getPath();
        r9.transform(r5.m());
        this.f22611b.addPath(r9);
        r7 = r7 - 1;
    L10:
        r3 = r3 - 1;
        goto L3
    L9:
        this.f22611b.addPath(r4.getPath());
        goto L10
    L11:
        int r10 = 0;
        PathContent r11 = (PathContent) this.f22614e.get(0);
        if ((r11 instanceof ContentGroup) == false) goto L17;
        ContentGroup r12 = (ContentGroup) r11;
        List r13 = r12.l();
    L15:
        if (r10 >= r13.size()) goto L18;
        Path r14 = ((PathContent) r13.get(r10)).getPath();
        r14.transform(r12.m());
        this.f22610a.addPath(r14);
        r10 = r10 + 1;
    L18:
        this.f22612c.op(this.f22610a, this.f22611b, r8);
        return;
    L17:
        this.f22610a.set(r11.getPath());
        goto L18
    }

    @Override // com.airbnb.lottie.animation.content.GreedyContent
    public void c(ListIterator r3) {
    L3:
        if (r3.hasPrevious() == false) goto L8;
        if (r3.previous() != this) goto L3;
    L8:
        if (r3.hasPrevious() == false) goto L12;
        Content r4 = (Content) r3.previous();
        if ((r4 instanceof PathContent) == false) goto L8;
        this.f22614e.add((PathContent) r4);
        r3.remove();
        goto L8
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void e(List r3, List r4) {
        int r5 = 0;
    L4:
        if (r5 >= this.f22614e.size()) goto L6;
        ((PathContent) this.f22614e.get(r5)).e(r3, r4);
        r5 = r5 + 1;
        goto L4
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        this.f22612c.reset();
        if (this.f22615f.d() == true) goto L5;
        int r3 = AnonymousClass1.f22616a[this.f22615f.b().ordinal()];
        if (r3 != 1) goto L9;
        d();
    L23:
        return this.f22612c;
    L9:
        if (r3 != 2) goto L11;
        g(Path.Op.UNION);
        goto L23
    L11:
        if (r3 != 3) goto L13;
        g(Path.Op.REVERSE_DIFFERENCE);
        goto L23
    L13:
        if (r3 != 4) goto L15;
        g(Path.Op.INTERSECT);
        goto L23
    L15:
        if (r3 != 5) goto L23;
        g(Path.Op.XOR);
        goto L23
    L5:
        return this.f22612c;
    }
}
