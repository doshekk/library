package com.library;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface LibraryLoanRepository extends MongoRepository<LibraryLoan, String> { }
