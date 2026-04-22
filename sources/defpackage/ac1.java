package defpackage;

import android.animation.ValueAnimator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ac1 implements n7 {
    public final /* synthetic */ zb1 a;
    public final /* synthetic */ LinkedList b;

    public ac1(zb1 zb1Var, LinkedList linkedList) {
        this.a = zb1Var;
        this.b = linkedList;
    }

    @Override // defpackage.n7
    public final void i(int i) {
        ValueAnimator valueAnimator;
        long j = i;
        this.a.h(j);
        for (hn3 hn3Var : this.b) {
            ec1 ec1Var = hn3Var.a;
            if (ec1Var != null) {
                ec1Var.c = j;
            }
            ValueAnimator valueAnimator2 = hn3Var.b;
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(j);
            }
            ValueAnimator valueAnimator3 = hn3Var.b;
            if (valueAnimator3 != null && !valueAnimator3.isRunning() && j > 0 && (valueAnimator = hn3Var.b) != null) {
                valueAnimator.start();
            }
        }
    }
}
