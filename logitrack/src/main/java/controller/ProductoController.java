package controller;

import dto.request.ProductoRequest;
import dto.response.ProductoResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import service.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@Tag(
        name = "Productos",
        description = "Administración, consulta y actualización de productos de Bake Track"
)
public class ProductoController {

    private final ProductoService productoService;

    @PostMapping
    @Operation(
            summary = "Registrar producto",
            description = "Registra un nuevo producto en el sistema."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Producto registrado correctamente"),
            @ApiResponse(responseCode = "400", description = "Los datos del producto son inválidos"),
            @ApiResponse(responseCode = "409", description = "El producto ya se encuentra registrado")
    })
    public ResponseEntity<ProductoResponse> registrarProducto(
            @Valid @RequestBody ProductoRequest dto) {

        ProductoResponse respuesta = productoService.registrarProducto(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping
    @Operation(
            summary = "Listar todos los productos",
            description = "Obtiene el listado general de productos registrados en Bake Track."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Productos consultados correctamente")
    })
    public ResponseEntity<List<ProductoResponse>> listarProductos() {

        List<ProductoResponse> productos = productoService.listarProductos();

        return ResponseEntity.ok(productos);
    }

    @DeleteMapping("/{idProducto}")
    @Operation(
            summary = "Eliminar producto",
            description = "Elimina un producto mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Producto eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<Void> eliminarProducto(
            @Parameter(description = "Identificador del producto", example = "1")
            @PathVariable Integer idProducto) {

        productoService.eliminarProducto(idProducto);

        return ResponseEntity.noContent().build();
    }
}
