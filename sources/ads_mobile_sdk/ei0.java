package ads_mobile_sdk;

import defpackage.gs4;
import defpackage.jm4;
import defpackage.mk4;
import defpackage.nt4;
import defpackage.zk4;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ei0 implements jm4 {
    public final mk4 a;

    public ei0(b92 b92Var) {
        this.a = b92Var;
    }

    @Override // defpackage.jm4
    public final Object a(FileInputStream fileInputStream) {
        try {
            gs4 gs4Var = (gs4) ((ro0) this.a).a(7, (ro0) null);
            oh0 oh0VarA = oh0.a();
            qo0 qo0Var = (qo0) gs4Var;
            qo0Var.getClass();
            ds dsVarA = ds.a(fileInputStream);
            ro0 ro0VarA = ro0.a(qo0Var.a, dsVarA, oh0VarA);
            dsVarA.a(0);
            if (ro0.a(ro0VarA, true)) {
                return ro0VarA;
            }
            throw new sa1(new nt4().getMessage());
        } catch (sa1 e) {
            throw new zk4("Cannot read proto.", e);
        }
    }

    @Override // defpackage.jm4
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.jm4
    public final void a(Object obj, FileOutputStream fileOutputStream) throws IOException {
        ((g) ((mk4) obj)).a(fileOutputStream);
    }
}
