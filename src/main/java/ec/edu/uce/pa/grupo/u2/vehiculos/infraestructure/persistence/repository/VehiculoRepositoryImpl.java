package ec.edu.uce.pa.grupo.u2.vehiculos.infraestructure.persistence.repository;

import java.util.List;

import ec.edu.uce.pa.grupo.u2.vehiculos.domain.model.Vehiculo;
import ec.edu.uce.pa.grupo.u2.vehiculos.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Vehiculo consultar(Integer id) {
        return this.entityManager.find(Vehiculo.class, id);
    }

    @Override
    public void insertar(Vehiculo vehiculo) {

        this.entityManager.persist(vehiculo);
    }

    @Override
    public void eliminar(Integer id) {

        this.entityManager.remove(this.consultar(id));

    }

    @Override
    public void actualizar(Vehiculo vehiculo) {

        this.entityManager.merge(vehiculo);
    }

    @Override
    public Vehiculo buscarPorPlacas(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa",
                Vehiculo.class);
        query.setParameter("placa", placa);
        return query.getSingleResult();
    }

    @Override
    public List<Vehiculo> buscarPorPrecio(Double precio) {

        TypedQuery<Vehiculo> query = this.entityManager.createNamedQuery("Vehiculo.buscraPrecioSuperior",
                Vehiculo.class);
        query.setParameter("precio", precio);
        return query.getResultList();

    }

    @Override
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMaximo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorFiltros'");
    }

}