package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iz2 {
    public static final iz2 a;
    public static final /* synthetic */ iz2[] b;

    static {
        iz2 iz2Var = new iz2("DEFAULT", 0);
        a = iz2Var;
        iz2 iz2Var2 = new iz2("UNMETERED_ONLY", 1);
        iz2 iz2Var3 = new iz2("UNMETERED_OR_DAILY", 2);
        iz2 iz2Var4 = new iz2("FAST_IF_RADIO_AWAKE", 3);
        iz2 iz2Var5 = new iz2("NEVER", 4);
        iz2 iz2Var6 = new iz2("UNRECOGNIZED", 5);
        b = new iz2[]{iz2Var, iz2Var2, iz2Var3, iz2Var4, iz2Var5, iz2Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, iz2Var);
        sparseArray.put(1, iz2Var2);
        sparseArray.put(2, iz2Var3);
        sparseArray.put(3, iz2Var4);
        sparseArray.put(4, iz2Var5);
        sparseArray.put(-1, iz2Var6);
    }

    public static iz2 valueOf(String str) {
        return (iz2) Enum.valueOf(iz2.class, str);
    }

    public static iz2[] values() {
        return (iz2[]) b.clone();
    }
}
