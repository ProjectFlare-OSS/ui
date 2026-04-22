package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.format.DateUtils;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.like.LikeButton;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.ads.TemplateStyleFeed;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.views.FavoriteButton;
import com.tombayley.volumepanel.app.ui.stylecreator.views.PremiumTypeBadge;
import com.tombayley.volumepanel.app.ui.views.FrameLayoutNoTouchChild;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jt3 extends p23 {
    public LinkedList d;
    public io2 e;
    public boolean f;
    public RecyclerView g;
    public boolean h = true;
    public final io2 i = new io2(15, this);

    public jt3(LinkedList linkedList) {
        this.d = linkedList;
    }

    @Override // defpackage.p23
    public final int a() {
        return this.d.size();
    }

    @Override // defpackage.p23
    public final long b(int i) throws Exception {
        int iHashCode;
        switch (c(i)) {
            case 1:
                xx1 xx1Var = ((ay1) this.d.get(i)).b;
                xx1Var.getClass();
                iHashCode = xx1Var.a.e().hashCode();
                break;
            case 2:
                return i;
            case 3:
                return 1001L;
            case 4:
                return 1002L;
            case 5:
                return 1003L;
            case 6:
                pd2 pd2Var = ((ay1) this.d.get(i)).e;
                pd2Var.getClass();
                iHashCode = pd2Var.c.hashCode();
                break;
            default:
                throw new Exception(pk4.k(i, "Unexpected view type position: "));
        }
        return iHashCode;
    }

    @Override // defpackage.p23
    public final int c(int i) {
        return ((ay1) this.d.get(i)).a;
    }

    @Override // defpackage.p23
    public final void i(RecyclerView recyclerView) {
        this.g = recyclerView;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) throws IOException {
        String string;
        final int i2 = 0;
        final int i3 = 1;
        if (o33Var instanceof la4) {
            final la4 la4Var = (la4) o33Var;
            final xx1 xx1Var = ((ay1) this.d.get(i)).b;
            xx1Var.getClass();
            boolean z = this.f;
            e14 e14Var = la4Var.u;
            io2 io2Var = this.i;
            io2Var.getClass();
            la4Var.v = xx1Var.a;
            xs3 xs3Var = xx1Var.c;
            if (xs3Var == xs3.a || z) {
                ((PremiumTypeBadge) e14Var.f).setVisibility(8);
            } else if (xs3Var == xs3.b) {
                ((PremiumTypeBadge) e14Var.f).setVisibility(0);
                PremiumTypeBadge premiumTypeBadge = (PremiumTypeBadge) e14Var.f;
                premiumTypeBadge.setText(premiumTypeBadge.getContext().getString(R.string.style_video_ad_badge));
                premiumTypeBadge.setBadgeColor(premiumTypeBadge.getContext().getColor(R.color.premium_type_badge_rewarded_ad));
                premiumTypeBadge.setStartDrawable(R.drawable.ic_play);
            } else if (xs3Var == xs3.c) {
                ((PremiumTypeBadge) e14Var.f).setVisibility(0);
                PremiumTypeBadge premiumTypeBadge2 = (PremiumTypeBadge) e14Var.f;
                premiumTypeBadge2.setText(premiumTypeBadge2.getContext().getString(R.string.premium));
                premiumTypeBadge2.setBadgeColor(premiumTypeBadge2.getContext().getColor(R.color.premium_type_badge_premium));
                premiumTypeBadge2.setStartDrawable(R.drawable.ic_premium);
            }
            ys3 ys3Var = la4Var.v;
            if (ys3Var == null) {
                um1.w("styleEntity");
                throw null;
            }
            String strF = ys3Var.f();
            if (strF == null || bs3.U(strF)) {
                ((AppCompatTextView) e14Var.g).setVisibility(8);
            } else {
                ys3 ys3Var2 = la4Var.v;
                if (ys3Var2 == null) {
                    um1.w("styleEntity");
                    throw null;
                }
                String strF2 = ys3Var2.f();
                strF2.getClass();
                if (strF2.length() > 25) {
                    ys3 ys3Var3 = la4Var.v;
                    if (ys3Var3 == null) {
                        um1.w("styleEntity");
                        throw null;
                    }
                    ys3Var3.j(strF2.substring(0, 25));
                }
                ((AppCompatTextView) e14Var.g).setText(strF2);
                ((AppCompatTextView) e14Var.g).setVisibility(0);
            }
            ys3 ys3Var4 = la4Var.v;
            if (ys3Var4 == null) {
                um1.w("styleEntity");
                throw null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String strA = ys3Var4.a();
            if (strA != null && !bs3.U(strA)) {
                spannableStringBuilder.append((CharSequence) ys3Var4.a());
                spannableStringBuilder.append((CharSequence) "\n");
            }
            String string2 = DateUtils.getRelativeTimeSpanString(ys3Var4.g(), System.currentTimeMillis(), 1000L, 262144).toString();
            Context context = la4Var.a.getContext();
            context.getClass();
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorTextSecondary, typedValue, true);
            int i4 = typedValue.data;
            SpannableString spannableString = new SpannableString(string2);
            spannableString.setSpan(new ForegroundColorSpan(i4), 0, string2.length(), 0);
            spannableStringBuilder.append((CharSequence) spannableString);
            AppCompatTextView appCompatTextView = (AppCompatTextView) e14Var.c;
            FavoriteButton favoriteButton = (FavoriteButton) e14Var.d;
            appCompatTextView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
            ys3 ys3Var5 = la4Var.v;
            if (ys3Var5 == null) {
                um1.w("styleEntity");
                throw null;
            }
            favoriteButton.setFavorited(ys3Var5.h());
            ys3 ys3Var6 = la4Var.v;
            if (ys3Var6 == null) {
                um1.w("styleEntity");
                throw null;
            }
            favoriteButton.setNumberOfFavorites(ys3Var6.c());
            favoriteButton.setOnClickListener(new View.OnClickListener() { // from class: ka4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i2;
                    la4 la4Var2 = la4Var;
                    xx1 xx1Var2 = xx1Var;
                    switch (i5) {
                        case 0:
                            kh0 kh0Var = xx1Var2.b;
                            ys3 ys3Var7 = la4Var2.v;
                            e14 e14Var2 = la4Var2.u;
                            if (ys3Var7 == null) {
                                um1.w("styleEntity");
                                throw null;
                            }
                            if (kh0Var.d(ys3Var7, !((LikeButton) ((FavoriteButton) e14Var2.d).a.b).h)) {
                                LikeButton likeButton = (LikeButton) ((FavoriteButton) e14Var2.d).a.b;
                                likeButton.onClick(likeButton);
                                return;
                            }
                            return;
                        default:
                            kh0 kh0Var2 = xx1Var2.b;
                            kh0Var2.getClass();
                            StyleCreatorActivity styleCreatorActivity = kh0Var2.a;
                            cw cwVar = new cw(xx1Var2.a, kh0Var2, la4Var2.x, null, 8);
                            styleCreatorActivity.I = cwVar;
                            n71 n71VarM = styleCreatorActivity.m();
                            cw cwVar2 = styleCreatorActivity.I;
                            cwVar2.getClass();
                            cwVar.g0(n71VarM, cwVar2.x);
                            return;
                    }
                }
            });
            favoriteButton.setOnFavoriteListener(la4Var.x);
            ((MaterialButton) e14Var.b).setOnClickListener(new ea4(i3, xx1Var));
            ys3 ys3Var7 = la4Var.v;
            if (ys3Var7 == null) {
                um1.w("styleEntity");
                throw null;
            }
            ji0 ji0VarB = ys3Var7.b();
            ji0VarB.getClass();
            ji0 ji0VarC = ji0.c(ji0VarB);
            ji0VarC.h1();
            PanelCustom panelCustom = (PanelCustom) ((gj2) e14Var.e).a;
            panelCustom.setLayoutTransition(null);
            panelCustom.getSliderArea().setLayoutTransition(null);
            la4Var.w = panelCustom;
            panelCustom.setAnimatorsEnabledCallback(io2Var);
            panelCustom.setIsSettingUpForPreview(true);
            panelCustom.setShowTools(false);
            panelCustom.setShowShortcuts(false);
            panelCustom.W(ji0VarC, false);
            panelCustom.g();
            panelCustom.b();
            o44 o44Var = o44.a;
            o44 o44Var2 = o44.b;
            o44 o44Var3 = o44.d;
            panelCustom.setTypes(ei4.e(o44Var, o44Var2, o44Var3));
            panelCustom.a(true);
            panelCustom.setAnimateSliderProgressSets(false);
            panelCustom.n(7, 10, o44Var);
            panelCustom.n(4, 10, o44Var2);
            panelCustom.n(6, 10, o44Var3);
            panelCustom.setAnimateSliderProgressSets(true);
            panelCustom.setIsSettingUpForPreview(false);
            panelCustom.w(((jt3) io2Var.b).h);
            if (panelCustom.i()) {
                panelCustom.getLayoutParams().width = -2;
            } else {
                ViewGroup.LayoutParams layoutParams = panelCustom.getLayoutParams();
                Context context2 = panelCustom.getContext();
                layoutParams.width = nm4.f(context2, 250, context2);
            }
            ((ConstraintLayout) e14Var.a).setOnClickListener(new View.OnClickListener() { // from class: ka4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i3;
                    la4 la4Var2 = la4Var;
                    xx1 xx1Var2 = xx1Var;
                    switch (i5) {
                        case 0:
                            kh0 kh0Var = xx1Var2.b;
                            ys3 ys3Var72 = la4Var2.v;
                            e14 e14Var2 = la4Var2.u;
                            if (ys3Var72 == null) {
                                um1.w("styleEntity");
                                throw null;
                            }
                            if (kh0Var.d(ys3Var72, !((LikeButton) ((FavoriteButton) e14Var2.d).a.b).h)) {
                                LikeButton likeButton = (LikeButton) ((FavoriteButton) e14Var2.d).a.b;
                                likeButton.onClick(likeButton);
                                return;
                            }
                            return;
                        default:
                            kh0 kh0Var2 = xx1Var2.b;
                            kh0Var2.getClass();
                            StyleCreatorActivity styleCreatorActivity = kh0Var2.a;
                            cw cwVar = new cw(xx1Var2.a, kh0Var2, la4Var2.x, null, 8);
                            styleCreatorActivity.I = cwVar;
                            n71 n71VarM = styleCreatorActivity.m();
                            cw cwVar2 = styleCreatorActivity.I;
                            cwVar2.getClass();
                            cwVar.g0(n71VarM, cwVar2.x);
                            return;
                    }
                }
            });
            return;
        }
        if ((o33Var instanceof ja4) || (o33Var instanceof ca4)) {
            return;
        }
        if (!(o33Var instanceof ia4)) {
            if (o33Var instanceof ba4) {
                ba4 ba4Var = (ba4) o33Var;
                yx1 yx1Var = ((ay1) this.d.get(i)).d;
                yx1Var.getClass();
                ba4Var.v.e();
                ba4Var.u.setOnClickListener(new vv(29, yx1Var));
                return;
            }
            if (o33Var instanceof da4) {
                pd2 pd2Var = ((ay1) this.d.get(i)).e;
                pd2Var.getClass();
                TemplateStyleFeed templateStyleFeed = ((da4) o33Var).u;
                Context context3 = templateStyleFeed.getContext();
                context3.getClass();
                TypedValue typedValue2 = new TypedValue();
                context3.getTheme().resolveAttribute(R.attr.colorText, typedValue2, true);
                templateStyleFeed.setStyles(new yd2(typedValue2.data, context3.getColor(R.color.colorPrimary), null));
                templateStyleFeed.a(pd2Var.a);
                return;
            }
            return;
        }
        ia4 ia4Var = (ia4) o33Var;
        zx1 zx1Var = ((ay1) this.d.get(i)).c;
        zx1Var.getClass();
        Context context4 = ia4Var.a.getContext();
        io2 io2Var2 = zx1Var.a;
        ChipGroup chipGroup = ia4Var.w;
        chipGroup.getLayoutTransition().enableTransitionType(4);
        ga4[] ga4VarArr = {new ga4("new", null), new ga4("top", "day"), new ga4("top", "week"), new ga4("top", "month"), new ga4("top", "year"), new ga4("top", "all")};
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = ArrayAdapter.createFromResource(context4, R.array.style_feed_sort_by, R.layout.sort_filter_spinner_item);
        Spinner spinner = ia4Var.u;
        spinner.setOnItemSelectedListener(null);
        arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.sort_filter_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) arrayAdapterCreateFromResource);
        ft3 ft3Var = (ft3) io2Var2.b;
        String strC = ft3Var.c0().o.c();
        String strB = ft3Var.c0().o.b();
        strC.getClass();
        if (strC.equals("new")) {
            spinner.setSelection(0, false);
        } else if (strC.equals("top")) {
            int i5 = 0;
            while (true) {
                if (i5 >= 6) {
                    break;
                }
                ga4 ga4Var = ga4VarArr[i5];
                if (um1.d(ga4Var.a, strC) && um1.d(ga4Var.b, strB)) {
                    spinner.setSelection(i5, false);
                    break;
                }
                i5++;
            }
        }
        spinner.post(new ya0(ia4Var, io2Var2, ga4VarArr, 15));
        ia4Var.v.setOnClickListener(new ea4(i2, io2Var2));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context4);
        chipGroup.removeAllViews();
        ArrayList arrayList = zx1Var.b;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            String str = (String) obj;
            context4.getClass();
            str.getClass();
            switch (str.hashCode()) {
                case -1984141450:
                    string = !str.equals("vertical") ? null : context4.getString(R.string.filter_vertical);
                    break;
                case -980098337:
                    string = !str.equals("preset") ? null : context4.getString(R.string.filter_presets);
                    break;
                case 3143222:
                    string = !str.equals("fire") ? null : context4.getString(R.string.style_fire);
                    break;
                case 3642105:
                    string = !str.equals("wave") ? null : context4.getString(R.string.style_wave);
                    break;
                case 89650992:
                    string = !str.equals("gradient") ? null : context4.getString(R.string.filter_gradients);
                    break;
                case 1101341584:
                    string = !str.equals("user_favorite") ? null : context4.getString(R.string.filter_my_favorites);
                    break;
                case 1387629604:
                    string = !str.equals("horizontal") ? null : context4.getString(R.string.filter_horizontal);
                    break;
                case 1934829629:
                    string = !str.equals("user_style") ? null : context4.getString(R.string.filter_my_styles);
                    break;
                default:
                    string = null;
                    break;
            }
            if (string == null) {
                Exception exc = new Exception("filter text is null. Filter: ".concat(str));
                nm4.n("VolumeStyles", "", exc, exc);
            } else {
                View viewInflate = layoutInflaterFrom.inflate(R.layout.chip_close, (ViewGroup) null);
                viewInflate.getClass();
                Chip chip = (Chip) viewInflate;
                chip.setText(string);
                final mm0 mm0Var = new mm0(ia4Var, chip, io2Var2, str, 9);
                chip.setOnClickListener(new View.OnClickListener() { // from class: fa4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = i2;
                        mm0 mm0Var2 = mm0Var;
                        switch (i7) {
                            case 0:
                                mm0Var2.run();
                                break;
                            default:
                                mm0Var2.run();
                                break;
                        }
                    }
                });
                final int i7 = 1;
                chip.setOnCloseIconClickListener(new View.OnClickListener() { // from class: fa4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i72 = i7;
                        mm0 mm0Var2 = mm0Var;
                        switch (i72) {
                            case 0:
                                mm0Var2.run();
                                break;
                            default:
                                mm0Var2.run();
                                break;
                        }
                    }
                });
                chipGroup.addView(chip);
            }
        }
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) throws Exception {
        switch (i) {
            case 1:
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.style_creator_view_holder_style, viewGroup, false);
                int i2 = R.id.apply_btn;
                MaterialButton materialButton = (MaterialButton) jg0.l(viewInflate, R.id.apply_btn);
                if (materialButton != null) {
                    i2 = R.id.author_textview;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(viewInflate, R.id.author_textview);
                    if (appCompatTextView != null) {
                        i2 = R.id.favorite_button;
                        FavoriteButton favoriteButton = (FavoriteButton) jg0.l(viewInflate, R.id.favorite_button);
                        if (favoriteButton != null) {
                            i2 = R.id.flex_box;
                            if (((FlexboxLayout) jg0.l(viewInflate, R.id.flex_box)) != null) {
                                i2 = R.id.panel_custom;
                                View viewL = jg0.l(viewInflate, R.id.panel_custom);
                                if (viewL != null) {
                                    gj2 gj2VarP = gj2.p(viewL);
                                    i2 = R.id.panel_preview_holder;
                                    if (((FrameLayoutNoTouchChild) jg0.l(viewInflate, R.id.panel_preview_holder)) != null) {
                                        i2 = R.id.premium_type_badge;
                                        PremiumTypeBadge premiumTypeBadge = (PremiumTypeBadge) jg0.l(viewInflate, R.id.premium_type_badge);
                                        if (premiumTypeBadge != null) {
                                            i2 = R.id.style_name_textview;
                                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) jg0.l(viewInflate, R.id.style_name_textview);
                                            if (appCompatTextView2 != null) {
                                                i2 = R.id.top_anchor;
                                                if (jg0.l(viewInflate, R.id.top_anchor) != null) {
                                                    return new la4(new e14((ConstraintLayout) viewInflate, materialButton, appCompatTextView, favoriteButton, gj2VarP, premiumTypeBadge, appCompatTextView2));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
                return null;
            case 2:
                View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.style_creator_view_holder_style_loading, viewGroup, false);
                viewInflate2.getClass();
                return new ja4(viewInflate2);
            case 3:
                View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.style_creator_view_holder_loading, viewGroup, false);
                viewInflate3.getClass();
                return new ca4(viewInflate3);
            case 4:
                View viewInflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.style_creator_view_holder_sort_filter, viewGroup, false);
                viewInflate4.getClass();
                return new ia4(viewInflate4);
            case 5:
                View viewInflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.style_creator_view_holder_load_failed, viewGroup, false);
                viewInflate5.getClass();
                return new ba4(viewInflate5);
            case 6:
                View viewInflate6 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.style_creator_view_holder_native_ad, viewGroup, false);
                viewInflate6.getClass();
                return new da4(viewInflate6);
            default:
                throw new Exception("Unexpected view type");
        }
    }

    public final void r(LinkedList linkedList) {
        int size = this.d.size();
        q23 q23Var = this.a;
        if (size > 0) {
            int i = size - 1;
            if (((ay1) this.d.get(i)).a == 3) {
                this.d.addAll(i, linkedList);
                q23Var.e(i, linkedList.size());
                return;
            }
        }
        this.d.addAll(linkedList);
        q23Var.e(size, linkedList.size());
    }

    public final void s(ArrayList arrayList) {
        arrayList.getClass();
        LinkedList linkedList = this.d;
        io2 io2Var = this.e;
        if (io2Var == null) {
            um1.w("sortFilterListenerCallback");
            throw null;
        }
        linkedList.add(0, new ay1(4, null, new zx1(io2Var, arrayList), null, null, 26));
        f(0);
    }
}
