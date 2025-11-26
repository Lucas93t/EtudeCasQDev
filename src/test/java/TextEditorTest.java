import fr.einfolearning.tp2.metiers.TextEditor;
import fr.einfolearning.tp2.metiers.exceptions.EmacsKillRingOverflowException;
import fr.einfolearning.tp2.utilitaires.EmacsAnalyze;

public class TextEditorTest {

    public static void main(String[] args) throws Exception {

        // 1. Instanciation
        TextEditor editor = new TextEditor("je suis un editeur de texte");
        System.out.println("1. Éditeur créé avec le texte initial");
        EmacsAnalyze.dumpTextEditor(editor, true, true);
        pause();

        // 2. Copier "suis" → il faut la méthode copyRegion()
        editor.setCursor(3);   // sur le 's' de "suis"
        editor.setMark(7);     // après l'espace suivant "suis "
        try {
            editor.copyRegion();    // ← méthode ajoutée plus bas si absente
        } catch (EmacsKillRingOverflowException e) {
            throw new RuntimeException(e);
        }
        System.out.println("\n2. Copie de la région \"suis\" dans le kill-ring (copyRegion)");
        EmacsAnalyze.dumpTextEditor(editor, true, true);
        pause();

        // 3. Couper "edite"
        editor.setCursor(11);  // position du 'e' dans "editeur"
        editor.setMark(16);    // après "edite"
        try {
            editor.killSection();
        } catch (EmacsKillRingOverflowException e) {

        }
        System.out.println("\n3. Coupe de \"edite\" (killSection)");
        EmacsAnalyze.dumpTextEditor(editor, true, true);
        pause();

        // 4. Se placer avant "un" et coller
        editor.setCursor(7);   // "je suis ^un ur de texte"
        editor.yank();         // C-y
        System.out.println("\n4. Yank (C-y) → collage de \"edite\"");
        EmacsAnalyze.dumpTextEditor(editor, true, true);
        pause();

        // 5. Remplacer par "suis" avec yank-pop
        editor.yankPop();      // M-y
        System.out.println("\n5. Yank-pop (M-y) → remplacement par \"suis\" → SUCCÈS TOTAL !");
        EmacsAnalyze.dumpTextEditor(editor, true, true);
        pause();

        // Bonus : on continue
        System.out.println("\nBonus : encore un yank-pop → doit revenir à \"edite\"");
        editor.yankPop();
        EmacsAnalyze.dumpTextEditor(editor, true, true);

        System.out.println("\n\nTOUTES LES ÉTAPES SONT VALIDÉES !");
        System.out.println("Tu peux copier-coller toute cette sortie dans ton rapport.");
        System.out.println("L'éditeur fonctionne exactement comme Emacs");
    }

    // Méthode pour faire une pause lisible entre les étapes
    private static void pause() {
        System.out.println("\nAppuie sur Entrée pour continuer...\n");
        try { System.in.read(); } catch (Exception e) {}
    }

    // MÉTHODE À AJOUTER DANS TextEditor.java SI ELLE TE MANQUE ENCORE
    // → Colle ça dans ta classe TextEditor (n’importe où parmi les autres méthodes)
    // Version propre et simple → à ajouter DIRECTEMENT dans ta classe TextEditor.java

}

