package org.jaudiotagger.utils.tree;

import java.util.EventListener;

/* JADX INFO: loaded from: classes6.dex */
public interface TreeModelListener extends EventListener {
    void treeNodesChanged(TreeModelEvent r3);

    void treeNodesInserted(TreeModelEvent r3);

    void treeNodesRemoved(TreeModelEvent r3);

    void treeStructureChanged(TreeModelEvent r3);
}
