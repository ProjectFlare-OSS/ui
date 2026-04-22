package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y02 extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ z02 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y02(z02 z02Var, int i) {
        super(0);
        this.i = i;
        this.j = z02Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        v02 v02VarX0;
        int i = this.i;
        y44 y44Var = y44.a;
        z02 z02Var = this.j;
        switch (i) {
            case 0:
                gu1 gu1Var = z02Var.g;
                gu1Var.h = 0;
                wc2 wc2VarU = gu1Var.a.u();
                Object[] objArr = wc2VarU.a;
                int i2 = wc2VarU.c;
                for (int i3 = 0; i3 < i2; i3++) {
                    z02 z02Var2 = ((du1) objArr[i3]).G.q;
                    z02Var2.getClass();
                    z02Var2.i = z02Var2.j;
                    z02Var2.j = Integer.MAX_VALUE;
                    if (z02Var2.k == bu1.b) {
                        z02Var2.k = bu1.c;
                    }
                }
                du1 du1Var = gu1Var.a;
                du1 du1Var2 = gu1Var.a;
                wc2 wc2VarU2 = du1Var.u();
                Object[] objArr2 = wc2VarU2.a;
                int i4 = wc2VarU2.c;
                for (int i5 = 0; i5 < i4; i5++) {
                    z02 z02Var3 = ((du1) objArr2[i5]).G.q;
                    z02Var3.getClass();
                    z02Var3.r.d = false;
                }
                qk1 qk1Var = z02Var.c().R;
                if (qk1Var != null) {
                    boolean z = qk1Var.k;
                    List listL = du1Var2.l();
                    int size = listL.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        v02 v02VarX02 = ((yf2) ((du1) ((tc2) listL).get(i6)).F.e).x0();
                        if (v02VarX02 != null) {
                            v02VarX02.k = z;
                        }
                    }
                }
                qk1 qk1Var2 = z02Var.c().R;
                qk1Var2.getClass();
                qk1Var2.e0().e();
                if (z02Var.c().R != null) {
                    List listL2 = du1Var2.l();
                    int size2 = listL2.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        v02 v02VarX03 = ((yf2) ((du1) ((tc2) listL2).get(i7)).F.e).x0();
                        if (v02VarX03 != null) {
                            v02VarX03.k = false;
                        }
                    }
                }
                wc2 wc2VarU3 = du1Var2.u();
                Object[] objArr3 = wc2VarU3.a;
                int i8 = wc2VarU3.c;
                for (int i9 = 0; i9 < i8; i9++) {
                    z02 z02Var4 = ((du1) objArr3[i9]).G.q;
                    z02Var4.getClass();
                    int i10 = z02Var4.i;
                    int i11 = z02Var4.j;
                    if (i10 != i11 && i11 == Integer.MAX_VALUE) {
                        z02Var4.V(true);
                    }
                }
                wc2 wc2VarU4 = du1Var2.u();
                Object[] objArr4 = wc2VarU4.a;
                int i12 = wc2VarU4.c;
                for (int i13 = 0; i13 < i12; i13++) {
                    z02 z02Var5 = ((du1) objArr4[i13]).G.q;
                    z02Var5.getClass();
                    eu1 eu1Var = z02Var5.r;
                    eu1Var.e = eu1Var.d;
                }
                break;
            case 1:
                gu1 gu1Var2 = z02Var.g;
                qs2 placementScope = null;
                if (um1.q(gu1Var2.a) || gu1Var2.c) {
                    yf2 yf2Var = gu1Var2.a().q;
                    if (yf2Var != null) {
                        placementScope = yf2Var.l;
                    }
                } else {
                    yf2 yf2Var2 = gu1Var2.a().q;
                    if (yf2Var2 != null && (v02VarX0 = yf2Var2.x0()) != null) {
                        placementScope = v02VarX0.l;
                    }
                }
                if (placementScope == null) {
                    placementScope = rx.M(gu1Var2.a).getPlacementScope();
                }
                v02 v02VarX04 = gu1Var2.a().x0();
                v02VarX04.getClass();
                qs2.g(placementScope, v02VarX04, z02Var.o);
                break;
            default:
                v02 v02VarX05 = z02Var.g.a().x0();
                v02VarX05.getClass();
                v02VarX05.p(z02Var.y);
                break;
        }
        return y44Var;
    }
}
