// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetServiceDictionaryRequest extends TeaModel {
    /**
     * <p>The metadata dictionary codes to query. The key of the object is the application ID (PID), and the value is a list of dictionary code strings to query for the application.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;app1&quot;:[&quot;exc1&quot;]}</p>
     */
    @NameInMap("metaKeys")
    public java.util.Map<String, ?> metaKeys;

    /**
     * <p>The type of the dictionary to query. Valid values: <code>exception</code> (exception), <code>exceptionType</code> (exception type), <code>exceptionMessage</code> (exception message), <code>sql</code> (SQL statement), and <code>api</code> (API operation).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>exception</p>
     */
    @NameInMap("metaType")
    public String metaType;

    public static GetServiceDictionaryRequest build(java.util.Map<String, ?> map) throws Exception {
        GetServiceDictionaryRequest self = new GetServiceDictionaryRequest();
        return TeaModel.build(map, self);
    }

    public GetServiceDictionaryRequest setMetaKeys(java.util.Map<String, ?> metaKeys) {
        this.metaKeys = metaKeys;
        return this;
    }
    public java.util.Map<String, ?> getMetaKeys() {
        return this.metaKeys;
    }

    public GetServiceDictionaryRequest setMetaType(String metaType) {
        this.metaType = metaType;
        return this;
    }
    public String getMetaType() {
        return this.metaType;
    }

}
