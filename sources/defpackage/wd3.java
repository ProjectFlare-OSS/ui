package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wd3 {
    public static final wd3 a;
    public static final wd3 b;
    public static final /* synthetic */ wd3[] c;

    static {
        wd3 wd3Var = new wd3("APPEAR", 0);
        a = wd3Var;
        wd3 wd3Var2 = new wd3("DISAPPEAR", 1);
        b = wd3Var2;
        c = new wd3[]{wd3Var, wd3Var2};
    }

    public static wd3 valueOf(String str) {
        return (wd3) Enum.valueOf(wd3.class, str);
    }

    public static wd3[] values() {
        return (wd3[]) c.clone();
    }
}
