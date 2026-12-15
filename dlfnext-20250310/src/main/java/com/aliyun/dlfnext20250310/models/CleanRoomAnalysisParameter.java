// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomAnalysisParameter extends TeaModel {
    /**
     * <p>The default value of the parameter. This value is optional, can be up to 4,096 characters in length, and must meet the format requirements of the corresponding data type. If omitted, the parameter must be explicitly provided when running the analysis.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("defaultValue")
    public String defaultValue;

    /**
     * <p>The parameter name. It must be unique within the same analysis and match the pattern [A-Za-z_][A-Za-z0-9_]{0,63}.</p>
     * 
     * <strong>example:</strong>
     * <p>min_count</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The data type of the parameter. Valid values: STRING, INT, BIGINT, DOUBLE, and BOOLEAN.</p>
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
