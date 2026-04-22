package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;
import com.tombayley.volumepanel.service.ui.panels.PanelFire;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.Provider;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ul5 implements bn0, gy, fy, xe0, zu2, ww0, xy0, ei1 {
    public static final ul5 b = new ul5(0);
    public static final ul5 c = new ul5(1);
    public static final ul5 d = new ul5(2);
    public static final ul5 e = new ul5(3);
    public static final ul5 f = new ul5(4);
    public static final ul5 g = new ul5(5);
    public static final ul5 h = new ul5(6);
    public static final ul5 i = new ul5(7);
    public static final ul5 j = new ul5(8);
    public static final ul5 k = new ul5(9);
    public static ul5 l;
    public final /* synthetic */ int a;

    public /* synthetic */ ul5(int i2) {
        this.a = i2;
    }

    public static final String f(Object obj) {
        return obj instanceof Boolean ? "bool" : obj instanceof String ? "string" : obj instanceof Integer ? "int" : obj instanceof Float ? "float" : obj instanceof Long ? "long" : obj instanceof Set ? "string_set" : "unknown";
    }

    public static final g30 g(ul5 ul5Var, String str) {
        g30 g30Var = new g30(str);
        g30.d.put(str, g30Var);
        return g30Var;
    }

    public static lm0 m(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new lm0(httpURLConnection);
    }

    @Override // defpackage.gy, defpackage.fy, defpackage.ey
    public byte[] a(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 17:
                return Arrays.copyOfRange(bArr, i2, i3 + i2);
            default:
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i2, bArr2, 0, i3);
                return bArr2;
        }
    }

    @Override // defpackage.bn0
    public boolean b(SSLSocket sSLSocket) {
        return is3.K(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // defpackage.bn0
    public qo3 c(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new hf(superclass);
    }

    @Override // defpackage.zu2
    public CharSequence d(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        return TextUtils.isEmpty(editTextPreference.S) ? editTextPreference.a.getString(R.string.not_set) : editTextPreference.S;
    }

    @Override // defpackage.ww0
    public Object e(String str, Provider provider) {
        switch (this.a) {
            case 26:
                return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
            default:
                return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
        }
    }

    @Override // defpackage.zy2
    public Object get() {
        return new zo1(Executors.newSingleThreadExecutor(), 1);
    }

    @Override // defpackage.ei1
    public void j(gv2 gv2Var) {
        CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) gv2Var.c0(gv2Var.v(R.string.key_fire_particles));
        if (customSwitchPreference != null) {
            customSwitchPreference.L(gv2Var.u().getBoolean(R.bool.default_fire_particles));
        }
    }

    public List k(Executor executor) {
        return Collections.singletonList(new ol0(executor));
    }

    public List l() {
        return Collections.EMPTY_LIST;
    }

    public synchronized g30 n(String str) {
        g30 g30Var;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = g30.d;
            g30Var = (g30) linkedHashMap.get(str);
            if (g30Var == null) {
                g30Var = (g30) linkedHashMap.get(is3.K(str, "TLS_", false) ? "SSL_".concat(str.substring(4)) : is3.K(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str);
                if (g30Var == null) {
                    g30Var = new g30(str);
                }
                linkedHashMap.put(str, g30Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return g30Var;
    }

    @Override // defpackage.ei1
    public void o(ot3 ot3Var) {
        MainActivity mainActivity = ot3Var.a;
        PanelFire panelFire = (PanelFire) ot3Var.d;
        bi1 bi1Var = ot3Var.e;
        if (ot3Var.c.equals(mainActivity.getString(R.string.key_fire_particles))) {
            SharedPreferences sharedPreferences = mainActivity.getSharedPreferences(lv2.b(mainActivity), 0);
            sharedPreferences.getClass();
            boolean z = sharedPreferences.getBoolean(mainActivity.getString(R.string.key_fire_particles), mainActivity.getResources().getBoolean(R.bool.default_fire_particles));
            panelFire.setParticles(z);
            if (bi1Var != null) {
                bi1Var.e(new b60(5, z));
            }
        }
    }

    @Override // defpackage.ei1
    public void onDestroy() {
    }

    @Override // defpackage.ei1
    public int s() {
        return R.xml.pref_style_settings_fire;
    }

    public String toString() {
        switch (this.a) {
            case 20:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }
}
