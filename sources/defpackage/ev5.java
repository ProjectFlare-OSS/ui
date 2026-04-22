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
public final class ev5 {
    public static final ev5 b;
    public static final ev5 c;
    public static final ev5[] d;
    public static final /* synthetic */ ev5[] e;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    ev5 EF0;

    static {
        wv5 wv5Var = wv5.e;
        ev5 ev5Var = new ev5("DOUBLE", 0, 0, 1, wv5Var);
        wv5 wv5Var2 = wv5.d;
        ev5 ev5Var2 = new ev5("FLOAT", 1, 1, 1, wv5Var2);
        wv5 wv5Var3 = wv5.c;
        ev5 ev5Var3 = new ev5("INT64", 2, 2, 1, wv5Var3);
        ev5 ev5Var4 = new ev5("UINT64", 3, 3, 1, wv5Var3);
        wv5 wv5Var4 = wv5.b;
        ev5 ev5Var5 = new ev5("INT32", 4, 4, 1, wv5Var4);
        ev5 ev5Var6 = new ev5("FIXED64", 5, 5, 1, wv5Var3);
        ev5 ev5Var7 = new ev5("FIXED32", 6, 6, 1, wv5Var4);
        wv5 wv5Var5 = wv5.f;
        ev5 ev5Var8 = new ev5("BOOL", 7, 7, 1, wv5Var5);
        wv5 wv5Var6 = wv5.g;
        ev5 ev5Var9 = new ev5("STRING", 8, 8, 1, wv5Var6);
        wv5 wv5Var7 = wv5.j;
        ev5 ev5Var10 = new ev5("MESSAGE", 9, 9, 1, wv5Var7);
        wv5 wv5Var8 = wv5.h;
        ev5 ev5Var11 = new ev5("BYTES", 10, 10, 1, wv5Var8);
        ev5 ev5Var12 = new ev5("UINT32", 11, 11, 1, wv5Var4);
        wv5 wv5Var9 = wv5.i;
        ev5 ev5Var13 = new ev5("ENUM", 12, 12, 1, wv5Var9);
        ev5 ev5Var14 = new ev5("SFIXED32", 13, 13, 1, wv5Var4);
        ev5 ev5Var15 = new ev5("SFIXED64", 14, 14, 1, wv5Var3);
        ev5 ev5Var16 = new ev5("SINT32", 15, 15, 1, wv5Var4);
        ev5 ev5Var17 = new ev5("SINT64", 16, 16, 1, wv5Var3);
        ev5 ev5Var18 = new ev5("GROUP", 17, 17, 1, wv5Var7);
        ev5 ev5Var19 = new ev5("DOUBLE_LIST", 18, 18, 2, wv5Var);
        ev5 ev5Var20 = new ev5("FLOAT_LIST", 19, 19, 2, wv5Var2);
        ev5 ev5Var21 = new ev5("INT64_LIST", 20, 20, 2, wv5Var3);
        ev5 ev5Var22 = new ev5("UINT64_LIST", 21, 21, 2, wv5Var3);
        ev5 ev5Var23 = new ev5("INT32_LIST", 22, 22, 2, wv5Var4);
        ev5 ev5Var24 = new ev5("FIXED64_LIST", 23, 23, 2, wv5Var3);
        ev5 ev5Var25 = new ev5("FIXED32_LIST", 24, 24, 2, wv5Var4);
        ev5 ev5Var26 = new ev5("BOOL_LIST", 25, 25, 2, wv5Var5);
        ev5 ev5Var27 = new ev5("STRING_LIST", 26, 26, 2, wv5Var6);
        ev5 ev5Var28 = new ev5("MESSAGE_LIST", 27, 27, 2, wv5Var7);
        ev5 ev5Var29 = new ev5("BYTES_LIST", 28, 28, 2, wv5Var8);
        ev5 ev5Var30 = new ev5("UINT32_LIST", 29, 29, 2, wv5Var4);
        ev5 ev5Var31 = new ev5("ENUM_LIST", 30, 30, 2, wv5Var9);
        ev5 ev5Var32 = new ev5("SFIXED32_LIST", 31, 31, 2, wv5Var4);
        ev5 ev5Var33 = new ev5("SFIXED64_LIST", 32, 32, 2, wv5Var3);
        ev5 ev5Var34 = new ev5("SINT32_LIST", 33, 33, 2, wv5Var4);
        ev5 ev5Var35 = new ev5("SINT64_LIST", 34, 34, 2, wv5Var3);
        ev5 ev5Var36 = new ev5("DOUBLE_LIST_PACKED", 35, 35, 3, wv5Var);
        b = ev5Var36;
        ev5 ev5Var37 = new ev5("FLOAT_LIST_PACKED", 36, 36, 3, wv5Var2);
        ev5 ev5Var38 = new ev5("INT64_LIST_PACKED", 37, 37, 3, wv5Var3);
        ev5 ev5Var39 = new ev5("UINT64_LIST_PACKED", 38, 38, 3, wv5Var3);
        ev5 ev5Var40 = new ev5("INT32_LIST_PACKED", 39, 39, 3, wv5Var4);
        ev5 ev5Var41 = new ev5("FIXED64_LIST_PACKED", 40, 40, 3, wv5Var3);
        ev5 ev5Var42 = new ev5("FIXED32_LIST_PACKED", 41, 41, 3, wv5Var4);
        ev5 ev5Var43 = new ev5("BOOL_LIST_PACKED", 42, 42, 3, wv5Var5);
        ev5 ev5Var44 = new ev5("UINT32_LIST_PACKED", 43, 43, 3, wv5Var4);
        ev5 ev5Var45 = new ev5("ENUM_LIST_PACKED", 44, 44, 3, wv5Var9);
        ev5 ev5Var46 = new ev5("SFIXED32_LIST_PACKED", 45, 45, 3, wv5Var4);
        ev5 ev5Var47 = new ev5("SFIXED64_LIST_PACKED", 46, 46, 3, wv5Var3);
        ev5 ev5Var48 = new ev5("SINT32_LIST_PACKED", 47, 47, 3, wv5Var4);
        ev5 ev5Var49 = new ev5("SINT64_LIST_PACKED", 48, 48, 3, wv5Var3);
        c = ev5Var49;
        e = new ev5[]{ev5Var, ev5Var2, ev5Var3, ev5Var4, ev5Var5, ev5Var6, ev5Var7, ev5Var8, ev5Var9, ev5Var10, ev5Var11, ev5Var12, ev5Var13, ev5Var14, ev5Var15, ev5Var16, ev5Var17, ev5Var18, ev5Var19, ev5Var20, ev5Var21, ev5Var22, ev5Var23, ev5Var24, ev5Var25, ev5Var26, ev5Var27, ev5Var28, ev5Var29, ev5Var30, ev5Var31, ev5Var32, ev5Var33, ev5Var34, ev5Var35, ev5Var36, ev5Var37, ev5Var38, ev5Var39, ev5Var40, ev5Var41, ev5Var42, ev5Var43, ev5Var44, ev5Var45, ev5Var46, ev5Var47, ev5Var48, ev5Var49, new ev5("GROUP_LIST", 49, 49, 2, wv5Var7), new ev5("MAP", 50, 50, 4, wv5.a)};
        ev5[] ev5VarArrValues = values();
        d = new ev5[ev5VarArrValues.length];
        for (ev5 ev5Var50 : ev5VarArrValues) {
            d[ev5Var50.a] = ev5Var50;
        }
    }

    public ev5(String str, int i, int i2, int i3, wv5 wv5Var) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            wv5Var.getClass();
        }
        if (i3 == 1) {
            wv5 wv5Var2 = wv5.a;
            wv5Var.ordinal();
        }
    }

    public static ev5[] values() {
        return (ev5[]) e.clone();
    }
}
