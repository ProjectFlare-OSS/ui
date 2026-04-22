package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.as4;
import defpackage.e73;
import defpackage.kz4;
import defpackage.mr4;
import defpackage.y44;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d7 implements kz4 {
    public final String a;
    public final defpackage.rr b;
    public final c7 c;
    public final mr4 d;

    public d7(String str, defpackage.rr rrVar, c7 c7Var, mr4 mr4Var) {
        str.getClass();
        rrVar.getClass();
        c7Var.getClass();
        mr4Var.getClass();
        this.a = str;
        this.b = rrVar;
        this.c = c7Var;
        this.d = mr4Var;
    }

    @Override // defpackage.kz4
    public final Object a(co2 co2Var, h1 h1Var, e73 e73Var, defpackage.ee0 ee0Var) {
        c7 c7Var = this.c;
        String str = this.a;
        String strE = this.b.e();
        this.d.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c7Var.getClass();
        str.getClass();
        defpackage.es0 es0Var = (defpackage.es0) c7Var.c.get(str);
        if (es0Var != null && strE != null) {
            ConcurrentHashMap concurrentHashMap = c7Var.d;
            int i = defpackage.es0.d;
            concurrentHashMap.put(strE, new defpackage.es0(defpackage.es0.g(as4.H(jElapsedRealtime, defpackage.gs0.MILLISECONDS), es0Var.a)));
        }
        return y44.a;
    }
}
