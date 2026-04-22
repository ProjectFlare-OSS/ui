package defpackage;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cf5 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final int b;
    public final String c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public /* synthetic */ cf5(String str, nf5 nf5Var, int i, IOException iOException, byte[] bArr, Map map) {
        n95.j(nf5Var);
        this.d = nf5Var;
        this.b = i;
        this.e = iOException;
        this.f = bArr;
        this.c = str;
        this.g = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if5 if5Var = (if5) this.g;
                ug5 ug5Var = ((ji5) if5Var.b).e;
                ji5.j(ug5Var);
                if (!ug5Var.c) {
                    Log.println(6, if5Var.z(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                if (if5Var.d == 0) {
                    u35 u35Var = ((ji5) if5Var.b).d;
                    if (u35Var.f == null) {
                        synchronized (u35Var) {
                            try {
                                if (u35Var.f == null) {
                                    ji5 ji5Var = (ji5) u35Var.b;
                                    ApplicationInfo applicationInfo = ji5Var.a.getApplicationInfo();
                                    String strQ = jw.q();
                                    if (applicationInfo != null) {
                                        String str = applicationInfo.processName;
                                        u35Var.f = Boolean.valueOf(str != null && str.equals(strQ));
                                    }
                                    if (u35Var.f == null) {
                                        u35Var.f = Boolean.TRUE;
                                        if5 if5Var2 = ji5Var.f;
                                        ji5.l(if5Var2);
                                        if5Var2.g.b("My process not in the list of running processes");
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    if (u35Var.f.booleanValue()) {
                        if5Var.d = 'C';
                    } else {
                        if5Var.d = 'c';
                    }
                    break;
                }
                if (if5Var.e < 0) {
                    ((ji5) if5Var.b).d.u();
                    if5Var.e = 133005L;
                }
                int i = this.b;
                char c = if5Var.d;
                long j = if5Var.e;
                String str2 = this.c;
                Object obj = this.d;
                Object obj2 = this.e;
                Object obj3 = this.f;
                char cCharAt = "01VDIWEA?".charAt(i);
                String strA = if5.A(true, str2, obj, obj2, obj3);
                StringBuilder sb = new StringBuilder(String.valueOf(cCharAt).length() + 1 + String.valueOf(c).length() + String.valueOf(j).length() + 1 + strA.length());
                sb.append("2");
                sb.append(cCharAt);
                sb.append(c);
                sb.append(j);
                sb.append(":");
                sb.append(strA);
                String string = sb.toString();
                if (string.length() > 1024) {
                    string = str2.substring(0, UserMetadata.MAX_ATTRIBUTE_SIZE);
                }
                pg5 pg5Var = ug5Var.f;
                if (pg5Var != null) {
                    String str3 = (String) pg5Var.d;
                    ug5 ug5Var2 = (ug5) pg5Var.e;
                    ug5Var2.p();
                    if (((ug5) pg5Var.e).t().getLong((String) pg5Var.b, 0L) == 0) {
                        pg5Var.b();
                    }
                    SharedPreferences sharedPreferencesT = ug5Var2.t();
                    String str4 = (String) pg5Var.c;
                    long j2 = sharedPreferencesT.getLong(str4, 0L);
                    if (j2 <= 0) {
                        SharedPreferences.Editor editorEdit = ug5Var2.t().edit();
                        editorEdit.putString(str3, string);
                        editorEdit.putLong(str4, 1L);
                        editorEdit.apply();
                        return;
                    }
                    iu5 iu5Var = ((ji5) ug5Var2.b).i;
                    ji5.j(iu5Var);
                    long jNextLong = iu5Var.m0().nextLong() & Long.MAX_VALUE;
                    long j3 = j2 + 1;
                    long j4 = Long.MAX_VALUE / j3;
                    SharedPreferences.Editor editorEdit2 = ug5Var2.t().edit();
                    if (jNextLong < j4) {
                        editorEdit2.putString(str3, string);
                    }
                    editorEdit2.putLong(str4, j3);
                    editorEdit2.apply();
                    return;
                }
                return;
            default:
                ((nf5) this.d).j(this.c, this.b, (Throwable) this.e, (byte[]) this.f, (Map) this.g);
                return;
        }
    }

    public cf5(if5 if5Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.b = i;
        this.c = str;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = if5Var;
    }
}
