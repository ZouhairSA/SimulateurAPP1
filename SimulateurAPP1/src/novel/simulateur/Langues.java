package novel.simulateur;

import java.util.HashMap;
import java.util.Map;

public class Langues {
    public static final int FR = 0, EN = 1, ES = 2, AR = 3;
    private int lang;
    private Map<String, String[]> d;

    public Langues(int lang) {
        this.lang = lang;
        d = new HashMap<>();

        d.put("victime_detectee", new String[]{
            "Victime détectée !", "Victim detected!", "¡Víctima detectada!", "تم اكتشاف ضحية!"
        });
        d.put("gravite_prefix", new String[]{
            "Gravité : ", "Severity: ", "Gravedad: ", "الخطورة: "
        });
        d.put("niveau_0", new String[]{"Léger", "Mild", "Leve", "خفيف"});
        d.put("niveau_1", new String[]{"Moyen", "Moderate", "Moderado", "متوسط"});
        d.put("niveau_2", new String[]{"Grave", "Severe", "Grave", "خطير"});
    }

    public String t(String key) {
        String[] arr = d.get(key);
        if (arr == null) return key;
        if (lang < 0 || lang >= arr.length) return arr[0];
        return arr[lang];
    }

    public String graviteLabel(int idx) {
        return t("niveau_" + idx);
    }
}
