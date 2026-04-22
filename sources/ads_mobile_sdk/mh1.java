package ads_mobile_sdk;

import defpackage.as4;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mh1 extends p23 {
    public final h32 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh1(iq0 iq0Var, List list, UUID uuid, e33 e33Var, int i, int i2, p23 p23Var, boolean z) {
        super(iq0Var, e33Var, uuid, p23Var, System.currentTimeMillis(), z);
        iq0Var.getClass();
        list.getClass();
        uuid.getClass();
        e33Var.getClass();
        this.g = new h32(i2, e33Var, iq0Var, list, uuid, p23Var != null ? p23Var.c() : -1, i, f(), f() - defpackage.dk0.n, defpackage.dk0.o < 0 ? -1L : f() - defpackage.dk0.o, z, null, null, null, -2048);
    }

    @Override // ads_mobile_sdk.p23
    public final p23 a(iq0 iq0Var, List list, boolean z) {
        iq0Var.getClass();
        list.getClass();
        h32 h32Var = this.g;
        return new mh1(iq0Var, list, h32Var.e, this.a, h32Var.g + 1, h32Var.a + 1, this, z);
    }

    @Override // ads_mobile_sdk.p23
    public final h32 e() {
        return this.g;
    }

    @Override // ads_mobile_sdk.p23
    public final void h() {
        h32 h32Var = this.g;
        int i = defpackage.es0.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        defpackage.gs0 gs0Var = defpackage.gs0.MILLISECONDS;
        h32Var.p = defpackage.es0.g(as4.H(jCurrentTimeMillis, gs0Var), as4.H(this.c, gs0Var));
    }
}
