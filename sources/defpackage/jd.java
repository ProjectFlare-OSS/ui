package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jd extends nt1 implements q81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ kd j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jd(kd kdVar, int i) {
        super(1);
        this.i = i;
        this.j = kdVar;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.i;
        kd kdVar = this.j;
        switch (i) {
            case 0:
                View view = kdVar.d;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                me3 me3Var = (me3) obj;
                if (me3Var.c.contains(me3Var)) {
                    vl2 snapshotObserver = kdVar.d.getSnapshotObserver();
                    snapshotObserver.a.f(me3Var, kdVar.K, new q(me3Var, kdVar));
                }
                return y44.a;
        }
    }
}
