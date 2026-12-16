// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class HttpApiSystemParameterMapping extends TeaModel {
    /**
     * <p>Optional. If this parameter is omitted or is an empty string, the default name based on the source is used. The default names for Header and Query are the same. The header name must be valid and cannot be Host, a pseudo-header, X-Mse-Consumer, or X-Mse-Consumer-Id.</p>
     * 
     * <strong>example:</strong>
     * <p>x-apig-api-id</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>Required when configuring each mapping. The request is rejected if this parameter is omitted or empty. APIID and APIName represent the identifier and name of the current API. OperationId and OperationName represent the identifier and name of the current operation. ConsumerID, ConsumerName, and ConsumerExtInfo represent the identifier, name, and extended information of the currently authenticated consumer.</p>
     * 
     * <strong>example:</strong>
     * <p>APIID</p>
     */
    @NameInMap("source")
    public String source;

    public static HttpApiSystemParameterMapping build(java.util.Map<String, ?> map) throws Exception {
        HttpApiSystemParameterMapping self = new HttpApiSystemParameterMapping();
        return TeaModel.build(map, self);
    }

    public HttpApiSystemParameterMapping setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public HttpApiSystemParameterMapping setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

}
