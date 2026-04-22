package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bi3 extends n1 {
    public final boolean j(Object obj) {
        if (obj == null) {
            obj = n1.g;
        }
        if (!n1.f.q(this, null, obj)) {
            return false;
        }
        n1.d(this);
        return true;
    }

    public final boolean k(Throwable th) {
        if (!n1.f.q(this, null, new u0(th))) {
            return false;
        }
        n1.d(this);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean l(defpackage.my1 r6) {
        /*
            r5 = this;
            r6.getClass()
            java.lang.Object r0 = r5.a
            r1 = 0
            if (r0 != 0) goto L44
            boolean r0 = r6.isDone()
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L20
            java.lang.Object r6 = defpackage.n1.g(r6)
            rx r0 = defpackage.n1.f
            boolean r6 = r0.q(r5, r3, r6)
            if (r6 == 0) goto L4f
            defpackage.n1.d(r5)
            return r2
        L20:
            a1 r0 = new a1
            r0.<init>(r5, r6)
            rx r4 = defpackage.n1.f
            boolean r3 = r4.q(r5, r3, r0)
            if (r3 == 0) goto L42
            gp0 r1 = defpackage.gp0.a     // Catch: java.lang.Throwable -> L33
            r6.a(r0, r1)     // Catch: java.lang.Throwable -> L33
            return r2
        L33:
            r6 = move-exception
            u0 r1 = new u0     // Catch: java.lang.Throwable -> L3a
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            goto L3c
        L3a:
            u0 r1 = defpackage.u0.b
        L3c:
            rx r6 = defpackage.n1.f
            r6.q(r5, r0, r1)
            return r2
        L42:
            java.lang.Object r0 = r5.a
        L44:
            boolean r5 = r0 instanceof defpackage.r0
            if (r5 == 0) goto L4f
            r0 r0 = (defpackage.r0) r0
            boolean r5 = r0.a
            r6.cancel(r5)
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi3.l(my1):boolean");
    }
}
