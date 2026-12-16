package com.bytedance.sdk.openadsdk.core.cd.sh;

import com.bykv.vk.openvk.qam.qam.nf.lej.sh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class lej extends sh {
    private int lej;
    private int nf;
    private final List<nf> qam;
    private final qam sh;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.cd.sh.lej$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface nf extends com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam {
        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void jdl(com.bykv.vk.openvk.qam.qam.qam.qam r3);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void lej(com.bykv.vk.openvk.qam.qam.qam.qam r3);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void nf(com.bykv.vk.openvk.qam.qam.qam.qam r3);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void nf(com.bykv.vk.openvk.qam.qam.qam.qam r3, int r4);

        void qam(int r3, int r4);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, int r4);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, int r4, int r5);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, int r4, int r5, int r6);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, long r4);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, long r4, long r5);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, com.bykv.vk.openvk.qam.qam.qam.lej.qam r4);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, boolean r4);

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        /* synthetic */ void sh(com.bykv.vk.openvk.qam.qam.qam.qam r3);
    }

    private class qam implements com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam {
        final /* synthetic */ lej qam;

        private qam(lej r3) {
            this.qam = r3;
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void jdl(com.bykv.vk.openvk.qam.qam.qam.qam r3) {
            Iterator r4 = lej.sh(this.qam).iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            ((nf) r4.next()).jdl(r3);
            goto L4
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void lej(com.bykv.vk.openvk.qam.qam.qam.qam r3) {
            Iterator r4 = lej.sh(this.qam).iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            ((nf) r4.next()).lej(r3);
            goto L4
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void nf(com.bykv.vk.openvk.qam.qam.qam.qam r3) {
            Iterator r4 = lej.sh(this.qam).iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            ((nf) r4.next()).nf(r3);
            goto L4
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void qam(com.bykv.vk.openvk.qam.qam.qam.qam r4) {
            lej.qam(this.qam);
            if (lej.nf(this.qam) > lej.lej(this.qam)) goto L10;
            Iterator r5 = lej.sh(this.qam).iterator();
        L6:
            if (r5.hasNext() == false) goto L8;
            ((nf) r5.next()).qam(lej.nf(this.qam), lej.lej(this.qam));
            goto L6
        L8:
            this.qam.xi();
            return;
        L10:
            Iterator r3 = lej.sh(this.qam).iterator();
        L12:
            if (r3.hasNext() == false) goto L14;
            ((nf) r3.next()).qam(r4);
            goto L12
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void sh(com.bykv.vk.openvk.qam.qam.qam.qam r3) {
            Iterator r4 = lej.sh(this.qam).iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            ((nf) r4.next()).sh(r3);
            goto L4
        }

        /* synthetic */ qam(lej r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void nf(com.bykv.vk.openvk.qam.qam.qam.qam r3, int r4) {
            Iterator r5 = lej.sh(this.qam).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            ((nf) r5.next()).nf(r3, r4);
            goto L4
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, long r4) {
            Iterator r5 = lej.sh(this.qam).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            ((nf) r5.next()).qam(r3, r4);
            goto L4
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, com.bykv.vk.openvk.qam.qam.qam.lej.qam r4) {
            Iterator r5 = lej.sh(this.qam).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            ((nf) r5.next()).qam(r3, r4);
            goto L4
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, boolean r4) {
            Iterator r5 = lej.sh(this.qam).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            ((nf) r5.next()).qam(r3, r4);
            goto L4
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, int r4, int r5) {
            Iterator r6 = lej.sh(this.qam).iterator();
        L4:
            if (r6.hasNext() == false) goto L6;
            ((nf) r6.next()).qam(r3, r4, r5);
            goto L4
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, int r4, int r5, int r6) {
            Iterator r7 = lej.sh(this.qam).iterator();
        L4:
            if (r7.hasNext() == false) goto L6;
            ((nf) r7.next()).qam(r3, r4, r5, r6);
            goto L4
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void qam(com.bykv.vk.openvk.qam.qam.qam.qam r3, int r4) {
            Iterator r5 = lej.sh(this.qam).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            ((nf) r5.next()).qam(r3, r4);
            goto L4
        }

        @Override // com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam
        public void qam(com.bykv.vk.openvk.qam.qam.qam.qam r9, long r10, long r12) {
            Iterator r3 = lej.sh(this.qam).iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ((nf) r3.next()).qam(r9, r10, r12);
            goto L4
        }
    }

    public lej() {
        this.qam = Collections.synchronizedList(new ArrayList());
        this.nf = 1;
        this.lej = 1;
        qam r3 = new qam(this, null);
        this.sh = r3;
        super.qam(r3);
        qam(500);
    }

    static /* synthetic */ int lej(lej r3) {
        return r3.nf;
    }

    static /* synthetic */ int nf(lej r3) {
        return r3.lej;
    }

    static /* synthetic */ int qam(lej r3) {
        int r4 = r3.lej;
        r3.lej = r4 + 1;
        return r4;
    }

    static /* synthetic */ List sh(lej r3) {
        return r3.qam;
    }

    public int jgs() {
        return this.lej;
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.sh
    public long qz() {
        long r3 = super.qz();
        if (this.nf != 1) goto L6;
        return r3;
    L6:
        return r3 + (((long) (this.lej - 1)) * super.xp());
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.sh
    public long xp() {
        return super.xp() * ((long) this.nf);
    }

    public void lej(int r3) {
        this.nf = Math.max(1, r3);
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.sh
    public void qam(com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam r3) {
        if ((r3 instanceof nf) == true) goto L5;
        super.qam(r3);
        return;
    L5:
        if (this.qam.contains(r3) == false) goto L7;
        return;
    L7:
        this.qam.add((nf) r3);
    }
}
