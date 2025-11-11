package Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.CONTROLLER;

import Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.EXCEPTION.ExceptionCategoryNotFound;
import Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.EXCEPTION.ExceptionColumnDuplicate;
import Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.MODEL.DtoCurso;
import Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B.SERVICE.ServiceCURSO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Curso")
public class ControllerCurso {
    @Autowired
    private ServiceCURSO SERVICE;

    @GetMapping("/obtener")
    public List<DtoCurso> ObteneR()
    {
        return SERVICE.obtenertodo();
    }

    @PostMapping("/Guardar")
    public ResponseEntity<DtoCurso> Guardar (@Valid @RequestBody  DtoCurso dto){
        DtoCurso Guarda = SERVICE.guardar(dto);
        return ResponseEntity.ok(Guarda);


    }

    @PostMapping("/AgregarCurso")
    private ResponseEntity<Map<String, Object>> inserCategory(@Valid @RequestBody DtoCurso json, HttpServletRequest request){
        try{
            DtoCurso response =SERVICE.Agregar(json);
            if (response == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "Error", "Inserción incorrecta",
                        "Estatus", "Inserción incorrecta",
                        "Descripción", "Verifique los valores"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "Estado", "Completado",
                    "data", response
            ));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "status", "error",
                            "message", "Error al registrar Categoria",
                            "detail", e.getMessage()
                    ));
        }
    }



    @PutMapping("/Editar/{id}")
    public ResponseEntity<?> EditarCurso(
            @PathVariable Long id,
            @Valid @RequestBody DtoCurso Curso,
            BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(errores);
        }

        try{
            DtoCurso CursoActualizado = SERVICE.Actualizar(id, Curso);
            return ResponseEntity.ok(CursoActualizado);
        }
        catch (ExceptionCategoryNotFound e){
            return ResponseEntity.notFound().build();
        }
        catch (ExceptionColumnDuplicate e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(
                    Map.of("error", "Datos duplicados","campo", e.getColumnDuplicate())
            );
        }
    }

    @DeleteMapping("/EliminarCurso/{id}")
    public ResponseEntity<Map<String, Object>> EliminarCurso(@PathVariable Long id) {
        try {
            // Intenta eliminar la categoria usando objeto 'service'
            // Si el metodo delete retorna false (no encontró la categoria)
            if (!SERVICE.Eliminar(id)) {
                // Retorna una respuesta 404 (Not Found) con información detallada
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        // Agrega un header personalizado
                        .header("X-Mensaje-Error", "Categoría no encontrada")
                        // Cuerpo de la respuesta con detalles del error
                        .body(Map.of(
                                "error", "Not found",  // Tipo de error
                                "mensaje", "La categoria no ha sido encontrada",  // Mensaje descriptivo
                                "timestamp", Instant.now().toString()  // Marca de tiempo del error
                        ));
            }

            // Si la eliminación fue exitosa, retorna 200 (OK) con mensaje de confirmación
            return ResponseEntity.ok().body(Map.of(
                    "status", "Proceso completado",  // Estado de la operación
                    "message", "Categoría eliminada exitosamente"  // Mensaje de éxito
            ));

        } catch (Exception e) {
            // Si ocurre cualquier error inesperado, retorna 500 (Internal Server Error)
            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "Error",  // Indicador de error
                    "message", "Error al eliminar la categoría",  // Mensaje general
                    "detail", e.getMessage()  // Detalles técnicos del error (para debugging)
            ));
        }
    }



}
