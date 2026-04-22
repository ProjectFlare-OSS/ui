package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.ads.TemplateThemePicker;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.app.ui.views.PanelPreviewHolder;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalOneUi;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;
import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;
import com.tombayley.volumepanel.service.ui.panels.PanelWave;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pw2 extends p23 {
    public final LinkedList d;
    public final s42 e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final LinkedHashMap j = new LinkedHashMap();
    public boolean k;
    public RecyclerView l;
    public final int m;
    public final s15 n;
    public final ArrayList o;

    public pw2(LinkedList linkedList, s42 s42Var, int i, int i2, int i3, int i4, Context context) {
        this.d = linkedList;
        this.e = s42Var;
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.m = d55.o(context, 1);
        this.n = new s15(context, 10);
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (((qw2) obj).a == 0) {
                arrayList.add(obj);
            }
        }
        this.o = arrayList;
    }

    public static final void t(Iterator it, pw2 pw2Var) {
        if (it.hasNext()) {
            Object obj = ((qw2) it.next()).b;
            obj.getClass();
            yy3 yy3Var = (yy3) obj;
            pw2Var.n.u(yy3Var.b, new j(pw2Var, yy3Var, it, 12));
        }
    }

    public static void v(vo2 vo2Var) {
        vo2Var.getClass();
        vo2Var.setAnimateSliderProgressSets(false);
        vo2Var.n(7, 10, o44.a);
        vo2Var.n(4, 10, o44.e);
        vo2Var.n(6, 10, o44.b);
        vo2Var.setAnimateSliderProgressSets(true);
    }

    @Override // defpackage.p23
    public final int a() {
        return this.d.size();
    }

    @Override // defpackage.p23
    public final long b(int i) {
        return ((qw2) this.d.get(i)).c;
    }

    @Override // defpackage.p23
    public final int c(int i) {
        return ((qw2) this.d.get(i)).a;
    }

    @Override // defpackage.p23
    public final void i(RecyclerView recyclerView) {
        this.l = recyclerView;
        t(this.o.iterator(), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) {
        vo2 vo2Var;
        Object[] objArr;
        View view = o33Var.a;
        Context context = view.getContext();
        Object obj = this.d.get(i);
        obj.getClass();
        qw2 qw2Var = (qw2) obj;
        Object obj2 = qw2Var.b;
        char c = 1;
        final int i2 = 0;
        if (o33Var instanceof rt3) {
            obj2.getClass();
            yy3 yy3Var = (yy3) obj2;
            String str = yy3Var.c;
            vt3 vt3Var = yy3Var.d;
            ut3 ut3Var = yy3Var.a;
            LinkedHashMap linkedHashMap = this.j;
            if (linkedHashMap.containsKey(ut3Var)) {
                Object obj3 = linkedHashMap.get(ut3Var);
                obj3.getClass();
                vo2Var = (vo2) obj3;
                objArr = true;
            } else {
                View viewInflate = LayoutInflater.from(context).inflate(yy3Var.b, (ViewGroup) null);
                viewInflate.getClass();
                vo2Var = (vo2) viewInflate;
                linkedHashMap.put(ut3Var, vo2Var);
                objArr = false;
            }
            PanelPreviewHolder panelPreviewHolder = ((rt3) o33Var).u;
            if (vt3Var.c) {
                panelPreviewHolder.setLogoColor(vt3Var.b);
            } else {
                panelPreviewHolder.setLogoColor(null);
            }
            try {
                panelPreviewHolder.setLogo(Integer.valueOf(vt3Var.a));
            } catch (Resources.NotFoundException unused) {
                Exception exc = new Exception("Error setting logo for style: ".concat(str));
                nm4.n("VolumeStyles", "", exc, exc);
            }
            panelPreviewHolder.setTitle(str);
            s(yy3Var.e, panelPreviewHolder, i);
            panelPreviewHolder.setPremiumBadgeVisible(yy3Var.f && !this.k);
            panelPreviewHolder.getClickableOverlay().setOnClickListener(new o4(this, qw2Var, i));
            if (vo2Var.getParent() != null) {
                ViewParent parent = vo2Var.getParent();
                parent.getClass();
                ((ViewGroup) parent).removeView(vo2Var);
            }
            panelPreviewHolder.setPreviewView(vo2Var);
            if (objArr == true) {
                return;
            }
            u(vo2Var, ut3Var);
            return;
        }
        if (o33Var instanceof uw) {
            uw uwVar = (uw) o33Var;
            ViewGroup viewGroup = uwVar.w;
            TextView textView = uwVar.v;
            TextView textView2 = uwVar.u;
            obj2.getClass();
            eu3 eu3Var = (eu3) obj2;
            String str2 = eu3Var.a;
            textView2.setVisibility(8);
            if (str2 == null || bs3.U(str2)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(str2);
            }
            viewGroup.setOnClickListener(eu3Var.b);
            Drawable background = viewGroup.getBackground();
            background.getClass();
            r((CardView) view, (GradientDrawable) background);
            return;
        }
        if (o33Var instanceof wy3) {
            obj2.getClass();
            ((wy3) o33Var).u.setText(((ux3) obj2).a);
            return;
        }
        if (o33Var instanceof iw2) {
            iw2 iw2Var = (iw2) o33Var;
            ViewGroup viewGroup2 = iw2Var.u;
            obj2.getClass();
            gt3 gt3Var = ((hw2) obj2).a;
            viewGroup2.setOnClickListener(gt3Var);
            iw2Var.v.setOnClickListener(gt3Var);
            Drawable background2 = viewGroup2.getBackground();
            background2.getClass();
            r((CardView) view, (GradientDrawable) background2);
            return;
        }
        if (o33Var instanceof zl3) {
            TemplateThemePicker templateThemePicker = ((zl3) o33Var).u;
            obj2.getClass();
            Context context2 = templateThemePicker.getContext();
            context2.getClass();
            TypedValue typedValue = new TypedValue();
            context2.getTheme().resolveAttribute(R.attr.colorText, typedValue, true);
            templateThemePicker.setStyles(new yd2(typedValue.data, -1, ColorStateList.valueOf(context2.getColor(R.color.colorPrimary))));
            templateThemePicker.a(((pd2) obj2).a);
            Drawable background3 = templateThemePicker.getBackground();
            background3.getClass();
            r((CardView) view, (GradientDrawable) background3);
            return;
        }
        if (o33Var instanceof ag0) {
            ag0 ag0Var = (ag0) o33Var;
            obj2.getClass();
            final yf0 yf0Var = (yf0) obj2;
            ag0Var.u.setOnClickListener(new View.OnClickListener() { // from class: zf0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i3 = i2;
                    yf0 yf0Var2 = yf0Var;
                    switch (i3) {
                        case 0:
                            ps3 ps3Var = yf0Var2.a;
                            z61 z61Var = (z61) ps3Var.c;
                            it3 it3Var = (it3) ps3Var.b;
                            if (!it3Var.b0) {
                                it3.c0(it3Var);
                            } else {
                                Intent intentPutExtra = new Intent(z61Var, (Class<?>) StyleCreatorActivity.class).putExtra("extra_frag_tag", "style_feed");
                                intentPutExtra.getClass();
                                z61Var.startActivityForResult(intentPutExtra, 6);
                            }
                            break;
                        default:
                            ps3 ps3Var2 = yf0Var2.a;
                            z61 z61Var2 = (z61) ps3Var2.c;
                            it3 it3Var2 = (it3) ps3Var2.b;
                            if (!it3Var2.b0) {
                                it3.c0(it3Var2);
                            } else {
                                Intent intentPutExtra2 = new Intent(z61Var2, (Class<?>) StyleCreatorActivity.class).putExtra("extra_frag_tag", "style_creator");
                                intentPutExtra2.getClass();
                                z61Var2.startActivityForResult(intentPutExtra2, 6);
                            }
                            break;
                    }
                }
            });
            Button button = ag0Var.v;
            final char c2 = c == true ? 1 : 0;
            button.setOnClickListener(new View.OnClickListener() { // from class: zf0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i3 = c2;
                    yf0 yf0Var2 = yf0Var;
                    switch (i3) {
                        case 0:
                            ps3 ps3Var = yf0Var2.a;
                            z61 z61Var = (z61) ps3Var.c;
                            it3 it3Var = (it3) ps3Var.b;
                            if (!it3Var.b0) {
                                it3.c0(it3Var);
                            } else {
                                Intent intentPutExtra = new Intent(z61Var, (Class<?>) StyleCreatorActivity.class).putExtra("extra_frag_tag", "style_feed");
                                intentPutExtra.getClass();
                                z61Var.startActivityForResult(intentPutExtra, 6);
                            }
                            break;
                        default:
                            ps3 ps3Var2 = yf0Var2.a;
                            z61 z61Var2 = (z61) ps3Var2.c;
                            it3 it3Var2 = (it3) ps3Var2.b;
                            if (!it3Var2.b0) {
                                it3.c0(it3Var2);
                            } else {
                                Intent intentPutExtra2 = new Intent(z61Var2, (Class<?>) StyleCreatorActivity.class).putExtra("extra_frag_tag", "style_creator");
                                intentPutExtra2.getClass();
                                z61Var2.startActivityForResult(intentPutExtra2, 6);
                            }
                            break;
                    }
                }
            });
            return;
        }
        if (o33Var instanceof x91) {
            x91 x91Var = (x91) o33Var;
            obj2.getClass();
            y91 y91Var = (y91) obj2;
            x91Var.u.setText(y91Var.b);
            x91Var.v.setImageResource(R.drawable.ic_super_status_bar);
            x91Var.x.setOnClickListener(new vv(6, y91Var));
            Context context3 = x91Var.a.getContext();
            context3.getClass();
            x91Var.w.setImageResource(z51.v(context3) == R.style.AppTheme_DARK ? R.drawable.ic_super_status_bar_style_light : R.drawable.ic_super_status_bar_style_dark);
        }
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        switch (i) {
            case 1:
                View viewInflate = layoutInflaterFrom.inflate(R.layout.theme_picker_holder_boxed_text, viewGroup, false);
                viewInflate.getClass();
                return new uw(viewInflate);
            case 2:
                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.theme_picker_holder_text, viewGroup, false);
                viewInflate2.getClass();
                return new wy3(viewInflate2);
            case 3:
                View viewInflate3 = layoutInflaterFrom.inflate(R.layout.theme_picker_holder_premium, viewGroup, false);
                viewInflate3.getClass();
                return new iw2(viewInflate3);
            case 4:
                View viewInflate4 = layoutInflaterFrom.inflate(R.layout.theme_picker_holder_ad, viewGroup, false);
                viewInflate4.getClass();
                return new zl3((CardView) viewInflate4);
            case 5:
                View viewInflate5 = layoutInflaterFrom.inflate(R.layout.theme_picker_holder_create_style, viewGroup, false);
                viewInflate5.getClass();
                return new ag0(viewInflate5);
            case 6:
                View viewInflate6 = layoutInflaterFrom.inflate(R.layout.theme_picker_holder_general, viewGroup, false);
                viewInflate6.getClass();
                return new x91(viewInflate6);
            default:
                View viewInflate7 = layoutInflaterFrom.inflate(R.layout.theme_picker_holder_panel_preview, viewGroup, false);
                viewInflate7.getClass();
                return new rt3(viewInflate7);
        }
    }

    public final void r(CardView cardView, GradientDrawable gradientDrawable) {
        cardView.setCardBackgroundColor(this.h);
        gradientDrawable.setStroke(this.m, this.f);
        gradientDrawable.setColor(ColorStateList.valueOf(0));
    }

    public final void s(boolean z, PanelPreviewHolder panelPreviewHolder, int i) {
        Integer num;
        panelPreviewHolder.getClass();
        if (!z) {
            r(panelPreviewHolder, panelPreviewHolder.getStrokeDrawable());
            return;
        }
        Object obj = this.d.get(i);
        obj.getClass();
        panelPreviewHolder.setCardBackgroundColor(this.i);
        GradientDrawable strokeDrawable = panelPreviewHolder.getStrokeDrawable();
        yy3 yy3Var = (yy3) ((qw2) obj).b;
        int iIntValue = (yy3Var == null || (num = yy3Var.d.b) == null) ? this.g : num.intValue();
        strokeDrawable.setStroke(this.m, Build.VERSION.SDK_INT >= 26 ? Color.argb(0.6f, Color.red(iIntValue) / 255.0f, Color.green(iIntValue) / 255.0f, Color.blue(iIntValue) / 255.0f) : Color.argb(153, Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
    }

    public final void u(vo2 vo2Var, ut3 ut3Var) {
        vo2Var.getClass();
        ut3Var.getClass();
        Context context = vo2Var.getContext();
        if (vo2Var instanceof PanelIOS) {
            ((PanelIOS) vo2Var).setPadding(0, 0, 0, 0);
        } else if (vo2Var instanceof PanelWave) {
            ((PanelWave) vo2Var).setPadding(0, 0, 0, 0);
        } else if (vo2Var instanceof PanelHorizontalOneUi) {
            ((PanelHorizontalOneUi) vo2Var).setPadding(0, 0, 0, 0);
        }
        ArrayList arrayListU = ei4.u(o44.a, o44.e, o44.b);
        vo2Var.setShowTools(false);
        vo2Var.setShowShortcuts(false);
        vo2Var.g();
        vo2Var.b();
        vo2Var.setTypes(arrayListU);
        vo2Var.a(false);
        vo2Var.G();
        if (ow2.a[vo2Var.getStyle().ordinal()] == 2) {
            ((PanelMIUI) vo2Var).setUseOriginalStyle(false);
        }
        ut3 ut3Var2 = xt3.a;
        context.getClass();
        vo2Var.setSpacingPx(xt3.i(ut3Var, context));
        vo2Var.s(true, false);
        int iOrdinal = vo2Var.getPanelPosition().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            int iOrdinal2 = ut3Var.ordinal();
            if (iOrdinal2 == 3) {
                PanelMIUI panelMIUI = (PanelMIUI) vo2Var;
                if (panelMIUI.getLayoutParams() != null) {
                    panelMIUI.getLayoutParams().width = d55.o(context, 200);
                } else {
                    panelMIUI.setLayoutParams(new FrameLayout.LayoutParams(d55.o(context, 200), -2));
                }
                panelMIUI.setPanelPositionSide(sn2.b);
            } else if (iOrdinal2 == 6) {
                vo2Var.setSliderLengthDp(100);
            }
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            if (ow2.a[ut3Var.ordinal()] == 3) {
                ((PanelHorizontalOneUi) vo2Var).setPanelPositionSide(sn2.c);
            }
            int iO = d55.o(context, 220);
            if (vo2Var.getLayoutParams() != null) {
                vo2Var.getLayoutParams().width = iO;
            } else {
                vo2Var.setLayoutParams(new FrameLayout.LayoutParams(iO, -2));
                if (ut3Var == ut3.u) {
                    vo2Var.post(new so1(iO, 5, vo2Var));
                }
            }
        } else if (iOrdinal != 4) {
            ki4.a();
            return;
        }
        if (ow2.a[vo2Var.getStyle().ordinal()] == 2) {
            ((PanelMIUI) vo2Var).setUseOriginalStyle(false);
        }
        t83.k(vo2Var);
        if (ut3Var == ut3.b || ut3Var == ut3.n || ut3Var == ut3.q) {
            vo2Var.post(new qo2(this, vo2Var));
        } else {
            v(vo2Var);
        }
    }
}
