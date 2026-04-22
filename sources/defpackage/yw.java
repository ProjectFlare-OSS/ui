package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yw extends op {
    public rz a;
    public q81 b;

    @Override // defpackage.op
    public final void a() {
        this.b = null;
        this.a = null;
    }

    @Override // defpackage.op
    public final void b(Throwable th) {
        rz rzVar = this.a;
        if (rzVar != null) {
            rzVar.resumeWith(wx4.v(th));
        }
    }
}
