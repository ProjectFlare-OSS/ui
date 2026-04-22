package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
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
public class tf4 {
    public static final lf4 b;
    public static final pf4 c;
    public static final /* synthetic */ tf4[] d;
    public final vf4 a;

    /* JADX INFO: Fake field, exist only in values array */
    tf4 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    tf4 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    tf4 EF2;

    static {
        tf4 tf4Var = new tf4("DOUBLE", 0, vf4.d, 1);
        tf4 tf4Var2 = new tf4("FLOAT", 1, vf4.c, 5);
        vf4 vf4Var = vf4.b;
        tf4 tf4Var3 = new tf4("INT64", 2, vf4Var, 0);
        tf4 tf4Var4 = new tf4("UINT64", 3, vf4Var, 0);
        vf4 vf4Var2 = vf4.a;
        tf4 tf4Var5 = new tf4("INT32", 4, vf4Var2, 0);
        tf4 tf4Var6 = new tf4("FIXED64", 5, vf4Var, 1);
        tf4 tf4Var7 = new tf4("FIXED32", 6, vf4Var2, 5);
        tf4 tf4Var8 = new tf4("BOOL", 7, vf4.e, 0);
        lf4 lf4Var = new lf4("STRING", 8, vf4.f, 2);
        b = lf4Var;
        vf4 vf4Var3 = vf4.i;
        nf4 nf4Var = new nf4("GROUP", 9, vf4Var3, 3);
        pf4 pf4Var = new pf4("MESSAGE", 10, vf4Var3, 2);
        c = pf4Var;
        d = new tf4[]{tf4Var, tf4Var2, tf4Var3, tf4Var4, tf4Var5, tf4Var6, tf4Var7, tf4Var8, lf4Var, nf4Var, pf4Var, new rf4("BYTES", 11, vf4.g, 2), new tf4("UINT32", 12, vf4Var2, 0), new tf4("ENUM", 13, vf4.h, 0), new tf4("SFIXED32", 14, vf4Var2, 5), new tf4("SFIXED64", 15, vf4Var, 1), new tf4("SINT32", 16, vf4Var2, 0), new tf4("SINT64", 17, vf4Var, 0)};
    }

    public tf4(String str, int i, vf4 vf4Var, int i2) {
        this.a = vf4Var;
    }

    public static tf4 valueOf(String str) {
        return (tf4) Enum.valueOf(tf4.class, str);
    }

    public static tf4[] values() {
        return (tf4[]) d.clone();
    }
}
