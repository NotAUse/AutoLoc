package tn.esprit.yassinezouari4iot3.Services;

import tn.esprit.yassinezouari4iot3.Domain.Employe;

import java.util.List;

public interface IemployeService
{
    Employe createEmploye(Employe employe);
    Employe getEmployeById(Long id);
    Employe updateEmploye(Employe employe);
    void deleteEmploye(Long id);
    List<Employe> getAllEmployes();
}
