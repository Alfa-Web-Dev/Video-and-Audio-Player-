package com.rocks.intrface;

import com.rocks.helper.OnStartDragListener;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/rocks/intrface/RecyclerItemListener;", "Lcom/rocks/helper/OnStartDragListener;", "Lcom/rocks/intrface/RecyclerItemClickListener;", "Lcom/rocks/intrface/RecyclerItemRemoveListener;", "Lcom/rocks/intrface/RecyclerItemDragListener;", "", "position", "", "S0", "(I)V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RecyclerItemListener extends OnStartDragListener, RecyclerItemClickListener, RecyclerItemRemoveListener, RecyclerItemDragListener {
    void S0(int r3);
}
