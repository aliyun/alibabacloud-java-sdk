// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetDataQualityTemplateRequest extends TeaModel {
    /**
     * <p>The ID of the data quality rule template. You can use the <code>Id</code> returned when the template is created, or obtain it from <code>PageInfo.DataQualityTemplates[].Id</code> in the response of <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListDataQualityTemplates">ListDataQualityTemplates</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>USER_DEFINED:2001</p>
     */
    @NameInMap("Id")
    public String id;

    public static GetDataQualityTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDataQualityTemplateRequest self = new GetDataQualityTemplateRequest();
        return TeaModel.build(map, self);
    }

    public GetDataQualityTemplateRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

}
