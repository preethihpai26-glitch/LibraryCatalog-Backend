package com.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "book_copies", uniqueConstraints = {
        @UniqueConstraint(name = "uk_book_copies_accession", columnNames = "accession_number")
})
public class BookCopy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long copyId;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "book_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_book_copies_book"))
    private Book book;

    @NotBlank
    @Column(name = "accession_number", nullable = false, length = 40)
    private String accessionNumber;

    @Column(length = 100)
    private String shelfLocation;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CopyStatus copyStatus = CopyStatus.AVAILABLE;

    @Column(length = 500)
    private String conditionNotes;

    public Long getCopyId() { return copyId; }
    public void setCopyId(Long copyId) { this.copyId = copyId; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
    public String getAccessionNumber() { return accessionNumber; }
    public void setAccessionNumber(String accessionNumber) { this.accessionNumber = accessionNumber; }
    public String getShelfLocation() { return shelfLocation; }
    public void setShelfLocation(String shelfLocation) { this.shelfLocation = shelfLocation; }
    public CopyStatus getCopyStatus() { return copyStatus; }
    public void setCopyStatus(CopyStatus copyStatus) { this.copyStatus = copyStatus; }
    public String getConditionNotes() { return conditionNotes; }
    public void setConditionNotes(String conditionNotes) { this.conditionNotes = conditionNotes; }
}
