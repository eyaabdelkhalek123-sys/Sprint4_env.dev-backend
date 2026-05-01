package com.eya.films.restcontrollers;
import java.io.IOException;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.eya.films.entities.Film;
import com.eya.films.service.FilmService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class FilmRESTController {
    @Autowired
    FilmService filmService;
    //@RequestMapping(method = RequestMethod.GET)
    @RequestMapping(path="all",method =RequestMethod.GET)
    public List<Film> getAllFilms() {
        return filmService.getAllFilms();
    }
    @RequestMapping(value="/getbyid/{id}",method = RequestMethod.GET)
    public Film getFilmById(@PathVariable("id") Long id) {
        return filmService.getFilm(id);
    }
    @RequestMapping(path="/addfil",method = RequestMethod.POST)
    public Film createFilm(@RequestBody Film Film) {
        return filmService.saveFilm(Film);
    }
    @RequestMapping(path="/updatefil/{id}",method = RequestMethod.PUT)
    public Film updateFilm(@RequestBody Film Film) {
        return filmService.updateFilm(Film);
    }
    
    /*//@RequestMapping(method = RequestMethod.PUT) 
	@PutMapping("/updatefil/{id}")
	public Film updateFilm(@PathVariable("id") Long id ,@RequestBody Film film) {
		film.setIdFilm(id);
		return filmService.updateFilm(film); 
	} 
*/
    
    @RequestMapping(value="/delfil/{id}",method = RequestMethod.DELETE)
    public void deleteGame(@PathVariable("id") Long id)
    {
        filmService.deleteFilmById(id);
    }
    @RequestMapping(value="/filsgen/{idGen}",method = RequestMethod.GET)
    public List<Film> getFilmsByGenId(@PathVariable("idGen") Long idGen) {
        return filmService.findByGenreIdGen(idGen);
    }
    
    @RequestMapping(value="/filsByName/{nom}",method = RequestMethod.GET) 
	public List<Film> findByNomFilmContains(@PathVariable("nom") String nom) { 
	  return filmService.findByNomFilmContains(nom); 
	} 

    @PostMapping("/image/uploadFS/{idFilm}")
	public ResponseEntity<?> uploadImageFS(@RequestParam("image") MultipartFile file,
	                                       @PathVariable("idFilm") Long idFilm) throws IOException {
	    filmService.uploadImageFS(file, idFilm);
	    return ResponseEntity.ok().build();
	}
    
    @RequestMapping(value = "/auth", method = RequestMethod.GET)
    public Authentication getAuth(Authentication auth) {
        return auth;
    }

}