package com.library.repository;

import com.library.entity.BookCopy;
import com.library.entity.CopyStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookCopyRepository extends JpaRepository<BookCopy, Long> {
    List<BookCopy> findByBookBookId(Long bookId);
    List<BookCopy> findByCopyStatus(CopyStatus copyStatus);
    boolean existsByAccessionNumber(String accessionNumber);
}
