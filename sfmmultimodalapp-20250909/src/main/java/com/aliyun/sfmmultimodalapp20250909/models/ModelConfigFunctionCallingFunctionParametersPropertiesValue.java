// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class ModelConfigFunctionCallingFunctionParametersPropertiesValue extends TeaModel {
    @NameInMap("Description")
    public String description;

    @NameInMap("Type")
    public String type;

    public static ModelConfigFunctionCallingFunctionParametersPropertiesValue build(java.util.Map<String, ?> map) throws Exception {
        ModelConfigFunctionCallingFunctionParametersPropertiesValue self = new ModelConfigFunctionCallingFunctionParametersPropertiesValue();
        return TeaModel.build(map, self);
    }

    public ModelConfigFunctionCallingFunctionParametersPropertiesValue setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ModelConfigFunctionCallingFunctionParametersPropertiesValue setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
