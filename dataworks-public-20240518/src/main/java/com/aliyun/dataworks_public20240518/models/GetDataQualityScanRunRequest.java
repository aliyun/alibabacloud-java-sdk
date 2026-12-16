// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetDataQualityScanRunRequest extends TeaModel {
    /**
     * <p>The ID of the data quality scan run. This parameter is required. You can obtain the ID from the PageInfo.DataQualityScanRuns[].Id parameter returned by the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListDataQualityScanRuns">ListDataQualityScanRuns</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>1006059507</p>
     */
    @NameInMap("Id")
    public Long id;

    public static GetDataQualityScanRunRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDataQualityScanRunRequest self = new GetDataQualityScanRunRequest();
        return TeaModel.build(map, self);
    }

    public GetDataQualityScanRunRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

}
