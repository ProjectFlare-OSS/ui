package ads_mobile_sdk;

import defpackage.as4;
import defpackage.js4;
import defpackage.y44;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bx2 implements js4 {
    public final c7 a;
    public final th b;
    public final String c;
    public final long d;

    public bx2(c7 c7Var, th thVar, String str, long j) {
        c7Var.getClass();
        thVar.getClass();
        str.getClass();
        this.a = c7Var;
        this.b = thVar;
        this.c = str;
        this.d = j;
    }

    @Override // defpackage.js4
    public final Object a(defpackage.rr rrVar, defpackage.ee0 ee0Var) {
        y44 y44Var;
        th thVar = this.b;
        long j = this.d;
        synchronized (thVar.b) {
            try {
                if (thVar.e.get() == -1) {
                    thVar.g = Long.valueOf(j);
                }
                thVar.e.incrementAndGet();
                thVar.f.incrementAndGet();
                y44Var = y44.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y44Var;
    }

    @Override // defpackage.js4
    public final Object b(defpackage.ee0 ee0Var) {
        c7 c7Var = this.a;
        String str = this.c;
        long j = this.d;
        c7Var.getClass();
        str.getClass();
        ConcurrentHashMap concurrentHashMap = c7Var.c;
        int i = defpackage.es0.d;
        concurrentHashMap.put(str, new defpackage.es0(as4.H(j, defpackage.gs0.MILLISECONDS)));
        return y44.a;
    }
}
