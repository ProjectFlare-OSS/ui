package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zo5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ hp5 b;

    public zo5(hp5 hp5Var, int i) {
        this.a = i;
        switch (i) {
            case 1:
                Objects.requireNonNull(hp5Var);
                this.b = hp5Var;
                break;
            default:
                Objects.requireNonNull(hp5Var);
                this.b = hp5Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        hp5 hp5Var = this.b;
        switch (i) {
            case 0:
                hp5Var.f = hp5Var.k;
                break;
            default:
                hp5Var.k = null;
                break;
        }
    }
}
