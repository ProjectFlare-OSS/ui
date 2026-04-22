package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class au1 {
    public static final au1 a;
    public static final au1 b;
    public static final au1 c;
    public static final au1 d;
    public static final au1 e;
    public static final /* synthetic */ au1[] f;

    static {
        au1 au1Var = new au1("Measuring", 0);
        a = au1Var;
        au1 au1Var2 = new au1("LookaheadMeasuring", 1);
        b = au1Var2;
        au1 au1Var3 = new au1("LayingOut", 2);
        c = au1Var3;
        au1 au1Var4 = new au1("LookaheadLayingOut", 3);
        d = au1Var4;
        au1 au1Var5 = new au1("Idle", 4);
        e = au1Var5;
        f = new au1[]{au1Var, au1Var2, au1Var3, au1Var4, au1Var5};
    }

    public static au1 valueOf(String str) {
        return (au1) Enum.valueOf(au1.class, str);
    }

    public static au1[] values() {
        return (au1[]) f.clone();
    }
}
