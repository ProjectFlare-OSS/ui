package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u83 implements we0, xe0 {
    public static final u83 b = new u83(0);
    public static final u83 c = new u83(1);
    public final /* synthetic */ int a;

    public /* synthetic */ u83(int i) {
        this.a = i;
    }

    @Override // defpackage.ye0
    public final Object fold(Object obj, e91 e91Var) {
        switch (this.a) {
        }
        return e91Var.invoke(obj, this);
    }

    @Override // defpackage.ye0
    public final we0 get(xe0 xe0Var) {
        switch (this.a) {
        }
        return z34.w(this, xe0Var);
    }

    @Override // defpackage.we0
    public final xe0 getKey() {
        switch (this.a) {
            case 0:
                return b;
            default:
                return this;
        }
    }

    @Override // defpackage.ye0
    public final ye0 minusKey(xe0 xe0Var) {
        switch (this.a) {
        }
        return z34.E(this, xe0Var);
    }

    @Override // defpackage.ye0
    public final ye0 plus(ye0 ye0Var) {
        switch (this.a) {
        }
        return z34.J(this, ye0Var);
    }
}
