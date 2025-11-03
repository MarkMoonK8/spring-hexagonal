package com.example.spring.hexagonal.application.service;

import com.example.spring.hexagonal.application.constant.ServiceErrorCode;
import com.example.spring.hexagonal.application.exception.ServiceException;
import com.example.spring.hexagonal.application.mapper.FoodCommandToDomainMapper;
import com.example.spring.hexagonal.application.port.in.FoodUseCase;
import com.example.spring.hexagonal.application.port.in.command.CreateFoodCommand;
import com.example.spring.hexagonal.application.port.in.command.UpdateFoodAvailabilityCommand;
import com.example.spring.hexagonal.application.port.in.command.UpdateFoodInfoCommand;
import com.example.spring.hexagonal.application.port.in.command.UpdateFoodPriceCommand;
import com.example.spring.hexagonal.domain.model.Food;
import com.example.spring.hexagonal.domain.service.FoodDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


/**
 * 도메인 비즈니스랄것도 없이 storage port 만 호출한다면 여기서 도메인서비스를 사용하지 않고 바로 storage 를 써도 무방합니다.
 * 다만 구조적 계층을 유지하고, 확장성을 고려하고 싶을땐 이와 같이 구성합니다.
 * application service (흐름 제어) -> domain service (도메인 비즈니스) -> storage adapter (영속성)
 */
@Service
@RequiredArgsConstructor
@Transactional
public class FoodApplicationService implements FoodUseCase {
    
    private final FoodDomainService foodDomainService;
    private final FoodCommandToDomainMapper mapper;
    
    @Override
    /**
     * @Transactional 은 원칙적으로는 Infra 어노테이션입니다.
     * Application Service 는 도메인을 총괄한 전체 로직을 제어하므로 Application Service 에서 열고 닫습니다.
     *
     * PS. 그러나 상황에 따라 항상 그럴수없습니다. 경우에 따라서는 성능이나 제약을 위해 domain, storage adapter 에 붙힐수도 있겠죠.
     *
     */
    // @Transactional
    public Food createFood(CreateFoodCommand command) {
        Food food = mapper.toDomain(command);
        return foodDomainService.createFood(food);
    }

    @Override
    @Transactional(readOnly = true)
    public Food getFoodById(Long id) {
        return foodDomainService.getFoodById(id)
                .orElseThrow(() -> new ServiceException(ServiceErrorCode.ENTITY_NOT_FOUND));
    }


}
