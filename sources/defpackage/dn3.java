package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dn3 {
    public static final dn3 a;
    public static final dn3 b;
    public static final /* synthetic */ dn3[] c;

    static {
        dn3 dn3Var = new dn3("ENABLED", 0);
        a = dn3Var;
        dn3 dn3Var2 = new dn3("DISABLED", 1);
        b = dn3Var2;
        c = new dn3[]{dn3Var, dn3Var2};
    }

    public static dn3 valueOf(String str) {
        return (dn3) Enum.valueOf(dn3.class, str);
    }

    public static dn3[] values() {
        return (dn3[]) c.clone();
    }
}
