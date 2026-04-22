package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xd3 {
    public static final xd3 a;
    public static final xd3 b;
    public static final xd3 c;
    public static final xd3 d;
    public static final /* synthetic */ xd3[] e;

    static {
        xd3 xd3Var = new xd3("LEFT", 0);
        a = xd3Var;
        xd3 xd3Var2 = new xd3("RIGHT", 1);
        b = xd3Var2;
        xd3 xd3Var3 = new xd3("DOWN", 2);
        c = xd3Var3;
        xd3 xd3Var4 = new xd3("UP", 3);
        d = xd3Var4;
        e = new xd3[]{xd3Var, xd3Var2, xd3Var3, xd3Var4};
    }

    public static xd3 valueOf(String str) {
        return (xd3) Enum.valueOf(xd3.class, str);
    }

    public static xd3[] values() {
        return (xd3[]) e.clone();
    }
}
