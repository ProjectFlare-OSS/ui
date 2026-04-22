package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gq3 implements ee0, mf0 {
    public final ee0 a;
    public final ye0 b;

    public gq3(ee0 ee0Var, ye0 ye0Var) {
        this.a = ee0Var;
        this.b = ye0Var;
    }

    @Override // defpackage.mf0
    public final mf0 getCallerFrame() {
        ee0 ee0Var = this.a;
        if (ee0Var instanceof mf0) {
            return (mf0) ee0Var;
        }
        return null;
    }

    @Override // defpackage.ee0
    public final ye0 getContext() {
        return this.b;
    }

    @Override // defpackage.ee0
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
