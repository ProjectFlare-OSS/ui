package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class bg2 {
    public final wc2 a = new wc2(new rf2[16]);
    public final ec2 b = new ec2(10);

    public boolean a(p02 p02Var, tt1 tt1Var, xg0 xg0Var, boolean z) {
        wc2 wc2Var = this.a;
        Object[] objArr = wc2Var.a;
        int i = wc2Var.c;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z2 = ((rf2) objArr[i2]).a(p02Var, tt1Var, xg0Var, z) || z2;
        }
        return z2;
    }

    public void b(xg0 xg0Var) {
        wc2 wc2Var = this.a;
        int i = wc2Var.c;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((rf2) wc2Var.a[i]).d.b == 0) {
                wc2Var.l(i);
            }
        }
    }
}
