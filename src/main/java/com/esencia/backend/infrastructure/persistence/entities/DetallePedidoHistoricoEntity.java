package com.esencia.backend.infrastructure.persistence.entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "detalle_pedido_historico")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedidoHistoricoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private Long idDetalle;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "subtotal", nullable = false)
    private Double subtotal;

    @Column(name = "id_detalle_pedido", nullable = false)
    private Integer idDetallePedido;

    @Column(name = "id_pedido")
    private Long idPedido;

    @Column(name = "id_producto")
    private Long idProducto;

    // No hay un modelo de dominio directo para esta tabla, ya que es histórica.
    // Se puede dejar sin métodos de conversión si no se va a usar en el dominio.
}