package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class np implements o81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ np(q90 q90Var, h10 h10Var, nn3 nn3Var, pa2 pa2Var) {
        this.a = 1;
        this.b = q90Var;
        this.c = h10Var;
        this.d = nn3Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        int i;
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ((op) obj3).a();
                qm qmVar = (qm) ((jg) obj2).d;
                int i3 = ((t33) obj).a;
                do {
                    i = qmVar.get();
                } while (!qmVar.compareAndSet(i, ((i >>> 27) & 15) == i3 ? i - 1 : i));
                return y44.a;
            case 1:
                q90 q90Var = (q90) obj3;
                h10 h10Var = (h10) obj2;
                nn3 nn3Var = (nn3) obj;
                m90 m90Var = q90Var.M;
                h10 h10Var2 = m90Var.b;
                try {
                    m90Var.b = h10Var;
                    nn3 nn3Var2 = q90Var.G;
                    int[] iArr = q90Var.o;
                    sb2 sb2Var = q90Var.v;
                    q90Var.o = null;
                    q90Var.v = null;
                    try {
                        q90Var.G = nn3Var;
                        boolean z = m90Var.e;
                        try {
                            m90Var.e = false;
                            throw null;
                        } finally {
                        }
                    } catch (Throwable th) {
                        q90Var.G = nn3Var2;
                        q90Var.o = iArr;
                        q90Var.v = sb2Var;
                        throw th;
                    }
                } catch (Throwable th2) {
                    m90Var.b = h10Var2;
                    throw th2;
                }
            default:
                pb pbVar = (pb) obj3;
                rn3 rn3Var = (rn3) obj2;
                al2 al2Var = (al2) obj;
                if (pbVar != null) {
                    rn3Var.a(rn3Var.c(pbVar) - rn3Var.t);
                }
                List listI = cf1.i(rn3Var, null, rn3Var.t, null);
                g90 g90Var = (g90) l50.W(listI);
                Integer num = g90Var != null ? g90Var.b : null;
                List listF = al2Var.f(num);
                if (num != null && !listF.isEmpty()) {
                    listF = l50.X(ei4.r(new g90(((g90) l50.O(listF)).a, null, num)), l50.M(listF));
                }
                return new f90(l50.X(listI, listF));
        }
    }

    public /* synthetic */ np(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
