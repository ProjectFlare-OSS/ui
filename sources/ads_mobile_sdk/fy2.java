package ads_mobile_sdk;

import defpackage.ep0;
import defpackage.gz4;
import defpackage.hz4;
import defpackage.j41;
import defpackage.rm4;
import defpackage.wx4;
import defpackage.xk4;
import defpackage.z34;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fy2 implements hz4 {
    public final ix2 a;
    public final ix2 b;
    public final xk4 c;
    public final gz4 d;
    public final n33 e;
    public final ExecutorService f;

    public fy2(ix2 ix2Var, ix2 ix2Var2, xk4 xk4Var, gz4 gz4Var, ExecutorService executorService, n33 n33Var) {
        this.a = ix2Var;
        this.b = ix2Var2;
        this.c = xk4Var;
        this.d = gz4Var;
        this.e = n33Var;
        this.f = executorService;
    }

    @Override // defpackage.go4
    public final defpackage.my1 a(b92 b92Var, byte[] bArr, byte[] bArr2) {
        return wx4.R(j41.s(wx4.n(this.e.a(zg0.EVENT_ID_ORCAS_STORAGE_UPDATE_VM, ((ix2) this.c.get()).a(bArr)), this.e.a(zg0.EVENT_ID_ORCAS_STORAGE_UPDATE_PROGRAM_BYTECODE, this.b.a(bArr2)))), new rm4(0, this, b92Var), ep0.a);
    }

    @Override // defpackage.go4
    public final defpackage.my1 c() {
        return wx4.G(Boolean.TRUE);
    }

    public final defpackage.my1 d() {
        return this.e.a(zg0.EVENT_ID_ORCAS_STORAGE_GET_STATIC_PROGRAM_BYTECODE, (defpackage.my1) wx4.K(new defpackage.oa0(9, this), this.f));
    }

    public final /* synthetic */ byte[] e() {
        this.d.getClass();
        return z34.d("", false);
    }

    public final defpackage.my1 a(b92 b92Var, Void r3) {
        return this.e.a(zg0.EVENT_ID_ORCAS_STORAGE_UPDATE_METADATA, this.a.a(b92Var));
    }

    public final defpackage.my1 a(b92 b92Var, List list) {
        return this.e.a(zg0.EVENT_ID_ORCAS_STORAGE_UPDATE_METADATA, this.a.a(b92Var));
    }

    @Override // defpackage.go4
    public final defpackage.my1 a(b92 b92Var, byte[] bArr) {
        return wx4.R(j41.s(this.e.a(zg0.EVENT_ID_ORCAS_STORAGE_UPDATE_PROGRAM_BYTECODE, this.b.a(bArr))), new rm4(1, this, b92Var), ep0.a);
    }

    @Override // defpackage.go4
    public final defpackage.my1 a() {
        return this.e.a(zg0.EVENT_ID_ORCAS_STORAGE_GET_METADATA, this.a.a());
    }
}
