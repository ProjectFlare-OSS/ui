package defpackage;

import ads_mobile_sdk.f73;
import ads_mobile_sdk.g73;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bk4 extends f73 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk4(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // ads_mobile_sdk.f73
    public final boolean a(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!g73.g) {
                    if (((byte) ((g73.c.e(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) == 0) {
                    }
                } else if (g73.a(obj, j) == 0) {
                }
                break;
            default:
                if (!g73.g) {
                    if (((byte) ((g73.c.e(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) == 0) {
                    }
                } else if (g73.a(obj, j) == 0) {
                }
                break;
        }
        return false;
    }

    @Override // ads_mobile_sdk.f73
    public final byte b(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (g73.g) {
                    return g73.a(obj, j);
                }
                return (byte) ((g73.c.e(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
            default:
                if (g73.g) {
                    return g73.a(obj, j);
                }
                return (byte) ((g73.c.e(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
        }
    }

    @Override // ads_mobile_sdk.f73
    public final double c(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(f(obj, j));
    }

    @Override // ads_mobile_sdk.f73
    public final float d(Object obj, long j) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(e(obj, j));
    }

    @Override // ads_mobile_sdk.f73
    public final void a(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                a(Float.floatToIntBits(f), j, obj);
                break;
            default:
                a(Float.floatToIntBits(f), j, obj);
                break;
        }
    }

    @Override // ads_mobile_sdk.f73
    public final void a(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (g73.g) {
                    g73.a(obj, j, b);
                } else {
                    g73.b(obj, j, b);
                }
                break;
            default:
                if (g73.g) {
                    g73.a(obj, j, b);
                } else {
                    g73.b(obj, j, b);
                }
                break;
        }
    }

    @Override // ads_mobile_sdk.f73
    public final void a(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                a(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                a(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // ads_mobile_sdk.f73
    public final void a(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (g73.g) {
                    g73.a(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    g73.b(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (g73.g) {
                    g73.a(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    g73.b(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }
}
