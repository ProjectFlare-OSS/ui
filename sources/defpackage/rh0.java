package defpackage;

import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rh0 implements f91 {
    public final /* synthetic */ int a;
    public final /* synthetic */ StyleCreatorActivity b;

    public /* synthetic */ rh0(StyleCreatorActivity styleCreatorActivity, int i) {
        this.a = i;
        this.b = styleCreatorActivity;
    }

    @Override // defpackage.f91
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        y44 y44Var = y44.a;
        StyleCreatorActivity styleCreatorActivity = this.b;
        int iIntValue = ((Integer) obj).intValue();
        ((Boolean) obj2).getClass();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        switch (i) {
            case 0:
                styleCreatorActivity.w(new z50(iIntValue, 7), !zBooleanValue);
                break;
            case 1:
                styleCreatorActivity.w(new z50(iIntValue, 6), !zBooleanValue);
                break;
            case 2:
                styleCreatorActivity.w(new z50(iIntValue, 8), !zBooleanValue);
                break;
            default:
                styleCreatorActivity.w(new cj0(iIntValue, 0, styleCreatorActivity), !zBooleanValue);
                break;
        }
        return y44Var;
    }
}
