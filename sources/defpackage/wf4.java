package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wf4 {
    public static final wf4 a;
    public static final wf4 b;
    public static final wf4 c;
    public static final wf4 d;
    public static final wf4 e;
    public static final wf4 f;
    public static final wf4 g;
    public static final wf4 h;
    public static final wf4 i;
    public static final /* synthetic */ wf4[] j;

    static {
        wf4 wf4Var = new wf4("INT", 0);
        a = wf4Var;
        wf4 wf4Var2 = new wf4("LONG", 1);
        b = wf4Var2;
        wf4 wf4Var3 = new wf4("FLOAT", 2);
        c = wf4Var3;
        wf4 wf4Var4 = new wf4("DOUBLE", 3);
        d = wf4Var4;
        wf4 wf4Var5 = new wf4("BOOLEAN", 4);
        e = wf4Var5;
        wf4 wf4Var6 = new wf4("STRING", 5);
        f = wf4Var6;
        jy jyVar = jy.c;
        wf4 wf4Var7 = new wf4("BYTE_STRING", 6);
        g = wf4Var7;
        wf4 wf4Var8 = new wf4("ENUM", 7);
        h = wf4Var8;
        wf4 wf4Var9 = new wf4("MESSAGE", 8);
        i = wf4Var9;
        j = new wf4[]{wf4Var, wf4Var2, wf4Var3, wf4Var4, wf4Var5, wf4Var6, wf4Var7, wf4Var8, wf4Var9};
    }

    public static wf4 valueOf(String str) {
        return (wf4) Enum.valueOf(wf4.class, str);
    }

    public static wf4[] values() {
        return (wf4[]) j.clone();
    }
}
