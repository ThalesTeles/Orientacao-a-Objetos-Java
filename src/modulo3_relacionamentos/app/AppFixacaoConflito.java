import java.util.Timer;
import javax.swing.*;

// Guia 7, exercício de fixação 5: um import de tipo simples decide o conflito com o *.
public class AppFixacaoConflito {

    void main() {
        System.out.println(Timer.class.getName());
        System.out.println(javax.swing.Timer.class.getName());
        System.out.println(JButton.class.getName());
    }
}
