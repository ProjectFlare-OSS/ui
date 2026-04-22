package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u60 {
    public static final float[] a;
    public static final float[] b;
    public static final t14 c;
    public static final t14 d;
    public static final f83 e;
    public static final f83 f;
    public static final uh2 g;
    public static final t60[] h;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        t14 t14Var = new t14(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        t14 t14Var2 = new t14(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        t14 t14Var3 = new t14(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        c = t14Var3;
        t14 t14Var4 = new t14(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        d = t14Var4;
        md4 md4Var = rd.j;
        f83 f83Var = new f83("sRGB IEC61966-2.1", fArr, md4Var, t14Var, 0);
        e = f83Var;
        f83 f83Var2 = new f83("sRGB IEC61966-2.1 (Linear)", fArr, md4Var, 1.0d, 0.0f, 1.0f, 1);
        f83 f83Var3 = new f83("scRGB-nl IEC 61966-2-2:2003", fArr, md4Var, null, new xw(15), new xw(16), -0.799f, 2.399f, t14Var, 2);
        f83 f83Var4 = new f83("scRGB IEC 61966-2-2:2003", fArr, md4Var, 1.0d, -0.5f, 7.499f, 3);
        f83 f83Var5 = new f83("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, md4Var, new t14(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f83 f83Var6 = new f83("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, md4Var, new t14(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f83 f83Var7 = new f83("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new md4(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f83 f83Var8 = new f83("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, md4Var, t14Var, 7);
        double d2 = 0.2222222222222222d;
        double d3 = 0.081d;
        double d4 = 2.2222222222222223d;
        double d5 = 0.9099181073703367d;
        double d6 = 0.09008189262966333d;
        f83 f83Var9 = new f83("NTSC (1953)", fArr2, rd.g, new t14(d4, d5, d6, d2, d3), 8);
        f83 f83Var10 = new f83("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, md4Var, new t14(d4, d5, d6, d2, d3), 9);
        f83 f83Var11 = new f83("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, md4Var, 2.2d, 0.0f, 1.0f, 10);
        f83 f83Var12 = new f83("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, rd.h, new t14(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        md4 md4Var2 = rd.i;
        f83 f83Var13 = new f83("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, md4Var2, 1.0d, -65504.0f, 65504.0f, 12);
        f83 f83Var14 = new f83("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, md4Var2, 1.0d, -65504.0f, 65504.0f, 13);
        lt1 lt1Var = new lt1(14, 1, 12884901889L, "Generic XYZ");
        lt1 lt1Var2 = new lt1(15, 0, 12884901890L, "Generic L*a*b*");
        f83 f83Var15 = new f83("None", fArr, md4Var, t14Var2, 16);
        f = f83Var15;
        f83 f83Var16 = new f83("Hybrid Log Gamma encoding", fArr3, md4Var, null, new xw(17), new xw(18), 0.0f, 1.0f, t14Var3, 17);
        f83 f83Var17 = new f83("Perceptual Quantizer encoding", fArr3, md4Var, null, new xw(19), new xw(20), 0.0f, 1.0f, t14Var4, 18);
        uh2 uh2Var = new uh2(19, 12884901890L, "Oklab");
        g = uh2Var;
        h = new t60[]{f83Var, f83Var2, f83Var3, f83Var4, f83Var5, f83Var6, f83Var7, f83Var8, f83Var9, f83Var10, f83Var11, f83Var12, f83Var13, f83Var14, lt1Var, lt1Var2, f83Var15, f83Var16, f83Var17, uh2Var};
    }

    public static double a(t14 t14Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = t14Var.b;
        double d6 = t14Var.c;
        double d7 = t14Var.d;
        double d8 = t14Var.e;
        double d9 = t14Var.f;
        double d10 = d5 * d4;
        return (t14Var.g + 1.0d) * d3 * (d10 <= 1.0d ? Math.pow(d10, d6) : Math.exp((d4 - d9) * d7) + d8);
    }

    public static double b(t14 t14Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = 1.0d / t14Var.b;
        double d5 = 1.0d / t14Var.c;
        double d6 = 1.0d / t14Var.d;
        double d7 = t14Var.e;
        double d8 = t14Var.f;
        double d9 = (d2 * d3) / (t14Var.g + 1.0d);
        return d3 * (d9 <= 1.0d ? Math.pow(d9, d5) * d4 : (Math.log(d9 - d7) * d6) + d8);
    }

    public static double c(t14 t14Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = t14Var.b;
        double d6 = t14Var.d;
        double dPow = (Math.pow(d4, d6) * t14Var.c) + d5;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d4, d6) * t14Var.f) + t14Var.e), t14Var.g) * d3;
    }

    public static double d(t14 t14Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = -t14Var.b;
        double d6 = t14Var.e;
        double d7 = 1.0d / t14Var.g;
        return Math.pow(Math.max((Math.pow(d4, d7) * d6) + d5, 0.0d) / ((Math.pow(d4, d7) * (-t14Var.f)) + t14Var.c), 1.0d / t14Var.d) * d3;
    }
}
