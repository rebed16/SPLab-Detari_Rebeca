package ro.info.uvt.administrare_magazin_muzica.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ro.info.uvt.administrare_magazin_muzica.model.Album;
import ro.info.uvt.administrare_magazin_muzica.service.AlbumService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/album")
public class AlbumController {

    @Autowired
    private AlbumService albumService;

    @GetMapping
    public List<Album> getAll() {
        return albumService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Album> getById(@PathVariable Long id) {
        return albumService.getById(id);
    }

    @PostMapping
    public Album add(@RequestBody Album a) {
        return albumService.add(a);
    }

    @PutMapping("/{id}")
    public Album update(@PathVariable Long id, @RequestBody Album a) {
        return albumService.update(id, a);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        albumService.delete(id);
    }
}
