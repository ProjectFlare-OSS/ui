package ads_mobile_sdk;

import defpackage.as4;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class su2 {
    public static final su2 b;
    public static final su2 c;
    public static final su2 d;
    public static final su2 e;
    public static final /* synthetic */ su2[] f;
    public final long a;

    static {
        int i = defpackage.es0.d;
        defpackage.gs0 gs0Var = defpackage.gs0.MILLISECONDS;
        su2 su2Var = new su2(0, as4.G(30, gs0Var), "FAST");
        b = su2Var;
        su2 su2Var2 = new su2(1, as4.G(100, gs0Var), "MEDIUM");
        c = su2Var2;
        su2 su2Var3 = new su2(2, as4.G(300, gs0Var), "SLOW");
        d = su2Var3;
        su2 su2Var4 = new su2(3, as4.G(1000, gs0Var), "SUPER_SLOW");
        e = su2Var4;
        f = new su2[]{su2Var, su2Var2, su2Var3, su2Var4};
    }

    public su2(int i, long j, String str) {
        this.a = j;
    }

    public static su2[] values() {
        return (su2[]) f.clone();
    }

    public final long a() {
        return this.a;
    }
}
