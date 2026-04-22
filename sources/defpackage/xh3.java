package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xh3 {
    public final ii3 a;
    public final ii3 b;

    public xh3(ii3 ii3Var, ii3 ii3Var2) {
        ii3Var.getClass();
        ii3Var2.getClass();
        this.a = ii3Var;
        this.b = ii3Var2;
    }

    public final double a() {
        Double d = this.a.d();
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                return dDoubleValue;
            }
        }
        Double d2 = this.b.d();
        if (d2 != null) {
            double dDoubleValue2 = d2.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                return dDoubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r6.b(r0) == r5) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ge0 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.wh3
            if (r0 == 0) goto L13
            r0 = r7
            wh3 r0 = (defpackage.wh3) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            wh3 r0 = new wh3
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.u
            int r1 = r0.w
            r2 = 0
            r3 = 2
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.wx4.L(r7)
            goto L54
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L31:
            xh3 r6 = r0.t
            defpackage.wx4.L(r7)
            goto L47
        L37:
            defpackage.wx4.L(r7)
            r0.t = r6
            r0.w = r4
            ii3 r7 = r6.a
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r5) goto L47
            goto L53
        L47:
            ii3 r6 = r6.b
            r0.t = r2
            r0.w = r3
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r5) goto L54
        L53:
            return r5
        L54:
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh3.b(ge0):java.lang.Object");
    }
}
