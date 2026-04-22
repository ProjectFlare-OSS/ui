package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ex0 {
    public static final ex0 a;
    public static final ex0 b;
    public static final ex0 c;
    public static final /* synthetic */ ex0[] d;

    /* JADX INFO: Fake field, exist only in values array */
    ex0 EF0;

    static {
        ex0 ex0Var = new ex0("SHA1", 0);
        ex0 ex0Var2 = new ex0("SHA224", 1);
        ex0 ex0Var3 = new ex0("SHA256", 2);
        a = ex0Var3;
        ex0 ex0Var4 = new ex0("SHA384", 3);
        b = ex0Var4;
        ex0 ex0Var5 = new ex0("SHA512", 4);
        c = ex0Var5;
        d = new ex0[]{ex0Var, ex0Var2, ex0Var3, ex0Var4, ex0Var5};
    }

    public static ex0 valueOf(String str) {
        return (ex0) Enum.valueOf(ex0.class, str);
    }

    public static ex0[] values() {
        return (ex0[]) d.clone();
    }
}
