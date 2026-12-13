package tn.esprit.yassinezouari4iot3.Services.Impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.yassinezouari4iot3.Domain.Employe;
import tn.esprit.yassinezouari4iot3.Repositories.IemployeRepository;
import tn.esprit.yassinezouari4iot3.Services.IemployeService;

import java.util.List;

@AllArgsConstructor
@Service
public class EmployeService implements IemployeService
{
    private IemployeRepository employeRepository;

    @Override
    public Employe createEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public Employe getEmployeById(Long id) {
        return employeRepository.findById(id).orElse(null);
    }

    @Override
    public Employe updateEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public void deleteEmploye(Long id) {
        employeRepository.deleteById(id);
    }

    @Override
    public List<Employe> getAllEmployes() {
        return employeRepository.findAll();
    }
}
