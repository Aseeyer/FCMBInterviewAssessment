package org.project.datas.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;

@Document(collection = "customers")
@Data
public class Customer {

    @Id
    private String id;

    private String name;

    private CustomerType customerType;

    private LocalDate dateJoined;

    private List<Account> accounts;

}

