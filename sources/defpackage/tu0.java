package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tu0 {
    public static final tu0 a;
    public static final tu0 b;
    public static final tu0 c;
    public static final /* synthetic */ tu0[] d;

    static {
        tu0 tu0Var = new tu0("NIST_P256", 0);
        a = tu0Var;
        tu0 tu0Var2 = new tu0("NIST_P384", 1);
        b = tu0Var2;
        tu0 tu0Var3 = new tu0("NIST_P521", 2);
        c = tu0Var3;
        d = new tu0[]{tu0Var, tu0Var2, tu0Var3};
    }

    public static tu0 valueOf(String str) {
        return (tu0) Enum.valueOf(tu0.class, str);
    }

    public static tu0[] values() {
        return (tu0[]) d.clone();
    }
}
