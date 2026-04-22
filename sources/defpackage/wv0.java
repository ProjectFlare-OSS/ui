package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wv0 implements yj1 {
    public final boolean a;

    public wv0(boolean z) {
        this.a = z;
    }

    @Override // defpackage.yj1
    public final boolean b() {
        return this.a;
    }

    @Override // defpackage.yj1
    public final ag2 d() {
        return null;
    }

    public final String toString() {
        return s82.t(new StringBuilder("Empty{"), this.a ? "Active" : "New", '}');
    }
}
