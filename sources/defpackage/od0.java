package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class od0 {
    public static final od0 a;
    public static final od0 b;
    public static final /* synthetic */ od0[] c;

    static {
        od0 od0Var = new od0("VIEW_APPEAR", 0);
        a = od0Var;
        od0 od0Var2 = new od0("VIEW_DISAPPEAR", 1);
        b = od0Var2;
        c = new od0[]{od0Var, od0Var2};
    }

    public static od0 valueOf(String str) {
        return (od0) Enum.valueOf(od0.class, str);
    }

    public static od0[] values() {
        return (od0[]) c.clone();
    }
}
