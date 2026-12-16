package ec.edu.uce.pa.grupo.u2.vehiculos.infraestructure.interceptor;

import java.time.LocalDateTime;

import ec.edu.uce.pa.grupo.u2.vehiculos.domain.model.Auditoria;
import ec.edu.uce.pa.grupo.u2.vehiculos.domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
public class AuditarInterceptor {
    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke

    public Object auditar(InvocationContext context) throws Exception {

        String nombreMetodo = context.getMethod().getName();
        long tiempoInicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        long tiempoFin = System.currentTimeMillis();

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setFechaEjecucion(LocalDateTime.now());
        auditoria.setDuracionEjecucion((int) (tiempoFin - tiempoInicio));
        this.auditoriaRepository.insertar(auditoria);
        return resultado;

    }

}
