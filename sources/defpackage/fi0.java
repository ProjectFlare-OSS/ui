package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fi0 {
    public static final fi0 a;
    public static final fi0 b;
    public static final /* synthetic */ fi0[] c;

    static {
        fi0 fi0Var = new fi0("INSIDE_WRAPPER_END", 0);
        a = fi0Var;
        fi0 fi0Var2 = new fi0("OUTSIDE_WRAPPER_END", 1);
        b = fi0Var2;
        c = new fi0[]{fi0Var, fi0Var2};
    }

    public static fi0 valueOf(String str) {
        return (fi0) Enum.valueOf(fi0.class, str);
    }

    public static fi0[] values() {
        return (fi0[]) c.clone();
    }
}
