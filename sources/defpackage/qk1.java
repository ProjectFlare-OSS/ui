package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qk1 extends v02 {
    @Override // defpackage.t02
    public final int V(vf1 vf1Var) {
        z02 z02Var = this.o.o.G.q;
        z02Var.getClass();
        eu1 eu1Var = z02Var.r;
        gu1 gu1Var = z02Var.g;
        if (gu1Var.d == au1.b) {
            eu1Var.f = true;
            if (eu1Var.b) {
                gu1Var.f = true;
                gu1Var.g = true;
            }
        } else {
            eu1Var.g = true;
        }
        qk1 qk1Var = z02Var.c().R;
        if (qk1Var != null) {
            qk1Var.k = true;
        }
        z02Var.y();
        qk1 qk1Var2 = z02Var.c().R;
        if (qk1Var2 != null) {
            qk1Var2.k = false;
        }
        Integer num = (Integer) eu1Var.i.get(vf1Var);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.t.f(iIntValue, vf1Var);
        return iIntValue;
    }

    @Override // defpackage.p52
    public final rs2 p(long j) {
        List listF;
        T(j);
        yf2 yf2Var = this.o;
        wc2 wc2VarU = yf2Var.o.u();
        Object[] objArr = wc2VarU.a;
        int i = wc2VarU.c;
        for (int i2 = 0; i2 < i; i2++) {
            z02 z02Var = ((du1) objArr[i2]).G.q;
            z02Var.getClass();
            z02Var.k = bu1.c;
        }
        du1 du1Var = yf2Var.o;
        u52 u52Var = du1Var.x;
        z02 z02Var2 = du1Var.G.q;
        z02Var2.getClass();
        wc2 wc2Var = z02Var2.s;
        gu1 gu1Var = z02Var2.g;
        gu1Var.a.l();
        if (z02Var2.t) {
            du1 du1Var2 = gu1Var.a;
            wc2 wc2VarU2 = du1Var2.u();
            Object[] objArr2 = wc2VarU2.a;
            int i3 = wc2VarU2.c;
            for (int i4 = 0; i4 < i3; i4++) {
                du1 du1Var3 = (du1) objArr2[i4];
                if (wc2Var.c <= i4) {
                    z02 z02Var3 = du1Var3.G.q;
                    z02Var3.getClass();
                    wc2Var.b(z02Var3);
                } else {
                    z02 z02Var4 = du1Var3.G.q;
                    z02Var4.getClass();
                    Object[] objArr3 = wc2Var.a;
                    Object obj = objArr3[i4];
                    objArr3[i4] = z02Var4;
                }
            }
            wc2Var.m(((tc2) du1Var2.l()).a.c, wc2Var.c);
            z02Var2.t = false;
            listF = wc2Var.f();
        } else {
            listF = wc2Var.f();
        }
        v02.o0(this, u52Var.a(this, listF, j));
        return this;
    }

    @Override // defpackage.v02
    public final void p0() {
        z02 z02Var = this.o.o.G.q;
        z02Var.getClass();
        z02Var.Y();
    }
}
