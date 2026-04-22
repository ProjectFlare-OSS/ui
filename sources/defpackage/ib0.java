package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ib0 extends lx {
    public final gx k;

    public ib0(int i, gx gxVar) {
        super(i);
        this.k = gxVar;
        if (gxVar == gx.a) {
            m23.p(x33.a(lx.class).c(), " instead", "This implementation does not support suspension for senders, use ");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        xw.o(pk4.l(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b4, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        /*
            r15 = this;
            gx r1 = r15.k
            gx r2 = defpackage.gx.c
            y44 r8 = defpackage.y44.a
            if (r1 != r2) goto L17
            java.lang.Object r0 = super.l(r16)
            boolean r1 = r0 instanceof defpackage.u10
            if (r1 == 0) goto L16
            boolean r1 = r0 instanceof defpackage.t10
            if (r1 == 0) goto L15
            goto L16
        L15:
            return r8
        L16:
            return r0
        L17:
            n9 r6 = defpackage.nx.d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = defpackage.lx.f
            java.lang.Object r1 = r1.get(r15)
            w10 r1 = (defpackage.w10) r1
        L21:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = defpackage.lx.b
            long r2 = r2.getAndIncrement(r15)
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r4 = r4 & r2
            r7 = 0
            boolean r7 = r15.u(r2, r7)
            int r9 = defpackage.nx.b
            long r10 = (long) r9
            long r2 = r4 / r10
            long r12 = r4 % r10
            int r12 = (int) r12
            long r13 = r1.c
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L53
            w10 r2 = defpackage.lx.b(r15, r2, r1)
            if (r2 != 0) goto L52
            if (r7 == 0) goto L21
            java.lang.Throwable r0 = r15.r()
            t10 r1 = new t10
            r1.<init>(r0)
            return r1
        L52:
            r1 = r2
        L53:
            r0 = r15
            r3 = r16
            r2 = r12
            int r12 = defpackage.lx.e(r0, r1, r2, r3, r4, r6, r7)
            if (r12 == 0) goto Lb5
            r3 = 1
            if (r12 == r3) goto Lb4
            r3 = 2
            r13 = 0
            if (r12 == r3) goto L8f
            r2 = 3
            if (r12 == r2) goto L89
            r2 = 4
            if (r12 == r2) goto L72
            r2 = 5
            if (r12 == r2) goto L6e
            goto L21
        L6e:
            r1.a()
            goto L21
        L72:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = defpackage.lx.c
            long r2 = r2.get(r15)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L7f
            r1.a()
        L7f:
            java.lang.Throwable r0 = r15.r()
            t10 r1 = new t10
            r1.<init>(r0)
            return r1
        L89:
            java.lang.String r0 = "unexpected"
            defpackage.xw.p(r0)
            return r13
        L8f:
            if (r7 == 0) goto L9e
            r1.i()
            java.lang.Throwable r0 = r15.r()
            t10 r1 = new t10
            r1.<init>(r0)
            return r1
        L9e:
            boolean r3 = r6 instanceof defpackage.kc4
            if (r3 == 0) goto La5
            r13 = r6
            kc4 r13 = (defpackage.kc4) r13
        La5:
            if (r13 == 0) goto Lac
            int r12 = r2 + r9
            r13.a(r1, r12)
        Lac:
            long r3 = r1.c
            long r3 = r3 * r10
            long r1 = (long) r2
            long r3 = r3 + r1
            r15.m(r3)
        Lb4:
            return r8
        Lb5:
            r1.a()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib0.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override // defpackage.lx, defpackage.fg3
    public final Object a(ee0 ee0Var, Object obj) throws Throwable {
        if (G(obj, true) instanceof t10) {
            throw r();
        }
        return y44.a;
    }

    @Override // defpackage.lx, defpackage.fg3
    public final Object l(Object obj) {
        return G(obj, false);
    }

    @Override // defpackage.lx
    public final boolean w() {
        return this.k == gx.b;
    }
}
