package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lh4 {
    public static final lh4 c;
    public static final lh4 d;
    public static final lh4 e;
    public static final lh4 f;
    public static final /* synthetic */ lh4[] g;
    public static final /* synthetic */ bx0 h;
    public final char a;
    public final char b;

    static {
        lh4 lh4Var = new lh4("OBJ", 0, '{', '}');
        c = lh4Var;
        lh4 lh4Var2 = new lh4("LIST", 1, '[', ']');
        d = lh4Var2;
        lh4 lh4Var3 = new lh4("MAP", 2, '{', '}');
        e = lh4Var3;
        lh4 lh4Var4 = new lh4("POLY_OBJ", 3, '[', ']');
        f = lh4Var4;
        lh4[] lh4VarArr = {lh4Var, lh4Var2, lh4Var3, lh4Var4};
        g = lh4VarArr;
        h = new bx0(lh4VarArr);
    }

    public lh4(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static lh4 valueOf(String str) {
        return (lh4) Enum.valueOf(lh4.class, str);
    }

    public static lh4[] values() {
        return (lh4[]) g.clone();
    }
}
