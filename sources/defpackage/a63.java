package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a63 {
    public static final a63 b;
    public static final /* synthetic */ a63[] c;
    public static final /* synthetic */ bx0 d;
    public final int a;

    static {
        a63 a63Var = new a63("DEFAULT", 0, 0);
        b = a63Var;
        a63[] a63VarArr = {a63Var, new a63("ENABLED", 1, 1), new a63("DISABLED", 2, 2)};
        c = a63VarArr;
        d = new bx0(a63VarArr);
    }

    public a63(String str, int i, int i2) {
        this.a = i2;
    }

    public static a63[] values() {
        return (a63[]) c.clone();
    }
}
