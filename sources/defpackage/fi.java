package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fi implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ qi b;

    public /* synthetic */ fi(qi qiVar, int i) {
        this.a = i;
        this.b = qiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = this.a;
        qi qiVar = this.b;
        switch (i) {
            case 0:
                if ((qiVar.Y & 1) != 0) {
                    qiVar.u(0);
                }
                if ((qiVar.Y & 4096) != 0) {
                    qiVar.u(108);
                }
                qiVar.X = false;
                qiVar.Y = 0;
                break;
            default:
                qiVar.v.showAtLocation(qiVar.u, 55, 0, 0);
                mb4 mb4Var = qiVar.x;
                if (mb4Var != null) {
                    mb4Var.b();
                }
                if (qiVar.y && (viewGroup = qiVar.z) != null && viewGroup.isLaidOut()) {
                    qiVar.u.setAlpha(0.0f);
                    mb4 mb4VarB = s94.b(qiVar.u);
                    mb4VarB.a(1.0f);
                    qiVar.x = mb4VarB;
                    mb4VarB.d(new gi(0, this));
                } else {
                    qiVar.u.setAlpha(1.0f);
                    qiVar.u.setVisibility(0);
                }
                break;
        }
    }
}
