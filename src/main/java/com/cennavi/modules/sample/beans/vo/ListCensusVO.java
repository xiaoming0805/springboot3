package com.cennavi.modules.sample.beans.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "test 类")
@Data//不用写get set 方法。
public class ListCensusVO {
    @Schema(description = "id", example = "主键")
    private String myid;
    @Schema(description = "别名", example = "别名")
    private String myname;
}
