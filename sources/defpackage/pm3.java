package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pm3 {
    public static final pm3 a;
    public static final pm3 b;
    public static final pm3 c;
    public static final pm3 d;
    public static final /* synthetic */ pm3[] e;

    static {
        pm3 pm3Var = new pm3("LTR", 0);
        a = pm3Var;
        pm3 pm3Var2 = new pm3("RTL", 1);
        b = pm3Var2;
        pm3 pm3Var3 = new pm3("BTT", 2);
        c = pm3Var3;
        pm3 pm3Var4 = new pm3("TTB", 3);
        d = pm3Var4;
        e = new pm3[]{pm3Var, pm3Var2, pm3Var3, pm3Var4};
    }

    public static pm3 valueOf(String str) {
        return (pm3) Enum.valueOf(pm3.class, str);
    }

    public static pm3[] values() {
        return (pm3[]) e.clone();
    }
}
