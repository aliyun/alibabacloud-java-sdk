// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeSearchServerlessConfRequest extends TeaModel {
    /**
     * <p>The ID of the parent PolarDB primary cluster, which is used to locate the associated Search cluster. This is not the Search cluster ID. This operation only manages Search and does not affect DB Serverless.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-bp10gr51qasnl****</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    public static DescribeSearchServerlessConfRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSearchServerlessConfRequest self = new DescribeSearchServerlessConfRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSearchServerlessConfRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

}
