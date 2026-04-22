package defpackage;

import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f7 implements yv1 {
    public final /* synthetic */ ke1 a;
    public final /* synthetic */ vh b;
    public final /* synthetic */ p70 c;

    public f7(ke1 ke1Var, vh vhVar, p70 p70Var) {
        this.a = ke1Var;
        this.b = vhVar;
        this.c = p70Var;
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        boolean z;
        if (rv1Var == rv1.ON_RESUME) {
            ke1 ke1Var = this.a;
            vh vhVar = this.b;
            p70 p70Var = this.c;
            synchronized (cf1.d) {
                if (cf1.c || p70Var.K()) {
                    z = false;
                } else {
                    cf1.c = true;
                    z = true;
                }
            }
            if (z) {
                b7 b7Var = new b7(0, p70Var);
                ke1Var.getClass();
                vhVar.getClass();
                wj5 wj5Var = (wj5) ((yx5) l35.t(vhVar).h).g();
                ul5 ul5Var = new ul5(21);
                h7 h7Var = new h7(9, vhVar, b7Var);
                g7 g7Var = new g7(5, b7Var);
                synchronized (wj5Var.c) {
                    wj5Var.e = true;
                }
                ((Queue) wj5Var.d.f.get()).add(Long.valueOf(System.currentTimeMillis()));
                l35 l35Var = wj5Var.b;
                l35Var.getClass();
                ((Executor) l35Var.c).execute(new fg4(l35Var, vhVar, ul5Var, h7Var, g7Var, 4, false));
            }
        }
    }
}
