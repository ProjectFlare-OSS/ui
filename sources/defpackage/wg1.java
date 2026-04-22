package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wg1 implements Closeable {
    public static final Logger d;
    public final px a;
    public final vg1 b;
    public final zf1 c;

    static {
        Logger logger = Logger.getLogger(jg1.class.getName());
        logger.getClass();
        d = logger;
    }

    public wg1(m13 m13Var) {
        m13Var.getClass();
        this.a = m13Var;
        vg1 vg1Var = new vg1(m13Var);
        this.b = vg1Var;
        this.c = new zf1(vg1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x022e, code lost:
    
        defpackage.zz0.j(defpackage.pk4.k(r13, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0237, code lost:
    
        return r17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(boolean r23, defpackage.og1 r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg1.b(boolean, og1):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0109, code lost:
    
        if (r7 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010b, code lost:
    
        r9.i(defpackage.k74.b, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(defpackage.og1 r18, int r19, int r20, int r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg1.c(og1, int, int, int):void");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    public final List d(int i, int i2, int i3, int i4) throws IOException {
        vg1 vg1Var = this.b;
        vg1Var.e = i;
        vg1Var.b = i;
        vg1Var.f = i2;
        vg1Var.c = i3;
        vg1Var.d = i4;
        zf1 zf1Var = this.c;
        m13 m13Var = zf1Var.c;
        ArrayList arrayList = zf1Var.b;
        while (!m13Var.b()) {
            byte b = m13Var.readByte();
            byte[] bArr = k74.a;
            int i5 = b & 255;
            if (i5 == 128) {
                zz0.j("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iE = zf1Var.e(i5, 127);
                int i6 = iE - 1;
                if (i6 >= 0) {
                    be1[] be1VarArr = bg1.a;
                    if (i6 <= be1VarArr.length - 1) {
                        arrayList.add(be1VarArr[i6]);
                    }
                }
                int length = zf1Var.e + 1 + (i6 - bg1.a.length);
                if (length >= 0) {
                    be1[] be1VarArr2 = zf1Var.d;
                    if (length < be1VarArr2.length) {
                        be1 be1Var = be1VarArr2[length];
                        be1Var.getClass();
                        arrayList.add(be1Var);
                    }
                }
                zz0.j(pk4.k(iE, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                be1[] be1VarArr3 = bg1.a;
                ly lyVarD = zf1Var.d();
                bg1.a(lyVarD);
                zf1Var.c(new be1(lyVarD, zf1Var.d()));
            } else if ((b & 64) == 64) {
                zf1Var.c(new be1(zf1Var.b(zf1Var.e(i5, 63) - 1), zf1Var.d()));
            } else if ((b & 32) == 32) {
                int iE2 = zf1Var.e(i5, 31);
                zf1Var.a = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + zf1Var.a);
                }
                int i7 = zf1Var.g;
                if (iE2 < i7) {
                    if (iE2 == 0) {
                        be1[] be1VarArr4 = zf1Var.d;
                        bm.d0(be1VarArr4, 0, be1VarArr4.length);
                        zf1Var.e = zf1Var.d.length - 1;
                        zf1Var.f = 0;
                        zf1Var.g = 0;
                    } else {
                        zf1Var.a(i7 - iE2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                be1[] be1VarArr5 = bg1.a;
                ly lyVarD2 = zf1Var.d();
                bg1.a(lyVarD2);
                arrayList.add(new be1(lyVarD2, zf1Var.d()));
            } else {
                arrayList.add(new be1(zf1Var.b(zf1Var.e(i5, 15) - 1), zf1Var.d()));
            }
        }
        List listE0 = l50.e0(arrayList);
        arrayList.clear();
        return listE0;
    }

    public final void e(og1 og1Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            zz0.j("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        int i5 = 1;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte b = this.a.readByte();
            byte[] bArr = k74.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            px pxVar = this.a;
            pxVar.readInt();
            pxVar.readByte();
            byte[] bArr2 = k74.a;
            i -= 5;
        }
        List listD = d(ow.z(i, i2, i4), i4, i2, i3);
        tg1 tg1Var = og1Var.b;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            tg1Var.i.c(new qg1(tg1Var.c + '[' + i3 + "] onHeaders", tg1Var, i3, listD, z2), 0L);
            return;
        }
        synchronized (tg1Var) {
            ah1 ah1VarC = tg1Var.c(i3);
            if (ah1VarC != null) {
                ah1VarC.i(k74.t(listD), z2);
                return;
            }
            if (tg1Var.f) {
                return;
            }
            if (i3 <= tg1Var.d) {
                return;
            }
            if (i3 % 2 == tg1Var.e % 2) {
                return;
            }
            ah1 ah1Var = new ah1(i3, tg1Var, false, z2, k74.t(listD));
            tg1Var.d = i3;
            tg1Var.b.put(Integer.valueOf(i3), ah1Var);
            tg1Var.g.e().c(new mg1(tg1Var.c + '[' + i3 + "] onStream", tg1Var, ah1Var, i5), 0L);
        }
    }

    public final void h(og1 og1Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            zz0.j("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.a.readByte();
            byte[] bArr = k74.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int i5 = this.a.readInt() & Integer.MAX_VALUE;
        List listD = d(ow.z(i - 4, i2, i4), i4, i2, i3);
        tg1 tg1Var = og1Var.b;
        synchronized (tg1Var) {
            if (tg1Var.y.contains(Integer.valueOf(i5))) {
                tg1Var.p(i5, 2);
                return;
            }
            tg1Var.y.add(Integer.valueOf(i5));
            tg1Var.i.c(new qg1(tg1Var.c + '[' + i5 + "] onRequest", tg1Var, i5, listD), 0L);
        }
    }
}
