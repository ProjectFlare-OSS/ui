package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mf implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ nf a;

    public mf(nf nfVar) {
        this.a = nfVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.a.d.removeCallbacks(this);
        nf.Y(this.a);
        nf nfVar = this.a;
        synchronized (nfVar.e) {
            if (nfVar.j) {
                nfVar.j = false;
                ArrayList arrayList = nfVar.g;
                nfVar.g = nfVar.h;
                nfVar.h = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        nf.Y(this.a);
        nf nfVar = this.a;
        synchronized (nfVar.e) {
            if (nfVar.g.isEmpty()) {
                nfVar.c.removeFrameCallback(this);
                nfVar.j = false;
            }
        }
    }
}
