package ads_mobile_sdk;

import defpackage.mr4;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class th {
    public final mr4 a;
    public final Object b;
    public final Object c;
    public final AtomicInteger d;
    public final AtomicInteger e;
    public final AtomicInteger f;
    public Long g;
    public int h;
    public final LinkedHashMap i;
    public final LinkedHashMap j;

    public th(mr4 mr4Var) {
        mr4Var.getClass();
        this.a = mr4Var;
        this.b = new Object();
        this.c = new Object();
        this.d = new AtomicInteger(-1);
        this.e = new AtomicInteger(-1);
        this.f = new AtomicInteger(-1);
        new AtomicInteger(0);
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }

    public final ex0 a(Set set, String str) {
        set.getClass();
        synchronized (this.c) {
            int i = this.h;
            this.h = i + 1;
            if (set.isEmpty()) {
                return new ex0(Integer.valueOf(i), null, null);
            }
            String strT = defpackage.l50.T(defpackage.l50.Z(set), ",", null, null, 0, null, 62);
            Integer num = (Integer) this.i.get(strT);
            int iIntValue = num != null ? num.intValue() : 0;
            this.i.put(strT, Integer.valueOf(iIntValue + 1));
            if (str == null) {
                return new ex0(Integer.valueOf(i), Integer.valueOf(iIntValue), null);
            }
            String str2 = str + "|" + strT;
            Integer num2 = (Integer) this.j.get(str2);
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            this.j.put(str2, Integer.valueOf(iIntValue2 + 1));
            return new ex0(Integer.valueOf(i), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
    }
}
