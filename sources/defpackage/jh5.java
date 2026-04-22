package defpackage;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jh5 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ph5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ jh5(ph5 ph5Var, String str, int i) {
        this.a = i;
        this.b = ph5Var;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        int i = this.a;
        String str = this.c;
        ph5 ph5Var = this.b;
        switch (i) {
            case 0:
                return new zl5(new jh5(ph5Var, str, 1));
            case 1:
                s45 s45Var = ph5Var.c.c;
                ut5.T(s45Var);
                ag5 ag5VarR0 = s45Var.r0(str);
                HashMap map = new HashMap();
                map.put("platform", "android");
                map.put("package_name", str);
                ((ji5) ph5Var.b).d.u();
                map.put("gmp_version", 133005L);
                if (ag5VarR0 != null) {
                    String strN = ag5VarR0.N();
                    if (strN != null) {
                        map.put("app_version", strN);
                    }
                    map.put("app_version_int", Long.valueOf(ag5VarR0.P()));
                    map.put("dynamite_version", Long.valueOf(ag5VarR0.b()));
                }
                return map;
            default:
                ps3 ps3Var = new ps3(29, ph5Var, str);
                mq5 mq5Var = new mq5("internal.remoteConfig", 0);
                mq5Var.b.put("getValue", new zl5(mq5Var, ps3Var));
                return mq5Var;
        }
    }
}
