package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fn3 {
    public static final fn3 a;
    public static final fn3 b;
    public static final fn3 c;
    public static final fn3 d;
    public static final /* synthetic */ fn3[] e;

    static {
        fn3 fn3Var = new fn3("LTR", 0);
        a = fn3Var;
        fn3 fn3Var2 = new fn3("RTL", 1);
        b = fn3Var2;
        fn3 fn3Var3 = new fn3("BTT", 2);
        c = fn3Var3;
        fn3 fn3Var4 = new fn3("TTB", 3);
        d = fn3Var4;
        e = new fn3[]{fn3Var, fn3Var2, fn3Var3, fn3Var4};
    }

    public static fn3 valueOf(String str) {
        return (fn3) Enum.valueOf(fn3.class, str);
    }

    public static fn3[] values() {
        return (fn3[]) e.clone();
    }
}
