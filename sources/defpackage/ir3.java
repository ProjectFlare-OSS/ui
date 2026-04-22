package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ir3 implements hr3 {
    public final qm a = new qm(0);

    public final boolean f(int i) {
        return (this.a.get() & i) != 0;
    }

    public final void g(int i) {
        qm qmVar;
        int i2;
        do {
            qmVar = this.a;
            i2 = qmVar.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!qmVar.compareAndSet(i2, i2 | i));
    }
}
