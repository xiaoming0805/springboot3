package com.cennavi.modules.track.controller;

import com.cennavi.core.common.ResponseUtils;
import com.cennavi.core.common.ResultObj;
import com.cennavi.modules.track.beans.Track;
import com.cennavi.modules.track.service.TrackService;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "轨迹优化", description = "track")
@RestController
@RequestMapping("/track")
public class TrackController extends ResponseUtils {
    private Logger logger = LoggerFactory.getLogger(TrackController.class);
    @Autowired
    private TrackService trackService;


    /**
     * 说明
     * 统计类接口查询-1
     * 场景：使用多表查询或者 sum count 出来的数据 表中没有相应的字段
     * 例如多表查询且使用 jdbcTemplate 返回了 List<Map<String,Object>> 或者 Map<String,Object> 类型的数据，生成api标准接口文档时
     * 可以 使用 ResponseUtils 类中 toBean 方法 转化为类 并且返回
     * 缺点：写大量的 VO 类文件 影响效率
     * 如果不想写大量的类文件。可以参考例子，允许简便写法
     */
    @Operation(summary = "历史轨迹优化接口",
            parameters = {
                    @Parameter(name = "name", description = "姓名", required = true),
                    @Parameter(name = "stime", description = "开始时间", required = true),
                    @Parameter(name = "etime", description = "结束时间", required = true)
            })
    @GetMapping("/getTrack")
    public ResultObj<List<Track>> getTrack(@RequestParam(value = "name") String name,String stime,String etime) throws JsonProcessingException {
        List<Track> list = trackService.trackOptimize(name,stime,etime);
        return success(list);
    }





}
