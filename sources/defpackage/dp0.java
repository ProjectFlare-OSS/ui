package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class dp0 extends do0 {
    public int m;

    public dp0(od4 od4Var) {
        super(od4Var);
        if (od4Var instanceof yf1) {
            this.e = 2;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.do0
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zn0 zn0Var = (zn0) obj;
            zn0Var.a(zn0Var);
        }
    }
}
