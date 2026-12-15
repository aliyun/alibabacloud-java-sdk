// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class RegenerateSourceModelRequest extends TeaModel {
    /**
     * <p>The generation language. Valid values: zh_cn and en_us. Default value: zh_cn. This value is not inherited from the creation request and must be specified for each regeneration.</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("language")
    public String language;

    /**
     * <p>The list of Logstore names used for modeling. If this parameter is omitted or an empty array is specified, all Logstores in the project are used for modeling.</p>
     */
    @NameInMap("logstores")
    public java.util.List<String> logstores;

    public static RegenerateSourceModelRequest build(java.util.Map<String, ?> map) throws Exception {
        RegenerateSourceModelRequest self = new RegenerateSourceModelRequest();
        return TeaModel.build(map, self);
    }

    public RegenerateSourceModelRequest setLanguage(String language) {
        this.language = language;
        return this;
    }
    public String getLanguage() {
        return this.language;
    }

    public RegenerateSourceModelRequest setLogstores(java.util.List<String> logstores) {
        this.logstores = logstores;
        return this;
    }
    public java.util.List<String> getLogstores() {
        return this.logstores;
    }

}
