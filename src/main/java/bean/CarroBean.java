package bean;

import java.io.Serializable;
import java.lang.annotation.Inherited;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j;

import model.Carro;
import model.Tipo;
import service.CarroService;

@Log4j
@Getter
@Setter
@Named
@ViewScoped
public class CarroBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Carro> carro = new ArrayList();
    private Carro carro;

    @Inject
    private CarroService carroService;
}