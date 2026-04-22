package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j64 implements we0 {
    public final j64 a;
    public final gl0 b;

    public j64(j64 j64Var, gl0 gl0Var) {
        this.a = j64Var;
        this.b = gl0Var;
    }

    public final void a(gl0 gl0Var) {
        if (this.b == gl0Var) {
            xw.p("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        j64 j64Var = this.a;
        if (j64Var != null) {
            j64Var.a(gl0Var);
        }
    }

    @Override // defpackage.ye0
    public final Object fold(Object obj, e91 e91Var) {
        return e91Var.invoke(obj, this);
    }

    @Override // defpackage.ye0
    public final we0 get(xe0 xe0Var) {
        return z34.w(this, xe0Var);
    }

    @Override // defpackage.we0
    public final xe0 getKey() {
        return ju0.t;
    }

    @Override // defpackage.ye0
    public final ye0 minusKey(xe0 xe0Var) {
        return z34.E(this, xe0Var);
    }

    @Override // defpackage.ye0
    public final ye0 plus(ye0 ye0Var) {
        return z34.J(this, ye0Var);
    }
}
