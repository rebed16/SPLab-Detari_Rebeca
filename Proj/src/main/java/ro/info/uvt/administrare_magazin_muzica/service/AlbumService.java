package ro.info.uvt.administrare_magazin_muzica.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.info.uvt.administrare_magazin_muzica.model.Album;
import ro.info.uvt.administrare_magazin_muzica.repository.AlbumRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AlbumService {

    @Autowired
    private AlbumRepository albumRepository;

    public List<Album> getAll() {
        return albumRepository.findAll();
    }

    public Optional<Album> getById(Long id) {
        return albumRepository.findById(id);
    }

    public Album add(Album album) {
        return albumRepository.save(album);
    }

    public Album update(Long id, Album updated) {
        if(albumRepository.existsById(id)) {
            updated.setId(id);
            return albumRepository.save(updated);
        }
        return null;
    }

    public void delete(Long id) {
        albumRepository.deleteById(id);
    }
}
