package org.jaudiotagger.tag.id3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ID3v24PreferredFrameOrderComparator implements Comparator<String> {
    private static ID3v24PreferredFrameOrderComparator comparator;
    private static List frameIdsInPreferredOrder;

    static {
        ArrayList r3 = new ArrayList();
        frameIdsInPreferredOrder = r3;
        r3.add("UFID");
        frameIdsInPreferredOrder.add("TIT2");
        frameIdsInPreferredOrder.add("TPE1");
        frameIdsInPreferredOrder.add("TALB");
        frameIdsInPreferredOrder.add("TSOA");
        frameIdsInPreferredOrder.add("TCON");
        frameIdsInPreferredOrder.add("TCOM");
        frameIdsInPreferredOrder.add("TPE3");
        frameIdsInPreferredOrder.add("TIT1");
        frameIdsInPreferredOrder.add("TRCK");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_YEAR);
        frameIdsInPreferredOrder.add("TPE2");
        frameIdsInPreferredOrder.add("TBPM");
        frameIdsInPreferredOrder.add("TSRC");
        frameIdsInPreferredOrder.add("TSOT");
        frameIdsInPreferredOrder.add("TIT3");
        frameIdsInPreferredOrder.add("USLT");
        frameIdsInPreferredOrder.add("TXXX");
        frameIdsInPreferredOrder.add("WXXX");
        frameIdsInPreferredOrder.add("WOAR");
        frameIdsInPreferredOrder.add("WCOM");
        frameIdsInPreferredOrder.add("WCOP");
        frameIdsInPreferredOrder.add("WOAF");
        frameIdsInPreferredOrder.add("WORS");
        frameIdsInPreferredOrder.add("WPAY");
        frameIdsInPreferredOrder.add("WPUB");
        frameIdsInPreferredOrder.add("WCOM");
        frameIdsInPreferredOrder.add("TEXT");
        frameIdsInPreferredOrder.add("TMED");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_INVOLVED_PEOPLE);
        frameIdsInPreferredOrder.add("TLAN");
        frameIdsInPreferredOrder.add("TSOP");
        frameIdsInPreferredOrder.add("TDLY");
        frameIdsInPreferredOrder.add("PCNT");
        frameIdsInPreferredOrder.add("POPM");
        frameIdsInPreferredOrder.add("TPUB");
        frameIdsInPreferredOrder.add("TSO2");
        frameIdsInPreferredOrder.add("TSOC");
        frameIdsInPreferredOrder.add("TCMP");
        frameIdsInPreferredOrder.add("COMM");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_AUDIO_SEEK_POINT_INDEX);
        frameIdsInPreferredOrder.add("COMR");
        frameIdsInPreferredOrder.add("TCOP");
        frameIdsInPreferredOrder.add("TENC");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_ENCODING_TIME);
        frameIdsInPreferredOrder.add("ENCR");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_EQUALISATION2);
        frameIdsInPreferredOrder.add("ETCO");
        frameIdsInPreferredOrder.add("TOWN");
        frameIdsInPreferredOrder.add("TFLT");
        frameIdsInPreferredOrder.add("GRID");
        frameIdsInPreferredOrder.add("TSSE");
        frameIdsInPreferredOrder.add("TKEY");
        frameIdsInPreferredOrder.add("TLEN");
        frameIdsInPreferredOrder.add("LINK");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_MOOD);
        frameIdsInPreferredOrder.add("MLLT");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_MUSICIAN_CREDITS);
        frameIdsInPreferredOrder.add("TOPE");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_ORIGINAL_RELEASE_TIME);
        frameIdsInPreferredOrder.add("TOFN");
        frameIdsInPreferredOrder.add("TOLY");
        frameIdsInPreferredOrder.add("TOAL");
        frameIdsInPreferredOrder.add("OWNE");
        frameIdsInPreferredOrder.add("POSS");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_PRODUCED_NOTICE);
        frameIdsInPreferredOrder.add("TRSN");
        frameIdsInPreferredOrder.add("TRSO");
        frameIdsInPreferredOrder.add("RBUF");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_RELATIVE_VOLUME_ADJUSTMENT2);
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_RELEASE_TIME);
        frameIdsInPreferredOrder.add("TPE4");
        frameIdsInPreferredOrder.add("RVRB");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_SEEK);
        frameIdsInPreferredOrder.add("TPOS");
        frameIdsInPreferredOrder.add("TSST");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_SIGNATURE);
        frameIdsInPreferredOrder.add("SYLT");
        frameIdsInPreferredOrder.add("SYTC");
        frameIdsInPreferredOrder.add(ID3v24Frames.FRAME_ID_TAGGING_TIME);
        frameIdsInPreferredOrder.add("USER");
        frameIdsInPreferredOrder.add("APIC");
        frameIdsInPreferredOrder.add("PRIV");
        frameIdsInPreferredOrder.add("MCDI");
        frameIdsInPreferredOrder.add("AENC");
        frameIdsInPreferredOrder.add("GEOB");
    }

    private ID3v24PreferredFrameOrderComparator() {
    }

    public static ID3v24PreferredFrameOrderComparator getInstanceof() {
        if (comparator != null) goto L6;
        comparator = new ID3v24PreferredFrameOrderComparator();
    L6:
        return comparator;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(String r3, String r4) {
        return compare2(r3, r4);
    }

    @Override // java.util.Comparator
    public boolean equals(Object r3) {
        return r3 instanceof ID3v24PreferredFrameOrderComparator;
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(String r5, String r6) {
        int r3 = frameIdsInPreferredOrder.indexOf(r5);
        int r4 = Integer.MAX_VALUE;
        if (r3 != (-1)) goto L5;
        r3 = Integer.MAX_VALUE;
    L5:
        int r7 = frameIdsInPreferredOrder.indexOf(r6);
        if (r7 == (-1)) goto L9;
        r4 = r7;
    L9:
        if (r3 != r4) goto L13;
        return r5.compareTo(r6);
    L13:
        return r3 - r4;
    }
}
