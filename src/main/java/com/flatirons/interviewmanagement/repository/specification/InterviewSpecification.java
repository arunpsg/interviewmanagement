package com.flatirons.interviewmanagement.repository.specification;

import com.flatirons.interviewmanagement.entity.Interview;
import org.springframework.data.jpa.domain.Specification;

public class InterviewSpecification {

    public static Specification<Interview> candidateFirstName(String firstName) {
        return (root, query, cb) ->
                firstName == null ? null :
                        cb.like(
                                cb.lower(root.get("candidate").get("firstName")),
                                "%" + firstName.toLowerCase() + "%"
                        );
    }

    public static Specification<Interview> candidateLastName(String lastName) {
        return (root, query, cb) ->
                lastName == null ? null :
                        cb.like(
                                cb.lower(root.get("candidate").get("lastName")),
                                "%" + lastName.toLowerCase() + "%"
                        );
    }

    public static Specification<Interview> candidateEmail(String email) {
        return (root, query, cb) ->
                email == null ? null :
                        cb.equal(root.get("candidate").get("email"), email);
    }
}