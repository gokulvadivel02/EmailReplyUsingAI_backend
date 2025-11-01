package in.reo.AI_email_replay.layers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@CrossOrigin(origins = "*")
public class EmailGeneratorController {

    private  final EmailGeneratorService emailGeneratorService ;

    public EmailGeneratorController(EmailGeneratorService emailGeneratorService) {
        this.emailGeneratorService = emailGeneratorService;
    }

    @PostMapping("/generate")
    public ResponseEntity<String> generate(@RequestBody EmailRequest emailRequest){
        String response = emailGeneratorService.generateEmailReplay(emailRequest) ;
        return ResponseEntity.ok(response );
    }
}
