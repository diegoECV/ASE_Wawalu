#!/bin/bash

PACKAGE_MODEL="vallegrende.edu.pe.backend.model"
PACKAGE_REPO="vallegrende.edu.pe.backend.repository"
PACKAGE_SERVICE="vallegrende.edu.pe.backend.service"
PACKAGE_REST="vallegrende.edu.pe.backend.rest"

DIR_MODEL="src/main/java/vallegrende/edu/pe/backend/model"
DIR_REPO="src/main/java/vallegrende/edu/pe/backend/repository"
DIR_SERVICE="src/main/java/vallegrende/edu/pe/backend/service"
DIR_REST="src/main/java/vallegrende/edu/pe/backend/rest"

generate_master() {
    ENTITY_NAME=$1
    TABLE_NAME=$2
    COL_NAME=$3

    # Model
    cat <<EOF > $DIR_MODEL/${ENTITY_NAME}.java
package $PACKAGE_MODEL;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "$TABLE_NAME")
public class $ENTITY_NAME {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "$COL_NAME", nullable = false, unique = true, length = 50)
    private String name;
}
EOF

    # Repository
    cat <<EOF > $DIR_REPO/${ENTITY_NAME}Repository.java
package $PACKAGE_REPO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import $PACKAGE_MODEL.$ENTITY_NAME;

@Repository
public interface ${ENTITY_NAME}Repository extends JpaRepository<$ENTITY_NAME, Integer> {
}
EOF

    # Service
    cat <<EOF > $DIR_SERVICE/${ENTITY_NAME}Service.java
package $PACKAGE_SERVICE;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import $PACKAGE_MODEL.$ENTITY_NAME;
import $PACKAGE_REPO.${ENTITY_NAME}Repository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ${ENTITY_NAME}Service {
    private final ${ENTITY_NAME}Repository repository;

    public List<$ENTITY_NAME> getAll() {
        return repository.findAll();
    }
}
EOF

    # Controller
    ENDPOINT_NAME=$(echo $TABLE_NAME | sed -e 's/_/-/g')
    cat <<EOF > $DIR_REST/${ENTITY_NAME}Controller.java
package $PACKAGE_REST;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import $PACKAGE_MODEL.$ENTITY_NAME;
import $PACKAGE_SERVICE.${ENTITY_NAME}Service;

import java.util.List;

@RestController
@RequestMapping("/api/master/${ENDPOINT_NAME}")
@RequiredArgsConstructor
public class ${ENTITY_NAME}Controller {
    private final ${ENTITY_NAME}Service service;

    @GetMapping
    public List<$ENTITY_NAME> getAll() {
        return service.getAll();
    }
}
EOF
}

generate_master "MasterRelationship" "master_relationships" "relationship_name"
generate_master "MasterStudentStatus" "master_student_statuses" "status_name"
generate_master "MasterContactType" "master_contact_types" "type_name"
generate_master "MasterPriority" "master_priorities" "priority_name"
generate_master "MasterStatus" "master_statuses" "status_name"
generate_master "MasterProductCategory" "master_product_categories" "category_name"
generate_master "MasterOrderStatus" "master_order_statuses" "status_name"
generate_master "MasterPaymentMethod" "master_payment_methods" "method_name"
generate_master "MasterPaymentStatus" "master_payment_statuses" "status_name"

echo "Master tables generated successfully."
