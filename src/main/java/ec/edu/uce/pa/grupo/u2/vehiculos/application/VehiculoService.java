package ec.edu.uce.pa.grupo.u2.vehiculos.application;

import ec.edu.uce.pa.grupo.u2.vehiculos.domain.model.Vehiculo;
import ec.edu.uce.pa.grupo.u2.vehiculos.domain.repository.VehiculoRepository;
import ec.edu.uce.pa.grupo.u2.vehiculos.infraestructure.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    @Auditar
    public Vehiculo consultar(Integer id) {
        return this.vehiculoRepository.consultar(id);
    }

}
