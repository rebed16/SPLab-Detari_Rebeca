package ro.info.uvt.administrare_magazin_muzica.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ro.info.uvt.administrare_magazin_muzica.model.Instrument;
import ro.info.uvt.administrare_magazin_muzica.service.InstrumentService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/instrument")
public class InstrumentController {

    @Autowired
    private InstrumentService instrumentService;

    @GetMapping
    public List<Instrument> getAll() {
        return instrumentService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Instrument> getById(@PathVariable Long id) {
        return instrumentService.getById(id);
    }

    @PostMapping
    public Instrument add(@RequestBody Instrument i) {
        return instrumentService.add(i);
    }

    @PutMapping("/{id}")
    public Instrument update(@PathVariable Long id, @RequestBody Instrument i) {
        return instrumentService.update(id, i);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        instrumentService.delete(id);
    }
}
