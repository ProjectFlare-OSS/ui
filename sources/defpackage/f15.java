package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f15 implements Runnable {
    public static final ve c = new ve("RevokeAccessOperation", new String[0]);
    public final String a;
    public final or3 b;

    public f15(String str) {
        n95.g(str);
        this.a = str;
        this.b = new or3(null, 0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ve veVar = c;
        Status status = Status.l;
        try {
            String str = this.a;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 50);
            sb.append("https://accounts.google.com/o/oauth2/revoke?token=");
            sb.append(str);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(sb.toString()).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.j;
            } else {
                Log.e((String) veVar.c, ((String) veVar.d).concat("Unable to revoke access!"));
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(responseCode).length() + 15);
            sb2.append("Response Code: ");
            sb2.append(responseCode);
            veVar.d(sb2.toString(), new Object[0]);
        } catch (IOException e) {
            Log.e((String) veVar.c, ((String) veVar.d).concat("IOException when revoking access: ".concat(String.valueOf(e.toString()))));
        } catch (Exception e2) {
            Log.e((String) veVar.c, ((String) veVar.d).concat("Exception when revoking access: ".concat(String.valueOf(e2.toString()))));
        }
        this.b.Y(status);
    }
}
