package org.example.bai03_ss15.service;

import lombok.RequiredArgsConstructor;
import org.example.bai03_ss15.model.Order;
import org.example.bai03_ss15.repository.OrderRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Page<Order> getOrderHistory(
            Long userId,
            int page,
            int size,
            String status,
            String sortBy,
            String direction
    ) {
        if (page < 0) page = 0;

        List<String> allowedSortFields = List.of("createdDate", "totalAmount");

        if (!allowedSortFields.contains(sortBy)) {
            sortBy = "createdDate";
        }

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Order> result;

        if (status != null && !status.equalsIgnoreCase("ALL")) {
            result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
        } else {
            result = orderRepository.findByUserId(userId, pageable);
        }

        if (page >= result.getTotalPages() && result.getTotalPages() > 0) {
            page = result.getTotalPages() - 1;
            pageable = PageRequest.of(page, size, sort);

            if (status != null && !status.equalsIgnoreCase("ALL")) {
                result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
            } else {
                result = orderRepository.findByUserId(userId, pageable);
            }
        }

        return result;
    }
}
