package defpackage;

import android.bluetooth.BluetoothUuid;
import android.os.ParcelUuid;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pu {
    public static final ParcelUuid I;
    public static final ParcelUuid J;
    public ParcelUuid a;
    public ParcelUuid b;
    public ParcelUuid c;
    public ParcelUuid d;
    public ParcelUuid e;
    public ParcelUuid f;
    public ParcelUuid g;
    public ParcelUuid h;
    public ParcelUuid i;
    public ParcelUuid j;
    public ParcelUuid k;
    public ParcelUuid l;
    public ParcelUuid m;
    public ParcelUuid n;
    public ParcelUuid o;
    public ParcelUuid p;
    public ParcelUuid q;
    public ParcelUuid r;
    public static final ParcelUuid s = ParcelUuid.fromString("00001108-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid t = ParcelUuid.fromString("0000110A-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid u = ParcelUuid.fromString("0000110B-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid v = ParcelUuid.fromString("0000111F-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid w = ParcelUuid.fromString("00001112-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid x = ParcelUuid.fromString("0000111E-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid y = ParcelUuid.fromString("00001133-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid z = ParcelUuid.fromString("00001134-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid A = ParcelUuid.fromString("00001132-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid B = ParcelUuid.fromString("00001105-0000-1000-8000-00805f9b34fb");
    public static final ParcelUuid C = ParcelUuid.fromString("0000FDF0-0000-1000-8000-00805f9b34fb");
    public static final ParcelUuid D = ParcelUuid.fromString("0000112D-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid E = ParcelUuid.fromString("00001124-0000-1000-8000-00805f9b34fb");
    public static final ParcelUuid F = ParcelUuid.fromString("00001812-0000-1000-8000-00805f9b34fb");
    public static final ParcelUuid G = ParcelUuid.fromString("00001116-0000-1000-8000-00805F9B34FB");
    public static final ParcelUuid H = ParcelUuid.fromString("0000112e-0000-1000-8000-00805F9B34FB");

    static {
        ParcelUuid.fromString("0000112f-0000-1000-8000-00805F9B34FB");
        I = ParcelUuid.fromString("00001115-0000-1000-8000-00805F9B34FB");
        J = ParcelUuid.fromString("0000110D-0000-1000-8000-00805F9B34FB");
    }

    public final ParcelUuid a() {
        ParcelUuid parcelUuid;
        if (this.r == null) {
            try {
                parcelUuid = BluetoothUuid.ADV_AUDIO_DIST;
            } catch (NoSuchFieldError unused) {
                parcelUuid = J;
            }
            this.r = parcelUuid;
        }
        return this.r;
    }

    public final ParcelUuid b() {
        ParcelUuid parcelUuid;
        if (this.c == null) {
            try {
                parcelUuid = BluetoothUuid.A2DP_SINK;
            } catch (NoSuchFieldError unused) {
                parcelUuid = u;
            }
            this.c = parcelUuid;
        }
        return this.c;
    }

    public final ParcelUuid c() {
        ParcelUuid parcelUuid;
        if (this.b == null) {
            try {
                parcelUuid = BluetoothUuid.A2DP_SOURCE;
            } catch (NoSuchFieldError unused) {
                parcelUuid = t;
            }
            this.b = parcelUuid;
        }
        return this.b;
    }

    public final ParcelUuid d() {
        ParcelUuid parcelUuid;
        if (this.a == null) {
            try {
                parcelUuid = BluetoothUuid.HSP;
            } catch (NoSuchFieldError unused) {
                parcelUuid = s;
            }
            this.a = parcelUuid;
        }
        return this.a;
    }

    public final ParcelUuid e() {
        ParcelUuid parcelUuid;
        if (this.e == null) {
            try {
                parcelUuid = BluetoothUuid.HSP_AG;
            } catch (NoSuchFieldError unused) {
                parcelUuid = w;
            }
            this.e = parcelUuid;
        }
        return this.e;
    }

    public final ParcelUuid f() {
        ParcelUuid parcelUuid;
        if (this.f == null) {
            try {
                parcelUuid = BluetoothUuid.HFP;
            } catch (NoSuchFieldError unused) {
                parcelUuid = x;
            }
            this.f = parcelUuid;
        }
        return this.f;
    }

    public final ParcelUuid g() {
        ParcelUuid parcelUuid;
        if (this.d == null) {
            try {
                parcelUuid = BluetoothUuid.HFP_AG;
            } catch (NoSuchFieldError unused) {
                parcelUuid = v;
            }
            this.d = parcelUuid;
        }
        return this.d;
    }

    public final ParcelUuid h() {
        ParcelUuid parcelUuid;
        if (this.k == null) {
            try {
                parcelUuid = BluetoothUuid.HEARING_AID;
            } catch (NoSuchFieldError unused) {
                parcelUuid = C;
            }
            this.k = parcelUuid;
        }
        return this.k;
    }

    public final ParcelUuid i() {
        ParcelUuid parcelUuid;
        if (this.m == null) {
            try {
                parcelUuid = BluetoothUuid.HID;
            } catch (NoSuchFieldError unused) {
                parcelUuid = E;
            }
            this.m = parcelUuid;
        }
        return this.m;
    }

    public final ParcelUuid j() {
        ParcelUuid parcelUuid;
        if (this.n == null) {
            try {
                parcelUuid = BluetoothUuid.HOGP;
            } catch (NoSuchFieldError unused) {
                parcelUuid = F;
            }
            this.n = parcelUuid;
        }
        return this.n;
    }

    public final ParcelUuid k() {
        ParcelUuid parcelUuid;
        if (this.h == null) {
            try {
                parcelUuid = BluetoothUuid.MAP;
            } catch (NoSuchFieldError unused) {
                parcelUuid = z;
            }
            this.h = parcelUuid;
        }
        return this.h;
    }

    public final ParcelUuid l() {
        ParcelUuid parcelUuid;
        if (this.i == null) {
            try {
                parcelUuid = BluetoothUuid.MAS;
            } catch (NoSuchFieldError unused) {
                parcelUuid = A;
            }
            this.i = parcelUuid;
        }
        return this.i;
    }

    public final ParcelUuid m() {
        ParcelUuid parcelUuid;
        if (this.g == null) {
            try {
                parcelUuid = BluetoothUuid.MNS;
            } catch (NoSuchFieldError unused) {
                parcelUuid = y;
            }
            this.g = parcelUuid;
        }
        return this.g;
    }

    public final ParcelUuid n() {
        ParcelUuid parcelUuid;
        if (this.o == null) {
            try {
                parcelUuid = BluetoothUuid.NAP;
            } catch (NoSuchFieldError unused) {
                parcelUuid = G;
            }
            this.o = parcelUuid;
        }
        return this.o;
    }

    public final ParcelUuid o() {
        ParcelUuid parcelUuid;
        if (this.j == null) {
            try {
                parcelUuid = BluetoothUuid.OBEX_OBJECT_PUSH;
            } catch (NoSuchFieldError unused) {
                parcelUuid = B;
            }
            this.j = parcelUuid;
        }
        return this.j;
    }

    public final ParcelUuid p() {
        ParcelUuid parcelUuid;
        if (this.q == null) {
            try {
                parcelUuid = BluetoothUuid.PANU;
            } catch (NoSuchFieldError unused) {
                parcelUuid = I;
            }
            this.q = parcelUuid;
        }
        return this.q;
    }

    public final ParcelUuid q() {
        ParcelUuid parcelUuid;
        if (this.p == null) {
            try {
                parcelUuid = BluetoothUuid.PBAP_PCE;
            } catch (NoSuchFieldError unused) {
                parcelUuid = H;
            }
            this.p = parcelUuid;
        }
        return this.p;
    }

    public final ParcelUuid r() {
        ParcelUuid parcelUuid;
        if (this.l == null) {
            try {
                parcelUuid = BluetoothUuid.SAP;
            } catch (NoSuchFieldError unused) {
                parcelUuid = D;
            }
            this.l = parcelUuid;
        }
        return this.l;
    }
}
