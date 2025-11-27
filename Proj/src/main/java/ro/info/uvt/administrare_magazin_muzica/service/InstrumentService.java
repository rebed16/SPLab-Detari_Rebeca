package ro.info.uvt.administrare_magazin_muzica.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.info.uvt.administrare_magazin_muzica.model.Instrument;
import ro.info.uvt.administrare_magazin_muzica.repository.InstrumentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class InstrumentService {

    @Autowired
    private InstrumentRepository instrumentRepository;

    public List<Instrument> getAll() {
        return instrumentRepository.findAll();
    }

    public Optional<Instrument> getById(Long id) {
        return instrumentRepository.findById(id);
    }

    public Instrument add(Instrument i) {
        return instrumentRepository.save(i);
    }

    public Instrument update(Long id, Instrument updated) {
        if(instrumentRepository.existsById(id)) {
            updated.setId(id);
            return instrumentRepository.save(updated);
        }
        return null;
    }

    public void delete(Long id) {
        instrumentRepository.deleteById(id);
    }
}
