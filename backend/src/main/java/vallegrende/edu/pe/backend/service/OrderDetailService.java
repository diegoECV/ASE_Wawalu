package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.OrderDetail;
import vallegrende.edu.pe.backend.repository.OrderDetailRepository;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderDetailService {
    private final OrderDetailRepository repository;

    public List<OrderDetail> getAll() {
        return repository.findAll();
    }

    public Optional<OrderDetail> getById(Integer id) {
        return repository.findById(id);
    }

    public OrderDetail create(OrderDetail entity) {
        return repository.save(entity);
    }

    public OrderDetail update(Integer id, OrderDetail entityDetails) {
        return repository.findById(id).map(existing -> {
            existing.setQuantity(entityDetails.getQuantity());
            existing.setUnitPrice(entityDetails.getUnitPrice());
            existing.setTotalPrice(entityDetails.getTotalPrice());
            existing.setSelectedSize(entityDetails.getSelectedSize());
            existing.setSelectedColor(entityDetails.getSelectedColor());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("OrderDetail not found with id " + id));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
