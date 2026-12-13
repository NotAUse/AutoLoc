package tn.esprit.yassinezouari4iot3.Services;

import tn.esprit.yassinezouari4iot3.Domain.Maintenance;

import java.util.List;

public interface ImaintenanceService
{
    Maintenance createMaintenance(Maintenance maintenance);
    Maintenance getMaintenanceById(Long id);
    Maintenance updateMaintenance(Maintenance maintenance);
    void deleteMaintenance(Long id);
    List<Maintenance> getAllMaintenances();
}
