package ro.info.uvt.administrare_magazin_muzica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.info.uvt.administrare_magazin_muzica.model.Instrument;

public interface InstrumentRepository extends JpaRepository<Instrument, Long> {
}
