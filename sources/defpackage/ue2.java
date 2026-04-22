package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ue2 {
    public static final SparseArray a;
    public static final /* synthetic */ ue2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ue2 EF1;

    static {
        ue2 ue2Var = new ue2("UNKNOWN_MOBILE_SUBTYPE", 0);
        ue2 ue2Var2 = new ue2("GPRS", 1);
        ue2 ue2Var3 = new ue2("EDGE", 2);
        ue2 ue2Var4 = new ue2("UMTS", 3);
        ue2 ue2Var5 = new ue2("CDMA", 4);
        ue2 ue2Var6 = new ue2("EVDO_0", 5);
        ue2 ue2Var7 = new ue2("EVDO_A", 6);
        ue2 ue2Var8 = new ue2("RTT", 7);
        ue2 ue2Var9 = new ue2("HSDPA", 8);
        ue2 ue2Var10 = new ue2("HSUPA", 9);
        ue2 ue2Var11 = new ue2("HSPA", 10);
        ue2 ue2Var12 = new ue2("IDEN", 11);
        ue2 ue2Var13 = new ue2("EVDO_B", 12);
        ue2 ue2Var14 = new ue2("LTE", 13);
        ue2 ue2Var15 = new ue2("EHRPD", 14);
        ue2 ue2Var16 = new ue2("HSPAP", 15);
        ue2 ue2Var17 = new ue2("GSM", 16);
        ue2 ue2Var18 = new ue2("TD_SCDMA", 17);
        ue2 ue2Var19 = new ue2("IWLAN", 18);
        ue2 ue2Var20 = new ue2("LTE_CA", 19);
        b = new ue2[]{ue2Var, ue2Var2, ue2Var3, ue2Var4, ue2Var5, ue2Var6, ue2Var7, ue2Var8, ue2Var9, ue2Var10, ue2Var11, ue2Var12, ue2Var13, ue2Var14, ue2Var15, ue2Var16, ue2Var17, ue2Var18, ue2Var19, ue2Var20, new ue2("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, ue2Var);
        sparseArray.put(1, ue2Var2);
        sparseArray.put(2, ue2Var3);
        sparseArray.put(3, ue2Var4);
        sparseArray.put(4, ue2Var5);
        sparseArray.put(5, ue2Var6);
        sparseArray.put(6, ue2Var7);
        sparseArray.put(7, ue2Var8);
        sparseArray.put(8, ue2Var9);
        sparseArray.put(9, ue2Var10);
        sparseArray.put(10, ue2Var11);
        sparseArray.put(11, ue2Var12);
        sparseArray.put(12, ue2Var13);
        sparseArray.put(13, ue2Var14);
        sparseArray.put(14, ue2Var15);
        sparseArray.put(15, ue2Var16);
        sparseArray.put(16, ue2Var17);
        sparseArray.put(17, ue2Var18);
        sparseArray.put(18, ue2Var19);
        sparseArray.put(19, ue2Var20);
    }

    public static ue2 valueOf(String str) {
        return (ue2) Enum.valueOf(ue2.class, str);
    }

    public static ue2[] values() {
        return (ue2[]) b.clone();
    }
}
