package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t11 implements wy0 {
    public final /* synthetic */ int a;
    public final u3 b;
    public final zy2 c;

    public t11(yy2 yy2Var, u3 u3Var) {
        this.a = 2;
        this.c = yy2Var;
        this.b = u3Var;
    }

    @Override // defpackage.zy2
    public final Object get() {
        int i = this.a;
        u3 u3Var = this.b;
        zy2 zy2Var = this.c;
        switch (i) {
            case 0:
                Context context = (Context) u3Var.a;
                ye0 ye0Var = (ye0) zy2Var.get();
                context.getClass();
                ye0Var.getClass();
                return ke1.z(ju0.q, new vm2(9, new qw(3)), wx4.e(ye0Var), new r11(context, 0));
            case 1:
                return new kx2((Context) u3Var.a, (s74) zy2Var.get());
            default:
                return new h53((hl) zy2Var.get(), (ye0) u3Var.a);
        }
    }

    public /* synthetic */ t11(u3 u3Var, yy2 yy2Var, int i) {
        this.a = i;
        this.b = u3Var;
        this.c = yy2Var;
    }
}
