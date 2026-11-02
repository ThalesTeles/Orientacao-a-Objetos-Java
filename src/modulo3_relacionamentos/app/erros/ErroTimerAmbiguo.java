import java.util.*;
import javax.swing.*;

// ERRO INTENCIONAL (Guia 7, exercício de fixação 5): Timer existe em java.util e em javax.swing.
public class ErroTimerAmbiguo {

    void main() {
        System.out.println(Timer.class.getName());
    }
}
