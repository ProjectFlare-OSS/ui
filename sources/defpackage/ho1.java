package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ho1 {
    public static final ho1 a;
    public static final ho1 b;
    public static final ho1 c;
    public static final ho1 d;
    public static final ho1 e;
    public static final ho1 f;
    public static final ho1 g;
    public static final ho1 h;
    public static final ho1 i;
    public static final ho1 j;
    public static final /* synthetic */ ho1[] k;

    static {
        ho1 ho1Var = new ho1("VOID", 0);
        a = ho1Var;
        ho1 ho1Var2 = new ho1("INT", 1);
        b = ho1Var2;
        ho1 ho1Var3 = new ho1("LONG", 2);
        c = ho1Var3;
        ho1 ho1Var4 = new ho1("FLOAT", 3);
        d = ho1Var4;
        ho1 ho1Var5 = new ho1("DOUBLE", 4);
        e = ho1Var5;
        ho1 ho1Var6 = new ho1("BOOLEAN", 5);
        f = ho1Var6;
        ho1 ho1Var7 = new ho1("STRING", 6);
        g = ho1Var7;
        jy jyVar = jy.c;
        ho1 ho1Var8 = new ho1("BYTE_STRING", 7);
        h = ho1Var8;
        ho1 ho1Var9 = new ho1("ENUM", 8);
        i = ho1Var9;
        ho1 ho1Var10 = new ho1("MESSAGE", 9);
        j = ho1Var10;
        k = new ho1[]{ho1Var, ho1Var2, ho1Var3, ho1Var4, ho1Var5, ho1Var6, ho1Var7, ho1Var8, ho1Var9, ho1Var10};
    }

    public static ho1 valueOf(String str) {
        return (ho1) Enum.valueOf(ho1.class, str);
    }

    public static ho1[] values() {
        return (ho1[]) k.clone();
    }
}
