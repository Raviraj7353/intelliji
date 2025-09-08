//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Main {
    private int id;
    public static void main(String[] args) {
        Main main = new Main();
        main.setId(78);
        System.out.println(main.getId());
    }
}