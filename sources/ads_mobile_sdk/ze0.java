package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;
import defpackage.ls4;
import defpackage.ws2;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ze0 implements ls4 {
    public final Context a;
    public final tw2 b;
    public final String c;
    public final long d;
    public final long e;

    public ze0(Context context, j5 j5Var, tw2 tw2Var) {
        this.a = context;
        this.c = j5Var.D();
        this.d = j5Var.B();
        this.e = j5Var.F();
        this.b = tw2Var;
    }

    public final void a(HashMap map) {
        defpackage.my1 my1Var;
        ib ibVar;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        map.put("v", this.c);
        map.put("t", new Throwable());
        try {
            my1Var = (defpackage.my1) map.get("gs");
        } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException unused) {
        }
        String strP = (my1Var == null || (Build.VERSION.SDK_INT >= 31 && !my1Var.isDone()) || (ibVar = (ib) my1Var.get(this.d, timeUnit)) == null || ibVar.p().length() <= 1) ? "E" : ibVar.p();
        if (strP.equals("E")) {
            try {
                defpackage.my1 my1Var2 = (defpackage.my1) map.get("ai");
                if (my1Var2 != null) {
                    String str = (String) my1Var2.get(this.e, timeUnit);
                    if (!ws2.a(str)) {
                        strP = str;
                    }
                }
            } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException unused2) {
            }
        }
        map.put("int", strP);
    }
}
