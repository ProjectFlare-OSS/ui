package ads_mobile_sdk;

import defpackage.ax0;
import defpackage.bx0;
import defpackage.ct4;
import java.util.LinkedHashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rh2 {
    public static final ct4 b;
    public static final LinkedHashMap c;
    public static final rh2 d;
    public static final rh2 e;
    public static final rh2 f;
    public static final rh2 g;
    public static final rh2 h;
    public static final rh2 i;
    public static final rh2 j;
    public static final rh2 k;
    public static final /* synthetic */ rh2[] l;
    public static final /* synthetic */ ax0 m;
    public final String a;

    static {
        rh2 rh2Var = new rh2(0, "UNKNOWN", "");
        d = rh2Var;
        rh2 rh2Var2 = new rh2(1, "APP_OPEN", "app_open_ad");
        e = rh2Var2;
        rh2 rh2Var3 = new rh2(2, "BANNER", "banner");
        f = rh2Var3;
        rh2 rh2Var4 = new rh2(3, "ICON", "icon");
        g = rh2Var4;
        rh2 rh2Var5 = new rh2(4, "INTERSTITIAL", "interstitial");
        h = rh2Var5;
        rh2 rh2Var6 = new rh2(5, "NATIVE", "native");
        i = rh2Var6;
        rh2 rh2Var7 = new rh2(6, "REWARDED", "rewarded");
        j = rh2Var7;
        rh2 rh2Var8 = new rh2(7, "REWARDED_INTERSTITIAL", "rewarded_interstitial");
        k = rh2Var8;
        rh2[] rh2VarArr = {rh2Var, rh2Var2, rh2Var3, rh2Var4, rh2Var5, rh2Var6, rh2Var7, rh2Var8};
        l = rh2VarArr;
        bx0 bx0Var = new bx0(rh2VarArr);
        m = bx0Var;
        b = new ct4();
        int iL = defpackage.y32.L(defpackage.m50.E(bx0Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iL < 16 ? 16 : iL);
        defpackage.p1 p1Var = new defpackage.p1(0, bx0Var);
        while (p1Var.hasNext()) {
            Object next = p1Var.next();
            linkedHashMap.put(((rh2) next).a, next);
        }
        c = linkedHashMap;
    }

    public rh2(int i2, String str, String str2) {
        this.a = str2;
    }

    public static rh2[] values() {
        return (rh2[]) l.clone();
    }

    public final String a() {
        return this.a;
    }
}
