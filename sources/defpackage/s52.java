package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s52 extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ t52 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s52(t52 t52Var, int i) {
        super(0);
        this.i = i;
        this.j = t52Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        qs2 placementScope;
        int i = this.i;
        y44 y44Var = y44.a;
        t52 t52Var = this.j;
        switch (i) {
            case 0:
                gu1 gu1Var = t52Var.g;
                gu1Var.i = 0;
                wc2 wc2VarU = gu1Var.a.u();
                Object[] objArr = wc2VarU.a;
                int i2 = wc2VarU.c;
                for (int i3 = 0; i3 < i2; i3++) {
                    t52 t52Var2 = ((du1) objArr[i3]).G.p;
                    t52Var2.i = t52Var2.j;
                    t52Var2.j = Integer.MAX_VALUE;
                    t52Var2.s = false;
                    if (t52Var2.m == bu1.b) {
                        t52Var2.m = bu1.c;
                    }
                }
                du1 du1Var = gu1Var.a;
                du1 du1Var2 = gu1Var.a;
                wc2 wc2VarU2 = du1Var.u();
                Object[] objArr2 = wc2VarU2.a;
                int i4 = wc2VarU2.c;
                for (int i5 = 0; i5 < i4; i5++) {
                    ((du1) objArr2[i5]).G.p.w.d = false;
                }
                if (t52Var.c().k) {
                    List listL = du1Var2.l();
                    int size = listL.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        ((yf2) ((du1) ((tc2) listL).get(i6)).F.e).k = true;
                    }
                }
                t52Var.c().e0().e();
                if (t52Var.c().k) {
                    List listL2 = du1Var2.l();
                    int size2 = listL2.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        ((yf2) ((du1) ((tc2) listL2).get(i7)).F.e).k = false;
                    }
                }
                wc2 wc2VarU3 = du1Var2.u();
                Object[] objArr3 = wc2VarU3.a;
                int i8 = wc2VarU3.c;
                for (int i9 = 0; i9 < i8; i9++) {
                    du1 du1Var3 = (du1) objArr3[i9];
                    gu1 gu1Var2 = du1Var3.G;
                    if (gu1Var2.p.i != du1Var3.r()) {
                        du1Var2.H();
                        du1Var2.x();
                        if (du1Var3.r() == Integer.MAX_VALUE) {
                            if (gu1Var2.c || um1.q(du1Var3)) {
                                z02 z02Var = gu1Var2.q;
                                z02Var.getClass();
                                z02Var.V(false);
                            }
                            gu1Var2.p.V();
                        }
                    }
                }
                wc2 wc2VarU4 = du1Var2.u();
                Object[] objArr4 = wc2VarU4.a;
                int i10 = wc2VarU4.c;
                for (int i11 = 0; i11 < i10; i11++) {
                    eu1 eu1Var = ((du1) objArr4[i11]).G.p.w;
                    eu1Var.e = eu1Var.d;
                }
                break;
            case 1:
                t52Var.g.a().p(t52Var.A);
                break;
            default:
                gu1 gu1Var3 = t52Var.g;
                yf2 yf2Var = gu1Var3.a().q;
                if (yf2Var == null || (placementScope = yf2Var.l) == null) {
                    placementScope = rx.M(gu1Var3.a).getPlacementScope();
                }
                q81 q81Var = t52Var.F;
                if (q81Var == null) {
                    yf2 yf2VarA = gu1Var3.a();
                    long j = t52Var.G;
                    placementScope.getClass();
                    qs2.a(placementScope, yf2VarA);
                    yf2VarA.R(z34.K(j, yf2VarA.f), 0.0f, null);
                } else {
                    yf2 yf2VarA2 = gu1Var3.a();
                    long j2 = t52Var.G;
                    placementScope.getClass();
                    qs2.a(placementScope, yf2VarA2);
                    yf2VarA2.R(z34.K(j2, yf2VarA2.f), 0.0f, q81Var);
                }
                break;
        }
        return y44Var;
    }
}
