package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vr2 {
    public static final vr2 a;
    public static final vr2 b;
    public static final vr2 c;
    public static final vr2 d;
    public static final vr2 e;
    public static final /* synthetic */ vr2[] f;

    static {
        vr2 vr2Var = new vr2("ACCESSIBILITY", 0);
        a = vr2Var;
        vr2 vr2Var2 = new vr2("DRAW_OVERLAY", 1);
        vr2 vr2Var3 = new vr2("MODIFY_SETTINGS", 2);
        b = vr2Var3;
        vr2 vr2Var4 = new vr2("DO_NOT_DISTURB", 3);
        c = vr2Var4;
        vr2 vr2Var5 = new vr2("NOTIFICATION_LISTENER", 4);
        d = vr2Var5;
        vr2 vr2Var6 = new vr2("SCREEN_CAPTURE", 5);
        e = vr2Var6;
        f = new vr2[]{vr2Var, vr2Var2, vr2Var3, vr2Var4, vr2Var5, vr2Var6};
    }

    public static vr2 valueOf(String str) {
        return (vr2) Enum.valueOf(vr2.class, str);
    }

    public static vr2[] values() {
        return (vr2[]) f.clone();
    }
}
