package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xm3 {
    public static final xm3 a;
    public static final xm3 b;
    public static final /* synthetic */ xm3[] c;

    static {
        xm3 xm3Var = new xm3("LEFT", 0);
        a = xm3Var;
        xm3 xm3Var2 = new xm3("RIGHT", 1);
        b = xm3Var2;
        c = new xm3[]{xm3Var, xm3Var2};
    }

    public static xm3 valueOf(String str) {
        return (xm3) Enum.valueOf(xm3.class, str);
    }

    public static xm3[] values() {
        return (xm3[]) c.clone();
    }
}
