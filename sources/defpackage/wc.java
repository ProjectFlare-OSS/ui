package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wc extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc(int i, Object obj, Object obj2) {
        super(0);
        this.i = i;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [w92] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [wc2] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [wc2] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.o81
    public final Object invoke() {
        int i = this.i;
        y44 y44Var = y44.a;
        Object obj = this.k;
        Object obj2 = this.j;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                ((v33) obj2).a = ((v41) obj).b0();
                break;
            case 3:
                ((ef1) obj2).d((w92) obj);
                break;
            case 4:
                eo eoVar = ((du1) obj2).F;
                v33 v33Var = (v33) obj;
                if ((((w92) eoVar.g).e & 8) != 0) {
                    for (w92 w92Var = (dx3) eoVar.f; w92Var != null; w92Var = w92Var.f) {
                        if ((w92Var.d & 8) != 0) {
                            ?? G = w92Var;
                            ?? wc2Var = 0;
                            while (G != 0) {
                                if (G instanceof mf3) {
                                    mf3 mf3Var = (mf3) G;
                                    if (mf3Var.O()) {
                                        ((kf3) v33Var.a).c = true;
                                    }
                                    mf3Var.N((wf3) v33Var.a);
                                } else if ((G.d & 8) != 0 && (G instanceof hn0)) {
                                    w92 w92Var2 = null;
                                    int i2 = 0;
                                    G = G;
                                    wc2Var = wc2Var;
                                    while (w92Var2 != null) {
                                        if ((w92Var2.d & 8) != 0) {
                                            i2++;
                                            wc2Var = wc2Var;
                                            if (i2 == 1) {
                                                G = w92Var2;
                                            } else {
                                                if (wc2Var == 0) {
                                                    wc2Var = new wc2(new w92[16]);
                                                }
                                                if (G != 0) {
                                                    wc2Var.b(G);
                                                    G = 0;
                                                }
                                                wc2Var.b(w92Var2);
                                            }
                                        }
                                        w92Var2 = w92Var2.g;
                                        G = G;
                                        wc2Var = wc2Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                G = jg0.g(wc2Var);
                            }
                        }
                    }
                }
                break;
            case 5:
                t73 t73Var = yf2.M;
                ((q81) obj2).invoke(t73Var);
                yf2 yf2Var = (yf2) obj;
                k23 k23Var = yf2Var.D;
                k23 k23Var2 = t73Var.k;
                boolean z = k23Var != k23Var2;
                boolean z2 = yf2Var.E;
                boolean z3 = t73Var.l;
                boolean z4 = z2 != z3;
                if (z || z4) {
                    yf2Var.D = k23Var2;
                    yf2Var.E = z3;
                    if (yf2Var.F && (z4 || (z3 && z))) {
                        yf2Var.o.A();
                    }
                }
                yf2Var.F = true;
                t73Var.q = t73Var.k.a(t73Var.m, t73Var.o, t73Var.n);
                break;
            case 6:
                break;
            case 7:
                SharedPreferences sharedPreferences = ((Context) obj2).getSharedPreferences((String) obj, 0);
                sharedPreferences.getClass();
                break;
            case 8:
                ((i0) obj2).removeOnAttachStateChangeListener((b71) obj);
                break;
            default:
                ((tv1) obj2).b((m01) obj);
                break;
        }
        return y44Var;
    }
}
