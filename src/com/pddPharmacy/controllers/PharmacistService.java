package com.pddPharmacy.controllers;

import com.pddPharmacy.data.models.Drug;
import com.pddPharmacy.data.repositories.Drugs;
import com.pddPharmacy.dtos.request.AddDrugRequest;
import com.pddPharmacy.dtos.response.AddDrugResponse;

import static com.pddPharmacy.utils.Mapper.map;

public class PharmacistService {

    private Drugs drugs = new Drugs();

    public AddDrugResponse addDrug(AddDrugRequest addDrugRequest){
        Drug drug = map(addDrugRequest);
        Drug savedDrug = drugs.save(drug);
        return null;

    }

}
