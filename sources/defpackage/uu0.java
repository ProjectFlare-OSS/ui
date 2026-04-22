package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class uu0 {
    public static final uu0 a;
    public static final uu0 b;
    public static final /* synthetic */ uu0[] c;

    static {
        uu0 uu0Var = new uu0("IEEE_P1363", 0);
        a = uu0Var;
        uu0 uu0Var2 = new uu0("DER", 1);
        b = uu0Var2;
        c = new uu0[]{uu0Var, uu0Var2};
    }

    public static uu0 valueOf(String str) {
        return (uu0) Enum.valueOf(uu0.class, str);
    }

    public static uu0[] values() {
        return (uu0[]) c.clone();
    }
}
