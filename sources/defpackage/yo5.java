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
public final class yo5 {
    public static final yo5 b;
    public static final yo5 c;
    public static final yo5[] d;
    public static final /* synthetic */ yo5[] e;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    yo5 EF0;

    static {
        eq5 eq5Var = eq5.e;
        yo5 yo5Var = new yo5("DOUBLE", 0, 0, 1, eq5Var);
        eq5 eq5Var2 = eq5.d;
        yo5 yo5Var2 = new yo5("FLOAT", 1, 1, 1, eq5Var2);
        eq5 eq5Var3 = eq5.c;
        yo5 yo5Var3 = new yo5("INT64", 2, 2, 1, eq5Var3);
        yo5 yo5Var4 = new yo5("UINT64", 3, 3, 1, eq5Var3);
        eq5 eq5Var4 = eq5.b;
        yo5 yo5Var5 = new yo5("INT32", 4, 4, 1, eq5Var4);
        yo5 yo5Var6 = new yo5("FIXED64", 5, 5, 1, eq5Var3);
        yo5 yo5Var7 = new yo5("FIXED32", 6, 6, 1, eq5Var4);
        eq5 eq5Var5 = eq5.f;
        yo5 yo5Var8 = new yo5("BOOL", 7, 7, 1, eq5Var5);
        eq5 eq5Var6 = eq5.g;
        yo5 yo5Var9 = new yo5("STRING", 8, 8, 1, eq5Var6);
        eq5 eq5Var7 = eq5.j;
        yo5 yo5Var10 = new yo5("MESSAGE", 9, 9, 1, eq5Var7);
        eq5 eq5Var8 = eq5.h;
        yo5 yo5Var11 = new yo5("BYTES", 10, 10, 1, eq5Var8);
        yo5 yo5Var12 = new yo5("UINT32", 11, 11, 1, eq5Var4);
        eq5 eq5Var9 = eq5.i;
        yo5 yo5Var13 = new yo5("ENUM", 12, 12, 1, eq5Var9);
        yo5 yo5Var14 = new yo5("SFIXED32", 13, 13, 1, eq5Var4);
        yo5 yo5Var15 = new yo5("SFIXED64", 14, 14, 1, eq5Var3);
        yo5 yo5Var16 = new yo5("SINT32", 15, 15, 1, eq5Var4);
        yo5 yo5Var17 = new yo5("SINT64", 16, 16, 1, eq5Var3);
        yo5 yo5Var18 = new yo5("GROUP", 17, 17, 1, eq5Var7);
        yo5 yo5Var19 = new yo5("DOUBLE_LIST", 18, 18, 2, eq5Var);
        yo5 yo5Var20 = new yo5("FLOAT_LIST", 19, 19, 2, eq5Var2);
        yo5 yo5Var21 = new yo5("INT64_LIST", 20, 20, 2, eq5Var3);
        yo5 yo5Var22 = new yo5("UINT64_LIST", 21, 21, 2, eq5Var3);
        yo5 yo5Var23 = new yo5("INT32_LIST", 22, 22, 2, eq5Var4);
        yo5 yo5Var24 = new yo5("FIXED64_LIST", 23, 23, 2, eq5Var3);
        yo5 yo5Var25 = new yo5("FIXED32_LIST", 24, 24, 2, eq5Var4);
        yo5 yo5Var26 = new yo5("BOOL_LIST", 25, 25, 2, eq5Var5);
        yo5 yo5Var27 = new yo5("STRING_LIST", 26, 26, 2, eq5Var6);
        yo5 yo5Var28 = new yo5("MESSAGE_LIST", 27, 27, 2, eq5Var7);
        yo5 yo5Var29 = new yo5("BYTES_LIST", 28, 28, 2, eq5Var8);
        yo5 yo5Var30 = new yo5("UINT32_LIST", 29, 29, 2, eq5Var4);
        yo5 yo5Var31 = new yo5("ENUM_LIST", 30, 30, 2, eq5Var9);
        yo5 yo5Var32 = new yo5("SFIXED32_LIST", 31, 31, 2, eq5Var4);
        yo5 yo5Var33 = new yo5("SFIXED64_LIST", 32, 32, 2, eq5Var3);
        yo5 yo5Var34 = new yo5("SINT32_LIST", 33, 33, 2, eq5Var4);
        yo5 yo5Var35 = new yo5("SINT64_LIST", 34, 34, 2, eq5Var3);
        yo5 yo5Var36 = new yo5("DOUBLE_LIST_PACKED", 35, 35, 3, eq5Var);
        b = yo5Var36;
        yo5 yo5Var37 = new yo5("FLOAT_LIST_PACKED", 36, 36, 3, eq5Var2);
        yo5 yo5Var38 = new yo5("INT64_LIST_PACKED", 37, 37, 3, eq5Var3);
        yo5 yo5Var39 = new yo5("UINT64_LIST_PACKED", 38, 38, 3, eq5Var3);
        yo5 yo5Var40 = new yo5("INT32_LIST_PACKED", 39, 39, 3, eq5Var4);
        yo5 yo5Var41 = new yo5("FIXED64_LIST_PACKED", 40, 40, 3, eq5Var3);
        yo5 yo5Var42 = new yo5("FIXED32_LIST_PACKED", 41, 41, 3, eq5Var4);
        yo5 yo5Var43 = new yo5("BOOL_LIST_PACKED", 42, 42, 3, eq5Var5);
        yo5 yo5Var44 = new yo5("UINT32_LIST_PACKED", 43, 43, 3, eq5Var4);
        yo5 yo5Var45 = new yo5("ENUM_LIST_PACKED", 44, 44, 3, eq5Var9);
        yo5 yo5Var46 = new yo5("SFIXED32_LIST_PACKED", 45, 45, 3, eq5Var4);
        yo5 yo5Var47 = new yo5("SFIXED64_LIST_PACKED", 46, 46, 3, eq5Var3);
        yo5 yo5Var48 = new yo5("SINT32_LIST_PACKED", 47, 47, 3, eq5Var4);
        yo5 yo5Var49 = new yo5("SINT64_LIST_PACKED", 48, 48, 3, eq5Var3);
        c = yo5Var49;
        e = new yo5[]{yo5Var, yo5Var2, yo5Var3, yo5Var4, yo5Var5, yo5Var6, yo5Var7, yo5Var8, yo5Var9, yo5Var10, yo5Var11, yo5Var12, yo5Var13, yo5Var14, yo5Var15, yo5Var16, yo5Var17, yo5Var18, yo5Var19, yo5Var20, yo5Var21, yo5Var22, yo5Var23, yo5Var24, yo5Var25, yo5Var26, yo5Var27, yo5Var28, yo5Var29, yo5Var30, yo5Var31, yo5Var32, yo5Var33, yo5Var34, yo5Var35, yo5Var36, yo5Var37, yo5Var38, yo5Var39, yo5Var40, yo5Var41, yo5Var42, yo5Var43, yo5Var44, yo5Var45, yo5Var46, yo5Var47, yo5Var48, yo5Var49, new yo5("GROUP_LIST", 49, 49, 2, eq5Var7), new yo5("MAP", 50, 50, 4, eq5.a)};
        yo5[] yo5VarArrValues = values();
        d = new yo5[yo5VarArrValues.length];
        for (yo5 yo5Var50 : yo5VarArrValues) {
            d[yo5Var50.a] = yo5Var50;
        }
    }

    public yo5(String str, int i, int i2, int i3, eq5 eq5Var) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            eq5Var.getClass();
        }
        if (i3 == 1) {
            eq5 eq5Var2 = eq5.a;
            eq5Var.ordinal();
        }
    }

    public static yo5[] values() {
        return (yo5[]) e.clone();
    }
}
