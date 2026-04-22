package defpackage;

import com.tombayley.volumepanel.service.MyAccessibilityService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mr1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ or1 b;

    public /* synthetic */ mr1(or1 or1Var, int i) {
        this.a = i;
        this.b = or1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        or1 or1Var = this.b;
        nr1 nr1Var = nr1.b;
        switch (i) {
            case 0:
                or1Var.h = false;
                or1Var.i.removeCallbacks(or1Var.j);
                te2 te2Var = or1Var.a;
                te2Var.w(nr1Var);
                te2Var.r(nr1Var);
                break;
            default:
                or1Var.h = false;
                long j = or1Var.g;
                te2 te2Var2 = or1Var.a;
                if (j != 0) {
                    te2Var2.w(nr1Var);
                    if (or1Var.e) {
                        or1Var.f = nr1Var;
                        or1Var.e = true;
                        or1Var.l.run();
                        break;
                    }
                } else {
                    te2Var2.w(nr1Var);
                    te2Var2.r(nr1Var);
                    eo2 eo2Var = ((MyAccessibilityService) te2Var2.b).b;
                    eo2Var.getClass();
                    eo2Var.h();
                    break;
                }
                break;
        }
    }
}
