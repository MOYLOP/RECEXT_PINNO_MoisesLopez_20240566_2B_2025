package Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.SERVICE;

import Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.ENTITY.EntityCurso;
import Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.EXCEPTION.ErrorGuardar;
import Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.EXCEPTION.ExceptionCursoRegister;
import Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.EXCEPTION.ExceptionNoFound;
import Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.MODEL.DtoCurso;
import Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.REPOSITORY.RepositoryCurso;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ServiceCURSO {

    @Autowired
    private RepositoryCurso REPO;


    public List<DtoCurso> obtenertodo(){
        List<EntityCurso> Curso = REPO.findAll();
        return Curso.stream()
                .map(this::ConvertirDto)
                .collect(Collectors.toList());

    }

    private DtoCurso ConvertirDto(EntityCurso entity) {
        DtoCurso dtoCurso = new DtoCurso();
        dtoCurso.setIdCurso(entity.getIdcurso());
        dtoCurso.setNombreCurso(entity.getNombreCurso());
        dtoCurso.setDescripcion(entity.getDescripcionCurso());
        dtoCurso.setInstructor(entity.getInstructorcurso());
        dtoCurso.setFechaInicio(entity.getFechaInICIO());
        dtoCurso.setCupoMaximo(entity.getCupoMaximo());
        dtoCurso.setFechaFin(entity.getFechaFin());
        dtoCurso.setActivo(entity.getActivo());
        dtoCurso.setFechaCreacion(entity.getFechacreacion());

        return dtoCurso;
    }

    public DtoCurso guardar(@Valid DtoCurso dto) {

        if (dto == null ||
        dto.getIdCurso() == null ||
        dto.getNombreCurso() == null ||
        dto.getDescripcion() == null ||
        dto.getInstructor() == null ||
        dto.getFechaInicio() == null ||
        dto.getCupoMaximo() == null ||
        dto.getFechaFin() == null ||
        dto.getActivo() == null ||
        dto.getFechaCreacion() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Campos requeridos vacios");
        }
        try {
            EntityCurso entit = new EntityCurso();
            entit.setIdcurso(dto.getIdCurso());
            entit.setNombreCurso(dto.getNombreCurso());
            entit.setDescripcionCurso(dto.getDescripcion());
            entit.setDescripcionCurso(dto.getDescripcion());
            entit.setFechaInICIO(dto.getFechaInicio());
            entit.setCupoMaximo(dto.getCupoMaximo());
            entit.setFechaFin(dto.getFechaFin());
            entit.setActivo(dto.getActivo());
            entit.setFechacreacion(dto.getFechaCreacion());
            EntityCurso Entity = REPO.save(entit);
            return ConvertirDto(entit);
        }catch (Exception e)
        {
            log.error("Error al guardar" + e.getMessage());
            throw new ErrorGuardar("Error al guardar");
        }
    }

    public DtoCurso Agregar(@Valid DtoCurso json) {
        if (json == null){
            throw new IllegalArgumentException("La información del producto no puede ser nulo");
        }
        try{
            EntityCurso objData = ConvertirAEntity(json);
            EntityCurso productoGuardado = REPO.save(objData);
            return ConvertirDto(productoGuardado);
        }catch (Exception e){
            log.error("Error al registrar el producto" + e.getMessage());
            throw new ExceptionCursoRegister("El producto no pudo ser registrado");
        }

    }

    private EntityCurso ConvertirAEntity(@Valid DtoCurso json) {
        EntityCurso entit = new EntityCurso();
        entit.setIdcurso(json.getIdCurso());
        entit.setNombreCurso(json.getNombreCurso());
        entit.setDescripcionCurso(json.getDescripcion());
        entit.setDescripcionCurso(json.getDescripcion());
        entit.setFechaInICIO(json.getFechaInicio());
        entit.setCupoMaximo(json.getCupoMaximo());
        entit.setFechaFin(json.getFechaFin());
        entit.setActivo(json.getActivo());
        entit.setFechacreacion(json.getFechaCreacion());

        return entit;

    }

    public DtoCurso Actualizar(Long id, @Valid DtoCurso json) {

        EntityCurso CursoExistente = (EntityCurso) REPO.findById(id).orElseThrow(()-> new ExceptionNoFound("Curso nO existente"));
        CursoExistente.setIdcurso(json.getIdCurso());
        CursoExistente.setNombreCurso(json.getNombreCurso());
        CursoExistente.setDescripcionCurso(json.getDescripcion());
        CursoExistente.setDescripcionCurso(json.getDescripcion());
        CursoExistente.setFechaInICIO(json.getFechaInicio());
        CursoExistente.setCupoMaximo(json.getCupoMaximo());
        CursoExistente.setFechaFin(json.getFechaFin());
        CursoExistente.setActivo(json.getActivo());
        CursoExistente.setFechacreacion(json.getFechaCreacion());

        EntityCurso Curso = REPO. save(CursoExistente);
        return ConvertirDto(Curso);
    }

    public boolean Eliminar(Long id) {

        //1. Verificar la existencia del producto
        EntityCurso existencia = (EntityCurso) REPO.findById(id).orElse(null);
        //2. Si el valor existe lo elimina
        if (existencia != null){
            REPO.deletById(id);
            return true;
        }
        return false;
    }
}
