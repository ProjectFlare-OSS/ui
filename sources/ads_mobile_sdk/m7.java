package ads_mobile_sdk;

import defpackage.fq4;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum m7 {
    UNKNOWN(0),
    CPM(1),
    CPC(2),
    ONE_PIXEL(3);

    public static final fq4 b = new fq4();
    public static final LinkedHashMap c;
    public final int a;

    static {
        m7[] m7VarArrValues = values();
        int iL = defpackage.y32.L(m7VarArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iL < 16 ? 16 : iL);
        for (m7 m7Var : m7VarArrValues) {
            linkedHashMap.put(Integer.valueOf(m7Var.a), m7Var);
        }
        c = linkedHashMap;
    }

    m7(int i) {
        this.a = i;
    }
}
