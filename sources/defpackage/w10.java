package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w10 extends cf3 {
    public final lx e;
    public final /* synthetic */ AtomicReferenceArray f;

    public w10(long j, w10 w10Var, lx lxVar, int i) {
        super(j, w10Var, i);
        this.e = lxVar;
        this.f = new AtomicReferenceArray(nx.b * 2);
    }

    @Override // defpackage.cf3
    public final int g() {
        return nx.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0047, code lost:
    
        n(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004a, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x004c, code lost:
    
        r2.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x004f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // defpackage.cf3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(int r5, defpackage.ye0 r6) {
        /*
            r4 = this;
            int r6 = defpackage.nx.b
            if (r5 < r6) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r5 = r5 - r6
        La:
            int r6 = r5 * 2
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r4.f
            r1.get(r6)
        L11:
            java.lang.Object r6 = r4.l(r5)
            boolean r1 = r6 instanceof defpackage.kc4
            lx r2 = r4.e
            r3 = 0
            if (r1 != 0) goto L50
            boolean r1 = r6 instanceof defpackage.lc4
            if (r1 == 0) goto L21
            goto L50
        L21:
            n9 r1 = defpackage.nx.j
            if (r6 == r1) goto L47
            n9 r1 = defpackage.nx.k
            if (r6 != r1) goto L2a
            goto L47
        L2a:
            n9 r1 = defpackage.nx.g
            if (r6 == r1) goto L11
            n9 r1 = defpackage.nx.f
            if (r6 != r1) goto L33
            goto L11
        L33:
            n9 r4 = defpackage.nx.i
            if (r6 == r4) goto L6a
            n9 r4 = defpackage.nx.d
            if (r6 != r4) goto L3c
            goto L6a
        L3c:
            n9 r4 = defpackage.nx.l
            if (r6 != r4) goto L41
            goto L6a
        L41:
            java.lang.String r4 = "unexpected state: "
            defpackage.zz0.r(r6, r4)
            return
        L47:
            r4.n(r5, r3)
            if (r0 == 0) goto L6a
            r2.getClass()
            return
        L50:
            if (r0 == 0) goto L55
            n9 r1 = defpackage.nx.j
            goto L57
        L55:
            n9 r1 = defpackage.nx.k
        L57:
            boolean r6 = r4.k(r5, r6, r1)
            if (r6 == 0) goto L11
            r4.n(r5, r3)
            r6 = r0 ^ 1
            r4.m(r5, r6)
            if (r0 == 0) goto L6a
            r2.getClass()
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w10.h(int, ye0):void");
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.f;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.f.get((i * 2) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            lx lxVar = this.e;
            lxVar.getClass();
            lxVar.F((this.c * ((long) nx.b)) + ((long) i));
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.f.set(i * 2, obj);
    }

    public final void o(int i, Object obj) {
        this.f.set((i * 2) + 1, obj);
    }
}
