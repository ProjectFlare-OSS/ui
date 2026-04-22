package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o44 {
    public static final o44 a;
    public static final o44 b;
    public static final o44 c;
    public static final o44 d;
    public static final o44 e;
    public static final o44 f;
    public static final o44 g;
    public static final o44 h;
    public static final o44 i;
    public static final /* synthetic */ o44[] j;

    static {
        o44 o44Var = new o44("MEDIA", 0);
        a = o44Var;
        o44 o44Var2 = new o44("RING", 1);
        b = o44Var2;
        o44 o44Var3 = new o44("NOTIFICATION", 2);
        c = o44Var3;
        o44 o44Var4 = new o44("ALARM", 3);
        d = o44Var4;
        o44 o44Var5 = new o44("BRIGHTNESS", 4);
        e = o44Var5;
        o44 o44Var6 = new o44("SYSTEM", 5);
        f = o44Var6;
        o44 o44Var7 = new o44("CAST", 6);
        g = o44Var7;
        o44 o44Var8 = new o44("VOICE_CALL", 7);
        h = o44Var8;
        o44 o44Var9 = new o44("VOICE_CALL_BLUETOOTH", 8);
        i = o44Var9;
        j = new o44[]{o44Var, o44Var2, o44Var3, o44Var4, o44Var5, o44Var6, o44Var7, o44Var8, o44Var9};
    }

    public static o44 valueOf(String str) {
        return (o44) Enum.valueOf(o44.class, str);
    }

    public static o44[] values() {
        return (o44[]) j.clone();
    }
}
