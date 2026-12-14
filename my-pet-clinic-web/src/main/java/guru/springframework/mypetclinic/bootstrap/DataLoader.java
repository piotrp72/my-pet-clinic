package guru.springframework.mypetclinic.bootstrap;

import guru.springframework.mypetclinic.model.Owner;
import guru.springframework.mypetclinic.model.Vet;
import guru.springframework.mypetclinic.services.OwnerService;
import guru.springframework.mypetclinic.services.VetService;
import guru.springframework.mypetclinic.services.map.OwnerServiceMap;
import guru.springframework.mypetclinic.services.map.VetServiceMap;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final OwnerService ownerService;
    private final VetService vetService;

    public DataLoader() {
        this.ownerService = new OwnerServiceMap();
        this.vetService = new VetServiceMap();
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Loading Bootstrap Data");

        System.out.println("Loading owners");
        Owner owner1 = new Owner();
        owner1.setId(1L);
        owner1.setFirstName("John");
        owner1.setLastName("Doe");
        ownerService.save(owner1);

        Owner owner2 = new Owner();
        owner2.setId(2L);
        owner2.setFirstName("Jane");
        owner2.setLastName("Smith");
        ownerService.save(owner2);
        System.out.println("Loaded owners");

        System.out.println("Loading vets");
        Vet vet1 = new Vet();
        vet1.setId(1L);
        vet1.setFirstName("Dr. John");
        vet1.setLastName("Doe");
        vetService.save(vet1);

        Vet vet2 = new Vet();
        vet2.setId(2L);
        vet2.setFirstName("Dr. Jane");
        vet2.setLastName("Doe");
        vetService.save(vet2);

        System.out.println("Loaded vets");
    }
}
