package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zj5 extends uz4 implements IInterface {
    public final int b;

    public zj5(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 4);
        n95.e(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] J(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            xw.i(e);
            return null;
        }
    }

    @Override // defpackage.uz4
    public final boolean G(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            wh1 wh1VarI = I();
            parcel2.writeNoException();
            x65.b(parcel2, wh1VarI);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.b);
        return true;
    }

    public abstract byte[] H();

    public final wh1 I() {
        return new zg2(H());
    }

    public final boolean equals(Object obj) {
        wh1 wh1VarI;
        if (obj instanceof zj5) {
            try {
                zj5 zj5Var = (zj5) obj;
                if (zj5Var.b == this.b && (wh1VarI = zj5Var.I()) != null) {
                    return Arrays.equals(H(), (byte[]) zg2.I(wh1VarI));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }
}
