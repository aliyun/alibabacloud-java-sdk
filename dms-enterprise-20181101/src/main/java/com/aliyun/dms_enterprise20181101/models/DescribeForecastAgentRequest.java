// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class DescribeForecastAgentRequest extends TeaModel {
    /**
     * <p>The region where the data lake resides.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("DataRegion")
    public String dataRegion;

    /**
     * <p>The unique identifier of the database backup client on the destination server.</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeUniBackupDatabase~~">DescribeUniBackupDatabase</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>j1e98rqubjltx4</p>
     */
    @NameInMap("InstanceUuid")
    public String instanceUuid;

    public static DescribeForecastAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeForecastAgentRequest self = new DescribeForecastAgentRequest();
        return TeaModel.build(map, self);
    }

    public DescribeForecastAgentRequest setDataRegion(String dataRegion) {
        this.dataRegion = dataRegion;
        return this;
    }
    public String getDataRegion() {
        return this.dataRegion;
    }

    public DescribeForecastAgentRequest setInstanceUuid(String instanceUuid) {
        this.instanceUuid = instanceUuid;
        return this;
    }
    public String getInstanceUuid() {
        return this.instanceUuid;
    }

}
