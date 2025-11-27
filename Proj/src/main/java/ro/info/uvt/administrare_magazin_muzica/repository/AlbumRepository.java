package ro.info.uvt.administrare_magazin_muzica.repository;

import ro.info.uvt.administrare_magazin_muzica.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlbumRepository extends JpaRepository<Album, Long> {
}