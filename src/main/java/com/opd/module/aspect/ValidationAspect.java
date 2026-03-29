package com.opd.module.aspect;

import com.opd.module.annotation.ValidateBusinessRule;
import com.opd.module.annotation.ValidateEntity;
import com.opd.module.exception.ResourceNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

@Aspect
@Component
@Slf4j
public class ValidationAspect {

    @Autowired
    private ApplicationContext applicationContext;

    @Before("@annotation(validateEntity)")
    public void validateEntityExists(JoinPoint joinPoint, ValidateEntity validateEntity) {
        log.info("AOP: Validating entity existence for {}", validateEntity.entityClass().getSimpleName());

        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        Parameter[] parameters = method.getParameters();
        Object[] args = joinPoint.getArgs();

        // Find the ID parameter
        Long entityId = null;
        String idParamName = validateEntity.idParam();

        for (int i = 0; i < parameters.length; i++) {
            if (parameters[i].getName().equals(idParamName) || parameters[i].getType().equals(Long.class)) {
                entityId = (Long) args[i];
                break;
            }
        }

        if (entityId == null) {
            throw new IllegalArgumentException("ID parameter not found in method signature");
        }

        // Get the repository for the entity
        String repositoryBeanName = getRepositoryBeanName(validateEntity.entityClass());
        JpaRepository repository = (JpaRepository) applicationContext.getBean(repositoryBeanName);

        // Check if entity exists
        if (!repository.existsById(entityId)) {
            String entityName = validateEntity.entityClass().getSimpleName();
            throw new ResourceNotFoundException(entityName + " not found with id: " + entityId);
        }

        log.info("AOP: Entity validation passed for {} with id: {}", validateEntity.entityClass().getSimpleName(),
                entityId);
    }

    @Before("@annotation(validateBusinessRule)")
    public void validateBusinessRule(JoinPoint joinPoint, ValidateBusinessRule validateBusinessRule) {
        log.info("AOP: Validating business rule: {}", validateBusinessRule.value());
        // Business rule validation logic can be added here
        // This is a placeholder for custom business validations
    }

    private String getRepositoryBeanName(Class<?> entityClass) {
        String entityName = entityClass.getSimpleName();
        return Character.toLowerCase(entityName.charAt(0)) + entityName.substring(1) + "Repository";
    }
}

