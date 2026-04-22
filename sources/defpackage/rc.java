package defpackage;

import android.os.Trace;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ed b;

    public /* synthetic */ rc(ed edVar, int i) {
        this.a = i;
        this.b = edVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ed edVar = this.b;
        switch (i) {
            case 0:
                ql qlVar = edVar.g;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!qlVar.isEmpty()) {
                    try {
                        ((o81) qlVar.removeLast()).invoke();
                    } finally {
                        Trace.endSection();
                    }
                    break;
                }
                return;
            default:
                edVar.y0 = false;
                MotionEvent motionEvent = edVar.q0;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    edVar.F(motionEvent);
                    return;
                } else {
                    xw.p("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
        }
    }
}
