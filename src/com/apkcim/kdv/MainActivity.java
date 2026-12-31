package com.apkcim.kdv;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.apkcim.uikit.Ui;

/**
 * KDV Hesaplama — KDV ekle / KDV çıkar; Türkiye'deki %20, %10 ve %1 oranları ya da özel oran.
 * APKCIM, com.apkcim.kdv. İnternet, reklam, izin yok.
 */
public class MainActivity extends Activity {
    private static final int C1 = 0xFFD62839, C2 = 0xFFF0544F;
    private static final int DARK = 0xFF102A33, GOLD = 0xFFFFC857, SOFT = 0xFFB9CBD0;

    private Ui ui;
    private EditText tutar, ozel;
    private final TextView[] rateChips = new TextView[3];
    private final TextView[] modeChips = new TextView[2];
    private final int[] rates = {20, 10, 1};
    private final String[] labels = {"%20 genel", "%10", "%1"};
    private int rateIdx = 0, mode = 0;
    private LinearLayout out;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        ui = new Ui(this);
        ui.statusBar(C1);
        LinearLayout root = ui.col();
        root.addView(ui.hero("APKCIM · Hesap kitabı", "KDV Hesaplama",
                "Tutarın üzerine KDV ekle veya KDV dahil tutardan KDV'yi çıkar. %20, %10, %1 hazır; gerekirse özel oran.", C1, C2));
        LinearLayout body = ui.body();
        root.addView(body);

        LinearLayout form = ui.card();
        form.addView(ui.tv("Tutar (TL)", 13, ui.muted, false));
        tutar = (EditText) ui.input("Ör: 1.250,00", false);
        form.addView(tutar, ui.match(6));

