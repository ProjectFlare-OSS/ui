package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class go1 {
    public static final go1 a;
    public static final go1 b;
    public static final go1 c;
    public static final go1 d;
    public static final go1 e;
    public static final go1 f;
    public static final go1 g;
    public static final go1 h;
    public static final go1 i;
    public static final go1 j;
    public static final /* synthetic */ go1[] k;

    static {
        go1 go1Var = new go1("VOID", 0);
        a = go1Var;
        go1 go1Var2 = new go1("INT", 1);
        b = go1Var2;
        go1 go1Var3 = new go1("LONG", 2);
        c = go1Var3;
        go1 go1Var4 = new go1("FLOAT", 3);
        d = go1Var4;
        go1 go1Var5 = new go1("DOUBLE", 4);
        e = go1Var5;
        go1 go1Var6 = new go1("BOOLEAN", 5);
        f = go1Var6;
        go1 go1Var7 = new go1("STRING", 6);
        g = go1Var7;
        hy hyVar = ky.b;
        go1 go1Var8 = new go1("BYTE_STRING", 7);
        h = go1Var8;
        go1 go1Var9 = new go1("ENUM", 8);
        i = go1Var9;
        go1 go1Var10 = new go1("MESSAGE", 9);
        j = go1Var10;
        k = new go1[]{go1Var, go1Var2, go1Var3, go1Var4, go1Var5, go1Var6, go1Var7, go1Var8, go1Var9, go1Var10};
    }

    public static go1 valueOf(String str) {
        return (go1) Enum.valueOf(go1.class, str);
    }

    public static go1[] values() {
        return (go1[]) k.clone();
    }
}
