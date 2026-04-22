package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f83 extends t60 {
    public static final m23 p = new m23(6);
    public final md4 d;
    public final float e;
    public final float f;
    public final t14 g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final mq0 k;
    public final b83 l;
    public final mq0 m;
    public final b83 n;
    public final boolean o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0253  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f83(java.lang.String r36, float[] r37, defpackage.md4 r38, float[] r39, defpackage.mq0 r40, defpackage.mq0 r41, float r42, float r43, defpackage.t14 r44, int r45) {
        /*
            Method dump skipped, instruction units count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f83.<init>(java.lang.String, float[], md4, float[], mq0, mq0, float, float, t14, int):void");
    }

    @Override // defpackage.t60
    public final float a(int i) {
        return this.f;
    }

    @Override // defpackage.t60
    public final float b(int i) {
        return this.e;
    }

    @Override // defpackage.t60
    public final boolean c() {
        return this.o;
    }

    @Override // defpackage.t60
    public final long d(float f, float f2, float f3) {
        double d = f;
        b83 b83Var = this.n;
        float fE = (float) b83Var.e(d);
        float fE2 = (float) b83Var.e(f2);
        float fE3 = (float) b83Var.e(f3);
        float[] fArr = this.i;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits((fArr[6] * fE3) + ((fArr[3] * fE2) + (fArr[0] * fE)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr[7] * fE3) + (fArr[4] * fE2) + (fArr[1] * fE))));
    }

    @Override // defpackage.t60
    public final float e(float f, float f2, float f3) {
        double d = f;
        b83 b83Var = this.n;
        float fE = (float) b83Var.e(d);
        float fE2 = (float) b83Var.e(f2);
        float fE3 = (float) b83Var.e(f3);
        float[] fArr = this.i;
        return (fArr[8] * fE3) + (fArr[5] * fE2) + (fArr[2] * fE);
    }

    @Override // defpackage.t60
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f83.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        f83 f83Var = (f83) obj;
        if (Float.compare(f83Var.e, this.e) != 0 || Float.compare(f83Var.f, this.f) != 0 || !um1.d(this.d, f83Var.d) || !Arrays.equals(this.h, f83Var.h)) {
            return false;
        }
        t14 t14Var = f83Var.g;
        t14 t14Var2 = this.g;
        if (t14Var2 != null) {
            return um1.d(t14Var2, t14Var);
        }
        if (t14Var == null) {
            return true;
        }
        if (um1.d(this.k, f83Var.k)) {
            return um1.d(this.m, f83Var.m);
        }
        return false;
    }

    @Override // defpackage.t60
    public final long f(float f, float f2, float f3, float f4, t60 t60Var) {
        float[] fArr = this.j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        b83 b83Var = this.l;
        return wx4.a((float) b83Var.e(f5), (float) b83Var.e(f6), (float) b83Var.e(f7), f4, t60Var);
    }

    @Override // defpackage.t60
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        t14 t14Var = this.g;
        int iHashCode2 = iFloatToIntBits2 + (t14Var != null ? t14Var.hashCode() : 0);
        if (t14Var != null) {
            return iHashCode2;
        }
        return this.m.hashCode() + ((this.k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public f83(String str, float[] fArr, md4 md4Var, final t14 t14Var, int i) {
        double d;
        mq0 mq0Var;
        mq0 mq0Var2;
        double d2 = t14Var.a;
        final int i2 = 0;
        final int i3 = 1;
        boolean z = d2 == -3.0d;
        double d3 = t14Var.g;
        double d4 = t14Var.f;
        if (z) {
            d = -3.0d;
            final int i4 = 4;
            mq0Var = new mq0() { // from class: d83
                @Override // defpackage.mq0
                public final double e(double d5) {
                    int i5 = i4;
                    t14 t14Var2 = t14Var;
                    switch (i5) {
                        case 0:
                            float[] fArr2 = u60.a;
                            return u60.a(t14Var2, d5);
                        case 1:
                            float[] fArr3 = u60.a;
                            return u60.c(t14Var2, d5);
                        case 2:
                            double d6 = t14Var2.b;
                            return d5 >= t14Var2.e ? Math.pow((d6 * d5) + t14Var2.c, t14Var2.a) : t14Var2.d * d5;
                        case 3:
                            double d7 = t14Var2.b;
                            double d8 = t14Var2.c;
                            double d9 = t14Var2.d;
                            return d5 >= t14Var2.e ? Math.pow((d7 * d5) + d8, t14Var2.a) + t14Var2.f : (d9 * d5) + t14Var2.g;
                        case 4:
                            float[] fArr4 = u60.a;
                            return u60.b(t14Var2, d5);
                        case 5:
                            float[] fArr5 = u60.a;
                            return u60.d(t14Var2, d5);
                        case 6:
                            double d10 = t14Var2.b;
                            double d11 = t14Var2.c;
                            double d12 = t14Var2.d;
                            return d5 >= t14Var2.e * d12 ? (Math.pow(d5, 1.0d / t14Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = t14Var2.b;
                            double d14 = t14Var2.c;
                            double d15 = t14Var2.d;
                            return d5 >= t14Var2.e * d15 ? (Math.pow(d5 - t14Var2.f, 1.0d / t14Var2.a) - d14) / d13 : (d5 - t14Var2.g) / d15;
                    }
                }
            };
        } else {
            d = -3.0d;
            if (d2 == -2.0d) {
                final int i5 = 5;
                mq0Var = new mq0() { // from class: d83
                    @Override // defpackage.mq0
                    public final double e(double d5) {
                        int i52 = i5;
                        t14 t14Var2 = t14Var;
                        switch (i52) {
                            case 0:
                                float[] fArr2 = u60.a;
                                return u60.a(t14Var2, d5);
                            case 1:
                                float[] fArr3 = u60.a;
                                return u60.c(t14Var2, d5);
                            case 2:
                                double d6 = t14Var2.b;
                                return d5 >= t14Var2.e ? Math.pow((d6 * d5) + t14Var2.c, t14Var2.a) : t14Var2.d * d5;
                            case 3:
                                double d7 = t14Var2.b;
                                double d8 = t14Var2.c;
                                double d9 = t14Var2.d;
                                return d5 >= t14Var2.e ? Math.pow((d7 * d5) + d8, t14Var2.a) + t14Var2.f : (d9 * d5) + t14Var2.g;
                            case 4:
                                float[] fArr4 = u60.a;
                                return u60.b(t14Var2, d5);
                            case 5:
                                float[] fArr5 = u60.a;
                                return u60.d(t14Var2, d5);
                            case 6:
                                double d10 = t14Var2.b;
                                double d11 = t14Var2.c;
                                double d12 = t14Var2.d;
                                return d5 >= t14Var2.e * d12 ? (Math.pow(d5, 1.0d / t14Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = t14Var2.b;
                                double d14 = t14Var2.c;
                                double d15 = t14Var2.d;
                                return d5 >= t14Var2.e * d15 ? (Math.pow(d5 - t14Var2.f, 1.0d / t14Var2.a) - d14) / d13 : (d5 - t14Var2.g) / d15;
                        }
                    }
                };
            } else if (d4 == 0.0d && d3 == 0.0d) {
                final int i6 = 6;
                mq0Var = new mq0() { // from class: d83
                    @Override // defpackage.mq0
                    public final double e(double d5) {
                        int i52 = i6;
                        t14 t14Var2 = t14Var;
                        switch (i52) {
                            case 0:
                                float[] fArr2 = u60.a;
                                return u60.a(t14Var2, d5);
                            case 1:
                                float[] fArr3 = u60.a;
                                return u60.c(t14Var2, d5);
                            case 2:
                                double d6 = t14Var2.b;
                                return d5 >= t14Var2.e ? Math.pow((d6 * d5) + t14Var2.c, t14Var2.a) : t14Var2.d * d5;
                            case 3:
                                double d7 = t14Var2.b;
                                double d8 = t14Var2.c;
                                double d9 = t14Var2.d;
                                return d5 >= t14Var2.e ? Math.pow((d7 * d5) + d8, t14Var2.a) + t14Var2.f : (d9 * d5) + t14Var2.g;
                            case 4:
                                float[] fArr4 = u60.a;
                                return u60.b(t14Var2, d5);
                            case 5:
                                float[] fArr5 = u60.a;
                                return u60.d(t14Var2, d5);
                            case 6:
                                double d10 = t14Var2.b;
                                double d11 = t14Var2.c;
                                double d12 = t14Var2.d;
                                return d5 >= t14Var2.e * d12 ? (Math.pow(d5, 1.0d / t14Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = t14Var2.b;
                                double d14 = t14Var2.c;
                                double d15 = t14Var2.d;
                                return d5 >= t14Var2.e * d15 ? (Math.pow(d5 - t14Var2.f, 1.0d / t14Var2.a) - d14) / d13 : (d5 - t14Var2.g) / d15;
                        }
                    }
                };
            } else {
                final int i7 = 7;
                mq0Var = new mq0() { // from class: d83
                    @Override // defpackage.mq0
                    public final double e(double d5) {
                        int i52 = i7;
                        t14 t14Var2 = t14Var;
                        switch (i52) {
                            case 0:
                                float[] fArr2 = u60.a;
                                return u60.a(t14Var2, d5);
                            case 1:
                                float[] fArr3 = u60.a;
                                return u60.c(t14Var2, d5);
                            case 2:
                                double d6 = t14Var2.b;
                                return d5 >= t14Var2.e ? Math.pow((d6 * d5) + t14Var2.c, t14Var2.a) : t14Var2.d * d5;
                            case 3:
                                double d7 = t14Var2.b;
                                double d8 = t14Var2.c;
                                double d9 = t14Var2.d;
                                return d5 >= t14Var2.e ? Math.pow((d7 * d5) + d8, t14Var2.a) + t14Var2.f : (d9 * d5) + t14Var2.g;
                            case 4:
                                float[] fArr4 = u60.a;
                                return u60.b(t14Var2, d5);
                            case 5:
                                float[] fArr5 = u60.a;
                                return u60.d(t14Var2, d5);
                            case 6:
                                double d10 = t14Var2.b;
                                double d11 = t14Var2.c;
                                double d12 = t14Var2.d;
                                return d5 >= t14Var2.e * d12 ? (Math.pow(d5, 1.0d / t14Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = t14Var2.b;
                                double d14 = t14Var2.c;
                                double d15 = t14Var2.d;
                                return d5 >= t14Var2.e * d15 ? (Math.pow(d5 - t14Var2.f, 1.0d / t14Var2.a) - d14) / d13 : (d5 - t14Var2.g) / d15;
                        }
                    }
                };
            }
        }
        if (d2 == d) {
            mq0Var2 = new mq0() { // from class: d83
                @Override // defpackage.mq0
                public final double e(double d5) {
                    int i52 = i2;
                    t14 t14Var2 = t14Var;
                    switch (i52) {
                        case 0:
                            float[] fArr2 = u60.a;
                            return u60.a(t14Var2, d5);
                        case 1:
                            float[] fArr3 = u60.a;
                            return u60.c(t14Var2, d5);
                        case 2:
                            double d6 = t14Var2.b;
                            return d5 >= t14Var2.e ? Math.pow((d6 * d5) + t14Var2.c, t14Var2.a) : t14Var2.d * d5;
                        case 3:
                            double d7 = t14Var2.b;
                            double d8 = t14Var2.c;
                            double d9 = t14Var2.d;
                            return d5 >= t14Var2.e ? Math.pow((d7 * d5) + d8, t14Var2.a) + t14Var2.f : (d9 * d5) + t14Var2.g;
                        case 4:
                            float[] fArr4 = u60.a;
                            return u60.b(t14Var2, d5);
                        case 5:
                            float[] fArr5 = u60.a;
                            return u60.d(t14Var2, d5);
                        case 6:
                            double d10 = t14Var2.b;
                            double d11 = t14Var2.c;
                            double d12 = t14Var2.d;
                            return d5 >= t14Var2.e * d12 ? (Math.pow(d5, 1.0d / t14Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = t14Var2.b;
                            double d14 = t14Var2.c;
                            double d15 = t14Var2.d;
                            return d5 >= t14Var2.e * d15 ? (Math.pow(d5 - t14Var2.f, 1.0d / t14Var2.a) - d14) / d13 : (d5 - t14Var2.g) / d15;
                    }
                }
            };
        } else if (d2 == -2.0d) {
            mq0Var2 = new mq0() { // from class: d83
                @Override // defpackage.mq0
                public final double e(double d5) {
                    int i52 = i3;
                    t14 t14Var2 = t14Var;
                    switch (i52) {
                        case 0:
                            float[] fArr2 = u60.a;
                            return u60.a(t14Var2, d5);
                        case 1:
                            float[] fArr3 = u60.a;
                            return u60.c(t14Var2, d5);
                        case 2:
                            double d6 = t14Var2.b;
                            return d5 >= t14Var2.e ? Math.pow((d6 * d5) + t14Var2.c, t14Var2.a) : t14Var2.d * d5;
                        case 3:
                            double d7 = t14Var2.b;
                            double d8 = t14Var2.c;
                            double d9 = t14Var2.d;
                            return d5 >= t14Var2.e ? Math.pow((d7 * d5) + d8, t14Var2.a) + t14Var2.f : (d9 * d5) + t14Var2.g;
                        case 4:
                            float[] fArr4 = u60.a;
                            return u60.b(t14Var2, d5);
                        case 5:
                            float[] fArr5 = u60.a;
                            return u60.d(t14Var2, d5);
                        case 6:
                            double d10 = t14Var2.b;
                            double d11 = t14Var2.c;
                            double d12 = t14Var2.d;
                            return d5 >= t14Var2.e * d12 ? (Math.pow(d5, 1.0d / t14Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = t14Var2.b;
                            double d14 = t14Var2.c;
                            double d15 = t14Var2.d;
                            return d5 >= t14Var2.e * d15 ? (Math.pow(d5 - t14Var2.f, 1.0d / t14Var2.a) - d14) / d13 : (d5 - t14Var2.g) / d15;
                    }
                }
            };
        } else if (d4 == 0.0d && d3 == 0.0d) {
            final int i8 = 2;
            mq0Var2 = new mq0() { // from class: d83
                @Override // defpackage.mq0
                public final double e(double d5) {
                    int i52 = i8;
                    t14 t14Var2 = t14Var;
                    switch (i52) {
                        case 0:
                            float[] fArr2 = u60.a;
                            return u60.a(t14Var2, d5);
                        case 1:
                            float[] fArr3 = u60.a;
                            return u60.c(t14Var2, d5);
                        case 2:
                            double d6 = t14Var2.b;
                            return d5 >= t14Var2.e ? Math.pow((d6 * d5) + t14Var2.c, t14Var2.a) : t14Var2.d * d5;
                        case 3:
                            double d7 = t14Var2.b;
                            double d8 = t14Var2.c;
                            double d9 = t14Var2.d;
                            return d5 >= t14Var2.e ? Math.pow((d7 * d5) + d8, t14Var2.a) + t14Var2.f : (d9 * d5) + t14Var2.g;
                        case 4:
                            float[] fArr4 = u60.a;
                            return u60.b(t14Var2, d5);
                        case 5:
                            float[] fArr5 = u60.a;
                            return u60.d(t14Var2, d5);
                        case 6:
                            double d10 = t14Var2.b;
                            double d11 = t14Var2.c;
                            double d12 = t14Var2.d;
                            return d5 >= t14Var2.e * d12 ? (Math.pow(d5, 1.0d / t14Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = t14Var2.b;
                            double d14 = t14Var2.c;
                            double d15 = t14Var2.d;
                            return d5 >= t14Var2.e * d15 ? (Math.pow(d5 - t14Var2.f, 1.0d / t14Var2.a) - d14) / d13 : (d5 - t14Var2.g) / d15;
                    }
                }
            };
        } else {
            final int i9 = 3;
            mq0Var2 = new mq0() { // from class: d83
                @Override // defpackage.mq0
                public final double e(double d5) {
                    int i52 = i9;
                    t14 t14Var2 = t14Var;
                    switch (i52) {
                        case 0:
                            float[] fArr2 = u60.a;
                            return u60.a(t14Var2, d5);
                        case 1:
                            float[] fArr3 = u60.a;
                            return u60.c(t14Var2, d5);
                        case 2:
                            double d6 = t14Var2.b;
                            return d5 >= t14Var2.e ? Math.pow((d6 * d5) + t14Var2.c, t14Var2.a) : t14Var2.d * d5;
                        case 3:
                            double d7 = t14Var2.b;
                            double d8 = t14Var2.c;
                            double d9 = t14Var2.d;
                            return d5 >= t14Var2.e ? Math.pow((d7 * d5) + d8, t14Var2.a) + t14Var2.f : (d9 * d5) + t14Var2.g;
                        case 4:
                            float[] fArr4 = u60.a;
                            return u60.b(t14Var2, d5);
                        case 5:
                            float[] fArr5 = u60.a;
                            return u60.d(t14Var2, d5);
                        case 6:
                            double d10 = t14Var2.b;
                            double d11 = t14Var2.c;
                            double d12 = t14Var2.d;
                            return d5 >= t14Var2.e * d12 ? (Math.pow(d5, 1.0d / t14Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = t14Var2.b;
                            double d14 = t14Var2.c;
                            double d15 = t14Var2.d;
                            return d5 >= t14Var2.e * d15 ? (Math.pow(d5 - t14Var2.f, 1.0d / t14Var2.a) - d14) / d13 : (d5 - t14Var2.g) / d15;
                    }
                }
            };
        }
        this(str, fArr, md4Var, null, mq0Var, mq0Var2, 0.0f, 1.0f, t14Var, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f83(String str, float[] fArr, md4 md4Var, final double d, float f, float f2, int i) {
        mq0 mq0Var;
        mq0 mq0Var2 = p;
        if (d == 1.0d) {
            mq0Var = mq0Var2;
        } else {
            final int i2 = 0;
            mq0Var = new mq0() { // from class: c83
                @Override // defpackage.mq0
                public final double e(double d2) {
                    switch (i2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        if (d != 1.0d) {
            final int i3 = 1;
            mq0Var2 = new mq0() { // from class: c83
                @Override // defpackage.mq0
                public final double e(double d2) {
                    switch (i3) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        mq0 mq0Var3 = mq0Var2;
        this(str, fArr, md4Var, null, mq0Var, mq0Var3, f, f2, new t14(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
