package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nr1 {
    public static final nr1 a;
    public static final nr1 b;
    public static final nr1 c;
    public static final /* synthetic */ nr1[] d;

    static {
        nr1 nr1Var = new nr1("UP", 0);
        a = nr1Var;
        nr1 nr1Var2 = new nr1("DOWN", 1);
        b = nr1Var2;
        nr1 nr1Var3 = new nr1("NONE", 2);
        c = nr1Var3;
        d = new nr1[]{nr1Var, nr1Var2, nr1Var3};
    }

    public static nr1 valueOf(String str) {
        return (nr1) Enum.valueOf(nr1.class, str);
    }

    public static nr1[] values() {
        return (nr1[]) d.clone();
    }
}
