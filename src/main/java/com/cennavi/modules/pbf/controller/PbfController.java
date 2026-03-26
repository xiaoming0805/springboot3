package com.cennavi.modules.pbf.controller;

import com.cennavi.modules.pbf.service.PbfService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


/**
 *  需要引入vector-1.0.jar
 * Created by sunpengyan on 2022/2/15.
 */
@Tag(name = "pbf 接口", description = "pbf")
@RestController
@RequestMapping("pbf")
public class PbfController {

    @Autowired
    PbfService pbfService;

    /**
     * 获取设备、pbf方式
     * @param x
     * @param y
     * @param z
     * @return
     */
    @Operation(summary = "获取 pbf 格式的设备列表", description = "{\'source-layer\':\'deviceData\'}")
    @GetMapping(value = "/listDevicePbf/{z}/{x}/{y}")
    public byte[] listDevicePbf(@PathVariable("z") int z, @PathVariable("x") int x, @PathVariable("y") int y ){
        byte[] bytes = new byte[0];
        try {
            bytes = pbfService.listDevicePbf(x,y,z);
        }catch (Exception e){
            e.printStackTrace();
        }
        return bytes;
    }
}
