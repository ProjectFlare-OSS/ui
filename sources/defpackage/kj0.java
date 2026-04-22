package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kj0 implements n7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SharedPreferences b;
    public final /* synthetic */ mj0 c;

    public /* synthetic */ kj0(SharedPreferences sharedPreferences, mj0 mj0Var, int i) {
        this.a = i;
        this.b = sharedPreferences;
        this.c = mj0Var;
    }

    @Override // defpackage.n7
    public final void b(int i, boolean z) {
        int i2 = this.a;
        mj0 mj0Var = this.c;
        SharedPreferences sharedPreferences = this.b;
        switch (i2) {
            case 0:
                sharedPreferences.edit().putInt("handle_top_bottom_length", i).apply();
                rd1 rd1Var = mj0Var.f0;
                if (rd1Var != null) {
                    rd1Var.e(i);
                }
                break;
            case 1:
                sharedPreferences.edit().putInt("handle_top_bottom_vert_pos", i).apply();
                rd1 rd1Var2 = mj0Var.f0;
                if (rd1Var2 != null) {
                    rd1Var2.f(i);
                }
                break;
            default:
                sharedPreferences.edit().putInt("handle_top_bottom_width", i).apply();
                rd1 rd1Var3 = mj0Var.f0;
                if (rd1Var3 != null) {
                    rd1Var3.g(i);
                }
                break;
        }
    }
}
