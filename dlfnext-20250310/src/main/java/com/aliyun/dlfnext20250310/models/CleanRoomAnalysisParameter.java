// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomAnalysisParameter extends TeaModel {
    /**
     * <p>参数默认值（可选），最长 4096 个字符，须满足对应 type 的格式要求；省略时运行该分析必须显式传入该参数。</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("defaultValue")
    public String defaultValue;

    /**
     * <p>参数名，在同一分析内唯一，匹配 [A-Za-z_][A-Za-z0-9_]{0,63}。</p>
     * 
     * <strong>example:</strong>
     * <p>min_count</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>参数数据类型，支持：STRING、INT、BIGINT、DOUBLE、BOOLEAN。</p>
     * 
     * <strong>example:</strong>
     * <p>INT</p>
     */
    @NameInMap("type")
    public String type;

    public static CleanRoomAnalysisParameter build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomAnalysisParameter self = new CleanRoomAnalysisParameter();
        return TeaModel.build(map, self);
    }

    public CleanRoomAnalysisParameter setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }
    public String getDefaultValue() {
        return this.defaultValue;
    }

    public CleanRoomAnalysisParameter setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CleanRoomAnalysisParameter setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
