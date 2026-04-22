package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vf4 {
    public static final vf4 a;
    public static final vf4 b;
    public static final vf4 c;
    public static final vf4 d;
    public static final vf4 e;
    public static final vf4 f;
    public static final vf4 g;
    public static final vf4 h;
    public static final vf4 i;
    public static final /* synthetic */ vf4[] j;

    static {
        vf4 vf4Var = new vf4("INT", 0);
        a = vf4Var;
        vf4 vf4Var2 = new vf4("LONG", 1);
        b = vf4Var2;
        vf4 vf4Var3 = new vf4("FLOAT", 2);
        c = vf4Var3;
        vf4 vf4Var4 = new vf4("DOUBLE", 3);
        d = vf4Var4;
        vf4 vf4Var5 = new vf4("BOOLEAN", 4);
        e = vf4Var5;
        vf4 vf4Var6 = new vf4("STRING", 5);
        f = vf4Var6;
        iy iyVar = iy.c;
        vf4 vf4Var7 = new vf4("BYTE_STRING", 6);
        g = vf4Var7;
        vf4 vf4Var8 = new vf4("ENUM", 7);
        h = vf4Var8;
        vf4 vf4Var9 = new vf4("MESSAGE", 8);
        i = vf4Var9;
        j = new vf4[]{vf4Var, vf4Var2, vf4Var3, vf4Var4, vf4Var5, vf4Var6, vf4Var7, vf4Var8, vf4Var9};
    }

    public static vf4 valueOf(String str) {
        return (vf4) Enum.valueOf(vf4.class, str);
    }

    public static vf4[] values() {
        return (vf4[]) j.clone();
    }
}
