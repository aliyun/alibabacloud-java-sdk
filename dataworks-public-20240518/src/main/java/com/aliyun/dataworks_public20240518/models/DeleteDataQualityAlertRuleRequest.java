// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class DeleteDataQualityAlertRuleRequest extends TeaModel {
    /**
     * <p>The ID of the data quality monitoring alert rule. You can obtain the ID from the <code>PageInfo.DataQualityAlertRules[].Id</code> parameter returned by the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListDataQualityAlertRules">ListDataQualityAlertRules</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>446899</p>
     */
    @NameInMap("Id")
    public Long id;

    public static DeleteDataQualityAlertRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteDataQualityAlertRuleRequest self = new DeleteDataQualityAlertRuleRequest();
        return TeaModel.build(map, self);
    }

    public DeleteDataQualityAlertRuleRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

}
