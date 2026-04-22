package ads_mobile_sdk;

import defpackage.ql3;
import defpackage.z34;
import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i92 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public defpackage.cz2 b = null;
    public defpackage.cz2 c = null;

    public final void a() throws GeneralSecurityException {
        if (this.a.getAndSet(true)) {
            return;
        }
        try {
            ql3.a();
            this.b = (defpackage.cz2) defpackage.jw.x(new String(z34.d("eyJwcmltYXJ5S2V5SWQiOjMzMTUxOTk4MTksImtleSI6W3sia2V5RGF0YSI6eyJ0eXBlVXJsIjoidHlwZS5nb29nbGVhcGlzLmNvbS9nb29nbGUuY3J5cHRvLnRpbmsuRWNkc2FQdWJsaWNLZXkiLCJ2YWx1ZSI6IkVnWUlBeEFDR0FFYUlRQVNoRGZwOUM5QjcrMU1nMmJQbHJ5WExPOHVScDd6YWZJMldSYURmR1ZqVmlJaEFJNFZzTmVrcCs0bVY0d2toZlhVb3pQZWs5TjgxcUdIK2plNnhjOFpoQkhQIiwia2V5TWF0ZXJpYWxUeXBlIjoiQVNZTU1FVFJJQ19QVUJMSUMifSwic3RhdHVzIjoiRU5BQkxFRCIsImtleUlkIjozMzE1MTk5ODE5LCJvdXRwdXRQcmVmaXhUeXBlIjoiVElOSyJ9XX0=", false))).t();
            this.c = (defpackage.cz2) defpackage.jw.x(new String(z34.d("eyJwcmltYXJ5S2V5SWQiOjMwODI3ODA4ODgsImtleSI6W3sia2V5RGF0YSI6eyJ0eXBlVXJsIjoidHlwZS5nb29nbGVhcGlzLmNvbS9nb29nbGUuY3J5cHRvLnRpbmsuRWNkc2FQdWJsaWNLZXkiLCJ2YWx1ZSI6IkVnWUlBeEFDR0FFYUlRQkEyWW5HaWFpc3pEcGtJcWpjalorUTJ2alFUUldQZjhFcTlkZVlhNFpKa3lJaEFCQWFESTd6QWJkQXVpQmlnOWdHSkJ1VTUzSGg5Z0RCa0t2amswS2tabDhjIiwia2V5TWF0ZXJpYWxUeXBlIjoiQVNZTU1FVFJJQ19QVUJMSUMifSwic3RhdHVzIjoiRU5BQkxFRCIsImtleUlkIjozMDgyNzgwODg4LCJvdXRwdXRQcmVmaXhUeXBlIjoiVElOSyJ9XX0=", false))).t();
        } catch (Exception e) {
            throw new GeneralSecurityException("Failed to verify program", e);
        }
    }

    public final boolean a(s5 s5Var) {
        byte[] bArrC = s5Var.p().q().q().c();
        byte[] bArrC2 = s5Var.p().p().c();
        try {
            a();
            defpackage.cz2 cz2Var = this.b;
            if (cz2Var != null) {
                cz2Var.a(bArrC, bArrC2);
                return true;
            }
            throw new GeneralSecurityException();
        } catch (GeneralSecurityException unused) {
            try {
                defpackage.cz2 cz2Var2 = this.c;
                if (cz2Var2 != null) {
                    cz2Var2.a(bArrC, bArrC2);
                    return true;
                }
            } catch (GeneralSecurityException unused2) {
            }
            return false;
        }
    }
}
