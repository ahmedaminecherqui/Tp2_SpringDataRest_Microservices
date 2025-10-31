package ma.emsi.cherqui.appwebclient.controllers;

import ma.emsi.cherqui.appwebclient.services.EtudiantWebClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class WebClientController {
    @Autowired
    EtudiantWebClient etudiantWebClient;
    @GetMapping("/all")
    public Map getEtudiants(){
        return etudiantWebClient.getEtudiants();
    }
    @DeleteMapping("/supp/{p}") //http://localhost:8081/etudiants/supp/2
    public String suppEtudiant(@PathVariable("p") long id){
        return etudiantWebClient.deleteEtudiant(id);
    }

    @PostMapping
    public void addEtudiant(@RequestBody Map<String, Object> etudiant) {
        etudiantWebClient.addEtudiant(etudiant);
    }

}
