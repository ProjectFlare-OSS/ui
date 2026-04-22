package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.g72;
import defpackage.ky4;
import defpackage.wx4;
import defpackage.y44;
import defpackage.zs4;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zy2 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ zs4 a;
    public final /* synthetic */ cz2 b;
    public final /* synthetic */ defpackage.pz c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy2(zs4 zs4Var, cz2 cz2Var, defpackage.pz pzVar, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = zs4Var;
        this.b = cz2Var;
        this.c = pzVar;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new zy2(this.a, this.b, this.c, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((zy2) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        zs4 zs4Var;
        y44 y44Var = y44.a;
        wx4.L(obj);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            zs4Var = this.a;
        } catch (Throwable th) {
            if (!atomicBoolean.getAndSet(true)) {
                defpackage.pz pzVar = this.c;
                int i = h61.INTERNAL_ERROR.a().a;
                String message = th.getMessage();
                if (message == null) {
                    message = th.toString();
                }
                pzVar.resumeWith(new lp0(new g72(i, message, "com.google.android.libraries.ads.mobile.sdk")));
                return y44Var;
            }
        }
        if (zs4Var instanceof ag1) {
            cz2 cz2Var = this.b;
            cz2Var.k.a(cz2Var.h, cz2Var.f, zs4Var, new yy2(cz2Var, atomicBoolean, this.c));
            return y44Var;
        }
        if (zs4Var instanceof bl2) {
            cz2 cz2Var2 = this.b;
            cz2Var2.l.a(cz2Var2.h, cz2Var2.f, zs4Var, new yy2(cz2Var2, atomicBoolean, this.c));
            return y44Var;
        }
        if (zs4Var instanceof lw1) {
            ky4 ky4Var = (ky4) this.b.m.get();
            cz2 cz2Var3 = this.b;
            ky4Var.a(cz2Var3.h, cz2Var3.f, this.a, new yy2(cz2Var3, atomicBoolean, this.c));
            return y44Var;
        }
        return y44Var;
    }
}
