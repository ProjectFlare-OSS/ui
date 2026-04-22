package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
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
public final class at5 {
    public static final at5 c;
    public static final at5 d;
    public static final /* synthetic */ at5[] e;
    public final dt5 a;
    public final int b;

    /* JADX INFO: Fake field, exist only in values array */
    at5 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    at5 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    at5 EF0;

    static {
        at5 at5Var = new at5("DOUBLE", 0, dt5.d, 1);
        at5 at5Var2 = new at5("FLOAT", 1, dt5.c, 5);
        dt5 dt5Var = dt5.b;
        at5 at5Var3 = new at5("INT64", 2, dt5Var, 0);
        at5 at5Var4 = new at5("UINT64", 3, dt5Var, 0);
        dt5 dt5Var2 = dt5.a;
        at5 at5Var5 = new at5("INT32", 4, dt5Var2, 0);
        at5 at5Var6 = new at5("FIXED64", 5, dt5Var, 1);
        at5 at5Var7 = new at5("FIXED32", 6, dt5Var2, 5);
        at5 at5Var8 = new at5("BOOL", 7, dt5.e, 0);
        at5 at5Var9 = new at5("STRING", 8, dt5.f, 2);
        c = at5Var9;
        dt5 dt5Var3 = dt5.i;
        at5 at5Var10 = new at5("GROUP", 9, dt5Var3, 3);
        d = at5Var10;
        e = new at5[]{at5Var, at5Var2, at5Var3, at5Var4, at5Var5, at5Var6, at5Var7, at5Var8, at5Var9, at5Var10, new at5("MESSAGE", 10, dt5Var3, 2), new at5("BYTES", 11, dt5.g, 2), new at5("UINT32", 12, dt5Var2, 0), new at5("ENUM", 13, dt5.h, 0), new at5("SFIXED32", 14, dt5Var2, 5), new at5("SFIXED64", 15, dt5Var, 1), new at5("SINT32", 16, dt5Var2, 0), new at5("SINT64", 17, dt5Var, 0)};
    }

    public at5(String str, int i, dt5 dt5Var, int i2) {
        this.a = dt5Var;
        this.b = i2;
    }

    public static at5[] values() {
        return (at5[]) e.clone();
    }
}
