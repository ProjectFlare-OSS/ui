package ads_mobile_sdk;

import defpackage.k85;
import defpackage.o43;
import defpackage.vv4;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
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
public final class ur {
    public static final vv4 b;
    public static final ur c;
    public static final ur d;
    public static final ur e;
    public static final ur f;
    public static final ur g;
    public static final ur h;
    public static final ur i;
    public static final /* synthetic */ ur[] j;
    public final defpackage.qj1 a;

    static {
        o43 o43VarS = defpackage.qj1.s(10, 9);
        o43VarS.getClass();
        ur urVar = new ur("TOP_LEFT", 0, o43VarS);
        c = urVar;
        o43 o43VarS2 = defpackage.qj1.s(10, 14);
        o43VarS2.getClass();
        ur urVar2 = new ur("TOP_CENTER", 1, o43VarS2);
        d = urVar2;
        o43 o43VarS3 = defpackage.qj1.s(10, 11);
        o43VarS3.getClass();
        ur urVar3 = new ur("TOP_RIGHT", 2, o43VarS3);
        e = urVar3;
        Object[] objArr = {13};
        k85.d(1, objArr);
        o43 o43VarP = defpackage.qj1.p(1, objArr);
        o43VarP.getClass();
        ur urVar4 = new ur("CENTER", 3, o43VarP);
        f = urVar4;
        o43 o43VarS4 = defpackage.qj1.s(12, 9);
        o43VarS4.getClass();
        ur urVar5 = new ur("BOTTOM_LEFT", 4, o43VarS4);
        g = urVar5;
        o43 o43VarS5 = defpackage.qj1.s(12, 14);
        o43VarS5.getClass();
        ur urVar6 = new ur("BOTTOM_CENTER", 5, o43VarS5);
        h = urVar6;
        o43 o43VarS6 = defpackage.qj1.s(12, 11);
        o43VarS6.getClass();
        ur urVar7 = new ur("BOTTOM_RIGHT", 6, o43VarS6);
        i = urVar7;
        j = new ur[]{urVar, urVar2, urVar3, urVar4, urVar5, urVar6, urVar7};
        b = new vv4();
    }

    public ur(String str, int i2, defpackage.qj1 qj1Var) {
        this.a = qj1Var;
    }

    public static ur[] values() {
        return (ur[]) j.clone();
    }
}
