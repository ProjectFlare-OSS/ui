package ads_mobile_sdk;

import defpackage.ij4;
import defpackage.jk4;
import defpackage.ri4;
import defpackage.w15;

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
public class dd3 {
    public static final dd3 c;
    public static final w15 d;
    public static final ri4 e;
    public static final ij4 f;
    public static final /* synthetic */ dd3[] g;
    public final ed3 a;
    public final int b;

    /* JADX INFO: Fake field, exist only in values array */
    dd3 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    dd3 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    dd3 EF2;

    static {
        dd3 dd3Var = new dd3("DOUBLE", 0, ed3.DOUBLE, 1);
        dd3 dd3Var2 = new dd3("FLOAT", 1, ed3.FLOAT, 5);
        ed3 ed3Var = ed3.LONG;
        dd3 dd3Var3 = new dd3("INT64", 2, ed3Var, 0);
        dd3 dd3Var4 = new dd3("UINT64", 3, ed3Var, 0);
        ed3 ed3Var2 = ed3.INT;
        dd3 dd3Var5 = new dd3("INT32", 4, ed3Var2, 0);
        dd3 dd3Var6 = new dd3("FIXED64", 5, ed3Var, 1);
        dd3 dd3Var7 = new dd3("FIXED32", 6, ed3Var2, 5);
        dd3 dd3Var8 = new dd3("BOOL", 7, ed3.BOOLEAN, 0);
        c = dd3Var8;
        w15 w15Var = new w15("STRING", 8, ed3.STRING, 2);
        d = w15Var;
        ed3 ed3Var3 = ed3.MESSAGE;
        ri4 ri4Var = new ri4("GROUP", 9, ed3Var3, 3);
        e = ri4Var;
        ij4 ij4Var = new ij4("MESSAGE", 10, ed3Var3, 2);
        f = ij4Var;
        g = new dd3[]{dd3Var, dd3Var2, dd3Var3, dd3Var4, dd3Var5, dd3Var6, dd3Var7, dd3Var8, w15Var, ri4Var, ij4Var, new jk4("BYTES", 11, ed3.BYTE_STRING, 2), new dd3("UINT32", 12, ed3Var2, 0), new dd3("ENUM", 13, ed3.ENUM, 0), new dd3("SFIXED32", 14, ed3Var2, 5), new dd3("SFIXED64", 15, ed3Var, 1), new dd3("SINT32", 16, ed3Var2, 0), new dd3("SINT64", 17, ed3Var, 0)};
    }

    public dd3(String str, int i, ed3 ed3Var, int i2) {
        this.a = ed3Var;
        this.b = i2;
    }

    public static dd3[] values() {
        return (dd3[]) g.clone();
    }
}
