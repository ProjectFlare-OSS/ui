package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ff0 extends wb2 {
    public zb3 l;
    public q7 m;

    @Override // defpackage.wb2
    public final void f() {
        vb3 vb3Var = (vb3) this.l.iterator();
        if (vb3Var.hasNext()) {
            ((Map.Entry) vb3Var.next()).getValue().getClass();
            ki4.p();
            return;
        }
        q7 q7Var = this.m;
        if (q7Var != null) {
            nq3 nq3Var = (nq3) q7Var.f;
            ee0 ee0Var = null;
            if (nq3Var != null) {
                nq3Var.c(null);
            }
            q7Var.f = null;
            if (((nq3) q7Var.e) != null) {
                return;
            }
            q7Var.e = mk5.T((ce0) q7Var.c, null, new i5(q7Var, ee0Var, 4), 3);
        }
    }

    @Override // defpackage.wb2
    public final void g() {
        vb3 vb3Var = (vb3) this.l.iterator();
        if (vb3Var.hasNext()) {
            ((Map.Entry) vb3Var.next()).getValue().getClass();
            ki4.p();
            return;
        }
        q7 q7Var = this.m;
        if (q7Var != null) {
            if (((nq3) q7Var.f) != null) {
                xw.p("Cancel call cannot happen without a maybeRun");
                return;
            }
            ce0 ce0Var = (ce0) q7Var.c;
            nm0 nm0Var = pp0.a;
            q7Var.f = mk5.T(ce0Var, v22.a.f, new sq(q7Var, (ee0) null, 1), 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(defpackage.ge0 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.ef0
            if (r0 == 0) goto L13
            r0 = r5
            ef0 r0 = (defpackage.ef0) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            ef0 r0 = new ef0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.t
            int r5 = r0.v
            if (r5 == 0) goto L21
            r0 = 1
            if (r5 != r0) goto L25
        L21:
            defpackage.wx4.L(r4)
            goto L2a
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff0.k(ge0):void");
    }
}
