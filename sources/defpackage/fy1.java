package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fy1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ hy1 b;

    public /* synthetic */ fy1(hy1 hy1Var, int i) {
        this.a = i;
        this.b = hy1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        hy1 hy1Var = this.b;
        switch (i) {
            case 0:
                tr0 tr0Var = hy1Var.c;
                if (tr0Var != null) {
                    tr0Var.setListSelectionHidden(true);
                    tr0Var.requestLayout();
                }
                break;
            default:
                tr0 tr0Var2 = hy1Var.c;
                if (tr0Var2 != null && tr0Var2.isAttachedToWindow() && hy1Var.c.getCount() > hy1Var.c.getChildCount() && hy1Var.c.getChildCount() <= hy1Var.m) {
                    hy1Var.z.setInputMethodMode(2);
                    hy1Var.f();
                    break;
                }
                break;
        }
    }
}
