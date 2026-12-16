package org.jaudiotagger.tag.lyrics3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class Lyrics3v1Iterator implements Iterator<String> {
    private int lastIndex;
    private int removeIndex;
    private Lyrics3v1 tag;

    public Lyrics3v1Iterator(Lyrics3v1 r3) {
        this.lastIndex = 0;
        this.removeIndex = 0;
        this.tag = r3;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.tag.getLyric().indexOf(10, this.lastIndex) < 0) goto L5;
        return true;
    L5:
        if (this.lastIndex <= this.tag.getLyric().length()) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ String next() {
        return next2();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.tag.setLyric(this.tag.getLyric().substring(0, this.removeIndex) + this.tag.getLyric().substring(this.lastIndex));
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public String next2() {
        int r3 = this.tag.getLyric().indexOf(10, this.lastIndex);
        int r4 = this.lastIndex;
        this.removeIndex = r4;
        if (r4 < 0) goto L10;
        if (r3 < 0) goto L6;
        String r5 = this.tag.getLyric().substring(this.lastIndex, r3);
    L7:
        this.lastIndex = r3;
        return r5;
    L6:
        r5 = this.tag.getLyric().substring(this.lastIndex);
        goto L7
    L10:
        throw new NoSuchElementException("Iteration has no more elements.");
    }
}
