package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zk2 {
    public final int a;
    public final int b;

    public /* synthetic */ zk2(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public abstract void a(y40 y40Var, il ilVar, rn3 rn3Var, x43 x43Var, al2 al2Var);

    public pb b(y40 y40Var) {
        return null;
    }

    public final String toString() {
        String strC = x33.a(getClass()).c();
        return strC == null ? "" : strC;
    }

    public zk2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
