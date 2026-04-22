package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ga0 {
    public static final mr3 a = new mr3(sd.p);
    public static final mr3 b = new mr3(sd.q);
    public static final mr3 c = new mr3(sd.s);
    public static final mr3 d = new mr3(sd.r);
    public static final mr3 e = new mr3(sd.u);
    public static final mr3 f = new mr3(sd.t);
    public static final mr3 g = new mr3(sd.A);
    public static final mr3 h = new mr3(sd.w);
    public static final mr3 i = new mr3(sd.x);
    public static final mr3 j = new mr3(sd.z);
    public static final mr3 k = new mr3(sd.y);
    public static final mr3 l = new mr3(sd.B);
    public static final mr3 m = new mr3(sd.C);
    public static final mr3 n = new mr3(sd.D);
    public static final mr3 o = new mr3(sd.H);
    public static final mr3 p = new mr3(sd.G);
    public static final mr3 q = new mr3(sd.I);
    public static final mr3 r = new mr3(sd.J);
    public static final mr3 s = new mr3(sd.K);
    public static final mr3 t = new mr3(sd.L);
    public static final mr3 u = new mr3(sd.E);
    public static final ks0 v = new ks0(sd.F);

    static {
        n52.w(sd.v);
    }

    public static final void a(ed edVar, sf sfVar, e91 e91Var, q90 q90Var, int i2) {
        q90Var.O(1925803616);
        int i3 = (q90Var.c(edVar) ? 4 : 2) | i2 | (q90Var.c(sfVar) ? 32 : 16) | (q90Var.d(e91Var) ? 256 : UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
        if (q90Var.G(i3 & 1, (i3 & 147) != 146)) {
            zh zhVarA = a.a(edVar.m14getAccessibilityManager());
            zh zhVarA2 = b.a(edVar.getAutofill());
            zh zhVarA3 = d.a(edVar.getAutofillManager());
            zh zhVarA4 = c.a(edVar.getAutofillTree());
            zh zhVarA5 = e.a(edVar.getClipboardManager());
            zh zhVarA6 = f.a(edVar.getClipboard());
            zh zhVarA7 = h.a(edVar.getDensity());
            zh zhVarA8 = i.a(edVar.getFocusOwner());
            zh zhVarA9 = j.a(edVar.getFontLoader());
            zhVarA9.e = false;
            zh zhVarA10 = k.a(edVar.getFontFamilyResolver());
            zhVarA10.e = false;
            rx.b(new zh[]{zhVarA, zhVarA2, zhVarA3, zhVarA4, zhVarA5, zhVarA6, zhVarA7, zhVarA8, zhVarA9, zhVarA10, l.a(edVar.getHapticFeedBack()), m.a(edVar.getInputModeManager()), n.a(edVar.getLayoutDirection()), o.a(edVar.getTextInputService()), p.a(edVar.getSoftwareKeyboardController()), q.a(edVar.getTextToolbar()), r.a(sfVar), s.a(edVar.getViewConfiguration()), t.a(edVar.getWindowInfo()), u.a(edVar.getPointerIconService()), g.a(edVar.getGraphicsContext()), lz1.a.a(edVar.getRetainedValuesStore())}, e91Var, q90Var, ((i3 >> 3) & 112) | 8);
        } else {
            q90Var.J();
        }
        x13 x13VarM = q90Var.m();
        if (x13VarM != null) {
            x13VarM.d = new ud(edVar, sfVar, e91Var, i2);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
