package com.pddPharmacy.controllers;

import com.pddPharmacy.dtos.request.AddDrugRequest;
import com.pddPharmacy.dtos.response.AddDrugResponse;
import com.pddPharmacy.services.PharmacistServices;

public class PharmacistController {

    private PharmacistService pharmacistService = new PharmacistService();

    public AddDrugResponse recordNewDrug(AddDrugRequest addDrugRequest){
        return pharmacistService.addDrug(addDrugRequest);

    }
}
