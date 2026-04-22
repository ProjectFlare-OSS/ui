package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.tombayley.volumepanel.service.ui.panels.PanelFire;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;
import com.tombayley.volumepanel.service.ui.panels.PanelWave;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xm2 implements View.OnTouchListener {
    public final /* synthetic */ int a = 0;
    public boolean b;
    public float c;
    public float d;
    public final int e;
    public final so2 f;
    public final /* synthetic */ dp2 g;

    public xm2(PanelFire panelFire) {
        this.g = panelFire;
        int i = PanelFire.c0;
        this.f = new m51(12);
        Context context = panelFire.getContext();
        this.e = nm4.f(context, 8, context);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.a;
        int i2 = this.e;
        dp2 dp2Var = this.g;
        so2 so2Var = this.f;
        switch (i) {
            case 0:
                m51 m51Var = (m51) so2Var;
                PanelFire panelFire = (PanelFire) dp2Var;
                view.getClass();
                motionEvent.getClass();
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.c = motionEvent.getX();
                    this.d = motionEvent.getY();
                    this.b = false;
                    CardView cardView = panelFire.V;
                    if (cardView != null) {
                        m51Var.f(cardView);
                        return true;
                    }
                    um1.w("toolsAreaCard");
                    throw null;
                }
                if (action != 1) {
                    if ((action != 2 && action != 3) || ((float) Math.sqrt(((float) Math.pow(motionEvent.getX() - this.c, 2.0d)) + ((float) Math.pow(motionEvent.getY() - this.d, 2.0d)))) <= i2) {
                        return true;
                    }
                    if (!this.b) {
                        this.b = true;
                        CardView cardView2 = panelFire.V;
                        if (cardView2 == null) {
                            um1.w("toolsAreaCard");
                            throw null;
                        }
                        m51Var.q(cardView2);
                    }
                } else if (!this.b) {
                    panelFire.z();
                    CardView cardView3 = panelFire.V;
                    if (cardView3 != null) {
                        m51Var.q(cardView3);
                        return true;
                    }
                    um1.w("toolsAreaCard");
                    throw null;
                }
                return false;
            case 1:
                u11 u11Var = (u11) so2Var;
                PanelIOS panelIOS = (PanelIOS) dp2Var;
                view.getClass();
                motionEvent.getClass();
                int action2 = motionEvent.getAction();
                if (action2 == 0) {
                    this.c = motionEvent.getX();
                    this.d = motionEvent.getY();
                    this.b = false;
                    CardView cardView4 = panelIOS.V;
                    if (cardView4 == null) {
                        um1.w("toolsAreaCard");
                        throw null;
                    }
                    u11Var.f(cardView4);
                    panelIOS.a0 = true;
                    return true;
                }
                if (action2 != 1) {
                    if ((action2 != 2 && action2 != 3) || ((float) Math.sqrt(((float) Math.pow(motionEvent.getX() - this.c, 2.0d)) + ((float) Math.pow(motionEvent.getY() - this.d, 2.0d)))) <= i2) {
                        return true;
                    }
                    if (!this.b) {
                        this.b = true;
                        CardView cardView5 = panelIOS.V;
                        if (cardView5 == null) {
                            um1.w("toolsAreaCard");
                            throw null;
                        }
                        u11Var.q(cardView5);
                    }
                } else if (!this.b) {
                    panelIOS.z();
                    CardView cardView6 = panelIOS.V;
                    if (cardView6 != null) {
                        u11Var.q(cardView6);
                        return true;
                    }
                    um1.w("toolsAreaCard");
                    throw null;
                }
                return false;
            default:
                m51 m51Var2 = (m51) so2Var;
                PanelWave panelWave = (PanelWave) dp2Var;
                view.getClass();
                motionEvent.getClass();
                int action3 = motionEvent.getAction();
                if (action3 == 0) {
                    this.c = motionEvent.getX();
                    this.d = motionEvent.getY();
                    this.b = false;
                    CardView cardView7 = panelWave.V;
                    if (cardView7 != null) {
                        m51Var2.f(cardView7);
                        return true;
                    }
                    um1.w("toolsAreaCard");
                    throw null;
                }
                if (action3 != 1) {
                    if ((action3 != 2 && action3 != 3) || ((float) Math.sqrt(((float) Math.pow(motionEvent.getX() - this.c, 2.0d)) + ((float) Math.pow(motionEvent.getY() - this.d, 2.0d)))) <= i2) {
                        return true;
                    }
                    if (!this.b) {
                        this.b = true;
                        CardView cardView8 = panelWave.V;
                        if (cardView8 == null) {
                            um1.w("toolsAreaCard");
                            throw null;
                        }
                        m51Var2.q(cardView8);
                    }
                } else if (!this.b) {
                    panelWave.z();
                    CardView cardView9 = panelWave.V;
                    if (cardView9 != null) {
                        m51Var2.q(cardView9);
                        return true;
                    }
                    um1.w("toolsAreaCard");
                    throw null;
                }
                return false;
        }
    }

    public xm2(PanelWave panelWave) {
        this.g = panelWave;
        int i = PanelWave.c0;
        this.f = new m51(14);
        Context context = panelWave.getContext();
        this.e = nm4.f(context, 8, context);
    }

    public xm2(PanelIOS panelIOS) {
        this.g = panelIOS;
        int i = PanelIOS.n0;
        this.f = new u11(13);
        Context context = panelIOS.getContext();
        this.e = nm4.f(context, 8, context);
    }
}
