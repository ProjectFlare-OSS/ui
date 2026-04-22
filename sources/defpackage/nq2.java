package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nq2 {
    public static final nq2 a;
    public static final nq2 b;
    public static final nq2 c;
    public static final nq2 d;
    public static final nq2 e;
    public static final /* synthetic */ nq2[] f;
    public static final /* synthetic */ bx0 g;

    static {
        nq2 nq2Var = new nq2("FLAME", 0);
        a = nq2Var;
        nq2 nq2Var2 = new nq2("EMBER", 1);
        b = nq2Var2;
        nq2 nq2Var3 = new nq2("SMOKE", 2);
        c = nq2Var3;
        nq2 nq2Var4 = new nq2("SMOKE_PUFF", 3);
        d = nq2Var4;
        nq2 nq2Var5 = new nq2("SPARK", 4);
        e = nq2Var5;
        nq2[] nq2VarArr = {nq2Var, nq2Var2, nq2Var3, nq2Var4, nq2Var5};
        f = nq2VarArr;
        g = new bx0(nq2VarArr);
    }

    public static nq2 valueOf(String str) {
        return (nq2) Enum.valueOf(nq2.class, str);
    }

    public static nq2[] values() {
        return (nq2[]) f.clone();
    }
}
