package book.example.book.Bookrepository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import book.example.book.Model.Books;

@Repository
public interface BookRepo extends JpaRepository<Books,Long> {

}
