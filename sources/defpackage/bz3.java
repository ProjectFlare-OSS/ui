package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bz3 {
    public static final bz3 a;
    public static final bz3 b;
    public static final bz3 c;
    public static final /* synthetic */ bz3[] d;

    static {
        bz3 bz3Var = new bz3("LIGHT", 0);
        a = bz3Var;
        bz3 bz3Var2 = new bz3("DARK", 1);
        b = bz3Var2;
        bz3 bz3Var3 = new bz3("SYSTEM", 2);
        c = bz3Var3;
        d = new bz3[]{bz3Var, bz3Var2, bz3Var3};
    }

    public static bz3 valueOf(String str) {
        return (bz3) Enum.valueOf(bz3.class, str);
    }

    public static bz3[] values() {
        return (bz3[]) d.clone();
    }
}
