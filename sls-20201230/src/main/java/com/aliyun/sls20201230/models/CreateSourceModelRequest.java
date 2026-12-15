// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateSourceModelRequest extends TeaModel {
    /**
     * <p>The language used to generate the model. Valid values: zh_cn (Simplified Chinese) and en_us (English). Default value: zh_cn. This setting is not saved. If you do not specify this parameter when regenerating the model, the value falls back to zh_cn.</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("language")
    public String language;

    /**
     * <p>The list of Logstore names involved in the modeling task. If you omit this parameter or pass an empty array, all Logstores in the project are used for modeling.</p>
     */
    @NameInMap("logstores")
    public java.util.List<String> logstores;

    public static CreateSourceModelRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSourceModelRequest self = new CreateSourceModelRequest();
        return TeaModel.build(map, self);
    }

    public CreateSourceModelRequest setLanguage(String language) {
        this.language = language;
        return this;
    }
    public String getLanguage() {
        return this.language;
    }

    public CreateSourceModelRequest setLogstores(java.util.List<String> logstores) {
        this.logstores = logstores;
        return this;
    }
    public java.util.List<String> getLogstores() {
        return this.logstores;
    }

}
