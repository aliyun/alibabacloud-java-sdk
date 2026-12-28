// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue extends TeaModel {
    @NameInMap("Description")
    public String description;

    @NameInMap("Type")
    public String type;

    public static AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue build(java.util.Map<String, ?> map) throws Exception {
        AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue self = new AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue();
        return TeaModel.build(map, self);
    }

    public AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public AppInfoListModelConfigFunctionCallingFunctionParametersPropertiesValue setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
