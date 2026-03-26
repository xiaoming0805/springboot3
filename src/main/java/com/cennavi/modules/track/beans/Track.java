package com.cennavi.modules.track.beans;

import com.cennavi.core.common.MyTable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

//接口文档的说明
@Schema(description = "轨迹类")
@Data//不用写 get set 方法。
@MyTable("")//使用 BeseDao 时，需要 bean 名和表名一致，不一致则需要加此注解；
public class Track {
    /**
     * 使用说明
     * example 文档返回字段 样例数据
     * position api 文档中显示字段排序
     * @JsonIgnore 注解  比如密码等关键数据 不想返回可以加此注释不返回 密码字段
     */
    @Schema(description = "电话")
    //@JsonIgnore
    private String mobile;
    @Schema(description = "姓名", example = "张三")
    private String realname;
    @Schema(description = "经度", example = "123.28110999999998")
    private String x;
    @Schema(description = "纬度", example = "40.29022166666667")
    private String y;
    @Schema(description = "时间", example = "2021-12-21 09:35:09")
    private String createtime;
}
