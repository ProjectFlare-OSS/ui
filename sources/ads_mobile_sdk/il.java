package ads_mobile_sdk;

import defpackage.q81;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class il extends defpackage.nt1 implements q81 {
    public static final il a = new il();

    public il() {
        super(1);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        defpackage.xp1 xp1Var = (defpackage.xp1) obj;
        xp1Var.getClass();
        defpackage.jx1 jx1Var = xp1Var.o().a;
        jx1Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(defpackage.y32.L(jx1Var.d));
        for (Map.Entry entry : jx1Var.entrySet()) {
            linkedHashMap.put(entry.getKey(), Double.valueOf(((defpackage.xp1) entry.getValue()).c()));
        }
        return linkedHashMap;
    }
}
