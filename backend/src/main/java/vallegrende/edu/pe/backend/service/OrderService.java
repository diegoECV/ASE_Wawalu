package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.Order;
import vallegrende.edu.pe.backend.repository.OrderRepository;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Optional<Order> getById(Integer id) {
        return repository.findById(id);
    }

    public Order create(Order entity) {
        return repository.save(entity);
    }

    public Order update(Integer id, Order entityDetails) {
        return repository.findById(id).map(existing -> {
            existing.setSubtotal(entityDetails.getSubtotal());
            existing.setTaxAmount(entityDetails.getTaxAmount());
            existing.setShippingAmount(entityDetails.getShippingAmount());
            existing.setDiscountAmount(entityDetails.getDiscountAmount());
            existing.setTotalAmount(entityDetails.getTotalAmount());
            existing.setStatusId(entityDetails.getStatusId());
            existing.setPaymentMethodId(entityDetails.getPaymentMethodId());
            existing.setPaymentStatusId(entityDetails.getPaymentStatusId());
            existing.setShippingAddress(entityDetails.getShippingAddress());
            existing.setBillingAddress(entityDetails.getBillingAddress());
            existing.setTrackingNumber(entityDetails.getTrackingNumber());
            existing.setDeliveryDate(entityDetails.getDeliveryDate());
            existing.setNotes(entityDetails.getNotes());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Order not found with id " + id));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
