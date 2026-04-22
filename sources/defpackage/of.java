package defpackage;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class of implements Choreographer.FrameCallback {
    public final /* synthetic */ rz a;
    public final /* synthetic */ q81 b;

    public of(rz rzVar, pf pfVar, q81 q81Var) {
        this.a = rzVar;
        this.b = q81Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object i73Var;
        try {
            i73Var = this.b.invoke(Long.valueOf(j));
        } catch (Throwable th) {
            i73Var = new i73(th);
        }
        this.a.resumeWith(i73Var);
    }
}
