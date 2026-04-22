package defpackage;

import android.accounts.Account;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vb1 {
    public final HashSet a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final Account f;
    public final String g;
    public final HashMap h;
    public String i;

    public vb1(GoogleSignInOptions googleSignInOptions) {
        this.a = new HashSet();
        this.h = new HashMap();
        n95.j(googleSignInOptions);
        this.a = new HashSet(googleSignInOptions.g);
        this.b = googleSignInOptions.j;
        this.c = googleSignInOptions.k;
        this.d = googleSignInOptions.i;
        this.e = googleSignInOptions.l;
        this.f = googleSignInOptions.h;
        this.g = googleSignInOptions.m;
        this.h = GoogleSignInOptions.b(googleSignInOptions.n);
        this.i = googleSignInOptions.o;
    }

    public vb1() {
        this.a = new HashSet();
        this.h = new HashMap();
    }
}
