package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rl2 {
    public static final rl2 a;
    public static final rl2 b;
    public static final /* synthetic */ rl2[] c;

    static {
        rl2 rl2Var = new rl2("PREFERENCE_WIDGET", 0);
        a = rl2Var;
        rl2 rl2Var2 = new rl2("CORNER", 1);
        b = rl2Var2;
        c = new rl2[]{rl2Var, rl2Var2};
    }

    public static rl2 valueOf(String str) {
        return (rl2) Enum.valueOf(rl2.class, str);
    }

    public static rl2[] values() {
        return (rl2[]) c.clone();
    }
}
