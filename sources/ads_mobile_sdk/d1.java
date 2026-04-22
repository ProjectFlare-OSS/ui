package ads_mobile_sdk;

import defpackage.ak4;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum d1 {
    FORMAT_DEFAULT(0),
    ONE_PIXEL(1),
    /* JADX INFO: Fake field, exist only in values array */
    AD_LOAD(2),
    /* JADX INFO: Fake field, exist only in values array */
    NO_IMPRESSION(3),
    THIRD_PARTY_SDK_CALLBACK(4);

    public static final ak4 b = new ak4();
    public static final LinkedHashMap c;
    public final int a;

    static {
        d1[] d1VarArrValues = values();
        int iL = defpackage.y32.L(d1VarArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iL < 16 ? 16 : iL);
        for (d1 d1Var : d1VarArrValues) {
            linkedHashMap.put(Integer.valueOf(d1Var.a), d1Var);
        }
        c = linkedHashMap;
    }

    d1(int i) {
        this.a = i;
    }
}
