package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tm3 {
    public static final tm3 a;
    public static final tm3 b;
    public static final /* synthetic */ tm3[] c;

    static {
        tm3 tm3Var = new tm3("FILL_PARENT", 0);
        a = tm3Var;
        tm3 tm3Var2 = new tm3("PX", 1);
        b = tm3Var2;
        c = new tm3[]{tm3Var, tm3Var2};
    }

    public static tm3 valueOf(String str) {
        return (tm3) Enum.valueOf(tm3.class, str);
    }

    public static tm3[] values() {
        return (tm3[]) c.clone();
    }
}
