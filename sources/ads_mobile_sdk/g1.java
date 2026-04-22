package ads_mobile_sdk;

import defpackage.bm4;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum g1 {
    FORMAT_DEFAULT(0),
    ON_AD_OPENED(1),
    ON_AD_SHOW(2),
    THIRD_PARTY_SDK_CALLBACK(3);

    public static final bm4 b = new bm4();
    public static final LinkedHashMap c;
    public final int a;

    static {
        g1[] g1VarArrValues = values();
        int iL = defpackage.y32.L(g1VarArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iL < 16 ? 16 : iL);
        for (g1 g1Var : g1VarArrValues) {
            linkedHashMap.put(Integer.valueOf(g1Var.a), g1Var);
        }
        c = linkedHashMap;
    }

    g1(int i) {
        this.a = i;
    }
}
