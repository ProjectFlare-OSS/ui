package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bd extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ ed j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bd(ed edVar, int i) {
        super(0);
        this.i = i;
        this.j = edVar;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        int actionMasked;
        int i = this.i;
        ed edVar = this.j;
        switch (i) {
            case 0:
                MotionEvent motionEvent = edVar.q0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    edVar.r0 = SystemClock.uptimeMillis();
                    edVar.post(edVar.w0);
                }
                return y44.a;
            default:
                return edVar.get_viewTreeOwners();
        }
    }
}
