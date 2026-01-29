package com.bookmanagement.quickstartproject.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "book")
public class BookEntity {

    @Id
    private Long isbn;
    private String title;

    @JoinColumn(name="author_id")
    @ManyToOne(cascade = CascadeType.ALL)
    private AuthorEntity author;
}
