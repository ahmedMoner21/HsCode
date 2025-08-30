package com.HSCODE.HsCode.controller;

import com.HSCODE.HsCode.entity.HsCode;
import com.HSCODE.HsCode.service.HsCodeService;
import com.HSCODE.HsCode.service.HsCodeServiceInterface;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/hscode")
public class HsCodeController {

    private final HsCodeServiceInterface service;

    public HsCodeController(HsCodeServiceInterface service){
        this.service = service;
    }

    @GetMapping("/all")
    public List<HsCode> getAll(){
        return service.getAllHsCodes();
    }

    @PostMapping("/create")
    public Object createHsCode(@RequestBody HsCode hsCode){
        if (service.findHsCodeByCodeExist(hsCode.getHsCode())){
            return "this HsCode already used";
        }else{
            return service.createHsCode(hsCode);
        }
    }

    @GetMapping("/select/{id}")
    public HsCode selectOne(@PathVariable Long id){ //@PathVariable make code can read the id from the URL
        return service.findHsCodeById(id)
                .orElseThrow(() -> new RuntimeException("HsCode not found")); // if the hscode with this id does not exits will send this error msg
    }

    @GetMapping("/get/{code}")
    public HsCode selectOneByCode(@PathVariable Double code){
        return service.findHsCodeByCode(code)
                .orElseThrow(() -> new RuntimeException("HsCode not found")); // if the hscode with this id does not exits will send this error msg
    }

    @PutMapping("/update/{id}")
    public Object update(@PathVariable Long id, @RequestBody HsCode hsCode) {
        if (service.existsById(id)){
            return service.updateHsCode(id, hsCode);
        }else{
            return "this HsCode does not exist ";
        }
    }

    @DeleteMapping("delete/{id}")
    public String delete(@PathVariable Long id){

        if (service.existsById(id)){
            service.deleteHsCode(id);
            return "the hscode deleted successfully";
        }else {
            return "this HsCode does not exist ";
        }
    }


}
