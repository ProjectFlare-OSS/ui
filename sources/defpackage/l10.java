package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l10 implements r91 {
    public final ye0 a;
    public final int b;
    public final gx c;

    public l10(ye0 ye0Var, int i, gx gxVar) {
        this.a = ye0Var;
        this.b = i;
        this.c = gxVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // defpackage.r91
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.i31 a(defpackage.ye0 r5, int r6, defpackage.gx r7) {
        /*
            r4 = this;
            ye0 r0 = r4.a
            ye0 r5 = r5.plus(r0)
            gx r1 = defpackage.gx.a
            gx r2 = r4.c
            int r3 = r4.b
            if (r7 == r1) goto Lf
            goto L26
        Lf:
            r7 = -3
            if (r3 != r7) goto L13
            goto L25
        L13:
            if (r6 != r7) goto L17
        L15:
            r6 = r3
            goto L25
        L17:
            r7 = -2
            if (r3 != r7) goto L1b
            goto L25
        L1b:
            if (r6 != r7) goto L1e
            goto L15
        L1e:
            int r6 = r6 + r3
            if (r6 < 0) goto L22
            goto L25
        L22:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L25:
            r7 = r2
        L26:
            boolean r0 = defpackage.um1.d(r5, r0)
            if (r0 == 0) goto L31
            if (r6 != r3) goto L31
            if (r7 != r2) goto L31
            return r4
        L31:
            l10 r4 = r4.f(r5, r6, r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l10.a(ye0, int, gx):i31");
    }

    public String b() {
        return null;
    }

    @Override // defpackage.i31
    public Object collect(j31 j31Var, ee0 ee0Var) {
        Object objU = wx4.u(new c0(j31Var, this, null, 5), ee0Var);
        return objU == lf0.a ? objU : y44.a;
    }

    public abstract Object e(tx2 tx2Var, i5 i5Var);

    public abstract l10 f(ye0 ye0Var, int i, gx gxVar);

    public i31 g() {
        return null;
    }

    public j10 h(kf0 kf0Var) {
        int i = this.b;
        if (i == -3) {
            i = -2;
        }
        e91 i5Var = new i5(this, null, 5);
        sx2 sx2Var = new sx2(q74.H(kf0Var, this.a), nl1.a(i, 4, this.c));
        sx2Var.c0(nf0.c, sx2Var, i5Var);
        return sx2Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strB = b();
        if (strB != null) {
            arrayList.add(strB);
        }
        zv0 zv0Var = zv0.a;
        ye0 ye0Var = this.a;
        if (ye0Var != zv0Var) {
            arrayList.add("context=" + ye0Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        gx gxVar = gx.a;
        gx gxVar2 = this.c;
        if (gxVar2 != gxVar) {
            arrayList.add("onBufferOverflow=" + gxVar2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return s82.t(sb, l50.T(arrayList, ", ", null, null, 0, null, 62), ']');
    }
}
