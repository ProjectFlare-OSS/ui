package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t34 {
    public static final t34 a;
    public static final t34 b;
    public static final t34 c;
    public static final t34 d;
    public static final /* synthetic */ t34[] e;

    static {
        t34 t34Var = new t34("SUCCESSFUL", 0);
        a = t34Var;
        t34 t34Var2 = new t34("REREGISTER", 1);
        b = t34Var2;
        t34 t34Var3 = new t34("CANCELLED", 2);
        c = t34Var3;
        t34 t34Var4 = new t34("ALREADY_SELECTED", 3);
        d = t34Var4;
        e = new t34[]{t34Var, t34Var2, t34Var3, t34Var4};
    }

    public static t34 valueOf(String str) {
        return (t34) Enum.valueOf(t34.class, str);
    }

    public static t34[] values() {
        return (t34[]) e.clone();
    }
}
