package defpackage;

import android.content.Context;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class it5 extends kb1 implements xk {
    public static final ly2 m = new ly2("AppSet.API", new pz4(5), new uk5(13));
    public final Context k;
    public final nb1 l;

    public it5(Context context, nb1 nb1Var) {
        super(context, null, m, fh.go, jb1.c);
        this.k = context;
        this.l = nb1Var;
    }

    @Override // defpackage.xk
    public final ey5 a() {
        if (this.l.b(this.k, 212800000) != 0) {
            return wx4.z(new kh(new Status(17, null, null, null)));
        }
        kv kvVar = new kv(3);
        kvVar.e = new fz0[]{a74.e};
        kvVar.d = new y95(this);
        kvVar.c = false;
        kvVar.b = 27601;
        return d(0, new kv(kvVar, (fz0[]) kvVar.e, kvVar.c, kvVar.b));
    }
}
