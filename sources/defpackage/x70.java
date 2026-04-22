package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class x70 extends RuntimeException {
    public x70(z63 z63Var) {
        StringBuilder sb = new StringBuilder("HTTP ");
        a73 a73Var = z63Var.a;
        sb.append(a73Var.d);
        sb.append(" ");
        sb.append(a73Var.c);
        super(sb.toString());
    }

    public x70(int i) {
        super(rj2.c(i, "r: "));
    }

    public x70(String str) {
        super(str);
    }
}
