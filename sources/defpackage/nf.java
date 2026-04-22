package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nf extends bf0 {
    public static final aw3 m = new aw3(sd.o);
    public static final y8 n = new y8(4);
    public final Choreographer c;
    public final Handler d;
    public boolean i;
    public boolean j;
    public final pf l;
    public final Object e = new Object();
    public final ql f = new ql();
    public ArrayList g = new ArrayList();
    public ArrayList h = new ArrayList();
    public final mf k = new mf(this);

    public nf(Choreographer choreographer, Handler handler) {
        this.c = choreographer;
        this.d = handler;
        this.l = new pf(choreographer, this);
    }

    public static final void Y(nf nfVar) {
        Runnable runnable;
        boolean z;
        do {
            synchronized (nfVar.e) {
                ql qlVar = nfVar.f;
                runnable = (Runnable) (qlVar.isEmpty() ? null : qlVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (nfVar.e) {
                    ql qlVar2 = nfVar.f;
                    runnable = (Runnable) (qlVar2.isEmpty() ? null : qlVar2.removeFirst());
                }
            }
            synchronized (nfVar.e) {
                if (nfVar.f.isEmpty()) {
                    z = false;
                    nfVar.i = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // defpackage.bf0
    public final void U(ye0 ye0Var, Runnable runnable) {
        synchronized (this.e) {
            this.f.addLast(runnable);
            if (!this.i) {
                this.i = true;
                this.d.post(this.k);
                if (!this.j) {
                    this.j = true;
                    this.c.postFrameCallback(this.k);
                }
            }
        }
    }
}
