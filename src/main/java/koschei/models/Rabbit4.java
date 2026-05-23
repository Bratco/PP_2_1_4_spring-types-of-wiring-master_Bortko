package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Rabbit4 {
    private Duck5 duck;

    @Autowired
    public void setDuck5(Duck5 duck) {
        this.duck = duck;
    }

    public Duck5 getDuck5() {
        return duck;
    }

    @Override
    public String toString() {
        return ", в зайце утка " + duck.toString();
    }
}
