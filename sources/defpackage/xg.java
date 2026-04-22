package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xg {
    public static final xg a;
    public static final xg b;
    public static final xg c;
    public static final xg d;
    public static final xg e;
    public static final xg f;
    public static final xg g;
    public static final xg h;
    public static final xg i;
    public static final xg j;
    public static final /* synthetic */ xg[] k;

    static {
        xg xgVar = new xg("NONE", 0);
        a = xgVar;
        xg xgVar2 = new xg("COLOR", 1);
        b = xgVar2;
        xg xgVar3 = new xg("SCALE", 2);
        c = xgVar3;
        xg xgVar4 = new xg("WORM", 3);
        d = xgVar4;
        xg xgVar5 = new xg("SLIDE", 4);
        e = xgVar5;
        xg xgVar6 = new xg("FILL", 5);
        f = xgVar6;
        xg xgVar7 = new xg("THIN_WORM", 6);
        g = xgVar7;
        xg xgVar8 = new xg("DROP", 7);
        h = xgVar8;
        xg xgVar9 = new xg("SWAP", 8);
        i = xgVar9;
        xg xgVar10 = new xg("SCALE_DOWN", 9);
        j = xgVar10;
        k = new xg[]{xgVar, xgVar2, xgVar3, xgVar4, xgVar5, xgVar6, xgVar7, xgVar8, xgVar9, xgVar10};
    }

    public static xg valueOf(String str) {
        return (xg) Enum.valueOf(xg.class, str);
    }

    public static xg[] values() {
        return (xg[]) k.clone();
    }
}
