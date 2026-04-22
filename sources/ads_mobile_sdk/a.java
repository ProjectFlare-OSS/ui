package ads_mobile_sdk;

import android.util.Base64;
import defpackage.dk4;
import defpackage.mk5;
import defpackage.vx4;
import defpackage.wk4;
import defpackage.ws2;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public MessageDigest a;
    public final n33 b;
    public final Object c = new Object();
    public boolean d = false;
    public SecureRandom e;

    public a(n33 n33Var) {
        this.b = n33Var;
    }

    public final byte[] a(byte[] bArr, String str, boolean z) {
        int i = z ? 239 : 255;
        mk5.o(bArr.length <= i);
        ByteBuffer byteBufferPut = ByteBuffer.allocate(i + 1).put((byte) bArr.length);
        if (bArr.length < i) {
            int length = i - bArr.length;
            byte[] bArr2 = new byte[length];
            this.e.nextBytes(bArr2);
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + length);
            System.arraycopy(bArr2, 0, bArrCopyOf, bArr.length, length);
            bArr = bArrCopyOf;
        }
        byte[] bArrArray = byteBufferPut.put(bArr).array();
        if (z) {
            bArrArray = ByteBuffer.allocate(256).put(a(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        for (vx4 vx4Var : new jg0().K2) {
            vx4Var.a(bArrArray, bArr3);
        }
        if (!ws2.a(str)) {
            c cVar = new c(str.length() > 32 ? str.substring(0, 32).getBytes(StandardCharsets.UTF_8) : str.getBytes(StandardCharsets.UTF_8));
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < 256; i4++) {
                i2 = (i2 + 1) & 255;
                byte[] bArr4 = cVar.a;
                byte b = bArr4[i2];
                i3 = (i3 + b) & 255;
                bArr4[i2] = bArr4[i3];
                bArr4[i3] = b;
                bArr3[i4] = (byte) (bArr4[(bArr4[i2] + b) & 255] ^ bArr3[i4]);
            }
        }
        return bArr3;
    }

    public final byte[] a(byte[] bArr) {
        byte[] bArrDigest;
        synchronized (this.c) {
            this.a.reset();
            this.a.update(bArr);
            bArrDigest = this.a.digest();
        }
        return bArrDigest;
    }

    public final String a(ib ibVar, String str) {
        try {
            return Base64.encodeToString(((ec) a(str, ibVar.a()).a()).a(), 11);
        } catch (IllegalArgumentException unused) {
            return this.a(xa.PSN_ENCODE_SIZE_FAIL, str);
        }
    }

    public final wk4 a(String str, byte[] bArr) {
        wk4 wk4VarO = ec.o();
        byte[] bArrA = a(bArr);
        eo eoVarA = go.a(bArrA, 0, bArrA.length);
        wk4VarO.b();
        ec ecVar = (ec) wk4VarO.b;
        ecVar.getClass();
        eoVarA.getClass();
        ecVar.bitField0_ |= 1;
        ecVar.hash_ = eoVarA;
        int length = ((bArr.length - 1) / 255) + 1;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < length; i++) {
            int i2 = i * 255;
            int length2 = i2 + 255;
            if (bArr.length <= length2) {
                length2 = bArr.length;
            }
            arrayList.add(Arrays.copyOfRange(bArr, i2, length2));
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            wk4VarO.e(go.a(a((byte[]) obj, str, false), 0, 256));
        }
        return wk4VarO;
    }

    public final String a(xa xaVar, String str) {
        dk4 dk4VarT = ib.t();
        dk4VarT.e(xaVar.a);
        return Base64.encodeToString(a(((ib) dk4VarT.a()).a(), str, true), 11);
    }

    public final void a() {
        boolean z;
        synchronized (this) {
            z = this.d;
        }
        if (z) {
            return;
        }
        a(new SecureRandom());
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0033: INVOKE (r2 I:ads_mobile_sdk.o23) VIRTUAL call: ads_mobile_sdk.o23.a():void A[Catch: all -> 0x0031, MD:():void (m), TRY_ENTER] (LINE:229), block:B:20:0x0033 */
    public final synchronized void a(SecureRandom secureRandom) {
        o23 o23VarA;
        try {
            n33 n33Var = this.b;
            o23 o23Var = new o23(zg0.EVENT_ID_FALLBACK_INIT_OBFUSCATOR, n33Var.b, n33Var.a);
            try {
                o23Var.b();
                this.e = secureRandom;
                this.a = MessageDigest.getInstance("MD5");
                this.d = true;
            } catch (NoSuchAlgorithmException e) {
                o23Var.a(e);
            } catch (Throwable th) {
                o23Var.a(th);
                throw th;
            }
            o23Var.a();
        } catch (Throwable th2) {
            o23VarA.a();
            throw th2;
        }
    }
}
