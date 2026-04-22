package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ve2 {
    public static final SparseArray a;
    public static final /* synthetic */ ve2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ve2 EF1;

    static {
        ve2 ve2Var = new ve2("MOBILE", 0);
        ve2 ve2Var2 = new ve2("WIFI", 1);
        ve2 ve2Var3 = new ve2("MOBILE_MMS", 2);
        ve2 ve2Var4 = new ve2("MOBILE_SUPL", 3);
        ve2 ve2Var5 = new ve2("MOBILE_DUN", 4);
        ve2 ve2Var6 = new ve2("MOBILE_HIPRI", 5);
        ve2 ve2Var7 = new ve2("WIMAX", 6);
        ve2 ve2Var8 = new ve2("BLUETOOTH", 7);
        ve2 ve2Var9 = new ve2("DUMMY", 8);
        ve2 ve2Var10 = new ve2("ETHERNET", 9);
        ve2 ve2Var11 = new ve2("MOBILE_FOTA", 10);
        ve2 ve2Var12 = new ve2("MOBILE_IMS", 11);
        ve2 ve2Var13 = new ve2("MOBILE_CBS", 12);
        ve2 ve2Var14 = new ve2("WIFI_P2P", 13);
        ve2 ve2Var15 = new ve2("MOBILE_IA", 14);
        ve2 ve2Var16 = new ve2("MOBILE_EMERGENCY", 15);
        ve2 ve2Var17 = new ve2("PROXY", 16);
        ve2 ve2Var18 = new ve2("VPN", 17);
        ve2 ve2Var19 = new ve2("NONE", 18);
        b = new ve2[]{ve2Var, ve2Var2, ve2Var3, ve2Var4, ve2Var5, ve2Var6, ve2Var7, ve2Var8, ve2Var9, ve2Var10, ve2Var11, ve2Var12, ve2Var13, ve2Var14, ve2Var15, ve2Var16, ve2Var17, ve2Var18, ve2Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, ve2Var);
        sparseArray.put(1, ve2Var2);
        sparseArray.put(2, ve2Var3);
        sparseArray.put(3, ve2Var4);
        sparseArray.put(4, ve2Var5);
        sparseArray.put(5, ve2Var6);
        sparseArray.put(6, ve2Var7);
        sparseArray.put(7, ve2Var8);
        sparseArray.put(8, ve2Var9);
        sparseArray.put(9, ve2Var10);
        sparseArray.put(10, ve2Var11);
        sparseArray.put(11, ve2Var12);
        sparseArray.put(12, ve2Var13);
        sparseArray.put(13, ve2Var14);
        sparseArray.put(14, ve2Var15);
        sparseArray.put(15, ve2Var16);
        sparseArray.put(16, ve2Var17);
        sparseArray.put(17, ve2Var18);
        sparseArray.put(-1, ve2Var19);
    }

    public static ve2 valueOf(String str) {
        return (ve2) Enum.valueOf(ve2.class, str);
    }

    public static ve2[] values() {
        return (ve2[]) b.clone();
    }
}
