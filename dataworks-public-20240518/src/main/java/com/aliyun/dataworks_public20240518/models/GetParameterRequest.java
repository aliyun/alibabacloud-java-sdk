// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetParameterRequest extends TeaModel {
    /**
     * <p>The ID of the parameter to query. You can obtain the ID from the PagingInfo.Parameters[].Id field in the response of the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListParameters">ListParameters</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("Id")
    public Long id;

    public static GetParameterRequest build(java.util.Map<String, ?> map) throws Exception {
        GetParameterRequest self = new GetParameterRequest();
        return TeaModel.build(map, self);
    }

    public GetParameterRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

}
