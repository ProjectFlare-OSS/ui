package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n10 extends l10 {
    public final i31 d;

    public n10(int i, gx gxVar, ye0 ye0Var, i31 i31Var) {
        super(ye0Var, i, gxVar);
        this.d = i31Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    @Override // defpackage.l10, defpackage.i31
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(defpackage.j31 r6, defpackage.ee0 r7) {
        /*
            r5 = this;
            int r0 = r5.b
            r1 = -3
            lf0 r2 = defpackage.lf0.a
            if (r0 != r1) goto L6d
            ye0 r0 = r7.getContext()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z60 r3 = new z60
            r4 = 2
            r3.<init>(r4)
            ye0 r4 = r5.a
            java.lang.Object r1 = r4.fold(r1, r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L26
            ye0 r1 = r0.plus(r4)
            goto L2b
        L26:
            r1 = 0
            ye0 r1 = defpackage.q74.k(r0, r4, r1)
        L2b:
            boolean r3 = defpackage.um1.d(r1, r0)
            if (r3 == 0) goto L38
            java.lang.Object r5 = r5.i(r6, r7)
            if (r5 != r2) goto L74
            return r5
        L38:
            ju0 r3 = defpackage.ju0.f
            we0 r4 = r1.get(r3)
            we0 r0 = r0.get(r3)
            boolean r0 = defpackage.um1.d(r4, r0)
            if (r0 == 0) goto L6d
            ye0 r0 = r7.getContext()
            boolean r3 = r6 instanceof defpackage.gg3
            if (r3 != 0) goto L5b
            boolean r3 = r6 instanceof defpackage.fg2
            if (r3 == 0) goto L55
            goto L5b
        L55:
            t31 r3 = new t31
            r3.<init>(r6, r0)
            r6 = r3
        L5b:
            i5 r0 = new i5
            r3 = 0
            r4 = 6
            r0.<init>(r5, r3, r4)
            java.lang.Object r5 = defpackage.ow.H(r1)
            java.lang.Object r5 = defpackage.yi1.y(r1, r6, r5, r0, r7)
            if (r5 != r2) goto L74
            return r5
        L6d:
            java.lang.Object r5 = super.collect(r6, r7)
            if (r5 != r2) goto L74
            return r5
        L74:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n10.collect(j31, ee0):java.lang.Object");
    }

    @Override // defpackage.l10
    public final Object e(tx2 tx2Var, i5 i5Var) {
        Object objI = i(new gg3(tx2Var), i5Var);
        return objI == lf0.a ? objI : y44.a;
    }

    public abstract Object i(j31 j31Var, ee0 ee0Var);

    @Override // defpackage.l10
    public final String toString() {
        return this.d + " -> " + super.toString();
    }
}
