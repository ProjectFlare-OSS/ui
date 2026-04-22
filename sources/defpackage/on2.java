package defpackage;

import android.widget.FrameLayout;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class on2 implements Runnable {
    public final /* synthetic */ tn2 a;
    public final /* synthetic */ vo2 b;
    public final /* synthetic */ eo2 c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Runnable e;

    public /* synthetic */ on2(tn2 tn2Var, vo2 vo2Var, eo2 eo2Var, FrameLayout frameLayout, Runnable runnable) {
        this.a = tn2Var;
        this.b = vo2Var;
        this.c = eo2Var;
        this.d = frameLayout;
        this.e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        System.currentTimeMillis();
        tn2 tn2Var = this.a;
        Objects.toString(tn2Var);
        tn2 tn2Var2 = tn2.a;
        vo2 vo2Var = this.b;
        if (tn2Var == tn2Var2) {
            eo2 eo2Var = this.c;
            vo2Var.s(eo2Var.r, false);
            vk5.A(this.d, eo2Var.c);
        }
        Runnable runnable = this.e;
        if (runnable != null) {
            runnable.run();
        }
        vo2Var.l(tn2Var);
    }
}
