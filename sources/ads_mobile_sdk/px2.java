package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.ho4;
import defpackage.hw4;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class px2 implements hw4 {
    public final cw4 a;
    public final cw4 b;
    public final cw4 c;

    public px2(cw4 cw4Var, cw4 cw4Var2, cw4 cw4Var3) {
        this.a = cw4Var;
        this.b = cw4Var2;
        this.c = cw4Var3;
    }

    @Override // defpackage.nv4
    public final Object get() {
        File file = (File) this.a.get();
        hi0 hi0Var = (hi0) this.b.get();
        n33 n33Var = (n33) this.c.get();
        b92 b92VarQ = b92.q();
        return new gi0(file, hi0Var.a, new ei0(b92VarQ), new ho4(n33Var, 6));
    }
}