        form.addView(ui.tv("KDV oranı", 13, ui.muted, false), ui.match(14));
        LinearLayout r1 = ui.row();
        for (int i = 0; i < 3; i++) {
            final int idx = i;
            TextView c = ui.chip(labels[i], i == 0, ui.kirmizi);
            c.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { rateIdx = idx; ozel.setText(""); paint(); } });
            rateChips[i] = c;
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = ui.dp(8); lp.topMargin = ui.dp(8);
            r1.addView(c, lp);
        }
        form.addView(r1);
        ozel = (EditText) ui.input("Özel oran (ör. 8,5) — yazarsan üstteki seçim geçersiz", false);
        form.addView(ozel, ui.match(10));

        form.addView(ui.tv("İşlem", 13, ui.muted, false), ui.match(14));
        LinearLayout mr = ui.row();
        String[] ms = {"KDV ekle (hariç → dahil)", "KDV çıkar (dahil → hariç)"};
        for (int i = 0; i < 2; i++) {
            final int idx = i;
            TextView c = ui.chip(ms[i], i == 0, ui.turkuaz);
            c.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { mode = idx; paint(); } });
            modeChips[i] = c;
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = ui.dp(8); lp.topMargin = ui.dp(8);
            mr.addView(c, lp);
        }
        form.addView(mr);
        body.addView(form);

        TextView calc = ui.button("KDV hesapla", C1, C2);
        calc.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { calc(); } });
        body.addView(calc);

        out = ui.col();
        body.addView(out);

        LinearLayout rules = ui.card();
        rules.addView(ui.tv("Hangi oran nerede?", 16, ui.ink, true));
        rules.addView(ui.kv("Genel oran", "%20", ui.ink, true));
        rules.addView(ui.kv("İndirimli oran (temel gıda, kitap, ilaç…)", "%10", ui.ink, true));
        rules.addView(ui.kv("Çok indirimli oran (bazı tarım ürünleri, gazete…)", "%1", ui.ink, true));
        rules.addView(ui.tv("10 Temmuz 2023'ten beri KDV oranları %20, %10 ve %1 olarak uygulanıyor. Hangi ürüne hangi oranın gireceği Cumhurbaşkanı kararıyla belirlenen listelere göre değişir; fatura kesmeden önce güncel listeye bakın. Bu araç bilgilendirme amaçlıdır; resmî işlemlerde mali müşavirinize danışın.", 12.5f, ui.muted, false), ui.match(10));
        body.addView(rules);

        TextView foot = ui.tv("APKCIM tarafından yapıldı · çevrimdışı · reklamsız · hesap sonuçları yol göstericidir.", 12, ui.muted, false);
        foot.setPadding(0, ui.dp(14), 0, 0);
        body.addView(foot);

        setContentView(ui.scroll(root));
        paint();
    }

    private void paint() {
        for (int i = 0; i < 3; i++) {
            boolean on = i == rateIdx && ozel.getText().toString().trim().length() == 0;
            rateChips[i].setTextColor(on ? 0xFFFFFFFF : ui.ink);
            rateChips[i].setBackground(on ? ui.rd(ui.kirmizi, 20) : ui.rdStroke(ui.card, 20, ui.line, 1.2f));
            rateChips[i].setTypeface(on ? Ui.heavy() : Typeface.DEFAULT);
        }
        for (int i = 0; i < 2; i++) {
            boolean on = i == mode;
            modeChips[i].setTextColor(on ? 0xFFFFFFFF : ui.ink);
            modeChips[i].setBackground(on ? ui.rd(ui.turkuaz, 20) : ui.rdStroke(ui.card, 20, ui.line, 1.2f));
            modeChips[i].setTypeface(on ? Ui.heavy() : Typeface.DEFAULT);
        }
    }

    private void kv(LinearLayout box, String k, String v, int col, boolean bold) {
        LinearLayout r = ui.row();
        r.setPadding(0, ui.dp(6), 0, ui.dp(6));
        r.addView(ui.tv(k, 13.5f, SOFT, false), ui.weight(1f));
        TextView c = ui.tv(v, 14.5f, col, bold);
        c.setGravity(Gravity.END);
        r.addView(c);
        box.addView(r);
    }

    private void calc() {
        out.removeAllViews();
        double amt = Ui.parse(tutar.getText().toString());
        if (!(amt > 0) || amt > 1e13) { ui.toast("Geçerli bir tutar girin (ör. 1.250,00)"); return; }
        double rate = rates[rateIdx];
        String custom = ozel.getText().toString().trim();
        if (custom.length() > 0) {
            double cr = Ui.parse(custom);
            if (!(cr >= 0) || cr > 100) { ui.toast("Özel oran 0 ile 100 arasında olmalı"); return; }
            rate = cr;
        }
        String rt = Ui.num(rate, rate == Math.rint(rate) ? 0 : 2) + "%";
        double base, kdv, total;
        if (mode == 0) {
            base = amt; kdv = base * rate / 100.0; total = base + kdv;
        } else {
            total = amt; base = total / (1 + rate / 100.0); kdv = total - base;
        }

        LinearLayout panel = ui.panel(DARK, 26, 18);
        panel.setLayoutParams(ui.match(16));
        panel.addView(ui.tv(mode == 0 ? "KDV DAHİL TOPLAM" : "KDV HARİÇ TUTAR (MATRAH)", 11.5f, SOFT, true));
        panel.addView(ui.tv(Ui.money(mode == 0 ? total : base), 34, GOLD, true), ui.match(2));
        panel.addView(ui.divider());
        if (mode == 0) {
            kv(panel, "KDV hariç tutar (matrah)", Ui.money(base), 0xFFFFFFFF, false);
            kv(panel, "KDV (" + rt + ")", Ui.money(kdv), 0xFFFFFFFF, true);
            kv(panel, "KDV dahil toplam", Ui.money(total), GOLD, true);
        } else {
            kv(panel, "KDV dahil tutar", Ui.money(total), 0xFFFFFFFF, false);
            kv(panel, "KDV hariç tutar (matrah)", Ui.money(base), GOLD, true);
            kv(panel, "İçindeki KDV (" + rt + ")", Ui.money(kdv), 0xFFFFFFFF, true);
        }
        out.addView(panel);

        LinearLayout tc = ui.card();
        tc.addView(ui.tv("Aynı matrah, farklı oranlarda KDV", 15.5f, ui.ink, true));
        double b0 = mode == 0 ? amt : amt / (1 + rate / 100.0);
        int[] all = {20, 10, 1};
        String[] names = {"%20 · genel", "%10 · indirimli", "%1 · çok indirimli"};
        for (int i = 0; i < all.length; i++) {
            double v = b0 * all[i] / 100.0;
            tc.addView(ui.kv(names[i], "+" + Ui.money(v) + "  →  " + Ui.money(b0 + v), ui.ink, false));
        }
        tc.addView(ui.tv("Matrah: " + Ui.money(b0) + ". Tablo, girdiğiniz tutar matrah kabul edilerek hesaplanır.", 12, ui.muted, false), ui.match(8));
        out.addView(tc);
        out.requestFocus();
    }
}
